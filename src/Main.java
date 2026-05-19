//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int currentBalance = 100;
        int topUpAmount = 2500;
        int bonus = 0;

        if (topUpAmount > 1000) {
            bonus = topUpAmount / 100;
        }
        int finalBalance = currentBalance + topUpAmount + bonus;
        System.out.println("Ваш баланс " + finalBalance + " рублей");
        if (bonus > 0) {
            System.out.println("Ваш бонус от суммы пополения составил " + bonus + " рублей");
        }
    }
}