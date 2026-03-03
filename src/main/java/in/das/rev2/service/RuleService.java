package in.das.rev2.service;

import in.das.rev2.core.RuleEngine;
import in.das.rev2.models.mc.EventData;
import in.das.rev2.models.re.Rule;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class RuleService {

    private final RuleEngine ruleEngine;

    public List<Rule> getAllRules() {
        var rules = ruleEngine.getAllRules();
        log.info("Found rule: {}", rules.size());

        return rules;
    }

    public EventData applyRule(EventData eventData) {
        List<Rule> applicableRules = ruleEngine.getApplicableRules(eventData);
        log.info("applicable rules: " + applicableRules.size());
        if(applicableRules.isEmpty()) {
            log.info("0 Rules found to Apply!");
            return eventData;
        }
        if(applicableRules.size() > 1) {
            throw new RuntimeException("Multiple rules matched, needs manual intervention");
        }
        var rule = applicableRules.get(0);
        return ruleEngine.applyRule(rule, eventData);
    }
}
