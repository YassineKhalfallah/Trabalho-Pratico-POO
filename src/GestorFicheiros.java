import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestorFicheiros{

    public static void carregarSocios(ArrayList<Socio> listaSocios){
        //File S = new File("TXT", "socios.txt");

        //File S = new File("C:/Users/Yassine Khalfallah/IdeaProjects/Trabalho-Pratico-POO/TXT/socios.txt");
        File S = new File("socios.txt");
        if (!S.exists() || !S.isFile()) {
            System.out.println("Ficheiro socios.txt não encontrado. A iniciar com lista vazia.");
            return;
        }

        int sociosCarregados = 0;

        try(BufferedReader br = new BufferedReader(new FileReader(S))){
            String linha;
            int numLinha = 0;
            while((linha = br.readLine()) != null) {
                numLinha++;
                if (linha.isBlank()) continue;
                try {
                    String[] partes = linha.split(";");
                    if (partes.length < 5) {
                        System.out.println("Linha" + numLinha + " mal formatada");
                        continue;
                    }

                    String tipo = partes[0].trim();
                    String nome = partes[1].trim();
                    int numeroSocio = Integer.parseInt(partes[2].trim());
                    String email = partes[3].trim();
                    if (tipo.equalsIgnoreCase("INDIVIDUAL")) { // Mais seguro mas em teoria se metermos tudo em maiuscula .equals chega
                        int idade = Integer.parseInt(partes[4].trim()); //Nao esquecer mudar abordagem a desconto para sInd calcular internamente
                        SocioIndividual sInd = new SocioIndividual(idade, nome, numeroSocio, email, 0);
                        listaSocios.add(sInd);
                        sociosCarregados++;
                    } else if (tipo.equalsIgnoreCase("EMPRESARIO")) {
                        if (partes.length < 6) {
                            System.out.println("Linha " + numLinha + ": empresario com " + partes.length + " campos (preciso de 6)");
                            continue;
                        }
                        String nomeEmpresa = partes[4].trim();
                        int nifEmpresa = Integer.parseInt(partes[5].trim());// calcular desconto internamente

                        SocioEmpresario sEmp = new SocioEmpresario(nomeEmpresa, nifEmpresa, nome, numeroSocio, email);
                        listaSocios.add(sEmp);
                        sociosCarregados++;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Linha " + numLinha + ": número inválido (" + e.getMessage() + ")");
                }
            }
            System.out.println("Processo concluído. Total de sócios carregados: " + sociosCarregados);  
        } catch (IOException e) {
            System.out.println("Erro ao ler o ficheiro de sócios: " + e.getMessage());
        }
    }

    public static void carregarAtividades(ArrayList<Atividade> listaAtividades){
        File A = new File("atividades.txt");

    }

    public static void carregarMarcacoes(ArrayList<Marcacao> listaMarcacoes){}



}