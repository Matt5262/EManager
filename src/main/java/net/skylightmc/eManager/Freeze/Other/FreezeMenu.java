package net.skylightmc.eManager.Freeze.Other;

import net.skylightmc.eManager.Freeze.Managers.FreezeManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

// Text Components
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

// Class that sends and builds the freeze menu for you...

public class FreezeMenu {

    public static void send(Player player, FreezeManager manager) {
        TextComponent.Builder builder = Component.text()
                .append(Component.text("- Freeze Players -", NamedTextColor.DARK_AQUA, TextDecoration.BOLD))
                .append(Component.newline());

        Component everyoneTrueBtn = Component.text("true")
                .decorate(TextDecoration.UNDERLINED)
                .clickEvent(ClickEvent.runCommand("/freeze all true -m"));

        Component everyoneFalseBtn = Component.text("false")
                .decorate(TextDecoration.UNDERLINED)
                .clickEvent(ClickEvent.runCommand("/freeze all false -m"));

        if (manager.isNoExceptions()) {
            everyoneTrueBtn = everyoneTrueBtn.decorate(TextDecoration.BOLD);
        }else {
            everyoneFalseBtn = everyoneFalseBtn.decorate(TextDecoration.BOLD);
        }

        builder.append(Component.text("Everyone: "))
                .append(everyoneTrueBtn)
                .append(Component.text(", "))
                .append(everyoneFalseBtn)
                .append(Component.newline());

        for (Player p : Bukkit.getOnlinePlayers()) {
            if (player.hasPermission("emanager.freeze.bypass")) {
                return;
            }
            boolean isFrozen = manager.isFrozen(p);
            Component nameComponent = Component.text(p.getName());

            Component trueBtn = Component.text("true")
                    .decorate(TextDecoration.UNDERLINED)
                    .clickEvent(ClickEvent.runCommand("/freeze set " + p.getName() + " true -m"));

            Component falseBtn = Component.text("false")
                    .decorate(TextDecoration.UNDERLINED)
                    .clickEvent(ClickEvent.runCommand("/freeze set " + p.getName() + " false -m"));

            if (isFrozen) {
                trueBtn = trueBtn.decorate(TextDecoration.BOLD);
            } else {
                falseBtn = falseBtn.decorate(TextDecoration.BOLD);
            }

            builder.append(nameComponent)
                    .append(Component.text(" "))
                    .append(trueBtn)
                    .append(Component.text(" "))
                    .append(falseBtn)
                    .append(Component.newline());
        }
        builder.append(Component.text("- End of list -", NamedTextColor.AQUA, TextDecoration.BOLD));

        player.sendMessage(builder.build());
    }

}
