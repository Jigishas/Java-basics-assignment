package bank;

public class BankAccount {
    private String AccNo;
    private String AccName;
    private String Email;
    private double Balance;

// constructor
public BankAccount(String AccNo, String AccName, String Email, double Balance) {
    this.AccNo = AccNo;
    this.AccName = AccName;
    this.Email = Email;
    this.Balance = Balance;
}

// getter methods
public String getAccNo() {
    return AccNo;
}
public String getAccName() {
    return AccName;
}
public String getEmail() {
    return Email;
}
public double getBalance() {
    return Balance;
}
// setter methods
public void setAccNo(String AccNo) {
    this.AccNo = AccNo;
}
public void setAccName(String AccName) {
    this.AccName = AccName;
}
public void setEmail(String Email) {
    this.Email = Email;
}
public void setBalance(double Balance) {
    this.Balance = Balance;
}
}
