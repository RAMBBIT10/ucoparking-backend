package co.edu.uco.ucoparking.crosscutting.helper;

public final class ObjectHelper {

    private ObjectHelper() {
    }

    public static boolean isNull(Object value) {
        return value == null;
    }

    public static boolean isNotNull(Object value) {
        return value != null;
    }
}
