package net.skylightmc.eManager.Freeze.Managers;

import org.bukkit.entity.Player;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

// Class that allows you to check for exceptions, makes exceptions, freeze and so on...

public class FreezeManager {

    private final Set<UUID> frozenPlayers = new HashSet<>();
    private final Set<UUID> exceptionPlayers = new HashSet<>();

    public boolean everyoneFrozen;

    public static final String BYPASS_PERMISSION = "emanager.freeze.bypass";

    public boolean isNoExceptions() {
        return exceptionPlayers.isEmpty();
    }

    public void setFrozen(Player player, boolean frozen) {
        if (player.hasPermission(BYPASS_PERMISSION)) {
            return;
        }
        UUID uuid = player.getUniqueId();
        if (frozen) {
            frozenPlayers.add(uuid);
            if (isException(player)) {
                setException(player, false);
            }
        } else {
            frozenPlayers.remove(uuid);
            if (!(isException(player))) {
                setException(player, true);
            }
        }
    }

    public void setException(Player player, boolean exception) {
        UUID uuid = player.getUniqueId();
        if (exception) {
            exceptionPlayers.add(uuid);
        } else {
            exceptionPlayers.remove(uuid);
        }
    }

    public boolean isException(Player player) {
        UUID uuid = player.getUniqueId();
        return exceptionPlayers.contains(uuid);
    }

    public boolean isFrozen(Player player) {
        UUID uuid = player.getUniqueId();
        return frozenPlayers.contains(uuid);
    }

    public boolean isEveryoneFrozen() {
        return everyoneFrozen;
    }

    public void setEveryoneFrozen(boolean everyoneFrozen) {
        this.everyoneFrozen = everyoneFrozen;
    }
}
