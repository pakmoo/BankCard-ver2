package project.BankCard_ver2.core.exeption;

public class BalanceIsLessThanAmountExeption extends RuntimeException{
    public BalanceIsLessThanAmountExeption(){
        System.out.println("Сумма перевода меньше текущего баланса карты");
    }
}

