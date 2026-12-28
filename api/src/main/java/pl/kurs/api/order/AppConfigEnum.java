package pl.kurs.api.order;

// singleton - enum
public enum AppConfigEnum implements AppConfig {
    INSTANCE;

    private final String url = "jdbc:postgresql://localhost:5432/kurs";
    private final int maxConnections = 10;

    AppConfigEnum() {
        System.out.println("reading");
    }

    @Override
    public String getUrl() {
        return null;
    }

    @Override
    public int getMaxConnections() {
        return 0;
    }
}
