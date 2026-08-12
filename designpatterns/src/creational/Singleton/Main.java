package creational.Singleton;

public class Main {
    static void main(String[] args) {
        ApplicationLogger logger1 = ApplicationLogger.getInstance();
        logger1.log("Nice one");
        ApplicationLogger logger2 = ApplicationLogger.getInstance();
        logger2.log("Nice two");
    }
}
