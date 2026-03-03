package in.das.rev2.models.re.conditions;

import in.das.rev2.models.mc.EventData;
import in.das.rev2.utils.RuleUtils;

import java.util.List;

public class ContainsStringValidator implements CValidator{

    @Override
    public boolean validate(EventData eventData, String fieldName, List<String> values) {
        String fieldValue = RuleUtils.getValueForField(fieldName, eventData);
        return values.stream().anyMatch(fieldValue::contains);
    }
}
