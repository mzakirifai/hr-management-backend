package co.id.service.impl;

import co.id.dao.UserDAO;
import co.id.dao.impl.UserDAOImpl;
import co.id.model.User;
import co.id.service.UserService;
import java.time.LocalDate;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

public class UserServiceImpl implements UserService{
    
    private final UserDAO userDao;

    public UserServiceImpl() {
        userDao = new UserDAOImpl();
    }
    
    @Override
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    @Override
    public List<User> getUsers(int page, int size) {
        return userDao.getUsers(page, size);
    }

    @Override
    public int countUsers() {
        return userDao.countUsers();
    }

    @Override
    public User getById(int id) {
        return userDao.getById(id);
    }
    
    @Override
    public List<User> getByKeyword(String keyword) {
        return userDao.getByKeyword(keyword);
    }

    @Override
    public User login(String username, String rawPassword) {
        User user = userDao.getByUsername(username);
        
        if (user == null) {
            return null;
        }
        
        boolean isPasswordMatch = BCrypt.checkpw(rawPassword, user.getPassword());
        
        if (isPasswordMatch) {
            return user;
        } else {
            return null;
        }
    }

    @Override
    public void register(User user, String rawPassword) {
        String hashedPassword = BCrypt.hashpw(rawPassword, BCrypt.gensalt());
        user.setPassword(hashedPassword);
        user.setCreated_date(LocalDate.now());
        
        userDao.saveOrUpdate(user);
    }

    @Override
    public void changePassword(int userId, String oldRawPassword, String newRawPassword) {
        User user = userDao.getById(userId);
        
        if (user == null) {
            throw new RuntimeException("User tidak ditemukan");
        }
        
        boolean isOldPasswordMatch = BCrypt.checkpw(oldRawPassword, user.getPassword());
        
        if (!isOldPasswordMatch) {
            throw new RuntimeException("Password lama tidak sesuai");
        }
        
        String hashedNewPassword = BCrypt.hashpw(newRawPassword, BCrypt.gensalt());
        userDao.updatePassword(userId, hashedNewPassword);
    }

    @Override
    public void resetPassword(int userId, String newRawPassword) {
        String hashedPassword = BCrypt.hashpw(newRawPassword, BCrypt.gensalt());
        userDao.updatePassword(userId, hashedPassword);
    }
    
    @Override
    public void updateProfile(User user) {
        user.setUpdated_date(LocalDate.now());
        userDao.saveOrUpdate(user);
    }

    @Override
    public void delete(int id) {
        userDao.delete(id);
    }
}
