package med.voll.api.domain.schedule.validations;

import med.voll.api.domain.schedule.ScheduleDTO;

public interface ValidationSchedule {
    void validate( ScheduleDTO appointment );
}
