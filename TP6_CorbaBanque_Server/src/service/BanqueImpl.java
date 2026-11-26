package service;

import java.util.Map;
import java.util.TreeMap;

import corbaBanque.Compte;
import corbaBanque.IBanqueRemotePOA;

public class BanqueImpl extends IBanqueRemotePOA {

    private static final double TAUX_EUR_DT = 3.4;

    private final Map<Integer, Compte> comptes = new TreeMap<>();

    @Override
    public synchronized void creerCompte(Compte cpte) {
        if (comptes.containsKey(cpte.code)) {
            System.out.println("Compte " + cpte.code + " existe deja.");
            return;
        }
        comptes.put(cpte.code, new Compte(cpte.code, cpte.solde));
        System.out.println("Compte cree : " + cpte.code + " solde=" + cpte.solde);
    }

    @Override
    public synchronized void verser(float mt, int code) {
        Compte c = comptes.get(code);
        if (c == null || mt <= 0) {
            System.out.println("Versement refuse (compte inconnu ou montant invalide).");
            return;
        }
        c.solde += mt;
    }

    @Override
    public synchronized void retirer(float mt, int code) {
        Compte c = comptes.get(code);
        if (c == null || mt <= 0 || c.solde < mt) {
            System.out.println("Retrait refuse (compte inconnu, montant invalide ou solde insuffisant).");
            return;
        }
        c.solde -= mt;
    }

    @Override
    public synchronized Compte getCompte(int code) {
        Compte c = comptes.get(code);
        // Un struct CORBA ne peut pas etre null : on renvoie un compte "vide" (code -1)
        return c != null ? new Compte(c.code, c.solde) : new Compte(-1, 0f);
    }

    @Override
    public synchronized Compte[] getComptes() {
        Compte[] tab = new Compte[comptes.size()];
        int i = 0;
        for (Compte c : comptes.values()) {
            tab[i++] = new Compte(c.code, c.solde);
        }
        return tab;
    }

    @Override
    public double conversion(float mt) {
        return mt * TAUX_EUR_DT;
    }
}