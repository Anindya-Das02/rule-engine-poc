package in.das.rev2.models.re;

import in.das.rev2.models.mc.EventData;
import in.das.rev2.models.re.actions.RemoveWordsAndAfterAction;
import in.das.rev2.models.re.actions.ReplaceTargetAction;
import in.das.rev2.models.re.actions.TAction;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public enum TransformationAction {
    REMOVE_TARGET_AND_AFTER (new RemoveWordsAndAfterAction()),
    REPLACE_TARGETS (new ReplaceTargetAction());

    private final TAction transformationLogic;
    TransformationAction(TAction tAction) {
        this.transformationLogic = tAction;
    }

    public void performAction(String field, EventData eventData, List<String> targets, String replaceWith) {
        transformationLogic.transform(field, eventData,targets, replaceWith);
        log.info("transformation complete");
    }
}
