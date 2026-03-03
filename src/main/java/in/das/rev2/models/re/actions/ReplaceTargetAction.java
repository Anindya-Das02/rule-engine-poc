package in.das.rev2.models.re.actions;

import in.das.rev2.models.mc.EventData;

import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ReplaceTargetAction implements TAction{
    @Override
    public void transform(String field, EventData eventData, List<String> targets, String replaceWith) {
        switch (field) {
            case "firstName" -> {
                var currFirstName = eventData.getPerson().getFirstName();
                String pattern = String.join("|", targets);
                var res = currFirstName.replaceAll(pattern, replaceWith);
                eventData.getPerson().setFirstName(res);
            }
            case "lastName" -> {
                var currLastName = eventData.getPerson().getLastName();
                String pattern = String.join("|", targets);
                var res = currLastName.replaceAll(pattern, replaceWith);
                eventData.getPerson().setFirstName(res);
            }
            default -> {}
        }
    }
}
