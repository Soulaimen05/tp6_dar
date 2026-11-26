package corbaServer;

import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.InitialContext;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import service.BanqueImpl;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);

            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();

            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.cosnaming.CNCtxFactory");
            env.put(Context.PROVIDER_URL, "iiop://localhost:900");
            Context ctx = new InitialContext(env);

            BanqueImpl banque = new BanqueImpl();
            org.omg.CORBA.Object ref = rootPOA.servant_to_reference(banque);
            ctx.rebind("BanqueService", ref);

            System.out.println("Serveur Banque pret, en attente des clients...");
            orb.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}