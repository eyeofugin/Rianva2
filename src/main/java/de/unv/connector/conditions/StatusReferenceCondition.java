package de.unv.connector.conditions;

import de.unv.connector.Condition;
import de.unv.connector.EventPayload;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
public class StatusReferenceCondition extends Condition {
    @Override
    public boolean isMet(EventPayload payload) {

        if (status() == null || payload.getStatus() == null) {
            return false;
        }
        return status().equals(payload.getStatus());
    }
}
