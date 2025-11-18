package com.chanongakyat.hrms.utils;

import java.time.LocalDate;
import java.time.ZoneId;

public class DateUtils {

    private static final ZoneId MANILA_ZONE = ZoneId.of("Asia/Manila");

    public static LocalDate todayInManila() {
        return LocalDate.now(MANILA_ZONE);
    }

}
