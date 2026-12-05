package de.unv.connector.conditions;

import de.unv.connector.Condition;
import de.unv.connector.EventPayload;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
public class CorrectReferenceCondition extends Condition {
    boolean skill;
    boolean status;
    boolean targetHero;
    boolean casterHero;

    @Override
    public boolean isMet(EventPayload payload) {

        try{
            if (skill) {
                return skill().equals(payload.getSkill());
            }
            if (status) {
                return status().equals(payload.getStatus());
            }

            if (targetHero) {
                return hero().equals(payload.getTarget());
            }

            if (casterHero) {
                return hero().equals(payload.getCaster());
            }
        } catch (NullPointerException e) {
            System.out.println(this.getClass().getName() + " couldn't resolve parent.");
        }
        return false;
    }


}
