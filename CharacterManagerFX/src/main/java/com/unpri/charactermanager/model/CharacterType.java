package com.unpri.charactermanager.model;

public enum CharacterType {
    WARRIOR,
    MAGE,
    ARCHER,
    HEALER;

    @Override
    public String toString() {
        String value = name().toLowerCase();
        return value.substring(0, 1).toUpperCase() + value.substring(1);
    }
}
