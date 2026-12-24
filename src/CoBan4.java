
interface IBank {
    void deposit(double amount);
    void withdraw(double amount);
}

class BankAccount implements IBank {
    private String accountId;
    private double balance;
    private String userName;
    private String phoneNumber;

    public BankAccount(String accountId, double balance, String userName, String phoneNumber) {
        this.accountId = accountId;
        this.balance = balance;
        this.userName = userName;
        this.phoneNumber = phoneNumber;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    public String getUserName() {
        return userName;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Tai khoan " + accountId + " da nhan: " + amount);
        } else {
            System.out.println("So tien nap phai lon hon 0.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("So tien rut phai lon hon 0.");
        } else if (amount > balance) {
            System.out.println("Tai khoan " + accountId + " khong du so du de rut!");
        } else {
            balance -= amount;
            System.out.println("Tai khoan " + accountId + " da rut: " + amount);
        }
    }

    public void displayBalance() {
        System.out.println("STK: " + accountId
                + " | Chu TK: " + userName
                + " | SDT: " + phoneNumber
                + " | So du: " + balance);
    }
}


public class CoBan4 {
    public static void main(String[] args) {

        BankAccount taiKhoanA = new BankAccount("ACC001", 5000000, "Nguyen Van A", "0901234567");
        BankAccount taiKhoanB = new BankAccount("ACC002", 1000000, "Tran Thi B", "0912345678");

        System.out.println("=== SO DU BAN DAU ===");
        taiKhoanA.displayBalance();
        taiKhoanB.displayBalance();


        double soTienChuyen = 1500000;
        System.out.println("\n=== THUC HIEN CHUYEN " + soTienChuyen + " TU A SANG B ===");

        if (soTienChuyen > 0 && taiKhoanA.getBalance() >= soTienChuyen) {
            taiKhoanA.withdraw(soTienChuyen);
            taiKhoanB.deposit(soTienChuyen);
            System.out.println("Chuyen tien thanh cong!");
        } else {
            System.out.println("Chuyen tien that bai do so du khong du!");
        }

        System.out.println("\n=== SO DU SAU KHI CHUYEN ===");
        taiKhoanA.displayBalance();
        taiKhoanB.displayBalance();
    }
}