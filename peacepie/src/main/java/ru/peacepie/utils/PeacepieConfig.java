package ru.peacepie.utils;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;


public final class PeacepieConfig {
	
    public static String PREFIX;
	
	public static final PeacepieConfig CONFIG = new PeacepieConfig();

    private final Config config;

    public PeacepieConfig() {
        config = ConfigFactory.load();
    }
    
    public void init() {
        nodeName();
        logsPath();
        PREFIX = PeacepieConfig.CONFIG.clusterName() + "." + PeacepieConfig.CONFIG.nodeName() + ".";
    }

    public String clusterName() {
        return config.getString("peacepie.cluster-name");
    }

    public String nodeName() {
    	String nodeName = System.getProperty("node-name");
    	if (nodeName == null) {
    		nodeName = config.getString("peacepie.node-name");
    		System.setProperty("node-name", nodeName);
    	}
        return nodeName;
    }
    
    public Path logsPath() {
    	String logsPath = System.getProperty("logs-path");
    	if (logsPath == null) {
    		logsPath = Paths.get(config.getString("peacepie.logs-path")).resolve(nodeName()).toString();
    		System.setProperty("logs-path", logsPath);
    	}
    	return Paths.get(logsPath);
    }
    
    public Path pluginsPath() {
        return Paths.get(config.getString("peacepie.plugins-path")).resolve(nodeName());
    }
    
    public String startPlugin() {
        return config.getString("peacepie.start-plugin");
    }

    public Duration startupTimeout() {
        return config.getDuration("pekko.cluster.startup-timeout");
    }
    
    public boolean clearLogsOnStartup() {
        return config.getBoolean("peacepie.clear-logs-on-startup");
    }
    
    public Config asConfig() {
        return config;
    }
}