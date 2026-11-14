package OOPExample.src.main;

import OOPExample.src.model.Chesspiece;
import OOPExample.src.model.Pole;

public class Chess {
    private Chesspiece[] chesspieces;
    private Pole pole;

    public Chess(Chesspiece[] chesspieces, Pole pole) {
        this.chesspieces = chesspieces;
        this.pole = pole;
    }

    public Chess(Pole pole) {
        this.pole = pole;
    }

    public Chess() {}

    public void play() {

    };
}
