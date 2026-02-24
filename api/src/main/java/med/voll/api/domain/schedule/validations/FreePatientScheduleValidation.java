package med.voll.api.domain.schedule.validations;

import jakarta.validation.ValidationException;
import med.voll.api.domain.schedule.ScheduleDTO;
import med.voll.api.domain.schedule.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FreePatientScheduleValidation implements ValidationSchedule {
    @Autowired
    private ScheduleRepository repository;

    public void validate( ScheduleDTO appointment ) {
        var dateAppointment = appointment.data();
        var firstHours = dateAppointment.withHour( 7 );
        var lastHours = dateAppointment.withHour( 18 );

        var isPatientFree = repository.existsByPatientIdAndDataBetween( appointment.idPatient(), firstHours, lastHours );
        if( isPatientFree ) {
            throw new ValidationException( "Patient already has an appointment for this time." );
        }
    }

}
