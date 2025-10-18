package day7.btvn;

public class TaiKhoan {
    private String username;
    private String password;

    public TaiKhoan(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean kiemTraDangNhap(String user, String pass) {
        return username.equals(user) && password.equals(pass);
    }
}
