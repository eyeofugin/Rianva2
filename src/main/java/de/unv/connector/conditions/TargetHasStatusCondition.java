package de.unv.connector.conditions;

import de.unv.connector.Condition;
import de.unv.connector.ConditionMod;
import de.unv.connector.EventPayload;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@Setter
public class TargetHasStatusCondition extends Condition {
    List<String> statusList;
    ConditionMod mod;

    @Override
    public boolean isMet(EventPayload payload) {
        if (payload.getTarget() == null) {
            return false;
        }
        return true;
    }
}
