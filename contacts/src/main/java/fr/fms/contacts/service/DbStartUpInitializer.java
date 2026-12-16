package fr.fms.contacts.service;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/**
 * This class is used to check that the connection to the database is active.
 */
public class DbStartUpInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        String dbOS = applicationContext.getEnvironment().getProperty("DB_OS");
        String host = applicationContext.getEnvironment().getProperty("DB_HOST");
        String dbName = applicationContext.getEnvironment().getProperty("DB_Name");
        int port = Integer.parseInt(applicationContext.getEnvironment().getProperty("DB_PORT", "3306"));

        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), 2000);
        } catch (IOException ioException) {
            throw new IllegalStateException(
                    "IMMEDIATE SHUTDOWN: Unable to connect to the " + dbOS + " database named \"" + dbName + "\" on " + host + ":" + port +
                            ". Verify that the " + dbOS + " service is running.",
                    ioException
            );
        }
    }
}