package in.das.rev2.models.re.actions;

import in.das.rev2.models.mc.EventData;

import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class RemoveWordsAndAfterAction implements TAction {
    @Override
    public void transform(String field, EventData eventData, List<String> targets, String replaceWith) {
        switch (field) {
            case "firstName" -> {
                var currFirstName = eventData.getPerson().getFirstName();
                String pattern = String.join("|", targets);
                String[] parts = currFirstName.split(pattern);
                var transformedFn = parts[0].trim();
                eventData.getPerson().setFirstName(transformedFn);
            }
            case "lastName" -> {
                var currLastName = eventData.getPerson().getLastName();
                String pattern = String.join("|", targets);
                String[] parts = currLastName.split(pattern);
                var transformedLn = parts[0].trim();
                eventData.getPerson().setLastName(transformedLn);
            }
            default -> {}
        }
    }
}
