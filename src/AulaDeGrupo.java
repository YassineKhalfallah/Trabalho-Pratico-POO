import java.util.Scanner;

/**
 * @see Atividade
 */
public class AulaDeGrupo extends Atividade{
    /**
     * I set {@code tipoAula} as private because it's in the last subclass
     */
    private String tipoAula;

    /**
     * I set {@code capacidadeMaxima} as private because it's in the last subclass
     */
    private int capacidadeMaxima;

    /**
     * I set {@code numeroDePessoasNaAtividade} as private because it's in the last subclass
     */
    private int numeroDePessoasNaAtividade;

    /**
     * The constructor of an empty class AulasDeGrupo
     */
    public AulaDeGrupo(){}

    /**
     * The constructor of the class AulasDeGrupo, where we set the given values to each parameter
     * @param tipoAula type of group lesson
     * @param preco price
     * @param tempo time
     * @param capacidadeMaxima maximum capacity
     * @param data date
     * @param duracao duration of an activity in minutes
     */
    public AulaDeGrupo(String tipoAula, Data data, double preco, Hora tempo, int capacidadeMaxima, int duracao, String instrutor) {
        super(preco, tempo, data,duracao,instrutor);
        this.tipoAula = tipoAula;
        this.capacidadeMaxima = capacidadeMaxima;
        this.numeroDePessoasNaAtividade = 0;
    }

    /**
     * Gets you the type of the group lesson in this class
     * @return tipoAula
     */
    public String getTipoAula() {
        return tipoAula;
    }

    /**
     * Once we did set the variable as private, in case of willing to change the value of this paramater
     * in a class where we have no access to it, use this function {@link setTipoAula}.<br>
     * Also depending on the input we are setting the cost of the lesson.
     * @param tipoAula type of group lesson
     */
    public void setTipoAula(String tipoAula) {
        this.tipoAula = tipoAula;
        tipoAula = tipoAula.toUpperCase();
        if(tipoAula.equals("YOGA")){
            setPreco(8.0);
        }
        if(tipoAula.equals("SPINNING")){
            setPreco(9.0);
        }
        if(tipoAula.equals("ZUMBA")){
            setPreco(8.5);
        }
        if (tipoAula.equals("CROSSFIT")){
            setPreco(12.0);
        }
    }

    /**
     * Gets you the maximum capacity of the group lesson in this class
     * @return capacidadeMaxima
     */
    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    /**
     * Once we did set the variable as private, in case of willing to change the value of this paramater
     *in a class where we have no access to it, use this function {@link setCapacidadeMaxima}.
     *@param capacidadeMaxima maximum capacity
     */
    public void setCapacidadeMaxima(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    /**
     * Gets you the number of people in the group lesson in this class
     * @return numeroDePessoasNaAtividade
     */
    public int getNumeroDePessoasNaAtividade() {
        return numeroDePessoasNaAtividade;
    }

    /**
     * Once we did set the variable as private, in case of willing to change the value of this paramater
     * in a class where we have no access to it, use this function {@link setNumeroDePessoasNaAtividade}.
     * @param numeroDePessoasNaAtividade number of people in activity
     */
    public void setNumeroDePessoasNaAtividade(int numeroDePessoasNaAtividade) {
        this.numeroDePessoasNaAtividade = numeroDePessoasNaAtividade;
    }

    /**
     * Gets the info about the scheduled group lesson:
     * <ul>
     *     <li>Scheduled hour : minutes</li>
     *     <li>Type of lesson</li>
     *     <li>Lesson price</li>
     *     <li>Number of people registered </li>
     *     <li>Maximum number for participants</li>
     * </ul>
     * @return info group lesson
     */
    public String toString() {
        return "Aula de grupo marcada para " + tempo.getHoras() +
                "h e " + tempo.getMinutos() +
                "min\nno dia : "+date.getDia()+"/"+date.getMes()+"/"+date.getAno()+
                "\ntem duração de: "+ duracao +" min"+
                "\ndo tipo " + tipoAula.toUpperCase() +
                ".\nO instrutor é "+ instrutor +
                ",\ncusta " + preco +
                "€ está na aula " + numeroDePessoasNaAtividade +
                " pessoas e o limite maximo de pessoas é " + capacidadeMaxima +".\n";
    }

    /**
     * The function makes sure that the type lesson is one of the activities that they have in the gym.
     * @param tipoAula group lesson
     * @return true if type of lesson is one of the activities in the array
     */
    public boolean isTipoAulaValido(String tipoAula) {
        String aulasdesponiveis[]={"YOGA","SPINNING","ZUMBA","CROSSFIT"};
        tipoAula = tipoAula.trim().toUpperCase();

        for (int i = 0; i < aulasdesponiveis.length; i++) {
            if (aulasdesponiveis[i].equals(tipoAula)) {
                return true;
            }
        }
        return false;
    }

    /**
    * Asks the user to give the type of lesson, However it will get checked at the function {@link isTipoAulaValido},
    * if after the verification the type of lesson is valid, you will get it at the return, otherwise it will keep asking you again.
    * @return String aula
     * @param input Scanner name
    */
    public String setAula(Scanner input){
        boolean validarAula = true;
        String aula = null;
        int i = 0;
        do {
            if (i==0) System.out.println("Indica o tipo de aula que quer marcar: ");
            else System.out.println("--AULA INVALIDA--\nIndica o tipo de aula que quer marcar: ");

            aula = input.nextLine();
            validarAula = isTipoAulaValido(aula);
            i++;
        }while (!validarAula);
        return aula;
    }

    /**
     * The function makes sure that the maximum capacity of the lesson is not a negative number.
     * @param capacidade Capacity
     * @return true maximum capacity of the lesson is positive
     */
    public boolean isCapacidadeValida(int capacidade){
        if (capacidade < 0)return false;
        return true;
    }

    /**
     * Asks the user for the maximum capacity of the lesson, repeating until the value
     * is a valid integer and passes {@link #isCapacidadeValida}.
     *
     * @param input Scanner used to read the input
     * @return the maximum capacity of the lesson
     */
    public int setCapDaAula(Scanner input) {
        int capacidade = 0;
        boolean valido = false;

        while (!valido) {
            System.out.println("Digite a capacidade maxima da aula: ");
            try {
                capacidade = Integer.parseInt(input.nextLine().trim());
                valido = isCapacidadeValida(capacidade);
                if (!valido) System.out.println("--CAPACIDADE INVALIDA--");
            } catch (NumberFormatException e) {
                System.out.println("--ENTRADA INVALIDA: introduza um numero inteiro--");
            }
        }
        return capacidade;
    }

    /**
     * Checks whether this group class still has a free spot,
     * comparing the current number of people with the maximum capacity.
     * @return true if numeroDePessoasNaAtividade is below capacidadeMaxima, false if the class is full
     */
    @Override
    public boolean temVaga() {
        return numeroDePessoasNaAtividade < capacidadeMaxima;
    }

    /**
     * Adds one person to this group class by increasing numeroDePessoasNaAtividade by 1.
     */
    @Override
    public void adicionarParticipante() {
        numeroDePessoasNaAtividade++;
    }

    /**
     * Returns the type of this activity.
     * @return the activity type as text
     */
    @Override
    public String getTipoAtividade() {
        return "AULA DE GRUPO";
    }

    /**
     * Returns the type of this activity.
     * @return the activity type as text
     */
    @Override
    public String getResumoCurto() {
        return String.format("AG %s | %.2f€",
                tipoAula,
                preco);
    }
}
