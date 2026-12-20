package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CharacterManager {
    private final List<Character> characters = new ArrayList<>();

    public CharacterManager() {
        loadSampleData();
    }

    private void loadSampleData() {
        characters.add(new Character("Arthur", CharacterType.WARRIOR, 20));
        characters.add(new Character("Merlin", CharacterType.MAGE, 15));
        characters.add(new Character("Robin", CharacterType.ARCHER, 18));
        characters.add(new Character("Luna", CharacterType.HEALER, 12));
        characters.add(new Character("Leon", CharacterType.WARRIOR, 25));
        characters.add(new Character("Mira", CharacterType.MAGE, 17));
    }

    public boolean addCharacter(Character character) {
        if (character == null || characters.contains(character)) {
            return false;
        }
        characters.add(character);
        return true;
    }

    public List<Character> getAllCharacters() {
        return Collections.unmodifiableList(new ArrayList<>(characters));
    }

    public List<Character> findByType(CharacterType type) {
        if (type == null) {
            return getAllCharacters();
        }

        List<Character> result = new ArrayList<>();
        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }
        return result;
    }

    public boolean removeCharacter(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        String target = name.trim();
        return characters.removeIf(
                character -> character.getName().equalsIgnoreCase(target)
        );
    }

    public int getTotalCharacters() {
        return characters.size();
    }
}
