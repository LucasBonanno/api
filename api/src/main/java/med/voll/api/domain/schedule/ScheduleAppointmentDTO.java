package med.voll.api.domain.schedule;

import java.time.LocalDateTime;

public record ScheduleAppointmentDTO(
        Long id,
        Long idDoctor,
        Long idPatient,
        LocalDateTime data

) {
    public ScheduleAppointmentDTO( Schedule schedule ) {
        this( schedule.getId(),
                schedule.getDoctor().getId(),
                schedule.getPatient().getId(),
                schedule.getData() );
    }
}
