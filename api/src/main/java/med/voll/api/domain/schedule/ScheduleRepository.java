package med.voll.api.domain.schedule;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface ScheduleRepository extends JpaRepository< Schedule, Long > {

    boolean existsByDoctorIdAndData( Long idDoctor, LocalDateTime data );

    boolean existsByPatientIdAndDataBetween( Long idPatient, LocalDateTime firstHours, LocalDateTime lastHours );
}
