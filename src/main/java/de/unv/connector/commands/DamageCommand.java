package de.unv.connector.commands;

import de.unv.connector.Command;
import de.unv.connector.EventPayload;
import de.unv.game.skill.DamageType;
import de.unv.game.skill.Multiplier;
import lombok.Setter;

@Setter
public class DamageCommand extends Command {
    DamageType damageType;
    Multiplier multiplier;

    @Override
    public void perform(EventPayload payload) {

    }
}
