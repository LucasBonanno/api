package med.voll.api.domain.schedule.validations;

import jakarta.validation.ValidationException;
import med.voll.api.domain.doctor.DoctorRepository;
import med.voll.api.domain.schedule.ScheduleDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ActiveDoctorValidation implements ValidationSchedule {
    @Autowired
    private DoctorRepository repository;

    public void validate( ScheduleDTO appointment ) {
        if( appointment.idDoctor() != null ) {
            var doctorIsActive = repository.findActiveById( appointment.idDoctor() );
            if( !doctorIsActive ) {
                throw new ValidationException( "The doctor must have active status." );
            }
        }
    }


}
