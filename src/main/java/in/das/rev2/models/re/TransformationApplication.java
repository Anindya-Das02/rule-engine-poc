package in.das.rev2.models.re;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransformationApplication {
    private TransformationAction action;
    private List<String> targets;
    private String replaceWith;
}
