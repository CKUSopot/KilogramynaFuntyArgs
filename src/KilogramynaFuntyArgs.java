/**
 * Wzorując się na przykładzie 4 zmień program z zadania 6, tak aby waga w kilogramach
 * była wprowadzana jako parametr wywołania programu. Nowy program nazwij
 * KilogramynaFuntyArgs. Dodaj komentarze, które będą opisywały konwersję napisów
 * na liczby typu float.
 */
public class KilogramynaFuntyArgs {
    public static void main(String[] args) {
        // konwersję napisów na liczby typu float
        float kg = Float.parseFloat(args[0]);
        System.out.printf("Waga w kilogramach %.2f \n", kg);
        float ft = kg * 2.2046f;
        System.out.printf("Waga w kilogramach %.2f jest to waga %.2f w funtach.", kg, ft);

    }
}
