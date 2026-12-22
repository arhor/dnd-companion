package io.github.arhor.dnd.companion.domain;

public class DamageDie {
    public int number;
    public int size;

    public DamageDie() {
        this.number = 1;
        this.size = 6;
    }

    public DamageDie(int number, int size) {
        this.number = number;
        this.size = size;
    }

    public String print(char c) {
        return Integer.toString(this.number) + c + this.size;
    }
}
