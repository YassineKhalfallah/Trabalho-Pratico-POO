import java.util.Scanner;

public class Main {
    /**
     *Here is where the code runs
     * @param args args
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Gym gym = new Gym();
        gym.carregarDados();

        //Meter o codigo a rodar para sempre
        while (true) {
            gym.menu(input);
        }
    }
}
