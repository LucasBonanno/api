package med.voll.api.domain.schedule.validations;

import jakarta.validation.ValidationException;
import med.voll.api.domain.patient.PatientRepository;
import med.voll.api.domain.schedule.ScheduleDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ActivePatientValidation implements ValidationSchedule {
    @Autowired
    private PatientRepository repository;

    public void validate( ScheduleDTO appointment ) {
        if( appointment.idDoctor() != null ) {
            var patientIsActive = repository.findActiveById( appointment.idPatient() );
            if( !patientIsActive ) {
                throw new ValidationException( "The patient must have active status." );
            }
        }
    }


}
