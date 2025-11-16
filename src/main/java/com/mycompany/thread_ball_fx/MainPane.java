package com.mycompany.thread_ball_fx;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class MainPane extends BorderPane {

    Button btn_ajout = new Button("Ajouter une balle");
    Button btn_ajout_10 = new Button("Ajouter 10 balles");
    Button btn_retrait = new Button("Retirer une balle");
    Button btn_pause = new Button("Pause/Play");
    Button btn_retrait_all = new Button("Retirer toutes les balles");

    Zone_Jeu zone_jeu = new Zone_Jeu();

    public MainPane() {

        //10 => Espacement entre btn
        HBox ligne1 = new HBox(10, btn_ajout, btn_retrait, btn_pause);
        ligne1.setAlignment(Pos.CENTER);

        HBox ligne2 = new HBox(10, btn_ajout_10, btn_retrait_all);
        ligne2.setAlignment(Pos.CENTER);

        VBox panneau_btn = new VBox(10, ligne1, ligne2);
        panneau_btn.setAlignment(Pos.CENTER);
        //Equivalent du wrapper Swing
        //Garde une taille fixe. Sans Stackpane => Occupe TOUT l'espace dispo
        StackPane centrage = new StackPane(zone_jeu);

        this.setTop(panneau_btn);
        this.setCenter(centrage);

        btn_ajout.setOnAction(e -> ajouterBalle());
        btn_ajout_10.setOnAction(e -> ajouterBalle_10());
        btn_retrait.setOnAction(e -> retirerBalle());
        btn_pause.setOnAction(e -> pausePlay());
        btn_retrait_all.setOnAction(e -> retrait_Balles());
    }

    private void ajouterBalle() {

        System.out.println("Ajout");

        //Couleur aléatoire
        Color couleur = Color.rgb(
                (int) (Math.random() * 256),
                (int) (Math.random() * 256),
                (int) (Math.random() * 256)
        );

        double x, y;
        boolean positionValide = false;

        do {
            x = Math.random() * 650;
            y = Math.random() * 650;
            positionValide = zone_jeu.positionLibre((int) x, (int) y, 40);
        } while (!positionValide);

        double dx = Math.random() * 6 - 3;
        double dy = Math.random() * 6 - 3;

        zone_jeu.ajouterBalle(new Balle(x, y, dx, dy, 40, couleur));

    }

    private void retirerBalle() {

        System.out.println("Retrait");
        zone_jeu.retirerBalle();
    }

    private void pausePlay() {

        System.out.println("Pause");
        if (zone_jeu.estEnPause()) {
            zone_jeu.reprendre();
        } else {
            zone_jeu.pausePlay();
        }
    }

    private void retrait_Balles() {

        System.out.println("Retrait toutes balles");
        zone_jeu.retrait_Balles();
    }

    private void ajouterBalle_10() {
        for (int i = 0; i < 10; i++) {
            ajouterBalle();
        }
    }

}
