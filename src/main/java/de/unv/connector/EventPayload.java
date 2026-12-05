package de.unv.connector;

import de.unv.game.skill.Skill;
import de.unv.game.state.Arena;
import de.unv.game.status.Status;
import de.unv.game.entity.Hero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class EventPayload {
    private Hero target;
    private Hero caster;
    private Status status;
    private Skill skill;
    public String test;
    public Arena arena;


}
