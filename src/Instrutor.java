import java.util.Scanner;
import java.util.Arrays;

/**
 * @see Pessoa
 */
public class Instrutor extends Pessoa{
    /**
     * I set {@code genero} as private because it's in the last subclass
     */
    private String genero;
    /**
     * I set {@code formacao[]} as private because it's in the last subclass
     */
    private String formacao[];
    /**
     * The constructor of an empty class Instrutor
     */
    public Instrutor(){}
    /**
     * The constructor of the class Instrutor, where we give the parameters the given values
     * @param nome name
     * @param genero gender
     * @param formacao formation
     */
    public Instrutor(String nome, String genero, String formacao[]){
        super(nome);
        this.genero = genero;
        this.formacao = formacao;
    }

    /**
     * Gets you the instructor gender in this class
     * @return genero
     */
    public String getGenero(){
        return genero;
    }

    /**
     * Once we did set the variable as private in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setGenero(String genero)}
     * @param genero gender
     */
    public void setGenero(String genero){
        this.genero = genero;
    }
    /**
     * Gets you the array of formacoes in this class
     * @return formacao
     */
    public String[] getFormacao(){
        return formacao;
    }

    /**
     * Once we did set the variable as private in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setFormacao}
     * @param formacao formation
     */
    public void setFormacao(String formacao[]){
        this.formacao = formacao;
    }
    
    /**
    * Asks the user for the formations of the instructor.
    *
    * @param input Scanner used to read the input
    * @return array with the formations given by the user
    */
    public String[] pedirFormacoes(Scanner input) {
        final int numFormacoes = 3;
        System.out.println("Indica " + numFormacoes + " formacoes do instrutor:");
        String[] lista = new String[numFormacoes];
        for (int i = 0; i < numFormacoes; i++) {
            System.out.print("Formacao " + (i + 1) + ": ");
            lista[i] = input.nextLine();
        }
        return lista;
    }

    /**
     * Gets the info about the instructor:
     * <ul>
     *  <li>Name</li>
     *  <li>Gender</li>
     *  <li>List of formacoes</li>
     * </ul>
     * @return info do Instrutor
     */
    public String toString() {
        return "Instrutor:" +
                "\nNome: " + getNomePessoa() +
                "\nGenero: " + genero +
                "\nFormacoes: " + Arrays.toString(formacao) ;
    }

    /**
     * Checks that the gender is one of the accepted values: M, F, MASCULINO, FEMININO or OUTRO.
     * @param genero gender
     * @return true if the gender is valid
     */
    public boolean isGeneroValido(String genero){
        return genero.equals("M") || genero.equals("F") ||  genero.equals("MASCULINO") ||  genero.equals("FEMININO") 
            || genero.equals("OUTRO");
    }

    /**
     * Asks the user to give his gender, However it will get checked at the function {@link isGeneroValido},
     * if after the verification the gender is valid, you will get it at the return, otherwise it will keep asking you again.
     * @return String genero
     * @param input Scanner name
     */
    public String setSex(Scanner input){
        boolean validarGender = true;
        String gender;
        int i = 0;
        do {
            if (i==0) System.out.println("Indica o seu genero : ");
            else System.out.println("--GENDER INVALIDO--\nIndica o seu genero : ");

            gender = input.nextLine();
            gender = gender.toUpperCase();
            validarGender = isGeneroValido(gender);
            i++;
        }while (!validarGender);
        return gender;
    }

}
