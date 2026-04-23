public class BankService {
    public static void main(String[] args) {
        int balance = 10000;
        balance = balance + 5000;
        System.out.println("After deposit: " + balance);
        balance = balance - 300;
        System.out.println("After withdraw: " + balance);
    }
}
