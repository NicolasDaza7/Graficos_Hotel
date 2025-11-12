package gui;

public class AccountSession {
    private static String userName;
    private static String passwordUser;

    public static void setUserName(String name) {
        userName = name;
    }

    public static String getUserName() {
        return userName;
    }

    public static void setPasswordUser(String pass) {
        passwordUser = pass;
    }

    public static String getPasswordUser() {
        return passwordUser;
    }
}
