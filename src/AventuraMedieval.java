import java.util.Random;
import java.util.Scanner;

    public class AventuraMedieval {

        static Scanner entrada = new Scanner(System.in);
        static Random random = new Random();

        public static void main(String[] args) {

            String nome;
            int vida = 100;
            int ataque = 40;
            int moedas = 500;
            int experiencia = 0;
            int nivel = 1;
            int monstrosDerrotados = 0;
            int opcao;

            int[] historico = new int[5];
            int quantidadeHistorico = 0;

            boolean temArma = false;

            System.out.print("Digite o nome do personagem: ");
            nome = entrada.nextLine();

            do {

                opcao = exibirMenu(nome, vida, ataque, moedas, nivel);

                switch (opcao) {

                    case 1:
                        mostrarPersonagem(nome, vida, ataque, moedas,
                                experiencia, nivel, monstrosDerrotados);
                        break;

                    case 2:

                        if (moedas < 100) {
                            System.out.println("Moedas insuficientes!");
                        } else if (ataque >= 100) {
                            System.out.println("Ataque ja esta no maximo!");
                        } else {

                            moedas = moedas - 100;

                            int sorteio = random.nextInt(10) + 1;

                            System.out.println("Treinamento custa 100 moedas.");
                            System.out.println("Sorteio: " + sorteio);

                            ataque = treinar(ataque, sorteio);

                            if (sorteio >= 5) {
                                System.out.println("Treinamento concluido!");
                            } else {
                                System.out.println("Treinamento falhou!");
                            }

                            System.out.println("Ataque atual: " + ataque);
                            System.out.println("Moedas: " + moedas);
                        }

                        break;

                    case 3:

                        if (vida <= 0) {
                            System.out.println("Voce nao pode lutar sem vida!");
                            break;
                        }

                        int vidaMonstro = random.nextInt(50) + 30;
                        int ataqueMonstro = random.nextInt(15) + 10;

                        int sorte = random.nextInt(11);

                        int desempenho = calcularDesempenho(
                                ataque, sorte, temArma);

                        System.out.println("Um monstro apareceu!");
                        System.out.println("Vida do monstro: " + vidaMonstro);
                        System.out.println("Ataque do monstro: " + ataqueMonstro);

                        System.out.println("Seu desempenho: " + desempenho);

                        int dano = calcularDano(desempenho);

                        vidaMonstro = vidaMonstro - dano;

                        System.out.println("Voce causou " + dano + " de dano!");

                        if (vidaMonstro <= 0) {

                            System.out.println("Voce derrotou o monstro!");

                            int premio = calcularPremio(desempenho);

                            moedas = moedas + premio;
                            experiencia = experiencia + 50;
                            monstrosDerrotados++;

                            System.out.println("Ganhou 50 de experiencia!");
                            System.out.println("Ganhou " + premio + " moedas!");

                            if (quantidadeHistorico < 5) {
                                historico[quantidadeHistorico] = dano;
                                quantidadeHistorico++;
                            } else {

                                for (int i = 0; i < 4; i++) {
                                    historico[i] = historico[i + 1];
                                }

                                historico[4] = dano;
                            }

                        } else {

                            System.out.println("O monstro ainda esta vivo!");

                            vida = vida - ataqueMonstro;

                            System.out.println("Voce recebeu " +
                                    ataqueMonstro + " de dano!");

                            if (vida < 0) {
                                vida = 0;
                            }
                        }

                        if (experiencia >= 100) {
                            experiencia = experiencia - 100;
                            nivel++;
                            ataque = ataque + 10;

                            System.out.println("PARABENS! Voce subiu de nivel!");
                            System.out.println("Nivel atual: " + nivel);
                            System.out.println("Ataque aumentado em 10!");
                        }

                        System.out.println("Vida atual: " + vida);
                        break;

                    case 4:

                        System.out.println("===== RESULTADOS =====");
                        System.out.println("Monstros derrotados: " +
                                monstrosDerrotados);
                        System.out.println("Experiencia: " + experiencia);
                        System.out.println("Nivel: " + nivel);
                        System.out.println("Moedas: " + moedas);

                        System.out.println("Historico dos ultimos ataques:");

                        for (int i = 0; i < quantidadeHistorico; i++) {
                            System.out.println("Ataque " + (i + 1) +
                                    ": " + historico[i] + " de dano");
                        }

                        break;

                    case 5:

                        if (temArma) {
                            System.out.println("Voce ja possui uma arma!");
                        } else if (moedas >= 200) {

                            moedas = moedas - 200;
                            temArma = true;

                            System.out.println("Arma comprada!");
                            System.out.println("Seu ataque recebera bonus de 20.");
                        } else {
                            System.out.println("Moedas insuficientes!");
                        }

                        break;

                    case 0:
                        System.out.println("Saindo da aventura...");
                        break;

                    default:
                        System.out.println("Opcao invalida!");
                }

            } while (opcao != 0);

            entrada.close();
        }

        public static int exibirMenu(String nome, int vida,
                                     int ataque, int moedas, int nivel) {

            System.out.println("\n===== AVENTURA MEDIEVAL =====");
            System.out.println("Personagem: " + nome);
            System.out.println("Vida: " + vida + " | Ataque: " + ataque);
            System.out.println("Moedas: " + moedas + " | Nivel: " + nivel);

            System.out.println("1 - Ver personagem");
            System.out.println("2 - Treinar");
            System.out.println("3 - Enfrentar monstro");
            System.out.println("4 - Ver resultados");
            System.out.println("5 - Comprar equipamento");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");
            return entrada.nextInt();
        }

        public static void mostrarPersonagem(String nome, int vida,
                                             int ataque, int moedas,
                                             int experiencia, int nivel,
                                             int monstrosDerrotados) {

            System.out.println("\n===== PERSONAGEM =====");
            System.out.println("Nome: " + nome);
            System.out.println("Vida: " + vida);
            System.out.println("Ataque: " + ataque);
            System.out.println("Moedas: " + moedas);
            System.out.println("Experiencia: " + experiencia);
            System.out.println("Nivel: " + nivel);
            System.out.println("Monstros derrotados: " + monstrosDerrotados);
        }

        public static int treinar(int ataque, int sorteio) {

            if (sorteio >= 5) {
                ataque = ataque + 10;
            }

            if (ataque > 100) {
                ataque = 100;
            }

            return ataque;
        }

        public static int calcularDesempenho(int ataque,
                                             int sorte, boolean temArma) {

            int bonus = 0;

            if (temArma) {
                bonus = 20;
            }

            return ataque + sorte + bonus;
        }

        public static int calcularDano(int desempenho) {

            if (desempenho >= 90) {
                return 80;
            } else if (desempenho >= 70) {
                return 60;
            } else if (desempenho >= 50) {
                return 40;
            } else {
                return 20;
            }
        }

        public static int calcularPremio(int desempenho) {

            if (desempenho >= 90) {
                return 300;
            } else if (desempenho >= 70) {
                return 200;
            } else if (desempenho >= 50) {
                return 150;
            } else {
                return 100;
            }
        }
    }

