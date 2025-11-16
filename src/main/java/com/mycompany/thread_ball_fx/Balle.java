package com.mycompany.thread_ball_fx;

import java.util.List;
import javafx.scene.paint.Color;

public class Balle {

    private double x, y;
    private double dx, dy;
    private int diametre;
    private Color couleur;

    public Balle(double x, double y, double dx, double dy, int diametre, Color couleur) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
        this.diametre = diametre;
        this.couleur = couleur;
    }

    public void deplacer(int largeurZone, int hauteurZone, List<Obstacle> obstacles) {
        x += dx;
        y += dy;

        //Inversion pour le rebond gauche/droite
        if (x <= 0 || x >= largeurZone - diametre) {
            dx = -dx;
        }
        //Inversion pour le rebont haut/bas
        if (y <= 0 || y > hauteurZone - diametre) {
            dy = -dy;
        }

        for (Obstacle obs : obstacles) {
            int centreX = (int) (x + diametre / 2.0);
            int centreY = (int) (y + diametre / 2.0);

            // Point le plus proche sur le rectangle
            int pointProcheX = Math.max(obs.getX(),
                    Math.min(centreX, obs.getX() + obs.getLargeur()));
            int pointProcheY = Math.max(obs.getY(),
                    Math.min(centreY, obs.getY() + obs.getHauteur()));

            // Distance entre le centre de la balle et ce point
            int distanceX = centreX - pointProcheX;
            int distanceY = centreY - pointProcheY;
            double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY);

            // Collision ?
            if (distance <= diametre / 2.0) {
                obs.changerCouleur();
                // Rebond horizontal (côtés gauche/droit)
                if (pointProcheX == obs.getX() || pointProcheX == obs.getX() + obs.getLargeur()) {
                    dx = -dx;
                }

                // Rebond vertical (haut/bas)
                if (pointProcheY == obs.getY() || pointProcheY == obs.getY() + obs.getHauteur()) {
                    dy = -dy;
                }
            }
        }
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getDx() {
        return dx;
    }

    public double getDy() {
        return dy;
    }

    public int getDiametre() {
        return diametre;
    }

    public Color getCouleur() {
        return couleur;
    }

}
