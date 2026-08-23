public class Main {
    public static void main(String[] args) {
        //task 1
        int firstFriday = 5;
        for (int i = 0; i <= 31; i++) {
            if (i % 7 == firstFriday % 7){
                System.out.println("Сегодня пятница, " + i + " число. Необходимо подготовить отчет");
            }
        }

        //task 2 do-while
        int distant = 42195;
        do{
            System.out.println("Держитесь! Осталось " + distant + " метров");
            distant -= 500;
        }
        while(distant > 0);

        //task 2 for
        for (int i = 42195; i > 0; i -= 500){
            System.out.println("Держитесь! Осталось " + i + " метров");
        }

        //task 3 while
        int budget = 500;
        int days = 0;
        while (budget > 0){
            days++;
            if (days % 5 == 0){
                continue;
            }
            budget -= 100;
        }
        System.out.println("Количество дней - " + days);

        //task 3 for
        int amountOfDays = 0;
        for (int i = 1500; i > 0; i -= 100){
            ++amountOfDays;
            if (amountOfDays % 5 == 0){
                i +=100;
            }
        }
        System.out.println("Количество дней - " + amountOfDays);

        //task 4
        int month = 0;
        int total = 0;
        while (true){
            total += 15_000;
            month++;
            if (month % 6 == 0){
                total += total*7/100;
            }
            System.out.println("Месяц: " + month + ", сумма: " + total);
            if (total >= 12_000_000){
                break;
            }
        }

        //task 5
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge <= 100){
            ++minute;
            if (minute % 10 == 0){
                overheats++;
                System.out.println("Устройство перегрелось");
            }
            if (overheats > 3){
                System.out.println("Досрочное завершение зарядки");
                break;
            }
            if (minute % 10 < 2 && minute != 1){
                continue;
            }
            charge += 2;
        }
        System.out.println("Время зарядки составило " + minute + " минут" + ", заряд " + charge);
    }
}