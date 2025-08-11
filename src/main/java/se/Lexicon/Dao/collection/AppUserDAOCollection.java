package se.Lexicon.Dao.collection;

import se.Lexicon.Dao.AppUserDAO;
import se.Lexicon.model.AppUser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

public class AppUserDAOCollection implements AppUserDAO {

    private final Collection<AppUser> users = new ArrayList<>();

    @Override
    public AppUser persist(AppUser appUser) {
        users.add(appUser);
        return appUser;
    }

    @Override
    public AppUser findByUsername(String username) {
        Optional<AppUser> found = users.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst();
        return found.orElse(null);
    }

    @Override
    public Collection<AppUser> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public void remove(String username) {
        users.removeIf(u -> u.getUsername().equals(username));
    }

}
