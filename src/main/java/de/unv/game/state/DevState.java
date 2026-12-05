package de.unv.game.state;

import de.unv.connector.Connector;
import de.unv.connector.EventPayload;
import de.unv.connector.events.OnHitEvent;
import de.unv.game.entity.HeroLibrary;
import de.unv.game.skill.Skill;
import de.unv.game.skill.SkillLibrary;
import de.unv.game.status.StatusLibrary;
import de.unv.game.status.Status;
import de.unv.game.entity.Hero;
import de.unv.ui.animation.Effect;
import de.unv.ui.elements.Background;
import de.unv.utils.FileWalker;

import java.util.Map;

public class DevState extends State {

    @Override
    public void start() {
        add(new Background(this, "scenes/scene01.png"));
        add(new Hero());
        add(new Effect());

//        StatusLibrary.init();
//        SkillLibrary.init();

//        Map<String, String> subscriptionMap = FileWalker.loadJsonMap("data/effectSubscriptions.json");

//        Hero hero = new Hero();
//        Status status = StatusLibrary.getStatus("Burning1");
//        Skill skill = SkillLibrary.getSkill("Punch");
//        skill.subscribe();
//        OnHitEvent event = new OnHitEvent();
//        EventPayload payload = EventPayload.builder()
//                .skill(skill)
//                .target(hero).build();
//        Connector.publish(event, payload);

        Hero hero1 = HeroLibrary.getHero("Hero1");
        System.out.println("");


    }

    @Override
    public void finish() {

    }
}
