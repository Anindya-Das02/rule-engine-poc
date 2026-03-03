package in.das.rev2.core;

import in.das.rev2.models.mc.EventData;
import in.das.rev2.models.re.Condition;
import in.das.rev2.models.re.Rule;
import in.das.rev2.models.re.TransformationApplication;
import in.das.rev2.repository.RuleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
@RequiredArgsConstructor
public class RuleEngine {
    private final RuleRepository ruleRepository;

    public List<Rule> getAllRules() {
        return ruleRepository.getAllRules();
    }

    public List<Rule> getApplicableRules(final EventData eventData) {
        List<Rule> allRules = getAllRules();

        List<Rule> applicableRules = new ArrayList<>();

        for(Rule rule : allRules) {
            if(isRuleApplicable(rule, eventData)) {
                applicableRules.add(rule);
            }
        }
        return applicableRules;
    }

    public EventData applyRule(Rule rule, EventData eventData) {
        for (var field : rule.getFields()) {
            if(isRuleApplicableForField(field, eventData, rule.getConditions())) {
                applyRuleOnField(field, eventData, rule.getApply());
            }
        }
        return eventData;
    }

    private void applyRuleOnField(String field, EventData eventData, TransformationApplication apply) {
        var executor = apply.getAction();
        var targets = apply.getTargets();
        var replaceWith = apply.getReplaceWith();

        executor.performAction(field, eventData, targets, replaceWith);


    }

    private boolean isRuleApplicable(Rule rule, EventData eventData) {
        for(var field : rule.getFields()) {
            if(isRuleApplicableForField(field, eventData, rule.getConditions())) {
                return true;
            }
        }
        return false;
    }

    private boolean isRuleApplicableForField(String field, EventData eventData, List<Condition> conditions) {
        boolean applicable = false;

        for (var condition : conditions) {
            var validator = condition.getValidator();
            var values = condition.getValues();

            if(validator.validate(eventData, field, values)) {
                log.info("condition matched!");
                applicable = true;
            } else {
                return false;
            }
        }
        return applicable;
    }
}
