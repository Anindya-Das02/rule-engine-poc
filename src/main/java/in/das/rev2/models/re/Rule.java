package in.das.rev2.models.re;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class Rule {
    private List<String> fields;
    private List<Condition> conditions;
    private TransformationApplication apply;
}
