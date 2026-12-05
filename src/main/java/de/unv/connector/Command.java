package de.unv.connector;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import de.unv.connector.commands.BurnCommand;
import de.unv.connector.commands.DamageCommand;
import de.unv.connector.commands.MoveCommand;
import de.unv.connector.commands.StackDamageCommand;
import de.unv.game.skill.Skill;
import de.unv.game.status.Status;
import lombok.Setter;

@Setter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({@JsonSubTypes.Type(
        value = MoveCommand.class,
        name = "MOVE"
), @JsonSubTypes.Type(
        value = BurnCommand.class,
        name = "BURN"
), @JsonSubTypes.Type(
        value = StackDamageCommand.class,
        name = "STACK_DAMAGE"
), @JsonSubTypes.Type(
        value = DamageCommand.class,
        name = "DAMAGE"
)})
public abstract class Command {
    protected Subscription<?,?> subscription;
    public abstract void perform(EventPayload payload);
    public void connect(Subscription<?,?> subscription) {
        this.subscription = subscription;
    }
}
