package Service;

import corbaBanque.Compte;
import corbaBanque.IBanqueRemotePOA;

import java.util.ArrayList;
import java.util.List;

public class BanqueImpl extends IBanqueRemotePOA {

    private List<Compte> comptes = new ArrayList<>();

    @Override
    public void creerCompte(Compte cpte) {
        comptes.add(cpte);
        System.out.println("Compte créé: " + cpte.code+", Solde: " + cpte.solde);
    }

    @Override
    public void verser(int code, float mt) {
       Compte cpte=getCompte(code);
       if (cpte!=null){
           cpte.solde+=mt;
           System.out.println("Versement de " + mt + " effectué sur le compte " + code + ". Nouveau solde: " + cpte.solde);
       }

    }

    @Override
    public void retirer(int code, float mt) {
        Compte cpte = getCompte(code);
        if (cpte != null) {
            if (cpte.solde >= mt) {
                cpte.solde -= mt;
                System.out.println("Retrait de " + mt + " effectué sur le compte " + code + ". Nouveau solde: " + cpte.solde);
            } else {
                System.out.println("Fonds insuffisants pour le retrait de " + mt + " sur le compte " + code + ". Solde actuel: " + cpte.solde);
            }

        }

    }
    @Override
        public Compte getCompte ( int code){
            for (Compte cpte : comptes) {
                if (cpte.code == code) {
                    return cpte;
                }
            }
            System.out.println("Compte avec le code " + code + " non trouvé.");
            return null;
        }

        @Override
        public Compte[] getComptes () {
            return comptes.toArray(new Compte[0]);
        }

        @Override
        public double conversion ( float mt){
            double taux = 3.6;
            return mt * taux;
        }

}
