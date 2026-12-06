import java.io.Serializable;

/**
 * @see Hora
 * @see Data
 */
public abstract class Atividade implements Serializable {
    /**
     * I'll be using {@code preco} in other class, I'll need it to be as protected
     */
    protected double preco;

    /**
     * I'll be using {@code hora} in other class, I'll need it to be as protected
     */
    protected Hora tempo;

    /**
     * I'll be using {@code data} in other class, I'll need it to be as protected
     */
    protected Data date;

    /**
     * I'll be using {@code duracao} in other class, I'll need it to be as protected
     */
    protected int duracao;

    /**
     * I'll be using {@code instrutor} in other class, I'll need it to be as protected
     */
    protected String instrutor;

    /**
     * The constructor of an empty class Atividades
     */
    public Atividade(){}

    /**
     * The constructor of the class Atividades, where we give the parameters the given values
     * @param preco price
     * @param tempo time
     * @param date date
     * @param duracao duration of an activity in minutes
     * @param nomeInstrutor the name if the instructor assigned to this activity
     */
    public Atividade(double preco, Hora tempo, Data date, int duracao ,String nomeInstrutor){
        this.preco = preco;
        this.tempo = tempo;
        this.date = date;
        this.duracao = duracao;
        this.instrutor = nomeInstrutor;
    }

    /**
     * Gets you the value of preco in this class
     * @return preco
     */
    public double getPreco() {
        return preco;
    }

    /**
     * Once we did set the variable as protected in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setPreco}
     * @param preco price
     */
    public void setPreco(double preco) {
        this.preco = preco;
    }

    /**
     *Gets you the value of hora in this class
     * @return tempo
     */
    public Hora getTempo() {
        return tempo;
    }

    /**
     * Once we did set the variable as protected in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setTempo}
     * @param tempo time
     */
    public void setTempo(Hora tempo) {
        this.tempo = tempo;
    }

    /**
     * Gets you the value of data in this class
     * @return data
     */
    public Data getDate(){
        return date;
    }

    /**Once we did set the variable as protected in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setDate}
     * @param date date
     */
    public void setDate(Data date){
        this.date = date;
    }

    /**
     * Gets you the value of duration of an activity in minutes in this class
     * @return duration in minutes
     */
    public int getDuracao(){
        return duracao;
    }

    /**Once we did set the variable as protected in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setDuracao}
     * @param duracao duration of an activity in minutes
     */
    public void setDuracao(int duracao){
        this.duracao = duracao;
    }

    /**
     * Gets you the instructor name of a certain activity in this class
     * @return the instructor name
     */
    public String getInstrutor(){
        return instrutor;
    }

    /**Once we did set the variable as protected in case of willing to change the value of this parameter
     * in a class where we have no access to it, use this function {@link setDuracao}
     * @param instrutor the instructor name
     */
    public void setInstrutor(String instrutor){
        this.instrutor = instrutor;
    }

    /**
     * Checks if another activity is the same one (same type, date, time, instructor and price).
     *
     * @param outra activity to compare with
     * @return true if both describe the same activity
     */
    public boolean mesmaAtividade(Atividade outra) {
        return getTipoAtividade().equals(outra.getTipoAtividade())
                && getDate().toString().equals(outra.getDate().toString())
                && getTempo().toString().equals(outra.getTempo().toString())
                && getInstrutor().equals(outra.getInstrutor())
                && getPreco() == outra.getPreco();
    }

    /**
     * Checks whether this activity still has a free spot for one more booking.
     * Each subclass decides how capacity is handled.
     * @return true if a member can still book it, false if it is full
     */
    public abstract boolean temVaga();

    /**
     * Registers one more participant in this activity.
     * Each subclass decides whether and how participants are counted.
     */
    public abstract void adicionarParticipante();

    /**
     * Returns the type of this activity, defined by each subclass.
     * @return the activity type as text
     */
    public abstract String getTipoAtividade();

    /**
     * Returns a one-line summary of this activity, defined by each subclass.
     * @return short summary of the activity
     */
    public abstract String getResumoCurto();
}
