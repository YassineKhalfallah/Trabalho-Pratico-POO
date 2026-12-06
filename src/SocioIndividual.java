import java.util.Scanner;
/**
 * @see Socio
 */
public class SocioIndividual extends Socio {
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
        this.desconto = calcularDesconto(idadeSocio);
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
        this.desconto = calcularDesconto(idadeSocio); 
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
    * Works out the discount (in %) that corresponds to an age:
    * 10% under 18, 15% from 65 onwards, none otherwise.
    *
    * @param idade age of the member
    * @return the discount for that age
    */
    private double calcularDesconto(int idade) {
        final int idadeAdulto = 18;
        final int idadeSenior = 65;
        final double descontoMenor = 10;
        final double descontoSenior = 15;

        if (idade < idadeAdulto) return descontoMenor;
        if (idade >= idadeSenior) return descontoSenior;
        return 0;
    }

    /**
    * Checks that the age is within the accepted range (14 to 130).
    *
    * @param idade age of the member
    * @return true if the age is valid
    */
    private boolean isIdadeValida(int idade) {
        final int idadeMinima = 14;
        final int idadeMaxima = 130;
        return idade >= idadeMinima && idade <= idadeMaxima;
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

    /**
     * Returns the type of this member.
     * @return the member type as text
     */
    @Override
    public String getTipoSocio(){
        return "SOCIO INDIVIDUAL";
    }
}
