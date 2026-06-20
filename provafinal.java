// ALUNO : GUILHERME SILVA MARQUES
void main() {
    int limite = 20;
    String[] nomes = new String[limite];
    double[] medias = new double[limite];
    int totalCadastrados = 0;
    
    int opcao = 0;
    while (opcao != 4) {
        System.out.println("\n=== MENU PRINCIPAL: GESTÃO DE TURMA ===");
        System.out.println("1 - Cadastrar Alunos e Médias");
        System.out.println("2 - Exibir Lista de Alunos e Notas");
        System.out.println("3 - Buscar Aluno");
        System.out.println("4 - Sair");
        System.out.print("Escolha uma opção: ");
        
        opcao = Integer.parseInt(IO.readln()); 

        // cadastro
        if (opcao == 1) {
            System.out.print("Quantos alunos deseja cadastrar agora? ");
            int qtd = Integer.parseInt(IO.readln());

            if (qtd <= 0 || (totalCadastrados + qtd) > limite) {
                System.out.println("você não pode ultrapassar o limite de 20 alunos!");
            } else {
                int inicioCadastro = totalCadastrados;
                totalCadastrados = totalCadastrados + qtd;

                for (int i = inicioCadastro; i < totalCadastrados; i++) {
                    System.out.println("\n--- Cadastro do " + (i + 1) + "º Aluno ---");
                    int nomeValido = 0;
                    while (nomeValido == 0) {
                        System.out.print("Nome: ");
                        String nomeTemp = IO.readln();

                        int duplicado = 0;
                        for (int j = 0; j < i; j++) {
                            if (nomeTemp.equalsIgnoreCase(nomes[j])) {
                                duplicado = 1;
                            }
                        }

                        if (duplicado == 1) {
                            System.out.println("você já cadastrou esse nome");
                        } else {
                            nomes[i] = nomeTemp;
                            nomeValido = 1;
                        }
                    }
                     // Média
                    int mediaValida = 0;
                    while (mediaValida == 0) {
                        System.out.print("Média final (0.0 a 10.0): ");
                        double mediaTemp = Double.parseDouble(IO.readln());

                        if (mediaTemp >= 0.0 && mediaTemp <= 10.0) {
                            medias[i] = mediaTemp;
                            mediaValida = 1;
                        } else {
                            System.out.println("você só pode digitar entre 0 e 10");
                        }
                    }
                }
                System.out.println("\n>> todos os alunos foram cadastrados <<");
            }
        } 
        
        //lista de alunos
        else if (opcao == 2) {
            if (totalCadastrados == 0) {
                System.out.println("\nvocê ainda não cadastrou ninguém");
            } else {
                System.out.println("\n=== LISTA DE ALUNOS ===");
                for (int i = 0; i < totalCadastrados; i++) {
                    String situacao;
                    if (medias[i] >= 7.0) {
                        situacao = "Aprovado";
                    } else {
                        situacao = "Reprovado";
                    }
                    System.out.println(nomes[i] + " - " + medias[i] + " - " + situacao);
                }
            }
        } 
        
        // buscar aluno
        else if (opcao == 3) {
            if (totalCadastrados == 0) {
                System.out.println("você ainda não cadastrou ninguém");
            } else {
                for (int i = 0; i < totalCadastrados - 1; i++) {
                    for (int j = 0; j < totalCadastrados - i - 1; j++) {
                        if (nomes[j].compareToIgnoreCase(nomes[j + 1]) > 0) {
                            String tempNome = nomes[j];
                            nomes[j] = nomes[j + 1];
                            nomes[j + 1] = tempNome;
                            double tempMedia = medias[j];
                            medias[j] = medias[j + 1];
                            medias[j + 1] = tempMedia;
                        }
                    }
                }

                System.out.print("Digite o nome do aluno que deseja procurar: ");
                String nomeProcurado = IO.readln();
                int inicio = 0;
                int fim = totalCadastrados - 1;
                int encontrado = 0;
                int indiceEncontrado = -1;

                while (inicio <= fim && encontrado == 0) {
                    int meio = (inicio + fim) / 2;
                    int comparacao = nomeProcurado.compareToIgnoreCase(nomes[meio]);

                    if (comparacao == 0) {
                        indiceEncontrado = meio;
                        encontrado = 1;
                    } else if (comparacao > 0) {
                        inicio = meio + 1;
                    } else {
                        fim = meio - 1;
                    }
                }
                if (encontrado == 1) {
                    String situacao;
                    if (medias[indiceEncontrado] >= 7.0) {
                        situacao = "Aprovado";
                    } else {
                        situacao = "Reprovado";
                    }
                    System.out.println("\n[ALUNO ENCONTRADO]");
                    System.out.println("Nome: " + nomes[indiceEncontrado] + " - Média: " + medias[indiceEncontrado] + " - Situação: " + situacao);
                } else {
                    System.out.println("você não digitou este nome, certifique-se de quais nomes você deu");
                }
            }
        } 
        
        else if (opcao == 4) {
            System.out.println("Sistema finalizado. Até logo!");
        } 
        
        else {
            System.out.println("Digite entre 1 a 4");
        }
    }
}