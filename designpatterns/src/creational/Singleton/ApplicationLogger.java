package creational.Singleton;

public class ApplicationLogger {
 private static volatile ApplicationLogger instance;
 private ApplicationLogger(){
  System.out.println("Logger");
 }

 public static ApplicationLogger getInstance(){

  if(instance == null){
   synchronized (ApplicationLogger.class){
    if(instance == null){
     instance = new ApplicationLogger();
    }
   }
  }
  return instance;
 }

 public void log(String message) {
  System.out.println("[LOG] " + message);
 }

}
