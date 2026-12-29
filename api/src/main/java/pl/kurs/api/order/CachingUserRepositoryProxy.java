package pl.kurs.api.order;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

// proxy - z definicji kontroluje dostep do obiektu, decyduje czy wywolac oryginal czy nie
public class CachingUserRepositoryProxy implements ProxyUserRepository {

    private final ProxyUserRepository delegate;
    private final Map<Long, User> cache = new ConcurrentHashMap<>();

    public CachingUserRepositoryProxy(ProxyUserRepository userRepository) {
        this.delegate = userRepository;
    }

    @Override
    public Optional<User> findById(Long id) {
        User cached = cache.get(id);
        if (cached != null) {
            System.out.println("CACHE");
            return Optional.of(cached);
        }

        Optional<User> result = delegate.findById(id);
        result.ifPresent(user -> cache.put(id, user));
        return result;
    }

    @Override
    public User save(User user) {
        cache.remove(user.id());
        return delegate.save(user);
    }

    @Override
    public List<User> findAll() {
        return delegate.findAll();
    }
}
