package de.unv.game.skill;

import de.unv.game.entity.Stat;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
public class Multiplier {
    Stat stat;
    double percentage;

    public Multiplier copy() {
        return new Multiplier(stat, percentage);
    }
}

