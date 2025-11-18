package com.chanongakyat.hrms.utils;

import java.time.Duration;

public class TimeUtils {

    public static String formatDuration(Duration duration) {
        if (duration == null || duration.isNegative() || duration.isZero()) {
            return "00:00:00";
        }

        long seconds = duration.getSeconds();
        long absSeconds = Math.abs(seconds);

        long hours = absSeconds / 3600;
        long minutes = (absSeconds % 3600) / 60;
        long secs = absSeconds % 60;

        return String.format("%02d:%02d:%02d", hours, minutes, secs);
    }

}
