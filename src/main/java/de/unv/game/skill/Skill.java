package de.unv.game.skill;

import de.unv.connector.Subscriber;
import de.unv.game.entity.Hero;
import de.unv.ui.base.Group;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Skill extends Group {

    private String name;
    private String description;
    private String iconPath;
    private String animation;
    private TargetType targetType;
    private Integer accuracy;
    private int[] castPositions;
    private int[] targetPositions;
    private Integer energyCost;
    private Integer lifeCost;
    private Integer dodgeCost;
    private Integer critChance;
    private Integer maxCooldown;

    private List<Hero> targets;
    private Integer cooldown;

    private Skill defaultContainer;

    public void store() {
        if (defaultContainer == null) {
            defaultContainer = new Skill();
        }
        copyValues(this, defaultContainer);
    }
    public void loadDefault() {
        if (defaultContainer == null) {
            return;
        }
        copyValues(defaultContainer, this);
    }

    private void copyValues(Skill from, Skill to) {
        to.animation = from.animation;
        to.targetType = from.targetType;
        to.accuracy = from.accuracy;
        to.castPositions = from.castPositions;
        to.targetPositions = from.targetPositions;
        to.energyCost = from.energyCost;
        to.lifeCost = from.lifeCost;
        to.dodgeCost = from.dodgeCost;
        to.critChance = from.critChance;
        to.maxCooldown = from.maxCooldown;
    }
    public void subscribe() {
        children.stream().filter(c -> c instanceof Subscriber)
                .map(c -> (Subscriber) c)
                .forEach(c -> {
                    c.connect();
                    c.subscribe();
                });
    }

    public Hero hero() {
        return getParentOf(Hero.class);
    }

}
