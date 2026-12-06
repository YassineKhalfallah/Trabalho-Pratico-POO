import java.util.Scanner;

public class Main {
    /**
     *Here is where the code runs
     * @param args args
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Gym gym = new Gym();

        // Adicionar Instutor
        GestorFicheiros.carregarInstrutores(gym.instrutores);

        // Adicionar Socios
        GestorFicheiros.carregarSocios(gym.socios);

        //Adicionar atividades
        GestorFicheiros.carregarAtividades(gym.atividades);

        /*
        //marcacoes
        //1)
        Marcacao mAgInd1 = new Marcacao(dat1,tmp2,AG7.getPreco()-(AG7.getPreco()*(soInd1.getDesconto()/100)),soInd1,AG7);
        AG7.setNumeroDePessoasNaAtividade(AG7.getNumeroDePessoasNaAtividade() + 1);
        gym.marcacoes.add(mAgInd1);

        //2)
        Marcacao mAgEmp2 = new Marcacao(dat1,tmp2,AG6.getPreco()-(AG6.getPreco()*(soEmp4.getDesconto()/100)),soEmp4,AG6);
        AG6.setNumeroDePessoasNaAtividade(AG6.getNumeroDePessoasNaAtividade()+1);
        gym.marcacoes.add(mAgEmp2);
        //3)
        Marcacao mAgInd3 = new Marcacao(dat1,tmp2,Pt1.getPreco()-(Pt1.getPreco()*(soInd2.getDesconto()/100)),soInd2,AG7);
        gym.marcacoes.add(mAgInd3);
        //4)
        Marcacao mPtEmp4 = new Marcacao(dat1,tmp2,Pt3.getPreco()-(Pt3.getPreco()*(soEmp4.getDesconto()/100)),soEmp4,Pt3);
        gym.marcacoes.add(mPtEmp4);
        //5)
        Marcacao mPtEmp5 = new Marcacao(dat1,tmp2,Pt2.getPreco()-(Pt2.getPreco()*(soEmp6.getDesconto()/100)),soEmp6,Pt2);
        gym.marcacoes.add(mPtEmp5);
        //6)
        Marcacao mPtInd6 = new Marcacao(dat1,tmp2,AG8.getPreco()-(AG8.getPreco()*(soInd3.getDesconto()/100)),soInd3,AG8);
        AG8.setNumeroDePessoasNaAtividade(AG8.getNumeroDePessoasNaAtividade()+1);
        gym.marcacoes.add(mPtInd6);
            */
        //Meter o codigo a rodar para sempre
        while (true) {
            gym.menu(input);
        }
    }
}
