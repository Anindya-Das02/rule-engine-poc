package in.das.rev2.controller;

import in.das.rev2.models.mc.EventData;
import in.das.rev2.models.re.Rule;
import in.das.rev2.repository.RuleRepository;
import in.das.rev2.service.RuleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rev2")
@Slf4j
@RequiredArgsConstructor
public class MainController {

    private final RuleService ruleService;

    @GetMapping("/test")
    public String test(){
        log.info("test invoked");
        return "Hello";
    }

    @GetMapping("/all")
    public List<Rule> rules() {
       return  ruleService.getAllRules();
    }

    @PostMapping("/apply")
    public EventData applyRule(@RequestBody EventData eventData) {
        return ruleService.applyRule(eventData);
    }
}
