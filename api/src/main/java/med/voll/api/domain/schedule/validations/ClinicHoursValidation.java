package med.voll.api.domain.schedule.validations;

import jakarta.validation.ValidationException;
import med.voll.api.domain.schedule.ScheduleDTO;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;

// essas classes validations serão responsáveis pelas regras de negócio
@Component
public class ClinicHoursValidation implements ValidationSchedule {

    public void validate( ScheduleDTO appointment ) {
        var dateAppointment = appointment.data();
        var sunday = dateAppointment.getDayOfWeek().equals( DayOfWeek.SUNDAY );
        var beforeClinicHours = dateAppointment.getHour() < 7;
        var afterClinicHours = dateAppointment.getHour() > 18;

        if( sunday || beforeClinicHours || afterClinicHours ) {
            throw new ValidationException( "Appointments can only be booked on weekdays from 7 am to 6 pm" );
        }
    }
}
