package de.unv.game.entity;

import de.unv.connector.*;
import de.unv.connector.events.OnDeathEvent;
import de.unv.ui.base.Group;

import java.util.List;

public class HeroTeam extends Group {
    public final int teamNumber;
    public final int fillUpDirection;
    private List<Hero> heroes;

    public HeroTeam(int fillUpDirection, List<Hero> heroes, int teamNumber) {
        this.fillUpDirection = fillUpDirection;
        this.teamNumber = teamNumber;
        this.heroes = heroes;
        heroes.forEach(this::add);
    }

    private int getTeamPos(int i) {
        return teamNumber == 2 ? 5 - i : i;
    }

    private int getEnemyOffset() {
        return teamNumber == 2 ? 4 : 0;
    }

    public void removeTheDead() {
        children.stream()
                .filter(c -> c instanceof Hero)
                .map(c -> (Hero) c)
                .filter(Hero::isDead)
                .forEach(h -> {
                    EventPayload payload = new EventPayload();
                    payload.setTarget(h);
                    Connector.publish(new OnDeathEvent(), payload);
                });
        children.removeIf(c -> c instanceof Hero && ((Hero)c).isDead());
    }
    public List<Hero> heroesAlive() {
        return getChildrenOf(Hero.class);
    }
}
