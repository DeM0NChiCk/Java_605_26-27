package model;

public class PaymentTransaction {
    private int transactionId;
    private BankAccount toAccount;
    private BankAccount fromAccount;

    private String[] infoTransactions = new String[10000];
    private int currentLog = 0;

    public void topUp(BankAccount account, int amount) {
        if (amount <= 0) {
            infoTransactions[currentLog] = getInfoTransaction(account, "пополение", "отклонено", String.valueOf(amount));
            System.out.println(infoTransactions[currentLog]);
            currentLog++;
        }
        account.setCurrentBalance(amount);
        System.out.println("Тип: пополнение на сумму" + amount + "счёта: " + account.getNameOwner() + " " + account.getUniqueNumber() + "успешно");
    }

    public void withdrawMoney() {

    }

    private String getInfoTransaction(BankAccount account, String typeTransaction, String statusTransaction, String infoTransaction) {
        return "Тип: %s на сумму %s для счёта: %s %s Статус: %s"
                .formatted(typeTransaction, infoTransaction, account.getNameOwner(), account.getUniqueNumber(), statusTransaction);
    }
}
