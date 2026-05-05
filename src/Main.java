//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int initialBalance = 100;      // например, 100 рублей
        int topUpAmount = 1100;        // например, 1100 рублей

        int bonus = 0;
        int finalBalance = initialBalance + topUpAmount;

        if (topUpAmount > 1000) {

            bonus = topUpAmount / 100;
            finalBalance += bonus;
        }
        
        System.out.println("Бонусных рублей: " + bonus);
        System.out.println("Итоговая сумма на счёте: " + finalBalance);
    }
}