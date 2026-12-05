package de.unv.connector;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import de.unv.connector.conditions.*;
import de.unv.game.entity.Hero;
import de.unv.game.skill.Skill;
import de.unv.game.status.Status;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(
                value = TargetHasStatusCondition.class,
                name = "TARGET_HAS_STATUS"
        ),
        @JsonSubTypes.Type(
                value = SkillReferenceCondition.class,
                name = "SKILL_REFERENCE"
        ),
        @JsonSubTypes.Type(
                value = StatusReferenceCondition.class,
                name = "STATUS_REFERENCE"
        ),
        @JsonSubTypes.Type(
                value = HeroReferenceCondition.class,
                name = "HERO_REFERENCE"
        )
})
public abstract class Condition {
    protected Subscription<?,?> subscription;
    public abstract boolean isMet(EventPayload payload);
    public void connect(Subscription<?,?> subscription) {
        this.subscription = subscription;
    }
    public Skill skill() {
        return subscription.skill();
    }

    public Status status() {
        return subscription.status();
    }

    public Hero hero() {
        return skill() != null ? skill().hero() : status().hero();
    }
}
