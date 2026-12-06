import java.util.Scanner;
import java.io.Serializable;

/**
 * This class {@code Hora} represents a specific time.
 */
public class Hora implements Serializable {
    /**
     * I set {@code dia} as private to be protected
     */
    private int horas;

    /**
     * I set {@code dia} as private to be protected
     */
    private  int minutos;

    /**
     * The constructor of an empty class Data
     */
    public Hora(){}

    /**
     * The constructor of the class Hora, where we give the parameters the given values
     * @param horas hours
     * @param minutos minutes
     */
    public Hora(int horas, int minutos) {
        this.horas = horas;
        this.minutos = minutos;
    }

    /**
     * Gets you the value of hour of time in this class
     * @return dia
     */
    public int getHoras() {
        return horas;
    }

    /**
     * Once we did set the variable as private in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setHoras}
     * @param horas hours
     */
    public void setHoras(int horas) {
        this.horas = horas;
    }

    /**
     * Gets you the value of minutes of time in this class
     * @return dia
     */
    public int getMinutos() {
        return minutos;
    }

    /**
     * Once we did set the variable as private in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setMinutos}
     * @param minutos minutes
     */
    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    /**
     * The function makes sure that the activity hour is a valid one.
     * @param horas hours
     * @return true if the hour is valid
     */
    public boolean isHoraValida(int horas){
        if (horas < 0 || horas > 23)return false;
        return true;
    }
    /**
     * The function makes sure that the activity minutes are valid.
     * @param minutos minutes
     * @return true if the minutes are valid
     */
    public boolean isMinutoValida(int minutos){
        if (minutos < 0 || minutos > 59)return false;
        return true;
    }

    /**
     * Asks the user for the hour and minutes of the activity, repeating each question
     * until the value is a valid integer and passes {@link isHoraValida} / {@link isMinutoValida}.
     *
     * @param input Scanner used to read the input
     * @return a Hora with the valid hour and minutes
     */
    public Hora setHoraDaAtividade(Scanner input) {
        Hora tempo = new Hora();
        int hora = 0;
        int min = 0;
        boolean valido = false;

        // hour
        while (!valido) {
            System.out.println("Digite a hora que quer marcar: ");
            try {
                hora = Integer.parseInt(input.nextLine().trim());
                valido = tempo.isHoraValida(hora);
                if (!valido) System.out.println("--HORA INVALIDA--");
            } catch (NumberFormatException e) {
                System.out.println("--ENTRADA INVALIDA: introduza um numero inteiro--");
            }
        }
        tempo.setHoras(hora);

        // minutes
        valido = false;
        while (!valido) {
            System.out.println("Digite em que minutos quer marcar: ");
            try {
                min = Integer.parseInt(input.nextLine().trim());
                valido = tempo.isMinutoValida(min);
                if (!valido) System.out.println("--MINUTOS INVALIDOS--");
            } catch (NumberFormatException e) {
                System.out.println("--ENTRADA INVALIDA: introduza um numero inteiro--");
            }
        }
        tempo.setMinutos(min);
        return tempo;
    }
}
