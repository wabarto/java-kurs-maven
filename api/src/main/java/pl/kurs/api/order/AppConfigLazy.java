package pl.kurs.api.order;

// singleton - tworzony na żądanie
public class AppConfigLazy implements AppConfig {

    private static volatile AppConfigLazy instance;

    private final String url = "jdbc:postgresql://localhost:5432/kurs";
    private final int maxConnections = 10;

    private AppConfigLazy() {

    }

    public static AppConfigLazy getInstance() {
        if (instance == null) {
            synchronized (AppConfigLazy.class) {
                instance = new AppConfigLazy();
            }
        }
        return instance;
    }

    @Override
    public String getUrl() {
        return url;
    }

    @Override
    public int getMaxConnections() {
        return maxConnections;
    }
}
