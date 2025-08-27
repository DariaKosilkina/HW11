import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {
         // Задача 1:
        checkLeapYear(2025);

        // Задача 2:
        int osType = 0;
        int deviceYear = 2014;
        suggestAppVersion(osType, deviceYear);

        // Задача 3:
        int deliveryDistance = 95;
        int days = calculateDeliveryDays(deliveryDistance);
        if (days != -1) {
            System.out.println("Потребуется дней: " + days);
        } else {
            System.out.println("Доставка в такой дальности недоступна");
        }
    }

    public static void checkLeapYear(int year) {
        if ((year % 400 == 0) || (year %4 ==0 && year %100 !=0)) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    public static void suggestAppVersion(int osType, int deviceYear) {
        int currentYear = LocalDate.now().getYear();
        if (deviceYear <2015){
            if(osType==0){
                System.out.println("Установите облегченную версию приложения для iOS по ссылке");
            }else if(osType==1){
                System.out.println("Установите облегченную версию приложения для Android по ссылке");
            }
        }else{
            if(osType==0){
                System.out.println("Установите обычную версию приложения для iOS");
            }else if(osType==1){
                System.out.println("Установите обычную версию приложения для Android");
            }
        }
    }

    public static int calculateDeliveryDays(int distance){
        if(distance<=20){
            return 1;
        }else if(distance<=60){
            return 2;
        }else if(distance<=100){
            return 3;
        }else{
            return -1; // доставка невозможна
        }
    }
}