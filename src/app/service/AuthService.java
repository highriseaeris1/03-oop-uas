package app.service;

import app.dao.UserDAO;
import app.model.User;
import app.util.PasswordUtil;

public class AuthService {
    
    private UserDAO userDAO;
    
    public AuthService() {
        this.userDAO = new UserDAO();
    }
    
    public User login(String username, String password) {
        User user = userDAO.getByUsername(username);
        
        if (user != null) {
            if (PasswordUtil.checkPassword(password, user.getPasswordHash())) {
                return user;
            }
        }
        return null;
    }
}