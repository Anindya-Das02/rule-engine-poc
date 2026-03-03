package in.das.rev2.models.re.actions;

import in.das.rev2.models.mc.EventData;

import java.util.List;

public interface TAction {

    void transform(String field, EventData eventData, List<String> targets, String replaceWith);
}
