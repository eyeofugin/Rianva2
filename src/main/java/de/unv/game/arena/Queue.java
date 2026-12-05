package de.unv.game.arena;

import de.unv.game.entity.Hero;
import de.unv.game.entity.Stat;

import java.util.ArrayList;
import java.util.List;

public class Queue {
    public List<Hero> upThisTurn = new ArrayList<>();
    public List<Hero> doneThisTurn = new ArrayList<>();

    public boolean hasHeroUp() {
        return !upThisTurn.isEmpty();
    }

    public Hero peek() {
        return upThisTurn.getFirst();
    }

    public void addAll(List<Hero> heroes) {
        upThisTurn.addAll(heroes);
    }

    public void removeAll(List<Hero> heroes) {
        upThisTurn.removeAll(heroes);
        doneThisTurn.removeAll(heroes);
    }

    public void sendToBack(Hero hero) {
        if (upThisTurn.contains(hero)) {
            upThisTurn.remove(hero);
            upThisTurn.add(hero);
        }
    }

    public void addToBack(Hero hero) {
        upThisTurn.add(hero);
    }

    public void didTurn(Hero activeHero) {
        upThisTurn.remove(activeHero);
        if (!doneThisTurn.contains(activeHero)) {
            doneThisTurn.add(activeHero);
        }
    }

    public void restartTurnQueue() {
        doneThisTurn.removeIf(Hero::isDead);
        upThisTurn.addAll(
                doneThisTurn.stream()
                        .sorted(
                                (Hero e1, Hero e2) ->
                                        Integer.compare(e2.getStat(Stat.DEXTERITY), e1.getStat(Stat.DEXTERITY)))
                        .toList());
        doneThisTurn = new ArrayList<>();
    }
}
