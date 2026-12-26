package com.emsi.tp28.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service de distribution de notes : illustration d'une base de code analysee par SonarQube.
 */
@Service
public class NoteService {

    private static final double SEUIL_ADMIS = 10.0;

    private final List<Double> historique = new ArrayList<>();

    public double moyenne(List<Double> notes) {
        if (notes == null || notes.isEmpty()) {
            return 0.0;
        }
        double somme = 0.0;
        for (Double note : notes) {
            somme += note;
        }
        return somme / notes.size();
    }

    public boolean admis(double moyenne) {
        return moyenne >= SEUIL_ADMIS;
    }

    public String mention(double moyenne) {
        if (moyenne >= 16) {
            return "Tres bien";
        } else if (moyenne >= 14) {
            return "Bien";
        } else if (moyenne >= 12) {
            return "Assez bien";
        } else if (moyenne >= SEUIL_ADMIS) {
            return "Passable";
        }
        return "Echec";
    }

    public synchronized void enregistrer(double moyenne) {
        historique.add(moyenne);
    }

    public List<Double> historique() {
        return List.copyOf(historique);
    }
}
