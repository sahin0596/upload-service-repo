package az.uploadservice.util;

public class SafePathUtil {
    public static String safeName(String name) {
        return name.replaceAll("[^a-zA-Z0-9_.-]", "_");
    }
}
