package app.service;

import app.dao.UserDAO;
import app.model.User;
import app.util.PasswordUtil;
import java.util.List;

public class UserService {
    private UserDAO dao = new UserDAO();

    public List<User> getAllUsers() {
        return dao.getAllUsers();
    }

    public boolean createUser(String username, String rawPassword, String role) {
        if (dao.getByUsername(username) != null) return false; // Username duplikat
        
        String hash = PasswordUtil.hashPassword(rawPassword);
        User u = new User();
        u.setUsername(username);
        u.setPasswordHash(hash);
        u.setRole(role);
        
        return dao.insert(u);
    }

    public boolean deleteUser(int userId) {
        return dao.delete(userId);
    }
}