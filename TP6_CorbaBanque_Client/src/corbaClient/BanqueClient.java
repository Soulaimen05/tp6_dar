package corbaClient;

import javax.naming.Context;
import javax.naming.InitialContext;

import corbaBanque.Compte;
import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            Context ctx = new InitialContext();

            org.omg.CORBA.Object ref = (org.omg.CORBA.Object) ctx.lookup("BanqueService");

            IBanqueRemote stub = IBanqueRemoteHelper.narrow(ref);

            stub.creerCompte(new Compte(1, 1000f));
            stub.creerCompte(new Compte(2, 500f));

            stub.verser(250f, 1);
            stub.retirer(100f, 2);

            Compte c = stub.getCompte(1);
            System.out.println("Compte " + c.code + " : solde = " + c.solde);

            System.out.println("--- Liste des comptes ---");
            for (Compte cp : stub.getComptes()) {
                System.out.println("Compte " + cp.code + " : solde = " + cp.solde);
            }

            System.out.println("100 EUR = " + stub.conversion(100f) + " DT");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}