package de.unv.connector;

import de.unv.game.skill.Skill;
import de.unv.game.status.Status;
import de.unv.ui.base.Group;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Subscriber extends Group {
    List<Subscription<Condition,Command>> subscriptions = new ArrayList<>();

    public void connect() {
        subscriptions.forEach(s -> s.connect(this));
    }

    public Skill thisSkill() {
        if ( parent instanceof Skill ) {
            return (Skill) parent;
        }
        return null;
    }

    public Status thisStatus() {
        if ( parent instanceof Status ) {
            return (Status) parent;
        }
        return null;
    }

    public void subscribe() {
        subscriptions.forEach(Subscription::subscribe);
    }

    public void unsubscribe() {
        subscriptions.forEach(Subscription::unsubscribe);
    }
}
