package de.unv.game.entity;

import de.unv.game.skill.Skill;
import de.unv.game.skill.SkillLibrary;
import de.unv.ui.animation.Animator;
import de.unv.ui.animation.SpriteLibrary;
import de.unv.utils.FileWalker;

import java.util.HashMap;
import java.util.Map;

public class HeroLibrary {
    private static Map<String, String> heroes = new HashMap<>();

    public static void init() {
        heroes = FileWalker.loadJsonMap("data/heroes.json");
    }
    public static Hero getHero(String skillName) {
        Hero hero = FileWalker.mapJson(Hero.class, heroes.get(skillName));
        if (hero != null) {
            hero.learnedSkills.forEach(s -> {
                hero.add(SkillLibrary.getSkill(s));
            });
            Animator animator = new Animator(hero);
            animator.setupSprites(SpriteLibrary.getSpritesFor(hero.getName()));
            hero.add(animator);
        }
        return hero;
    }
}
