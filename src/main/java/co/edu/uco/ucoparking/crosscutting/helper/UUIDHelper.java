package co.edu.uco.ucoparking.crosscutting.helper;

import java.util.UUID;

public final class UUIDHelper {

    private UUIDHelper() {
    }

    public static UUID generate() {
        return UUID.randomUUID();
    }

    public static boolean isNullOrDefault(UUID id) {
        return id == null || id.equals(new UUID(0, 0));
    }
}
