package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.List;

public class MenuTracker {
    String menuName;
    List<String> replacements;
    List<String> selections;

    public MenuTracker() {
        this.menuName = "";
        this.selections = new ArrayList();
        this.replacements = new ArrayList();
    }

    public MenuTracker(String str, List<String> list, List<String> list2) {
        this.menuName = str;
        this.selections = list;
        this.replacements = list2;
    }

    public MenuTracker(CharacterCreationManager characterCreationManager, String str, List<String> list) {
        this(str, list, new ArrayList());
    }
}
