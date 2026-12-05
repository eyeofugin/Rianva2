package de.unv.game.status;

import de.unv.utils.FileWalker;

import java.util.HashMap;
import java.util.Map;

public class StatusLibrary {
    private static Map<String, String> statusList = new HashMap<>();

    public static void init() {
        statusList = FileWalker.loadJsonMap("data/effectSubscriptions.json");
    }
    public static Status getStatus(String effectName) {
        Status status = FileWalker.mapJson(Status.class, statusList.get(effectName));
        if (status != null) {
            status.children.forEach(c -> c.parent = status);

        }
        return status;
    }

}
