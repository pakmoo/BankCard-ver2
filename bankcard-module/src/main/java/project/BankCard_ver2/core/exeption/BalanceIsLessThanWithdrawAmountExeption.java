package project.BankCard_ver2.core.exeption;

public class BalanceIsLessThanWithdrawAmountExeption extends RuntimeException {
    public BalanceIsLessThanWithdrawAmountExeption() {
        System.out.println("Текущий баланс карты меньше суммы вывода.");
    }
}