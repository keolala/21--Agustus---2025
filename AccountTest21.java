public class AccountTest21 {
    public static void main(String[] args) {
        SavingsAccount21 sa0001 = new SavingsAccount21();
        sa0001.balance = 1000;
        sa0001.name = "Keola";
        sa0001.interestRate = 0.02;

        SavingsAccount21 sa0002 = new SavingsAccount21();
        sa0002.balance = 2000;
        sa0002.name = "Mahatma";

        // Tampilkan informasi
        sa0001.displayCustomer();
        System.out.println("Saldo: Rp" + sa0001.balance);
        System.out.println("Bunga Tahunan: " + (sa0001.interestRate * 100) + "%");

        System.out.println();

        sa0002.displayCustomer();
        System.out.println("Saldo: Rp" + sa0002.balance);
        System.out.println("Bunga Tahunan: " + (sa0002.interestRate * 100) + "%");
    }
}
