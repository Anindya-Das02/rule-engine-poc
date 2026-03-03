package in.das.rev2.utils;

import in.das.rev2.models.mc.EventData;

public class RuleUtils {

    public static String getValueForField(String field, EventData eventData) {
        return switch (field) {
            case "firstName" -> eventData.getPerson().getFirstName();
            case "lastName" -> eventData.getPerson().getLastName();
            default -> "";
        };
    }
}
