import java.io.Serializable;

public class Marcacao implements Serializable {
    /**
     * I set {@code data} as private to be protected
     */
    private Data data;

    /**
     * I set {@code hora} as private to be protected
     */
    private Hora hora;

    /**
     * I set {@code custoFinal} as private to be protected
     */
    private double custoFinal;

    /**
     * I set {@code aula} as private to be protected
     */
    private Atividade atividade;

    /**
     * I set {@code socioEmp} as private to be protected
     */
    private Socio socio;

    /**
     * The constructor of an empty class Marcacao
     */
    public Marcacao() {}

    /**
     * The constructor of the class Marcacao, where we set the given values to each parameter
     * @param data date
     * @param hora time
     * @param custoFinal final cost
     * @param socio  member
     * @param sessao tipo de atividade qualquer
     */
    public  Marcacao( Data data, Hora hora, double custoFinal,Socio socio, Atividade sessao) {
        this.data = data;
        this.hora = hora;
        this.custoFinal = custoFinal;
        this.socio = socio;
        this.atividade = sessao;
    }

    /**
     * Once we did set the variable as protected, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setData}
     * @param data date
     */
    public void setData(Data data) {
        this.data = data;
    }

    /**
     * Once we did set the variable as protected, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setHora}
     * @param hora time
     */
    public void setHora(Hora hora) {
        this.hora = hora;
    }

    /**
     * Gets you the date of the day in this class
     * @return data
     */
    public Data getData() {
        return data;
    }

    /**
     * Gets you the time of the registration in this class
     * @return data
     */
    public Hora getHora() {
        return hora;
    }

    /**
     * Gets you the final price of the registration in this class
     * @return data
     */
    public double getCustoFinal() {
        return custoFinal;
    }

    /**
     * Once we did set the variable as protected, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setCustoFinal}
     * @param custoFinal final price
     */
    public void setCustoFinal(double custoFinal) {
        this.custoFinal = custoFinal;
    }

    /**
     * Gets you the member registered in this class
     * @return data
     */
    public Socio getSocio() {
        return socio;
    }

    /**
     * Once we did set the variable as protected, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setSocio}
     * @param socio member
     */
    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    /**
     * Gets you the activity registered in this class
     * @return data
     */
    public Atividade getAtividade() {
        return atividade;
    }

    /**
     * Once we did set the variable as protected, in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setAtividade}
     * @param atividade activity
     */
    public void setAtividade(Atividade atividade) {
        this.atividade = atividade;
    }

    /**
    * How much did the member save in this appointment thanks to his discount
    * @return activity price minus final cost
    */
    public double getValorPoupado() {
        return atividade.getPreco() - custoFinal;
    }

    /**
     * Calcula o custo final da marcação, com o desconto do sócio aplicado.
     *
     * @return o custo final em euros
     */
    private double precoFinal(){
        return (atividade.getPreco()-(atividade.getPreco()*((socio.getDesconto())/100)));
    }

    /**
     *  A String representation of the member's activity booking.
     * <ul>
     *   <li>Complete details of the scheduled activity</li>
     *   <li>Member's full identification </li>
     *   <li>Final discounted price to be paid (in euros)</li>
     * </ul>
     * @return  a multi-line string with activity, member, and pricing information
     */
    @Override
    public String toString(){
        return "+ A atividade marcada tem esta informação:\n\n"+atividade.toString()+
                "\nE tem o socio com as informcaoes seguintes:\n"+socio.toString()+
                "\ne o socio vai pagar para esta marcacao :"+ precoFinal() +"€.\n";
    }
}
