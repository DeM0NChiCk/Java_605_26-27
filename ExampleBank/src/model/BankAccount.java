package model;

public class BankAccount {
    private String nameOwner;
    private long uniqueNumber = 0L;
    private long currentBalance = 0L;

    public BankAccount(String nameOwner, long uniqueNumber, long currentBalance) {
        this.nameOwner = validationNameOwner(nameOwner);
        this.uniqueNumber = uniqueNumber;
        this.currentBalance = validationBalance(currentBalance);
    }

    public void setNameOwner(String nameOwner) {
        this.nameOwner = validationNameOwner(nameOwner);
    }

    private String validationNameOwner(String nameOwner) {
        if (nameOwner == null || nameOwner.isEmpty()) {
            throw new IllegalArgumentException("Пользователь не идентифицирован");
        }
        if (nameOwner.length() > 16) {
            return nameOwner;
        } else {
            throw new IllegalArgumentException("ФИО пользователя не корректно");
        }
    }

    private long validationBalance(long currentBalance) {
        if (currentBalance < 0) {
            throw new IllegalArgumentException("Баланс не может быть отрицательным");
        } else {
            return currentBalance;
        }
    }

    public long getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(long currentBalance) {
        this.currentBalance = validationBalance(currentBalance);
    }

    public String getNameOwner() {
        return nameOwner;
    }

    public long getUniqueNumber() {
        return uniqueNumber;
    }
}
