package com.example.first;

import org.apache.log4j.*;

import java.io.File;

public class ReportGenerator {
    private static Logger Log = Logger.getLogger(ReportGenerator.class);

    public static void main(String[] args) {

        PropertyConfigurator.configure(System.getProperty("user.dir") + File.separator + "log4j.properties");

        Log.trace("This is a trace message.");
        Log.debug("This is a debug message.");
        Log.info("This is an info message.");
        Log.warn("This is a warn message.");
        Log.error("This is an error message.");
        Log.fatal("This is a fatal message.");
    }
}
