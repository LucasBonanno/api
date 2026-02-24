package med.voll.api.domain.schedule;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import med.voll.api.domain.doctor.Specialization;

import java.time.LocalDateTime;

public record ScheduleDTO(
        Long idDoctor,
        @NotNull
        Long idPatient,
        @NotNull
        @Future // indica de ser uma data futura, não pode anterior ao momento da request
        LocalDateTime data,
        Specialization specialization) {
}
