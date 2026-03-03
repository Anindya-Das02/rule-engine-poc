package in.das.rev2.models.re.conditions;

import in.das.rev2.models.mc.EventData;
import in.das.rev2.utils.RuleUtils;

import java.util.List;
import java.util.function.Predicate;

public class ContainsWordValidator implements CValidator{
    @Override
    public boolean validate(EventData eventData, String fieldName, List<String> values) {
        String fieldValue = RuleUtils.getValueForField(fieldName, eventData);
        return values.stream().anyMatch(value -> fieldValue.contains(" " + value + " "));
    }
}
