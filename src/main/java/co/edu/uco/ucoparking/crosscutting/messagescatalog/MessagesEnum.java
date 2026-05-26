package co.edu.uco.ucoparking.crosscutting.messagescatalog;

public enum MessagesEnum {

    STUDENT_IDENTIFICATION_REQUIRED("La identificación del estudiante es obligatoria."),
    STUDENT_NAME_REQUIRED("El nombre del estudiante es obligatorio."),
    STUDENT_LAST_NAME_REQUIRED("El apellido del estudiante es obligatorio."),
    STUDENT_EMAIL_REQUIRED("El correo del estudiante es obligatorio."),
    STUDENT_EMAIL_INVALID("El correo del estudiante no tiene un formato válido."),
    STUDENT_PHONE_REQUIRED("El número de teléfono del estudiante es obligatorio."),
    STUDENT_CAR_PLATE_REQUIRED("La placa del vehículo es obligatoria."),
    STUDENT_CAR_TYPE_REQUIRED("El tipo de vehículo es obligatorio."),
    STUDENT_ROLE_REQUIRED("El rol del estudiante es obligatorio."),
    STUDENT_ALREADY_EXISTS("Ya existe un usuario con esa identificación."),
    STUDENT_NOT_FOUND("No se encontró el usuario solicitado."),
    STUDENT_HAS_ACTIVE_RESERVATION("Ya tienes una reserva activa. Debes liberarla antes de reservar otro espacio."),

    SPACE_NUMBER_REQUIRED("El número del espacio es obligatorio."),
    SPACE_LOCATION_REQUIRED("La ubicación del espacio es obligatoria."),
    SPACE_VEHICLE_TYPE_REQUIRED("El tipo de vehículo del espacio es obligatorio."),
    SPACE_ALREADY_EXISTS("Ya existe un espacio con ese número."),
    SPACE_NOT_FOUND("No se encontró el espacio solicitado."),
    SPACE_NOT_AVAILABLE("Este espacio no está disponible para reservar."),
    SPACE_RELEASED("Espacio liberado correctamente."),

    RESERVATION_SPACE_REQUIRED("El espacio de parqueadero es obligatorio."),
    RESERVATION_STUDENT_REQUIRED("El estudiante es obligatorio para la reserva."),
    RESERVATION_CREATED("Solicitud de reserva creada. Esperando aprobación del administrador."),
    RESERVATION_NOT_FOUND("No se encontró la reserva solicitada."),
    RESERVATION_NOT_PENDING("La reserva no está en estado pendiente."),
    RESERVATION_NOT_APPROVED("La reserva no está en estado aprobado."),
    RESERVATION_ALREADY_ACTIVE("Este espacio ya tiene una reserva pendiente o activa."),
    RESERVATION_APPROVED("Reserva aprobada correctamente."),
    RESERVATION_REJECTED("Reserva rechazada."),
    RESERVATION_RELEASED("Espacio liberado. La reserva fue cerrada correctamente.");

    private final String message;

    MessagesEnum(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
