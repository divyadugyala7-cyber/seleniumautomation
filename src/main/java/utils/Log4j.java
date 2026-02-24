package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Log4j {
	Logger logger = LogManager.getLogger(Log4j.class);
	
	public abstract void main(String[] args);
	
}
