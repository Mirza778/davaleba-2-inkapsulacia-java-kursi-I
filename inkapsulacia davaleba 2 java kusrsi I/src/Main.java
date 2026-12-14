public class Main {
    public static void main(String[] args) {
        BankAccount giorgi = new BankAccount("Giorgi", 1500.0);
        BankAccount nino = new BankAccount("Nino", 500.0);
        giorgi.lockacc();
        giorgi.deposit(250.0);
        giorgi.withdraw(100.0);
        giorgi.transfer(nino, 400.0);
        giorgi.transfer(nino, 1200.0);
        giorgi.transfer(nino, 100.0);
        giorgi.printhistory();
        nino.printhistory();

        giorgi.transfer(nino, 200.0);
        giorgi.deposit(100.0);
        giorgi.withdraw(50.0);


        giorgi.unlockacc();

        System.out.println("Nino-ს ბალანსი: " + nino.getbalance());
        double total = giorgi.calcdeposit(1000.0, 6);
        System.out.println("თანხა 6 თვეში: " + total);
        System.out.println("Giorgi-ს ბალანსი: " + giorgi.getbalance());

    }
}