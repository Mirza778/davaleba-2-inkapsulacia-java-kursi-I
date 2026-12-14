public class BankAccount {
    private final String ownername;
    private double balance;
    private final String[] history;
    private int txcount;
    private boolean locked;

    public BankAccount(String ownername, double initialbalance) {
        this.ownername = ownername;
        this.balance = initialbalance;
        this.history = new String[100];
        this.txcount = 0;
        this.locked = true;
    }

    private void addtx(String record) {
        if (txcount < history.length) {
            history[txcount] = record;
            txcount++;
        }
    }

    public void printhistory() {
        System.out.println("ტრანზაქციების ისტორია (" + ownername + ") ");
        for (String item : history) {
            if (item != null) {
                System.out.println(item);
            }
        }
    }

    public void lockacc() {
        this.locked = false;
        System.out.println("ანგარიში დაიბლოკა");
    }

    public void unlockacc() {
        this.locked = true;
        System.out.println("ანგარიში გაიხსნა.");
    }

    public void deposit(double amount) {
        if (!locked) {
            System.out.println("ანგარიში დაბლოკილია!");
            return;
        }
        if (amount > 0) {
            balance += amount;
            addtx("შეტანა: +" + amount + "$");
        }
    }

    public void withdraw(double amount) {
        if (!locked) {
            System.out.println("ანგარიში დაბლოკილია!");
            return;
        }
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            addtx("გატანა: -" + amount + "$");
        } else {
            System.out.println("არასაკმარისი თანხა ან არასწორი ოდენობა.");
        }
    }

    public boolean transfer(BankAccount recipient, double amount) {
        if (!this.locked) {
            System.out.println("ანგარიში დაბლოკილია");
            return false;
        }

        if (recipient == null || !recipient.locked) {
            System.out.println("მიმღების ანგარიში არ არსებობს ან დაბლოკილია");
            return false;
        }

        if (amount > 1000) {
            System.out.println("შეცდომა: არ შეიძლება გადაირიცხოს 1000 დოლარზე მეტი");
            return false;
        }

        if (amount <= 0) {
            System.out.println("გადასარიცხი თანხა უნდა იყოს დადებითი");
            return false;
        }

        if (this.balance < amount) {
            System.out.println("არასაკმარისი ბალანსი გადარიცხვისთვის");
            return false;}

        this.balance -= amount;
        recipient.balance += amount;

        this.addtx("გადარიცხვა (" + recipient.ownername + "): -" + amount + "$");
        recipient.addtx("მიღებული გზავნილი (" + this.ownername + ") +" + amount + "$");

        System.out.println("წარმატებით გადაირიცხა " + amount + "$> " + recipient.ownername);
        return true;}

    public double calcdeposit(double amount, int months) {
        double currentamount = amount;
        for (int i = 0; i < months; i++) {
            currentamount += currentamount * 0.01;}
        return currentamount;}

    public double getbalance() {
        return balance;
    }}