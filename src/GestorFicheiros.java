import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestorFicheiros{

    public static void carregarSocios(ArrayList<Socio> tipoSocios){
        File S = new File("socios.txt");
        try(BufferedReader br = new BufferedReader(new FileReader())){
            String linha;
            while(linha = br.readLine() != null){
                String[] partes = linha.split(";");
                if(partes.length < 5){
                    System.out.println("Linha mal formatada");
                    continue;
                }
                String tipo = partes[0].trim;
                String nome = partes[1].trim;
                int numeroSocio = Integer.parseInt(partes[2].trim());
                String email = partes[3].trim;
                if (tipo.equalsIgnoreCase("INDIVIDUAL")){ // Mais seguro mas em teoria se metermos tudo em maiuscula .equals chega
                    int idade = partes[4].trim; //Nao esquecer mudar abordagem a desconto para sInd calcular internamente
                    
                    SocioIndividual sInd = new SocioIndividual(idade, nome, numeroSocio, email);
                    listaSocios.add(sInd);
                }
                else if (tipo.equalsIgnoreCase("EMPRESARIAL")){
                    if (partes.length < 6){
                        System.out.println("Socio empresarial com parametros a menos");
                        continue;
                    }
                    String nomeEmpresa = partes[5].trim;
                    int nifEmpresa = Integer.parseInt(partes[6].trim);// calcular desconto internamente
                    
                    SocioEmpresario sEmp = new SocioEmpresario(nomeEmpresa, nifEmpresa, nome, numeroSocio, email);
                    listaSocios.add(sEmp);
                }
            }
            System.out.println("Sócios carregados com sucesso a partir de socios.txt");
        } catch (IOException e) {
            System.out.println("Erro ao ler o ficheiro de sócios: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erro no formato dos números dentro do ficheiro de sócios: " + e.getMessage());
        }
    }




}