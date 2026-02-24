package med.voll.api.domain.schedule.validations;

import jakarta.validation.ValidationException;
import med.voll.api.domain.schedule.ScheduleDTO;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component // indica um componente genérico
public class ScheduleAdvanceValidation implements ValidationSchedule {

    public void validate( ScheduleDTO appointment ) {
        var dateAppointment = appointment.data();
        var now = LocalDateTime.now();
        var differenceBetweenTimes = Duration.between( now, dateAppointment ).toMinutes();

        if( differenceBetweenTimes < 30 ) {
            throw new ValidationException( "Appointments must be made at least 30 minutes in advance." );
        }
    }

}
