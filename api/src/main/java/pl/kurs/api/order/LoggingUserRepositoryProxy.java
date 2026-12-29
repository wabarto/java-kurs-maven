package pl.kurs.api.order;

import java.util.List;
import java.util.Optional;

// decorator - doklada zachowanie do obiektu, zawsze wywoluje prawdziwy obiekt
public class LoggingUserRepositoryProxy implements ProxyUserRepository {

    private final ProxyUserRepository delegate;

    public LoggingUserRepositoryProxy(ProxyUserRepository userRepository) {
        this.delegate = userRepository;
    }

    @Override
    public Optional<User> findById(Long id) {
        System.out.println("[LOG] findById(" + id + ") - start");

        Optional<User> result = delegate.findById(id);
        System.out.println("[LOG] findById(" + id + ") " + (result.isPresent() ? "found" : "not found"));

        return result;
    }

    @Override
    public User save(User user) {
        return delegate.save(user);
    }

    @Override
    public List<User> findAll() {
        return delegate.findAll();
    }
}
