package com.chirag.LogDemo.src;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;

public class LogDemo {

	static Logger logger = Logger.getLogger(LogDemo.class.getName());

	public static void main(String[] args) {

		BasicConfigurator.configure();

		logger.setLevel(Level.DEBUG);
		for (;;) {
			logger.info("My info Log genrated");
			logger.debug("Debug in main class");
			logger.error("error in main class");
			logger.fatal("fatal error in main class");
			logger.debug("Log4j appender configuration is successful !!");

		}
	}

}
