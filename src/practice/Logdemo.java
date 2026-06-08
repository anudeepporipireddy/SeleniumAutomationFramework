package practice;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Logdemo {
	
	public static final Logger log = LogManager.getLogger(Logdemo.class);
	
	public static void main(String[] args) {

		System.setProperty(
			    "log4j.configurationFile",
			    "log4j2.xml");
	    System.out.println(
	    	    LogManager.getContext(false).getClass().getName());
	    
	    Logger log = LogManager.getLogger(Logdemo.class);
	    
	    System.out.println(log.isInfoEnabled());
	    System.out.println(log.isWarnEnabled());
	    System.out.println(log.isErrorEnabled());

//	    log.trace("Trace Message");
//	    log.debug("Debug Message");
//	    log.info("Browser Launched");
//	    log.warn("Page Loading Slowly");
//	    log.error("Login failed");
	}

}
