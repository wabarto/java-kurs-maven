package pl.kurs.api.order;


// singleton - tworzony od razu
public class AppConfigEager implements AppConfig {

    private static final AppConfigEager INSTANCE = new AppConfigEager();

    private final String url = "jdbc:postgresql://localhost:5432/kurs";
    private final int maxConnections = 10;

    private AppConfigEager() {
    }

    public static AppConfigEager getInstance() {
        return INSTANCE;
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
