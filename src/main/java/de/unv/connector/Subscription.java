package de.unv.connector;

import de.unv.game.skill.Skill;
import de.unv.game.status.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Subscription<
        C extends Condition,
        M extends Command> {

    protected String event;
    protected List<C> conditionList;
    protected M command;

    Subscriber subscriber;

    public void connect(Subscriber subscriber) {
        this.subscriber = subscriber;
        if (command != null) {
            command.connect(this);
        }
        if (conditionList != null) {
            conditionList.forEach(c -> c.connect(this));
        }
    }

    public Skill skill() {
        return subscriber.getParentOf(Skill.class);
    }

    public Status status() {
        return subscriber.getParentOf(Status.class);
    }

    public void subscribe() {
        Connector.subscribe( event, this::perform );
    }

    public void unsubscribe() {
        Connector.unsubscribe( event, this::perform );
    }

    public void perform(EventPayload payload) {
        if (conditionList.stream().allMatch(c -> c.isMet(payload))) {
            command.perform(payload);
        }
    }
}
