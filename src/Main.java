//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int a = 65000;
        byte b = 4;
        short c = 31;
        float d = 8.2245f;
        double f = 15.888888888;
        long x = 1200000000000L;
        System.out.println("Значение переменной a с типом int равно " + a);
        System.out.println("Значение переменной b с типом byte равно " + b);
        System.out.println("Значение переменной c с типом short равно " + c);
        System.out.println("Значение переменной d с типом float равно " + d);
        System.out.println("Значение переменной f с типом double равно " + f);
        System.out.println("Значение переменной g с типом long равно " + x);

        float g = 27.12f;
        long q = 987678965549L;
        float w = 2.786f;
        short e = 569;
        short r = -159;
        short t = 27897;
        byte y = 67;
        byte firstTeacher = 23;
        byte secondTeacher = 27;
        byte thirdTeacher = 30;
        int totalPaper = 480;
        int onOnePerson = totalPaper / (firstTeacher + secondTeacher + thirdTeacher);
        System.out.println("На каждого ученика рассчитано " + onOnePerson + " листов бумаги.");

        byte bottleForTwoMinutes = 16;
        int bottleForOneMinutes = bottleForTwoMinutes / 2;
        int bottleForTwentyMinutes = bottleForOneMinutes * 20;
        int bottlePerDay = bottleForOneMinutes * 60 * 24;
        int bottleInTreeDays = bottlePerDay * 3;
        int bottlePerMonth = bottlePerDay * 30;
        System.out.println("За 20 минут машина произвела " + bottleForTwentyMinutes + " штук бутылок");
        System.out.println("За день машина произвела " + bottlePerDay + " штук бутылок");
        System.out.println("За 3 дня машина произвела " + bottleInTreeDays + " штук бутылок");
        System.out.println("За месяц машина произвела " + bottlePerMonth + " штук бутылок");

        int totalPaint = 120;
        byte whitePaintForOneClass = 2;
        byte brownPaintForOneClass = 4;
        int totalClasses = totalPaint / (whitePaintForOneClass + brownPaintForOneClass);
        int totalWhitePaint = totalClasses * whitePaintForOneClass;
        int totalBrownPaint = totalClasses * brownPaintForOneClass;
        System.out.println("В школе, где " + totalClasses + " классов, нужно " + totalWhitePaint + " банок белой краски и " + totalBrownPaint + " банок коричневой краски");

        byte totalBanana = 5;
        byte weightBanana = 80;
        int totalWeightBanana = totalBanana * weightBanana;
        int totalMilk = 200;
        int weightMilk = 105;
        int totalWeightMilk = (totalMilk / 100) * weightMilk;
        byte totalIceCream = 2;
        int weightIceCream = 100;
        int totalWeightIceCream = totalIceCream * weightIceCream;
        byte totalEgg = 4;
        byte weightEgg = 70;
        int totalWeightEgg = totalEgg * weightEgg;
        int totalGrammProduct = totalWeightBanana + totalWeightMilk + totalWeightIceCream + totalWeightEgg;
        float totalKgProduct = totalGrammProduct / 1000f;
        System.out.println("Вес спортзавтрака в граммах равен " + totalGrammProduct + " и " + totalKgProduct + " в кг.");

        byte lossKg = 7;
        int minWeight = 250;
        float minWeightKg = minWeight / 1000f;
        int maxWeight = 500;
        float maxWeightKg = maxWeight / 1000f;
        float lossMin = lossKg / minWeightKg;
        float lossMax = lossKg / maxWeightKg;
        int averageLoss = (minWeight + maxWeight) / 2;
        float averageLossKg = averageLoss / 1000f;
        float averageDay = lossKg / averageLossKg;
        System.out.println("Спортсмен похудеет на 7 кг при потере в весе 250 г за " + lossMin + " дней, а при 500 - за " + lossMax + " дней.");
        System.out.println("При средних значения спортсмен похудеет за " + averageDay + " дней");

        double raise = 1.1;
        double mashaSalary = 67760;
        double mashaRaise = mashaSalary * raise;
        double denisSalary = 83690;
        double denisRaise = denisSalary * raise;
        double kristinaSalary = 76230;
        double kristinaRaise = kristinaSalary * raise;
        double mashasYearSalary = mashaSalary * 24;
        double mashasYearSalaryRaise = mashaRaise * 24;
        double differenceMasha = mashasYearSalaryRaise - mashasYearSalary;
        double denisYearSalary = denisSalary * 24;
        double denisYearSalaryRaise = denisRaise * 24;
        double differenceDenis = denisYearSalaryRaise - denisYearSalary;
        double kristinaYearSalary = kristinaSalary * 24;
        double kristinaYearSalaryRaise = kristinaRaise * 24;
        double differenceKristina = kristinaYearSalaryRaise - kristinaYearSalary;
        System.out.println("Маша теперь получает " + mashaRaise + " рублей. Годовой доход вырос на " + differenceMasha + " рублей.");
        System.out.println("Денис теперь получает " + denisRaise + " рублей. Годовой доход вырос на " + differenceDenis + " рублей.");
        System.out.println("Кристина теперь получает " + kristinaRaise + " рублей. Годовой доход вырос на " + differenceKristina + " рублей.");
    }
}