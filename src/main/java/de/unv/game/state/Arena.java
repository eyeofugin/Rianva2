package de.unv.game.state;

import de.unv.connector.Connector;
import de.unv.connector.EventPayload;
import de.unv.framework.Game;
import de.unv.game.entity.Hero;
import de.unv.game.entity.HeroLibrary;
import de.unv.game.entity.HeroTeam;
import de.unv.game.skill.Skill;
import de.unv.ui.elements.Background;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class Arena extends State {

    public enum Status {
        TARGET_CHOICE,
        WAIT_ON_ANIMATION,
        TURN_LOGIC,
        WAIT_ON_HUD
    }

    private Status status;
    public boolean roundStarted = false;

    private Hero activeHero;
    private

    @Override
    public void start() {
        add(new Background(this, "scenes/scene01.png"));
        List<Hero> playerTeamHeroes = new ArrayList<>();
        List<Hero> aiTeamHeroes = new ArrayList<>();

        Hero hero1 = HeroLibrary.getHero("Hero1");

        HeroTeam playerTeam = new HeroTeam(1, List.of(hero1), 1);
        add(playerTeam);
    }

    @Override
    public void update(int frame) {
        switch (status) {
            case TURN_LOGIC -> updateTurnLogic();
            case TARGET_CHOICE -> updateChooseTarget();
            case WAIT_ON_ANIMATION -> updateWaitOnAnimation();
        }
        updateChildren(frame);
    }

    private void updateTurnLogic() {
        if (!started) {
            start();
        } else if (!roundStarted) {
            startRound();
        } else if (activeHero != null) {
            if (!activeHero.acted()) {
                startTurn();
            } else {
                endTurn();
            }
        } else {
            endOfRound();
        }
    }

    public void startRound() {
        this.getAllLivingEntities()
                .forEach(hero -> hero.skills().forEach(Skill::loadDefault));
        trigger_startOfRound();
        this.activeHero = queue().peek();
        roundStarted = true;
    }

    public void startTurn() {
        this.activeHero.getSkills().forEach(Skill::getCurrentVersion);
        this.activeHero.startOfTurn();
        if (this.activeHero.hasPermanentEffect(Stunned.class) || (this.activeHero.isTeam2())) {
            this.activeHero.removePermanentEffectOfClass(Stunned.class);
            this.activeHero.setMoved(true);
        } else {
            if (!this.pvp && this.activeHero.isTeam2()) {
                aiTurn();
            } else {
                switchToArenaHUD();
            }
        }
    }

    private void endTurn() {

        if (this.activeHero.isAlive()) {
            this.activeHero.endOfTurn();
        }
        this.removeTheDead();
        this.queue.didTurn(this.activeHero);
        if (queue.hasHeroUp()) {
            this.activeHero = queue.peek();
        } else {
            this.activeHero = null;
        }
        this.checkEndOfMatch();
    }

    private void endOfRound() {
        for (HeroTeam team : teams()) {
            if (team.heroesAlive().stream().allMatch(Hero::isMoved)) {
                team.heroesAlive().forEach(hero -> hero.setMoved(false));
            }
        }
        trigger_endOfRound();
        this.logCard.finishLog();
        this.removeTheDead();
        if (this.checkEndOfMatch()) {
            return;
        }
        this.roundStarted = false;
        this.queue.restartRoundQueue();
    }


    private void updateChooseTarget() {
        if (Game.KeyBoard._leftPressed) {
            this.getNextMatrixPointer(-1);
            this.targetPointer = this.targetMatrix[matrixPointer];
        }
        if (Game.KeyBoard._rightPressed) {
            this.getNextMatrixPointer(1);
            this.targetPointer = this.targetMatrix[matrixPointer];
        }
        if (Game.KeyBoard._backPressed) {
            this.switchToArenaHUD();
        }
        if (Game.KeyBoard._enterPressed) {
            performSkill();
        }
    }

    private void updateWaitOnAnimation() {
        int amntRunning = 0;
        for (Hero e : this.getAllLivingEntities()) {
            if (e != null && e.anim.waitFor) {
                amntRunning++;
            }
        }
        if (amntRunning == 0) {
            if (this.nextAction != null) {
                try {
                    Method method = this.getClass().getMethod(this.nextAction);
                    method.invoke(this);
                } catch (Exception e) {
                    e.printStackTrace();
                    this.nextAction = null;
                }
            } else {
                status = Status.TURN_LOGIC;
            }
        }
    }

    public void trigger_startOfRound() {
        EventPayload pl = EventPayload.builder().arena(this).build();
        Connector.publish(Connector.START_ROUND, pl);
    }

    @Override
    public void finish() {

    }

    private List<HeroTeam> teams() {
        return getChildrenOf(HeroTeam.class);
    }
    private List<Hero> getAllLivingEntities() {
        return teams().stream()
                .flatMap(ht -> ht.heroesAlive().stream())
                .toList();
    }
}
