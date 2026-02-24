package med.voll.api.domain.schedule;

import jakarta.validation.ValidationException;
import med.voll.api.domain.doctor.Doctor;
import med.voll.api.domain.doctor.DoctorRepository;
import med.voll.api.domain.patient.PatientRepository;
import med.voll.api.domain.schedule.validations.ValidationSchedule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // declara como serviço para o spring. O objetivo é executar regras de negócios e validar aplicações
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private PatientRepository patientRepository;

    // aqui o spring automaticamente vai entender que estou implementando uma lista das classes que usam essa interface
    @Autowired
    private List< ValidationSchedule > validations;

    public ScheduleAppointmentDTO scheduleAppointments( ScheduleDTO scheduleDTO ) {

        // regras de negocio e validações

        if( !patientRepository.existsById( scheduleDTO.idPatient() ) ) {
            throw new ValidationException( "Patient Id do not exist!" );
        }
        if( scheduleDTO.idDoctor() != null && !doctorRepository.existsById( scheduleDTO.idDoctor() ) ) {
            throw new ValidationException( "Doctor Id do not exist!" );
        }


        // .get() pega o objeto esperado se não, retorna NoSuchElementException
        // neste caso carrega os dados todos do paciente
//        var patient = patientRepository.findById( scheduleDTO.idPatient() ).get();

        // .getReferenceById() carrega somente o id do objeto. É mais performático e útil quando não se vai manipular o obj

        validations.forEach( v -> v.validate( scheduleDTO ) );

        var patient = patientRepository.getReferenceById( scheduleDTO.idPatient() );
        var doctor = getDoctor( scheduleDTO );

        if(doctor == null){
            throw new ValidationException("There is no doctor available on this date");
        }

        var appointments = new Schedule( null, doctor, patient, scheduleDTO.data() );

        scheduleRepository.save( appointments );

        return new ScheduleAppointmentDTO(appointments);

    }

    private Doctor getDoctor( ScheduleDTO scheduleDTO ) {
        if( scheduleDTO.idDoctor() != null ) {
            return doctorRepository.getReferenceById( scheduleDTO.idDoctor() );
        }

        if( scheduleDTO.specialization() == null ) {
            throw new ValidationException( "Should have specialization when the doctor was not chosen!" );
        }

        return doctorRepository.chooseRandomFreeDoctorOnDate( scheduleDTO.specialization(), scheduleDTO.data() );
    }


}
