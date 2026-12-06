import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class GestorFicheiros {
    /**
     * Loads the members from the text file socios.txt into the given list.
     * <p>
     * Each line must use one of these formats, with the fields separated by ';':
     * <ul>
     *     <li>{@code INDIVIDUAL;name;memberNumber;email;age}</li>
     *     <li>{@code EMPRESARIO;name;memberNumber;email;companyName;companyNif}</li>
     * </ul>
     * Blank lines are ignored. Lines that are badly formatted or contain invalid numbers
     * are reported on the console and skipped. If the file does not exist, the list is left unchanged.
     *
     * @param listaSocios list that receives the loaded members
     */
    public static void carregarSocios(ArrayList<Socio> listaSocios) {
        File S = new File("socios.txt");
        if (!S.exists() || !S.isFile()) {
            System.out.println("Ficheiro socios.txt não encontrado. A iniciar com lista vazia.");
            return;
        }

        int sociosCarregados = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(S))) {
            String linha;
            int numLinha = 0;
            while ((linha = br.readLine()) != null) {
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

    /**
     * Loads the instructors from instrutores.txt into the given list.
     * Expected format (one instructor per line):
     * name;gender;formation1,formation2,...
     *
     * @param listaInstrutores list that will receive the loaded instructors
     */
    public static void carregarInstrutores(ArrayList<Instrutor> listaInstrutores) {
        File I = new File("instrutores.txt");
        if (!I.exists() || !I.isFile()) {
            System.out.println("File instrutores.txt not found. Starting with an empty list.");
            return;
        }
        int numLinha = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(I))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) continue;

                String[] parts = line.split(";");
                if (parts.length < 3) {
                    System.out.println("Line " + lineNumber + ": instructor has " + parts.length + " fields (3 needed)");
                    continue;
                }
                String name = parts[0].trim();
                String gender = parts[1].trim();

                // the formations are separated by commas in the third field
                String[] formations = parts[2].split(",");
                for (int i = 0; i < formations.length; i++) {
                    formations[i] = formations[i].trim();
                }

                listaInstrutores.add(new Instrutor(name, gender, formations));
                numLinha++;
            }
            System.out.println("Processo concluído. Total de instrutoes carregados: " + numLinha);
        } catch (IOException e) {
            System.out.println("Erro ao ler o ficheiro de insturores: " + e.getMessage());
        }
    }

    /**
     * Loads the activities from the text file atividades.txt into the given list.
     * <p>
     * Each line must use one of these formats, with the fields separated by ';'
     * (time as {@code h:mm}, date as {@code d/m/yyyy}, duration in minutes):
     * <ul>
     *     <li>{@code PT;time;date;duration;level;price}</li>
     *     <li>{@code AG;time;date;duration;modality;price;maxCapacity}</li>
     * </ul>
     * Blank lines are ignored. If the file does not exist, the list is left unchanged.
     *
     * @param listaAtividades list that receives the loaded activities
     */
    public static void carregarAtividades(ArrayList<Atividade> listaAtividades) {
        File A = new File("atividades.txt");
        if (!A.exists() || !A.isFile()) {
            System.out.println("File atividades.txt not found. Starting with an empty list.");
            return;
        }
        int numLinha = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(A))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;

                String[] parts = line.split(";");
                if (parts.length < 7) {
                    System.out.println("Linha" + numLinha + " mal formatada");
                    continue;
                }

                String tipoAt = parts[0].trim();
                String[] time = parts[1].split(":");
                Hora tmp = new Hora(Integer.parseInt(time[0].trim()), Integer.parseInt(time[1].trim()));
                String[] date = parts[2].split("/");
                Data data = new Data(Integer.parseInt(date[0].trim()), Integer.parseInt(date[1].trim()), Integer.parseInt(date[2].trim()));
                int dur = Integer.parseInt(parts[3].trim());
                String instructorName = parts[4].trim();
                String type = parts[5].trim();
                double preco = Double.parseDouble(parts[6].trim());
                if (tipoAt.equalsIgnoreCase("PT")) {
                    PersonalTraining Pt = new PersonalTraining(type, preco, tmp, data, dur,instructorName);
                    listaAtividades.add(Pt);
                } else if (tipoAt.equalsIgnoreCase("AG")) {
                    if (parts.length < 8) {
                        System.out.println("Linha " + numLinha + ": AG com " + parts.length + " campos (preciso de 6)");
                        continue;
                    }
                    int maxPessoas = Integer.parseInt(parts[7].trim());
                    AulaDeGrupo Ag = new AulaDeGrupo(type, data, preco, tmp, maxPessoas, dur,instructorName);
                    listaAtividades.add(Ag);
                }
                numLinha++;
            }
            System.out.println("Processo concluído. Total de sócios carregados: " + numLinha);
        } catch (IOException e) {
            System.out.println("Erro ao ler o ficheiro de atividades: " + e.getMessage());
        }
    }

    /**
     * Loads the bookings from the object file marcacoes.obj into the given list.
     * <p>
     * Each booking is linked to the member and activity already in the lists, which come from the text files.
     * If a booking's member or activity is not there, the copy saved inside the booking is added to the
     * corresponding list, so that information is recovered. If the file does not exist, the lists are left unchanged.
     *
     * @param listaMarcacoes list that receives the loaded bookings
     * @param listaSocios list of members, completed with any member recovered from the bookings
     * @param listaAtividades list of activities, completed with any activity recovered from the bookings
     */
    public static void carregarMarcacoes(ArrayList<Marcacao> listaMarcacoes, ArrayList<Socio> listaSocios, ArrayList<Atividade> listaAtividades) {
        File M = new File("marcacoes.obj");
        if (!M.exists() || !M.isFile()) {
            System.out.println("File marcacoes.obj not found. Starting with an empty list.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(M))) {
            ArrayList<Marcacao> lidas = (ArrayList<Marcacao>) ois.readObject();
            for (Marcacao m : lidas) {
                Socio socio = procurarSocio(listaSocios, m.getSocio().getNumeroSocio());
                if (socio == null) {                    // not in socios.txt: rebuild it from the booking
                    socio = m.getSocio();
                    listaSocios.add(socio);
                }

                Atividade atividade = procurarAtividade(listaAtividades, m.getAtividade());
                if (atividade == null) {                // not in atividades.txt: rebuild it from the booking
                    atividade = m.getAtividade();
                    listaAtividades.add(atividade);
                }

                m.setSocio(socio);
                m.setAtividade(atividade);
                listaMarcacoes.add(m);
            }
            System.out.println("Processo concluído. Total de marcações carregadas: " + lidas.size());
        } catch (IOException e) {
            System.out.println("Erro ao ler o ficheiro de marcações: " + e.getMessage());
        } catch (ClassNotFoundException e) {
         System.out.println("Classe não encontrada ao ler marcações: " + e.getMessage());
        }
    }

    /** Finds a member by number, or returns null. */
    private static Socio procurarSocio(ArrayList<Socio> lista, int numero) {
        for (Socio s : lista) {
            if (s.getNumeroSocio() == numero) return s;
        }
        return null;
    }

    /**
     * Finds the activity in the list that is the same as the given one.
     * Used when loading bookings, so each booking points to the activity
     * already in the gym's list instead of a separate copy.
     * @param lista list of activities to search
     * @param modelo activity to look for
     * @return the matching activity from the list, or null if none matches
     */    private static Atividade procurarAtividade(ArrayList<Atividade> lista, Atividade modelo) {
        for (Atividade a : lista) {
            if (a == modelo || a.mesmaAtividade(modelo)) return a;
        }
        return null;
    }

    /**
     * Saves all bookings to the object file marcacoes.obj, replacing its previous content.
     * @param listaMarcacoes list of bookings to save
     */
    public static void guardarMarcacoes(ArrayList<Marcacao> listaMarcacoes) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("marcacoes.obj"))) {
            oos.writeObject(listaMarcacoes);
            System.out.println("Marcações guardadas: " + listaMarcacoes.size());
        } catch (IOException e) {
            System.out.println("Erro ao guardar o ficheiro de marcações: " + e.getMessage());
        }
    }
}