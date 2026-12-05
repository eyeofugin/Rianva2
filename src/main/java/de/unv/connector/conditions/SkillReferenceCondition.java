package de.unv.connector.conditions;

import de.unv.connector.Condition;
import de.unv.connector.EventPayload;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
public class SkillReferenceCondition extends Condition {
    String skillName;
    
    @Override
    public boolean isMet(EventPayload payload) {

        if (skill() == null || payload.getSkill() == null) {
            return false;
        }
        if (skillName != null) {
            return skillName.equals(payload.getSkill().getName());
        } else {
            return skill().equals(payload.getSkill());
        }
    }
}
