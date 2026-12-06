/**
 * @see Socio
 */
public class SocioEmpresario extends Socio{

    /** Number of digits of a Portuguese NIF. */
    /** Number of digits of a Portuguese NIF. */
    public static final int NIF_DIGITOS = 9;

    /** Discount (in %) given to every company member. */
    public static final double DESCONTO_EMPRESA = 20;

    /**
     * I set {@code nomeEmpresa} as private because it's in the last subclass
     */
    private String nomeEmpresa;

    /**
     * I set {@code nifEmpresa} as private because it's in the last subclass
     */
    private int nifEmpresa;

    /**
     * The constructor of an empty class SocioEmpresario
     */
    public SocioEmpresario(){}

    /**
     * The constructor of the class SocioEmpresario, where we give the parameters the given values
     * @param nomeEmpresa company name
     * @param nifEmpresa company taxpayer number
     * @param nomeSocio name of member
     * @param numeroSocio id number of member
     * @param emailSocio email of member
     */
    public SocioEmpresario(String nomeEmpresa, int nifEmpresa, String nomeSocio, int numeroSocio, String emailSocio) {
        super(nomeSocio, numeroSocio, emailSocio,DESCONTO_EMPRESA);
        this.nomeEmpresa = nomeEmpresa;
        this.nifEmpresa = nifEmpresa;
    }

    /**
     * Gets you the name of the company in this class
     * @return nomeEmpresa
     */
    public String getNomeEmpresa() {
        return nomeEmpresa;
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
     * @return true in case companies contains
     */
    public boolean isNIFValido() {
        return nifEmpresa > 0 && String.valueOf(nifEmpresa).length() == NIF_DIGITOS;
    }


    @Override
    public String getTipoSocio(){
        return "SOCIO EMPRESARIO";
    }
}
