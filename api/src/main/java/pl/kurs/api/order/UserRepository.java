package pl.kurs.api.order;

import javax.sql.DataSource;
import javax.xml.crypto.Data;

public class UserRepository {
    private final DataSource source;

    UserRepository(DataSource source) {
        this.source = source;
    }

    // gdy przyjdzie potrzeba, to zrobimy refaktor
}
