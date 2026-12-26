package model;

import main.Chess;

public class ChessChild extends Chess {
    protected int count;

    public ChessChild(Pole pole) {
        super(pole);
        this.count = super.count;
        super.move();
    }

    @Override
    protected void move() {
        super.move();
    }

    protected void move(String direction, int x, int y) {
        super.move();
    }

    protected void move(int x, String direction, int y) {
        super.move();
    }

}
