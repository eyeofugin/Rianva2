package de.unv.game.entity;

import de.unv.game.skill.Skill;
import de.unv.game.status.Status;
import de.unv.ui.base.Group;
import de.unv.ui.animation.Animator;
import de.unv.ui.animation.SpriteLibrary;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Hero extends Group {

    private String name;
    private HeroLogic logic;
    protected List<String> learnedSkills = new ArrayList<>();

    private int position;
    private boolean acted;

    private List<Skill> skills;

    public Hero() {
        super(10, 10, 64, 64);
//        Animator animator = new Animator(this);
//        animator.setupSprites(SpriteLibrary.getSpritesFor("CinderSprite"));
//        add(animator);
    }

    public void damage(int amount, String damageType) {

    }

    public void damagePercentage(int percentage, String damageType) {

    }

    public List<Skill> skills() {
        return skills;
    }
    private List<Status> status() {
        return getChildrenOf(Status.class);
    }

    public int getStat(Stat stat) {
        return logic.getStat(stat);
    }
    public boolean isDead() {
        return logic.getStat(Stat.CURRENT_LIFE) <= 0;
    }

    public boolean acted() {
        return acted;
    }
}
