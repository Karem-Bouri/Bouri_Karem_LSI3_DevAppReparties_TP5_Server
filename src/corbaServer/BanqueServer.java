package corbaServer;

import corbaBanque.*;
import Service.BanqueImpl;

import org.omg.CORBA.ORB;
import org.omg.CORBA.ORBPackage.InvalidName;

import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import org.omg.PortableServer.POAPackage.ServantNotActive;
import org.omg.PortableServer.POAPackage.WrongPolicy;
import org.omg.PortableServer.POAManagerPackage.AdapterInactive;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import java.util.Properties;

public class BanqueServer {
    public static void main(String[] args)
            throws InvalidName, AdapterInactive, NamingException, WrongPolicy, ServantNotActive {

        System.out.println(">>> Banque CORBA Server starting...");


        ORB orb = ORB.init(args, null);


        POA rootPOA = POAHelper.narrow(
                orb.resolve_initial_references("RootPOA")
        );
        rootPOA.the_POAManager().activate();


        Properties props = new Properties();
        props.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.cosnaming.CNCtxFactory");
        props.put(Context.PROVIDER_URL, "iiop://localhost:900");

        InitialContext ctx = new InitialContext(props);


        BanqueImpl banqueImpl = new BanqueImpl();


        org.omg.CORBA.Object ref = rootPOA.servant_to_reference(banqueImpl);


        System.out.println(">>> Enregistrement de BanqueService dans le Naming Service...");
        ctx.rebind("BanqueService", ref);


        System.out.println(">>> Banque CORBA Server is running on iiop://localhost:900");
        orb.run();
    }
}

