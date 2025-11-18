package com.chanongakyat.hrms.services.impl;

import com.chanongakyat.hrms.dto.leaveType.request.LeaveTypeRequest;
import com.chanongakyat.hrms.dto.leaveType.response.LeaveTypeResponse;
import com.chanongakyat.hrms.entity.LeaveType;
import com.chanongakyat.hrms.mapper.LeaveTypeMapper;
import com.chanongakyat.hrms.repository.LeaveTypeRepository;
import com.chanongakyat.hrms.services.LeaveTypeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveTypeServiceImpl implements LeaveTypeService {

    private  final LeaveTypeRepository leaveTypeRepository;
    private final LeaveTypeMapper leaveTypeMapper;

    @Override
    public LeaveType getLeaveTypeEntityById(Long id) {
        return leaveTypeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Leave type with id " + id + " not found!"));
    }

    @Override
    public List<LeaveTypeResponse> getLeaveTypes() {
        return leaveTypeMapper.toLeaveTypeResponseList(leaveTypeRepository.findAll());
    }

    @Override
    public LeaveTypeResponse getLeaveType(Long id) {
        return leaveTypeMapper.toLeaveTypeResponse(getLeaveTypeEntityById(id));
    }

    @Override
    @Transactional
    public LeaveTypeResponse createLeaveType(LeaveTypeRequest request) {
        LeaveType leaveType = leaveTypeMapper.toLeaveTypeEntity(request);
        LeaveType savedLeaveType = leaveTypeRepository.save(leaveType);

        return leaveTypeMapper.toLeaveTypeResponse(savedLeaveType);
    }

    @Override
    @Transactional
    public List<LeaveTypeResponse> createLeaveTypes(List<LeaveTypeRequest> requests) {
        List<LeaveType> leaveTypes = requests.stream()
                .map(leaveTypeMapper::toLeaveTypeEntity)
                .toList();

        List<LeaveType> savedLeaveTypes = leaveTypeRepository.saveAll(leaveTypes);
        return leaveTypeMapper.toLeaveTypeResponseList(savedLeaveTypes);
    }

    @Override
    @Transactional
    public LeaveTypeResponse updateLeaveType(Long id, LeaveTypeRequest request) {
        LeaveType leaveType = getLeaveTypeEntityById(id);
        leaveType.setName(request.getName());

        return leaveTypeMapper.toLeaveTypeResponse(leaveType);
    }

    @Override
    @Transactional
    public void deleteLeaveType(Long id) {
        LeaveType leaveType = getLeaveTypeEntityById(id);

        leaveTypeRepository.delete(leaveType);
    }
}
