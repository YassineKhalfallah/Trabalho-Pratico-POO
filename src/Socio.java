import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * @see Pessoa
 */
public abstract class Socio extends Pessoa {

    /**
     * Will I'll be using numeroSocio in other class, I'll need it to be as protected
     */
    protected int numeroSocio;
    /**
     * Will I'll be using emailSocio in other class, I'll need it to be as protected
     */
    protected String emailSocio;
    /**
     * Will I'll be using despesas in other class, I'll need it to be as protected
     */
    protected double despesas;
    /**
     * Will I'll be using desconto in other class, I'll need it to be as protected
     */
    protected double desconto;
    /**
     * The constructor of an empty class Socio
     */
    public Socio(){}

    /**
     * The constructor of the class Socio, where we give the parameters the given values
     * @param nome name
     * @param numeroSocio Id number of member
     * @param emailSocio email of member
     * @param desconto discount
     */
    public Socio(String nome, int numeroSocio, String emailSocio, double desconto) {
        super(nome);
        this.numeroSocio = numeroSocio;
        this.emailSocio = emailSocio;
        this.despesas = 0;
        this.desconto = desconto;
    }

    /**
     * Gets you the number of the member in this class
     * @return numeroSocio
     */
    public int getNumeroSocio() {
        return numeroSocio;
    }

    /**
     * Once we did set the variable as protected, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setNumeroSocio}
     * @param numeroSocio member Id number
     */
    public void setNumeroSocio(int numeroSocio) {
        this.numeroSocio = numeroSocio;
    }

    /**
     * Gets you the email of the member in this class
     * @return emailSocio
     */
    public String getEmailSocio() {
        return emailSocio;
    }

    /**
     * Once we did set the variable as protected, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setEmailSocio}
     * @param emailSocio member email
     */
    public void setEmailSocio(String emailSocio) {
        this.emailSocio = emailSocio;
    }

    /**
     * Gets you how much member spent in this class
     * @return despesas
     */
    public double getDespesas() {
        return despesas;
    }

    /**
     * Once we did set the variable as protected, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setDespesas}
     * @param despesas amount spent by the member
     */
    public void setDespesas(double despesas) {
        this.despesas = despesas;
    }

    /**
     * Gets you the discount of the member in this class
     * @return desconto
     */
    public double getDesconto() {
        return desconto;
    }

    /**
     * Once we did set the variable as protected, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setDesconto}
     * @param desconto discount
     */
    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    /**
     * the function generates a random 6 digit number with a secure method:
     * <ol>
     * <li>Constructs a secure random number generator</li>
     * <li>Generates a number from 100000 to 999999</li>
     * </ol>
     * @return random 6 digit number
     */
    public int gerarNumSocio() {
        SecureRandom random = new SecureRandom();
        // Gera um número aleatório entre 100000 e 999999
        int numero = random.nextInt(100000,1000000);

        // Formata para 6 dígitos
        return numero;
    }

    /**
     *This func will be used to check if the randomly generated number exists in the list of the specified type of member.
     * @param numeroSocio Id number of member
     * @param lista list of Members
     * @return true if the number already exists in the list
     */
    public boolean doesItExisteInList (int numeroSocio,ArrayList<Socio> lista){
        boolean existe = false;

        for (Socio socio : lista) {
            if (socio.getNumeroSocio() == numeroSocio) {
                existe = true;
                break;
            }
        }
        return existe;
    }
    /**
    * Checks that the email ends with String given and has something behind.
    *
    *@param email email to check
    * @return true if the email is valid
    */
    private boolean isEmailValido(String email) {
        final String dominio = "@gmail.com";
        return email.endsWith(dominio) && email.length() > dominio.length();
    }

    /**
     * Asks the user for an email, repeating until it passes {@link #isEmailValido}.
     *
     * @param input Scanner used to read the input
     * @return a valid email, in lower case
     */
    public String pedirEmail(Scanner input) {
        String email;
        boolean valido;
        do {
            System.out.println("Indica o teu email (apenas contas @gmail.com):");
            email = input.nextLine().trim().toLowerCase();
            valido = isEmailValido(email);
            if (!valido) System.out.println("Apenas são aceites endereços de Gmail(nome@gmail.com).");
        } while (!valido);
        return email;
    }

    /**
    * Generates a member number that does not exist yet in the given list.
    *
    * @param lista list of existing members
    * @return a unique 6 digit member number
    */
    public int gerarNumSocioUnico(ArrayList<Socio> lista) {
        int numero;
        do {
            numero = gerarNumSocio();
        } while (doesItExisteInList(numero, lista));
        return numero;
    }

    /**
    * Gets the description of the type of member.
    *
    * @return the type of member as text
    */
    public abstract String getTipoSocio();
}