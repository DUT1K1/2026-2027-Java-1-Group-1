public class BankAccount {
    private final String IBAN;
    private String password;

    public BankAccount(String IBAN, String password) {
        this.IBAN = IBAN;
        this.password = password;
    }

    public String getIBAN() {
        return IBAN;
    }

    public void setPassword(String password) {
        if (checkPasswordRequirements(password)) {
            this.password = password;
        }
    }


    private boolean checkPasswordRequirements(String password) {
        return true; // ვთქვათ ეს ამოწმებს პირობებს
    }
}
