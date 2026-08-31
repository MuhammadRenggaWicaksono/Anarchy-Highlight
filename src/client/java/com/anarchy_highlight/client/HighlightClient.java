package com.anarchy_highlight.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class HighlightClient implements ClientModInitializer {
    public static KeyBinding highlightKey;

    @Override
    public void onInitializeClient() {
        FriendManager.loadFriends();

        // Registrasi Keybind
        highlightKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.anarchyhighlight.show",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "category.anarchyhighlight.main"
        ));

        // Registrasi Perintah Klien
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("hp")
                    .then(ClientCommandManager.literal("friend")
                            .then(ClientCommandManager.literal("add")
                                    .then(ClientCommandManager.argument("nickname", StringArgumentType.word())
                                            .executes(context -> {
                                                String name = StringArgumentType.getString(context, "nickname");
                                                FriendManager.addFriend(name);
                                                context.getSource().sendFeedback(Text.literal("§a[+] " + name + " ditambahkan ke daftar teman."));
                                                return 1;
                                            })))
                            .then(ClientCommandManager.literal("remove")
                                    .then(ClientCommandManager.argument("nickname", StringArgumentType.word())
                                            .executes(context -> {
                                                String name = StringArgumentType.getString(context, "nickname");
                                                FriendManager.removeFriend(name);
                                                context.getSource().sendFeedback(Text.literal("§c[-] " + name + " dihapus dari daftar teman."));
                                                return 1;
                                            })))
                    ));
        });
    }
}