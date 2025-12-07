package pert8;

public interface AksesSistem {

    // Method abstrak wajib
    void login(String pin);
    void logout();

    // Default method (boleh dioverride)
    default String getRoleAkses() {
        return "Staff Biasa";
    }
}

