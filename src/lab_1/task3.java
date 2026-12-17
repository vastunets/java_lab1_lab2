package lab_1;

public class task3 {

    static void main(String[] args) {
        System.out.println("Использование операций");

        System.out.println("\n3.1 Расширяющее преобразование");
        byte n = 105;
        short n_s = n;
        System.out.printf("n = %d — тип данных byte;\n", n);
        System.out.printf("n_s = %d — тип данных short.\n", n_s);

        System.out.println("\n3.2 Сужающее преобразование");
        double d1 = 2.84349;
        float f1 = (float) d1;
        System.out.printf("d1 = %f — тип данных double;\n", d1);
        System.out.printf("f1 = %f — тип данных float.\n", f1);

        System.out.println("\n3.3 Арифметические+унарные операции");
        double x1 = 2.5;
        int x2 = 3;
        double x3 = x1 * --x2;
        System.out.printf("%.1f * (%d - 1) = %.1f)\n", x1, x2, x3);
        System.out.printf("%.1f — тип данных double.\n", x3);

        System.out.println("\n3.4 Операции сравнения");
        boolean check = x1 > x2;
        System.out.printf("%.1f > %d — %b\n", x1, x2, check);
        System.out.printf("%.1f — тип данных double.\n", x3);

        System.out.println("\n3.5 Логические операции");
        boolean and_or = true || false;
        System.out.println(and_or);

        System.out.println("\n3.6 Операция instanceof");
        Object object = new String ("my type.");
        if (object instanceof String) {
            System.out.println("yes.");
        }

        System.out.println("\n3.7 Тернарная операция");
        String num37 = 15 > 17 ? "true" : "false";
        System.out.println(num37);

        System.out.println("\n3.8 Битовые операции");
        int num38 = 5;
        System.out.printf("%d >> 1 = %d", num38, (num38 >> 1));
    }
}
