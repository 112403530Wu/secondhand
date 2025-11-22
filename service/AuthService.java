package service;
import repository.UserRepository;
import model.User;

public class AuthService {
private UserRepository userRepo;
public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }
 
   public User login(String username, String password) {

        // 避免空字串
        if (username == null || username.isBlank() ||
            password == null || password.isBlank()) {
            return null;
        }

        
        User u = userRepo.findByUsername(username);

        if (u != null && u.getPassword().equals(password)) {
            return u;
        }
        return null;
    }
    
    
}
