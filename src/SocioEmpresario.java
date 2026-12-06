import java.util.Scanner;

/**
 * @see Socio
 */
public class SocioEmpresario extends Socio{

    /** Number of digits of a Portuguese NIF. */
    private final int nifDigitos = 9;

    /** Discount (in %) given to every company member. */
    private final double descontoEmpresa = 20;

    /**
     * I set {@code nomeEmpresa} as private because it's in the last subclass
     */
    private String nomeEmpresa;

    /**
     * I set {@code nifEmpresa} as private because it's in the last subclass
     */
    private int nifEmpresa;

    /**
     * The constructor of an empty class SocioEmpresario.
    * Every company member gets the fixed company discount.
    */
    public SocioEmpresario() {
        this.desconto = descontoEmpresa; //o sócio ficaria com 0% em vez de 20%, e as marcações e o "mais poupado" dariam valores errados.
    }
    /**
     * The constructor of the class SocioEmpresario, where we give the parameters the given values
     * @param nomeEmpresa company name
     * @param nifEmpresa company taxpayer number
     * @param nomeSocio name of member
     * @param numeroSocio id number of member
     * @param emailSocio email of member
     */
    public SocioEmpresario(String nomeEmpresa, int nifEmpresa, String nomeSocio, int numeroSocio, String emailSocio) {
        super(nomeSocio, numeroSocio, emailSocio, 0);
        this.nomeEmpresa = nomeEmpresa;
        this.nifEmpresa = nifEmpresa;
        this.desconto = descontoEmpresa;
    }

    /**
     * Gets you the name of the company in this class
     * @return nomeEmpresa
     */
    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    /**
    * Asks the user for the name of the company.
    *
    * @param input Scanner used to read the input
    * @return the company name
    */
    public String pedirNomeEmpresa(Scanner input) {
        System.out.println("Indica o nome da sua empresa: ");
        return input.nextLine().trim();
    }

    /**
     * Once we did set the variable as private, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setNomeEmpresa(String nomeEmpresa)}
     * @param nomeEmpresa company name
     */
    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    /**
     * Gets you the NIF of the company in this class
     * @return nifEmpresa
     */
    public int getNifEmpresa() {
        return nifEmpresa;
    }

    /**
    * Asks the user for the NIF of the company, repeating until it is a valid integer
    * that passes {@link #isNIFValido}.
    *
    * @param input Scanner used to read the input
    * @return a valid NIF
    */
    public int pedirNif(Scanner input) {
        int nif = 0;
        boolean valido = false;

        while (!valido) {
            System.out.println("Digite o NIF da sua empresa: ");
            try {
                nif = Integer.parseInt(input.nextLine().trim());
                valido = isNIFValido();
                if (!valido) System.out.println("NIF invalido: deve ter " + nifDigitos + " digitos");
            } catch (NumberFormatException e) {
                System.out.println("--ENTRADA INVALIDA: introduza um numero inteiro--");
            }
        }
        return nif;
    }

    /**
     * Once we did set the variable as private, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setNifEmpresa(int nifEmpresa)}
     * @param nifEmpresa company taxpayer number
     */
    public void setNifEmpresa(int nifEmpresa) {
        this.nifEmpresa = nifEmpresa;
    }

    /**
     * Gets the info about the instructor:
     * <ul>
     *     <li>Name</li>
     *     <li>Identification Number</li>
     *     <li>Email</li>
     *     <li>Name of Company</li>
     *     <li>Company's NIF number</li>
     *     <li>Discount</li>
     *     <li>Money spent</li>
     * </ul>
     * @return info of the corporate member
     */
    public String toString(){
        return "Socio Empresario:\n Nome: "+getNomePessoa()+
                "\n Numero: "+getNumeroSocio()+
                "\n email: "+getEmailSocio()+
                "\n Empresa: "+getNomeEmpresa()+
                "\n NIF: "+getNifEmpresa()+
                "\n Desconto: "+getDesconto()+"%"+
                "\n Despesas: "+getDespesas();
    }

    /**
     * This function makes sure that the user types exactly 9 digits for the NIF of the company he works for.
     * @return true if NIF is valid
     */
    public boolean isNIFValido() {
        return nifEmpresa > 0 && String.valueOf(nifEmpresa).length() == nifDigitos;
    }

    /**
     * Returns the type of this member.
     * @return the member type as text
     */
    @Override
    public String getTipoSocio(){
        return "SOCIO EMPRESARIO";
    }
}
