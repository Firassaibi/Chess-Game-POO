# Two-player chess in Java Swing

A local desktop chess project for two players sharing a board. Select a white pawn on the opening board to highlight its destinations, then click a highlighted square to move it. The model updates the board and play passes to the other player.

From the repository root, use a JDK and a graphical desktop:

```sh
javac -encoding UTF-8 -d build -sourcepath src src/Main.java
java -cp build Main
```

Keep the repository root as the working directory so Swing can load the piece images from `Images/piece/`. For a walkthrough without Java, [open the project report](Rapport_Projet_Mohamed_oo_chess.pdf).

[Main.java](src/Main.java) connects the game model, the Swing view and the mouse controller. [Movement decorators](src/modele/plateau/decorateur/) supply reachable squares for different pieces. The [pawn implementation](src/modele/plateau/decorateur/DecorateurPion.java) covers ordinary advances and diagonal captures. En passant is unfinished.
