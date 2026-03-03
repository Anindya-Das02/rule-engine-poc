package in.das.rev2.models.re.conditions;

import in.das.rev2.models.mc.EventData;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public interface CValidator {
    boolean validate(EventData eventData, String fieldName, List<String> values);
}
