package com.example;

import org.apache.catalina.Context;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;

/**
 * Classe principale per avviare Tomcat embedded.
 * 
 * Supporta: JSP, Servlet, JSTL e connessione al database.
 * 
 * @author Michele Mincone
 * @version 1.0.0
 * @author_website https://michelemincone.com
 * @author_github https://github.com/mikeisadev
 */
final public class Main {

    private static final int DEFAULT_PORT = 8080;
    private static final String CONTEXT_PATH = "";
    
    private static final String AUTHOR = "Michele Mincone";
    private static final String AUTHOR_WEBSITE = "https://michelemincone.com";
    private static final String AUTHOR_GITHUB = "https://github.com/mikeisadev";
    private static final String SERVER_VERSION = "1.0.0";

    public static void main(String[] args) throws Exception {
        int port = getPort(args);

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(port);
        tomcat.getConnector();

        String webappPath = new File("src/main/webapp").getAbsolutePath();

        Context ctx = tomcat.addWebapp(CONTEXT_PATH, webappPath);

        ctx.setParentClassLoader(Main.class.getClassLoader());

        File additionWebInfClasses = new File("target/classes");
        
        if (additionWebInfClasses.exists()) {
            WebResourceRoot resources = new StandardRoot(ctx);
            
            resources.addPreResources(new DirResourceSet(
                resources,
                "/WEB-INF/classes",
                additionWebInfClasses.getAbsolutePath(),
                "/"
            ));
            ctx.setResources(resources);
        }

        System.out.println("======================================================");
        System.out.println("                                                      ");
        System.out.println("              Java Servlet Starter                    ");
        System.out.println("                                                      ");
        System.out.println("======================================================");
        System.out.println("                                                      ");
        System.out.println("      Versione server: "+SERVER_VERSION+"             ");
        System.out.println("      Server in avvio sulla porta: "+port+"           ");
        System.out.println("      URL: http://localhost:"+port+"                  ");
        System.out.println("                                                      ");
        System.out.println("      Autore: "+AUTHOR+"                              ");
        System.out.println("      Sito web autore: "+AUTHOR_WEBSITE+"             ");
        System.out.println("      GitHub autore: "+AUTHOR_GITHUB+"                ");
        System.out.println("      Premi Ctrl+C per fermare il server              ");
        System.out.println("                                                      ");
        System.out.println("======================================================");

        tomcat.start();
        tomcat.getServer().await();
    }

    /**
     * Ottiene la porta dal primo argomento o usa quella di default.
     * 
     * NOTA: per l'esecuzione da terminale.
     */
    private static int getPort(String[] args) {
        if (args.length > 0) {
            try {
                return Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Porta non valida: " + args[0] + ". Uso porta di default: " + DEFAULT_PORT);
            }
        }

        String envPort = System.getenv("PORT");

        if (envPort != null) {
            try {
                return Integer.parseInt(envPort);
            } catch (NumberFormatException ignored) {}
        }

        return DEFAULT_PORT;
    }
}
