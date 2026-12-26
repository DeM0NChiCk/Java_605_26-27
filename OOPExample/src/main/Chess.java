package main;

import interfaces.GamePlay;
import interfaces.Printer;
import model.Chesspiece;
import model.Pole;

public class Chess implements Printer, GamePlay {
    private Chesspiece[] chesspieces;
    private Pole pole;
    protected int count;

    public Chess(Chesspiece[] chesspieces, Pole pole) {
        this.chesspieces = chesspieces;
        this.pole = pole;
    }

    public Chess(Pole pole) {
        this.pole = pole;
    }

//    public Chess() {}

    @Override
    public void play() {

    };

    protected void move() {}

    @Override
    public void print() {

    }

    @Override
    public void scanner(String s) {

    }
}
