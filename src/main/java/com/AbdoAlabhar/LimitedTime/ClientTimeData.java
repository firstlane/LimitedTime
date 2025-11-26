package com.AbdoAlabhar.LimitedTime;

import java.util.UUID;

public class ClientTimeData {
    private static long remainingMillis;
    private static String timezone = "UTC";
    private static long baseMillis = 3600 * 1000L;
    private static boolean overlayEnabled = true;

    public static void update(UUID playerId, long millis, String tz, long base, boolean showOverlay) {
        remainingMillis = millis;
        timezone = tz;
        baseMillis = base;
        overlayEnabled = showOverlay;
    }

    public static long getRemainingMillis() {
        return remainingMillis;
    }

    public static String getTimezone() {
        return timezone;
    }

    public static long getBaseMillis() {
        return baseMillis;
    }

    public static boolean getOverlayEnabled() { return overlayEnabled; }
    public static boolean setOverlayEnabled(boolean showOverlay) { overlayEnabled = showOverlay; }
}