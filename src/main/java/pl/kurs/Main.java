package pl.kurs;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        Files.readString(Path.of("src/main/resources/application.yml"));

        // / - od korzenia sciezki klas, bez to wzgledem pakietu tej klasy
        InputStream a = Main.class.getResourceAsStream("/application.yml");
        System.out.println(a != null);



        // / - to nie znajdzie nam zasoby, bez to zawsze od korzenia sciezki klas
        InputStream b = Main.class.getClassLoader().getResourceAsStream("/application.yml");
        System.out.println(b != null);


    }
}
