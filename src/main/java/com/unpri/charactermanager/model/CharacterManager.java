
package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private final ArrayList<Character> characters =
            new ArrayList<>();

    private static final int MAX_CHARACTERS = 20;

    // Menambahkan karakter
    public void addCharacter(Character character) {

        if (character == null) {
            throw new IllegalArgumentException(
                    "Karakter tidak boleh null."
            );
        }

        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException(
                    "Nama karakter sudah digunakan."
            );
        }

        if (characters.size() >= MAX_CHARACTERS) {
            throw new IllegalArgumentException(
                    "Jumlah karakter maksimal adalah 20."
            );
        }

        characters.add(character);
    }

    // Memeriksa apakah nama sudah digunakan
    public boolean isNameTaken(String name) {

        if (name == null) {
            return false;
        }

        return characters.stream().anyMatch(character ->
                character.getName().equalsIgnoreCase(name.trim())
        );
    }

    // Mencari karakter berdasarkan nama
    public Character findCharacter(String name) {

        for (Character character : characters) {

            if (character.getName().equalsIgnoreCase(name)) {
                return character;
            }
        }

        return null;
    }

    // Alternatif pencarian berdasarkan nama
    public Character findByName(String name) {
        return findCharacter(name);
    }

    // Menghapus karakter
    public boolean removeCharacter(String name) {

        Character character = findCharacter(name);

        if (character != null) {
            return characters.remove(character);
        }

        return false;
    }

    // Menghitung jumlah karakter
    public int getTotalCharacters() {
        return characters.size();
    }

    // Mengambil semua karakter
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    // Menghitung rata-rata level
    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (Character character : characters) {
            total += character.getLevel();
        }

        return (double) total / characters.size();
    }

    // Mencari karakter berdasarkan role
    public ArrayList<Character> findByType(CharacterType type) {

        ArrayList<Character> result = new ArrayList<>();

        for (Character character : characters) {

            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    // Mencari karakter dengan attack tertinggi
    public Character findStrongest() {

        if (characters.isEmpty()) {
            return null;
        }

        Character strongest = characters.get(0);

        for (Character character : characters) {

            if (character.getAttack() > strongest.getAttack()) {
                strongest = character;
            }
        }

        return strongest;
    }
}
