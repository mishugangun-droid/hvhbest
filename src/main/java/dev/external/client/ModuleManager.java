package dev.external.client;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private static final List<ClientModule> MODULES = new ArrayList<>();

    private ModuleManager() {}

    public static void init() {
        if (!MODULES.isEmpty()) return;

        MODULES.add(new ClientModule("Target HUD", "Target information overlay (visual module)", false));
        MODULES.add(new ClientModule("Target ESP", "Target highlighting (visual module)", false));
        MODULES.add(new ClientModule("ESP", "Entity highlighting (visual module)", false));
        MODULES.add(new ClientModule("Crystal Aura", "Local sandbox prototype placeholder", false));
        MODULES.add(new ClientModule("KillAura Legit", "Local sandbox prototype placeholder", false));
        MODULES.add(new ClientModule("KillAura HvH", "Local sandbox prototype placeholder", false));
    }

    public static List<ClientModule> all() {
        return Collections.unmodifiableList(MODULES);
    }

    public static void disableAll() {
        MODULES.forEach(module -> module.setEnabled(false));
    }
}
