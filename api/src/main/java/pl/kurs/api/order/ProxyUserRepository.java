package pl.kurs.api.order;

import java.util.List;
import java.util.Optional;

public interface ProxyUserRepository {
    Optional<User> findById(Long id);
    User save(User user);
    List<User> findAll();
}
