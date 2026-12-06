import java.util.Scanner;
/**
 * @see Socio
 */
public class SocioIndividual extends Socio {

    /** Discount (in %) given to individual members under 18. */
    public static final double DESCONTO_MENOR = 10;

    /** Discount (in %) given to individual members aged 65 or over. */
    public static final double DESCONTO_SENIOR = 15;

    /** Discount (in %) given to individual members aged 18 to 64 (no discount). */
    public static final double DESCONTO_NENHUM = 0;

    /** Age from which a member is no longer considered a minor (members below it get a discount). */
    public static final int IDADE_ADULTO = 18;

    /** Age from which a member is considered a senior (this age and above get a discount). */
    public static final int IDADE_SENIOR = 65;

    /** Minimum age accepted when registering an individual member. */
    public static final int IDADE_MINIMA = 14;

    /** Maximum age accepted when registering an individual member. */
    public static final int IDADE_MAXIMA = 130;

    /**
     * I set {@code idadeSocio} as private because it's in the last subclass
     */
    private int idadeSocio ;
    /**
     * The constructor of an empty class SocioIndividual
     */
    public SocioIndividual(){}
    /**
     * The constructor of the class SocioIndividual, where we give the parameters the given values
     * @param idadeSocio age of member
     * @param nomeSocio name of member
     * @param numeroSocio id number of member
     * @param emailSocio email of member
     * @param desconto discount
     */
    public SocioIndividual(int idadeSocio,String nomeSocio, int numeroSocio, String emailSocio,double desconto){
        super(nomeSocio, numeroSocio, emailSocio,0);
        this.idadeSocio = idadeSocio;
        if (idadeSocio < IDADE_ADULTO){
            this.desconto = DESCONTO_MENOR;
        }else if (idadeSocio >= IDADE_SENIOR){
            this.desconto = DESCONTO_SENIOR;
        }else{
            this.desconto = DESCONTO_NENHUM;
        }
    }
    /**
     * Gets you the value of age in this class
     * @return preco
     */
    public int getIdadeSocio() {
        return idadeSocio;
    }

    /**
     * Once we did set the variable as private in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setIdadeSocio(int idadeSocio)}
     * @param idadeSocio age of member
     */
    public void setIdadeSocio(int idadeSocio) {
        this.idadeSocio = idadeSocio;
    }

    /**
     * Gets the info about the instructor:
     * <ul>
     *     <li>Name</li>
     *     <li>Identification Number</li>
     *     <li>Email</li>
     *     <li>Age</li>
     *     <li>Discount</li>
     *     <li>Money spent</li>
     * </ul>
     * @return info of the Individual member
     */
    public String toString() {
        return "Socio Individual:\n Nome: "+getNomePessoa()+
                "\n Numero: "+getNumeroSocio()+
                "\n email: "+getEmailSocio()+
                "\n Idade: "+getIdadeSocio()+
                "\n Desconto: "+getDesconto()+"%"+
                "\n Despesas: "+getDespesas();
    }

    /**
     * Checks that the age is within the accepted range (14 to 130).
     *
     * @param idade age of the member
     * @return true if the age is valid
     */
    private boolean isIdadeValida(int idade) {
        return idade >= IDADE_MINIMA && idade <= IDADE_MAXIMA;
    }

    /**
     * Asks the user for his age, repeating until the value is a valid integer
     * and passes {@link isIdadeValida}.
     *
     * @param input Scanner used to read the input
     * @return the age entered by the user
     */
    public int setIdade(Scanner input) {
        int idade = 0;
        boolean valido = false;

        while (!valido) {
            System.out.println("Digite a sua idade: ");
            try {
                idade = Integer.parseInt(input.nextLine().trim());
                valido = isIdadeValida(idade);
                if (!valido) System.out.println("--IDADE INVALIDA--");
            } catch (NumberFormatException e) {
                System.out.println("--ENTRADA INVALIDA: introduza um numero inteiro--");
            }
        }
        return idade;
    }


    @Override
    public String getTipoSocio(){
        return "SOCIO INDIVIDUAL";
    }
}
