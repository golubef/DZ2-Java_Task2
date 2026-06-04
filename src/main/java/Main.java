public class Main {
    public static void main(String[] args) {

        int amount = 100;
        int amountOfTheDeposit = 300;
        int bonus = 0;


        if (amountOfTheDeposit >= 1000) {
            bonus = amountOfTheDeposit / 100;
        } else if (amountOfTheDeposit <= 999) {
            bonus = 0;
        }

        int finalScore = amount + amountOfTheDeposit + bonus;

        System.out.println("Итоговый счёт: " + finalScore);

    }
}
