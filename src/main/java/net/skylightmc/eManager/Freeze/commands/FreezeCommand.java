package net.skylightmc.eManager.Freeze.commands;

import net.skylightmc.eManager.Freeze.managers.FreezeManager;
import net.skylightmc.eManager.Freeze.other.FreezeMenu;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

// Class that executes stuff when the /freeze command and its arguments are used...

public class FreezeCommand implements CommandExecutor {

    private final FreezeManager manager;

    public FreezeCommand(FreezeManager manager) {
        this.manager = manager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) {
            sender.sendRichMessage("<red>Only players can run this command!</red>");
            return true;
        }
        if (!(player.hasPermission("emanager.freeze.admin"))) {
            player.sendRichMessage("<red>You do not have permission to run this command!</red>");
            return true;
        }

        switch(args.length) {
            case 0:
                FreezeMenu.send(player, manager);
                break;
            case 1:
                if (args[0].equalsIgnoreCase("all")) {
                    player.sendRichMessage("<red>Usage: /freeze all <true|false></red>");
                    return true;
                }
                break;
            case 2:
            case 3:
                if (args[0].equalsIgnoreCase("all")) {
                    boolean freeze = Boolean.parseBoolean(args[1]);
                    for (Player p : player.getServer().getOnlinePlayers()) {
                        manager.setFrozen(p, freeze);
                    }
                    manager.setEveryoneFrozen(freeze);
                    if (args.length == 3 && args[2].equalsIgnoreCase("-m")) {
                        FreezeMenu.send(player, manager);
                    }
                } else if (args.length == 3 && args[0].equalsIgnoreCase("set")) {
                    handleSet(player, args, false);
                    return true;
                }
                break;
            case 4:
                if (args[0].equalsIgnoreCase("set")) {
                    boolean reopenmenu = args[3].equalsIgnoreCase("-m");
                    handleSet(player, args, reopenmenu);
                    return true;
                }
                break;
            default:
                player.sendRichMessage("<red>Usage: /freeze [all|set <player> <true|false>]</red>");
                return true;
        }
        return true;
    }

    private void handleSet(Player player, String[] args, boolean reopenMenu) {
        Player target = player.getServer().getPlayer(args[1]);
        if (target == null) {
            player.sendRichMessage("<red>Player not found!</red>");
            return;
        }
        if (manager.isEveryoneFrozen() && manager.isFrozen(player)) {
            manager.setEveryoneFrozen(false);
            player.sendRichMessage("<red>No one is frozen!</red>");
        }
        manager.setFrozen(target, Boolean.parseBoolean(args[2]));
        if (reopenMenu) {
            FreezeMenu.send(player, manager);
        }
    }
}
