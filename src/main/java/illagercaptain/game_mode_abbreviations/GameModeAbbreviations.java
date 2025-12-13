package illagercaptain.game_mode_abbreviations;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.minecraft.world.level.GameType;

import java.util.Arrays;

public class GameModeAbbreviations implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
        ClientSendMessageEvents.MODIFY_COMMAND.register(command -> {
            String[] args = command.split(" ");
            if (args[0].matches("gamemode")) {
                if (args.length > 2) {
                    switch (args[1]) {
                        case "0": {
                            // Fall through
                        }
                        case "s": {
                            return args[0] + " " + GameType.SURVIVAL.getName() + " " + String.join(" ", Arrays.copyOfRange(args, 2, args.length));
                        }
                        case "1": {
                            // Fall through
                        }
                        case "c": {
                            return args[0] + " " + GameType.CREATIVE.getName() + " " + String.join(" ", Arrays.copyOfRange(args, 2, args.length));
                        }
                        case "2": {
                            // Fall through
                        }
                        case "a": {
                            return args[0] + " " + GameType.ADVENTURE.getName() + " " + String.join(" ", Arrays.copyOfRange(args, 2, args.length));
                        }
                        case "3": {
                            // Fall through
                        }
                        case "sp": {
                            return args[0] + " " + GameType.SPECTATOR.getName() + " " + String.join(" ", Arrays.copyOfRange(args, 2, args.length));
                        }
                        default: {
                            return command;
                        }
                    }
                } else {
                    switch (args[1]) {
                        case "0": {
                            // Fall through
                        }
                        case "s": {
                            return args[0] + " " + GameType.SURVIVAL.getName();
                        }
                        case "1": {
                            // Fall through
                        }
                        case "c": {
                            return args[0] + " " + GameType.CREATIVE.getName();
                        }
                        case "2": {
                            // Fall through
                        }
                        case "a": {
                            return args[0] + " " + GameType.ADVENTURE.getName();
                        }
                        case "3": {
                            // Fall through
                        }
                        case "sp": {
                            return args[0] + " " + GameType.SPECTATOR.getName();
                        }
                        default: {
                            return command;
                        }
                    }
                }
            } else {
                return command;
            }
        });
	}
}