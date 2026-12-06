package application.common;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Common {

    public static Integer userId = null;
    public static Integer loginHistoryId = null;
    public static String loggingPath = "C:\\Log";
    public static String loggingEnableFlag = "N";
    public static String photoPath = "C:\\Log\\ITS";
    public static String exeTitle = "ITS";
    public static final Map<String, Boolean> userPermissions = new ConcurrentHashMap<>();

    public Common() {
        try {

        } catch (Exception e) {
            System.err.println("Could not initialize :" + e.getMessage());
        }
    }

    static {
        try {

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }
    }

    public static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b & 0xFF));
        }
        return sb.toString();
    }

}
