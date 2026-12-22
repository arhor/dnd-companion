package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.List;

public class MenuTracker {
    String menuName;
    List<String> replacements;
    List<String> selections;

    public MenuTracker(String menuName, List<String> selections, List<String> replacements) {
        this.menuName = menuName;
        this.selections = selections;
        this.replacements = replacements;
    }

    public MenuTracker(String menuName, List<String> selections) {
        this(menuName, selections, new ArrayList<>());
    }
}
