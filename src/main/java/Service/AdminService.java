package Service;

public interface AdminService {
    boolean validateAdmin(String username, String password);
    void adminMenu();
}
