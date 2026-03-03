package in.das.rev2.models.re;

import in.das.rev2.models.mc.EventData;
import in.das.rev2.models.re.conditions.CValidator;
import in.das.rev2.models.re.conditions.ContainsStringValidator;
import in.das.rev2.models.re.conditions.ContainsWordValidator;
import in.das.rev2.models.re.conditions.SubscriberValidator;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public enum Validator {
    CONTAINS_WORD (new ContainsWordValidator()),
    CONTAINS_STRING (new ContainsStringValidator()),
    SUBSCRIBER_IS (new SubscriberValidator());

    private final CValidator validationLogic;

    Validator(CValidator validator) {
        this.validationLogic = validator;
    }

    public boolean validate(EventData eventData, String fieldName, List<String> values) {
        var res = validationLogic.validate(eventData, fieldName, values);
        log.info("validation result for condition: {} is {}", this.name(), res);
        return res;
    }
}
