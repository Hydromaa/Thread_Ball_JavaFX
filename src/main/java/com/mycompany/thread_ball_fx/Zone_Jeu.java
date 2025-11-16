package com.mycompany.thread_ball_fx;

import java.util.ArrayList;
import java.util.List;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Zone_Jeu extends Canvas {

    private GraphicsContext gc;
    private List<Balle> balles = new ArrayList<>();
    private List<Obstacle> obstacles = new ArrayList<>();
    private AnimationTimer timer;
    private boolean estEnCours = true;

    public Zone_Jeu() {

        super(750, 750);
        gc = this.getGraphicsContext2D();

        obstacles.add(new Obstacle(300, 300, 150, 100, Color.GREY));
        dessiner();

        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                animer();
            }
        };

        timer.start();

    }

    public void animer() {

        for (Balle balle : balles) {
            balle.deplacer((int) getWidth(), (int) getHeight(), obstacles);
        }

        dessiner();
    }

    private void dessiner() {
        // Effacer tout (fond blanc)
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, getWidth(), getHeight());

        //Dessin obstacles
        for (Obstacle obs : obstacles) {
            gc.setFill(obs.getCouleur());
            gc.fillRect(obs.getX(), obs.getY(), obs.getLargeur(), obs.getHauteur());
        }

        //Dessin balles
        for (Balle balle : balles) {
            gc.setFill(balle.getCouleur());
            gc.fillOval(balle.getX(), balle.getY(), balle.getDiametre(), balle.getDiametre());

        }

        // Dessin bordure noire
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
        gc.strokeRect(0, 0, getWidth(), getHeight());

    }

    public void ajouterBalle(Balle balle) {
        balles.add(balle);
        dessiner();
    }

    public void retirerBalle() {
        if (!balles.isEmpty()) {
            int index = (int) (Math.random() * balles.size());
            balles.remove(index);
            dessiner();
        }
    }

    public void retrait_Balles() {
        balles.clear();
        dessiner();
    }

    public void pausePlay() {
        if (timer != null) {
            timer.stop();
            estEnCours = false;
        }
    }

    public void reprendre() {
        if (timer != null) {
            timer.start();
            estEnCours = true;
        }
    }

    public boolean estEnPause() {
        return !estEnCours;
    }

    public boolean positionLibre(int x, int y, int diametre) {
        for (Obstacle obs : obstacles) {
            // Vérifier si la balle chevauche l'obstacle
            if (x + diametre > obs.getX()
                    && x < obs.getX() + obs.getLargeur()
                    && y + diametre > obs.getY()
                    && y < obs.getY() + obs.getHauteur()) {
                return false; // Position occupée !
            }
        }
        return true; // Position libre !
    }

    public void genererZoneAleatoire() {

        obstacles.clear(); // Vider les anciens obstacles

        // Générer 2 à 4 salles rectangulaires
        int nbSalles = 2 + (int) (Math.random() * 3);

        for (int i = 0; i < nbSalles; i++) {
            // Position et taille aléatoires
            int x = 50 + (int) (Math.random() * 400);
            int y = 50 + (int) (Math.random() * 400);
            int largeur = 80 + (int) (Math.random() * 120);
            int hauteur = 80 + (int) (Math.random() * 120);

            // Couleur aléatoire
            Color couleur = Color.rgb(
                    100 + (int) (Math.random() * 156), // Pas trop sombre
                    100 + (int) (Math.random() * 156),
                    100 + (int) (Math.random() * 156)
            );

            obstacles.add(new Obstacle(x, y, largeur, hauteur, couleur));
        }

        dessiner();
    }

  

}
