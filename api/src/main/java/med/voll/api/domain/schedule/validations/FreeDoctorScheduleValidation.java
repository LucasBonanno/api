package med.voll.api.domain.schedule.validations;

import jakarta.validation.ValidationException;
import med.voll.api.domain.schedule.ScheduleDTO;
import med.voll.api.domain.schedule.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FreeDoctorScheduleValidation implements ValidationSchedule {
    @Autowired
    private ScheduleRepository repository;

    public void validate( ScheduleDTO appointment ) {
        var isDoctorFree = repository.existsByDoctorIdAndData( appointment.idDoctor(), appointment.data() );
        if( isDoctorFree ) {
            throw new ValidationException( "Doctor already has an appointment for this time." );
        }
    }

}
