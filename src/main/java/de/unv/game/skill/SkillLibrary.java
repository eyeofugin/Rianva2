package de.unv.game.skill;

import de.unv.utils.FileWalker;

import java.util.HashMap;
import java.util.Map;

public class SkillLibrary {
    private static Map<String, String> skills = new HashMap<>();

    public static void init() {
        skills = FileWalker.loadJsonMap("data/skills.json");
    }
    public static Skill getSkill(String skillName) {
        Skill skill = FileWalker.mapJson(Skill.class, skills.get(skillName));
        if (skill != null) {
            skill.children.forEach(c -> c.parent = skill);
        }
        return skill;
    }
}
