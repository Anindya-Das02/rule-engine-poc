package in.das.rev2.models.re.conditions;

import in.das.rev2.models.mc.EventData;

import java.util.List;

public class SubscriberValidator implements CValidator{
    @Override
    public boolean validate(EventData eventData, String fieldName, List<String> values) {
        var subscriber = eventData.getContext().getSubscriber();
        return values.stream().anyMatch(v -> v.equals(subscriber));
    }
}
