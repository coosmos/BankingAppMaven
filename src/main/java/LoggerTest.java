import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerTest {
  
    private static final Logger logger = LogManager.getLogger(LoggerTest.class);
    
    public static void main(String[] args) {
        logger.info("Application started - INFO level");
        logger.debug("This is a DEBUG message");
        logger.warn("This is a WARNING message");
        logger.error("This is an ERROR message");
        
        try {
            int result = 10 / 0;
        } catch (Exception e) {
            logger.error("Exception occurred: ", e);
        }
        
        logger.info("Application finished successfully");
    }
}