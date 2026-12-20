package com.unpri.charactermanager.model;

import java.util.Locale;
import java.util.Objects;

public class Character {
    private final String name;
    private final CharacterType type;
    private final int level;

    public Character(String name, CharacterType type, int level) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karakter tidak boleh kosong.");
        }
        String cleanName = name.trim();
        if (cleanName.length() > 20) {
            throw new IllegalArgumentException("Nama maksimal 20 karakter.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Role harus dipilih.");
        }
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException("Level harus antara 1 sampai 99.");
        }

        this.name = cleanName;
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Character other)) return false;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return name + " - " + type + " - Level " + level;
    }
}
