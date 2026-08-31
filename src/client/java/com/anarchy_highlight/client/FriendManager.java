package com.anarchy_highlight.client;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class FriendManager {
    private static Set<String> friends = new HashSet<>();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("anarchy_friends.json");
    private static final Gson GSON = new Gson();

    public static void addFriend(String name) {
        friends.add(name.toLowerCase());
        saveFriends();
    }

    public static void removeFriend(String name) {
        friends.remove(name.toLowerCase());
        saveFriends();
    }

    public static boolean isFriend(String name) {
        return friends.contains(name.toLowerCase());
    }

    private static void saveFriends() {
        try (Writer writer = new FileWriter(CONFIG_PATH.toFile())) {
            GSON.toJson(friends, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadFriends() {
        if (!CONFIG_PATH.toFile().exists()) return;
        try (Reader reader = new FileReader(CONFIG_PATH.toFile())) {
            Set<String> loaded = GSON.fromJson(reader, new TypeToken<Set<String>>(){}.getType());
            if (loaded != null) friends = loaded;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}