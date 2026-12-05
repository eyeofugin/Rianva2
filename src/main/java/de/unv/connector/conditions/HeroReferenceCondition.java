package de.unv.connector.conditions;

import de.unv.connector.Condition;
import de.unv.connector.EventPayload;
import de.unv.game.entity.Hero;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
public class HeroReferenceCondition extends Condition {
    String mod;
    boolean target;

    @Override
    public boolean isMet(EventPayload payload) {

        Hero hero = getOwnHero();
        if (hero == null) {
            return false;
        }
        Hero reference = target ? payload.getTarget() : payload.getCaster();

        switch (mod) {
            case "SAME" -> {
                return hero.equals(reference);
            }
            case "OTHER" -> {
                return !hero.equals(reference);
            }
            case "ALLY", "OTHER_ALLY", "ENEMY" -> {
                return true; //TODO
            }
            default -> {
                return false;
            }
        }
    }

    private Hero getOwnHero() {
        if (hero() != null) {
            return hero();
        } else if (skill() != null) {
            return skill().hero();
        } else if (status() != null) {
            return status().hero();
        } else {
            return null;
        }

    }



}
