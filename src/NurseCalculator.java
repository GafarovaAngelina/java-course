public class NurseCalculator {
    public static void main(String[] args) {
        double weight = 64.5;     // кг
        int heightCm = 168;       // см
        int systolic = 135;
        int diastolic = 88;
        int doza = 15; // мг
        int tabletka = 250; // мг

        // Индекс массы тела = вес / рост² (рост в метрах)
        double heightM = heightCm / 100.0 ; // переменная int целочиленная, поэтому добавляю 0 после запятой к числу 100
        double bmi = weight / (heightM * heightM);

        // Среднее давление = диаст + (сист - диаст) / 3
        double map = diastolic + (systolic - diastolic) / 3.0; // переменная int целочиленная, поэтому добавляю 0 после запятой к числу 3
        // сколько нужно таблеток= (вес*дозировку на каждый кг)/дозировку одной таблетки
        double dozakg = weight*doza;
        double dozaM = dozakg/tabletka;
        // А смысл делать если не до конца, приводим число к целым таблеткам
        double celitabletki = Math.ceil(dozaM);
        double doublecelitabletki = (double)celitabletki; // если писать в инт будет просто 4, а не 4.0


        System.out.println("ИМТ: " + bmi); // я бы уже худела
        System.out.println("Среднее давление: " + map);
        System.out.println("доза:"+ dozakg);
        System.out.println("таблетки:"+ doublecelitabletki );
    }
}
