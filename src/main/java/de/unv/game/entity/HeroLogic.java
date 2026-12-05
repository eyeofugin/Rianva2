package de.unv.game.entity;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class HeroLogic {

    protected Map<Stat, Integer> stats = new HashMap<>();
    protected Map<Stat, Integer> statCache = new HashMap<>();
    protected Stat secondaryResource = Stat.ENERGY;


    public void cacheStats() {
        stats.keySet().forEach(k -> {
            int val = getStat(k);
            statCache.put(k, val);
        });
    }

    public int getStat(Stat stat) {
//        Logger.logLn("getStat(" + stat.getTranslationString() + ")");
        if (stat == null) {
            return 0;
        }
        Integer statValue = stats.get(stat);
        if (statValue == null) {
            return 0;
        }
        if (stat.equals(Stat.CURRENT_LIFE) || stat.equals(Stat.SHIELD) || stat.equals(Stat.CURRENT_ENERGY)) {
            return statValue;
        }
        return 0; //trigger_statChange(stat, statValue);
    }
}
