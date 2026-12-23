package xyz.faleite.projectmanager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import xyz.faleite.projectmanager.config.ConfigLoader;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    
    public static void main(String[] args) {
        ConfigLoader configLoader = new ConfigLoader("config.properties");
        logger.info(configLoader.getProperty("app.name"));
        logger.info(configLoader.getProperty("app.version"));
    }
}
