import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

class Personagem {
    private String nome;
    private int idade;
    private String tipo;
    private String dominio;

    public Personagem(String nome, int idade, String tipo, String dominio) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
        this.dominio = dominio;
    }

    public String getNome() {
        return nome;
    }
    public String getTipo() {
        return tipo;
    }
    public String getDominio() {
        return dominio;
    }
    public int getIdade() {
        return idade;
    }
    public String setNome(String nome) {
        this.nome = nome;
        return nome;
    }
    public int setIdade(int idade) {
        this.idade = idade;
        return idade;
    }
    public String setTipo(String tipo) {
        this.tipo = tipo;
        return tipo;
    }
    public String setDominio(String dominio) {
        this.dominio = dominio;
        return dominio;
    }

    public void atacar() {
        System.out.println(this.nome + " está atacando!");
    }
    public void defender() {
        System.out.println(this.nome + " está defendendo!");
    }
    public void usarHabilidadeEspecial() {
        System.out.println(this.nome + " está usando sua habilidade especial!");
    }

    public void mostrarInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Tipo: " + tipo);
        System.out.println("Domínio: " + dominio);
    }

}

class Guerreiro extends Personagem {
    public Guerreiro(String nome, int idade, String dominio) {
        super(nome, idade, "Guerreiro", dominio);
    }

    @Override
    public void defender() {
        System.out.println(getNome() + " bebe uma poção e restaura sua vida!");
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println(getNome() + " está usando um ataque poderoso com sua espada!");
    }
}

class Mago extends Personagem {
    public Mago(String nome, int idade, String dominio) {
        super(nome, idade, "Mago", dominio);
    }

    @Override
    public void defender() {
        System.out.println(getNome() + " invoca um feitiço e regenera sua vida!");
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println(getNome() + " está lançando um feitiço mágico!");
    }
}

class Arqueiro extends Personagem {
    public Arqueiro(String nome, int idade, String dominio) {
        super(nome, idade, "Arqueiro", dominio);
    }

    @Override
    public void defender() {
        System.out.println(getNome() + " se esquiva agilmente e recupera sua vida!");
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println(getNome() + " está disparando uma flecha certeira!");
    }
}

class Berserk extends Personagem {
    public Berserk(String nome, int idade, String dominio) {
        super(nome, idade, "Guerreiro", dominio);
    }

    @Override
    public void defender() {
        System.out.println(getNome() + " entra em fúria e recupera sua vida!");
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println(getNome() + " está preparando um ataque com Clava!");
    }
}

class MagoNegro extends Personagem {
    public MagoNegro(String nome, int idade, String dominio) {
        super(nome, idade, "Mago", dominio);
    }

    @Override
    public void defender() {
        System.out.println(getNome() + " absorve energia sombria e restaura sua vida!");
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println(getNome() + " está conjurando uma maldição sombria!");
    }
}

public class Main {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_BLUE = "\u001B[34m";

    static void acao() {
        System.out.println("Escolha sua ação:");
        System.out.println(ANSI_RED + "1 - Atacar" + ANSI_RED);
        System.out.println(ANSI_GREEN + "2 - Defender" + ANSI_GREEN);
        System.out.println(ANSI_BLUE + "3 - Usar Habilidade Especial" + ANSI_BLUE);
        System.out.print(ANSI_RESET + "Escolha uma opção: " + ANSI_RESET);
    };
    static void timeSleep(int tempo) {
        try {
            Thread.sleep(tempo);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    };

    static void quebraLinha() {
        System.out.println(" ");
    }

    public static void main(String[] args) {

        Random gerador = new Random();
        Scanner scanner = new Scanner(System.in);
        List<Personagem> personagens = new ArrayList<>();
        Personagem guerreiro = new Guerreiro("Aragorn", 87, "Terra");
        Personagem mago = new Mago("Gandalf", 1029, "Fogo");
        Personagem arqueiro = new Arqueiro("Legolas", 31, "Ar");
        Personagem berserk = new Berserk("Conan", 30, "Terra");
        Personagem magoNegro = new MagoNegro("Saruman", 1000, "Trevas");

        personagens.add(guerreiro);
        personagens.add(mago);
        personagens.add(arqueiro);
        personagens.add(berserk);
        personagens.add(magoNegro);

        quebraLinha();
        System.out.println("----------------------------------------------");
        System.out.println("||||||||||Bem-vindos ao RPG em Java!||||||||||");
        System.out.println("----------------------------------------------");
        quebraLinha();

        int escolhaMenu = 0;
        do {
            System.out.println("Menu Principal:");
            System.out.println("1 - Selecionar Personagem");
            System.out.println("2 - Criar Personagem");
            System.out.println("3 - Sair");
            escolhaMenu = scanner.nextInt();
            switch (escolhaMenu) {
                case 1:
                    System.out.println("Iniciando o jogo...");
                    break;
                case 2:
                    System.out.print("Digite o nome do personagem: ");
                    String nome = scanner.next();
                    System.out.print("Digite a idade do personagem: ");
                    int idade = scanner.nextInt();
                    System.out.print("Digite o tipo do personagem (Guerreiro, Mago, Arqueiro): ");
                    String tipo = scanner.next();
                    System.out.print("Digite o domínio do personagem: ");
                    String dominio = scanner.next();

                    Personagem novoPersonagem;
                    switch (tipo.toLowerCase()) {
                        case "guerreiro":
                            novoPersonagem = new Guerreiro(nome, idade, dominio);
                            break;
                        case "mago":
                            novoPersonagem = new Mago(nome, idade, dominio);
                            break;
                        case "arqueiro":
                            novoPersonagem = new Arqueiro(nome, idade, dominio);
                            break;
                        default:
                            System.out.println("Tipo inválido! Personagem não criado.");
                            return;
                    }

                    personagens.add(novoPersonagem);

                    System.out.println("Personagem criado com sucesso!");
                    quebraLinha();
                    break;
                case 3:
                    System.out.println("Saindo do jogo. Até a próxima!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (escolhaMenu != 1);

        timeSleep(2000);
        System.out.println(ANSI_BLUE + "Selecione seu personagem" + ANSI_BLUE);
        for (int i = 0; i < personagens.size(); i++) {
            Personagem p = personagens.get(i);
            System.out.println((i + 1) + ". " + p.getNome() + " - " + p.getTipo() + " do domínio " + p.getDominio());
        }
        System.out.print("Escolha uma opção: ");
        int opcao = scanner.nextInt();
        int escolha = opcao - 1;

        System.out.println("Você escolheu " + personagens.get(escolha).getNome() + " o " + personagens.get(escolha).getTipo());

        timeSleep(2000);

        int inimigo;
        do {
            System.out.println(ANSI_RED + "Escolhendo um inimigo..." + ANSI_RED);
            timeSleep(2000);
        } while (escolha == (inimigo = gerador.nextInt(5)));
        quebraLinha();
        System.out.println("Seu inimigo é " + personagens.get(inimigo).getNome() + " o " + personagens.get(inimigo).getTipo());

        quebraLinha();
        System.out.println(ANSI_RESET + "-- Início do Combate  --" + ANSI_RESET);
        quebraLinha();
        timeSleep(2000);

        System.out.println("-- " + personagens.get(escolha).getNome() + " VS " + personagens.get(inimigo).getNome() + " --");
        quebraLinha();
        System.out.println("Detalhes do Combate:");
        quebraLinha();
        System.out.println(ANSI_BLUE);
        personagens.get(escolha).mostrarInfo();
        quebraLinha();
        System.out.println("  VS  ");
        System.out.println(ANSI_RED);
        personagens.get(inimigo).mostrarInfo();
        quebraLinha();
        timeSleep(3000);

        System.out.println(ANSI_RESET + "Cara ou coroa para ver quem ataca primeiro..." + ANSI_RESET);
        System.out.println("1 - Cara");
        System.out.println("2 - Coroa");
        System.out.print("Escolha uma opção: ");
        int escolhaMoeda = 0;
        while (escolhaMoeda != 1 && escolhaMoeda != 2) {
            escolhaMoeda = scanner.nextInt();
            if (escolhaMoeda != 1 && escolhaMoeda != 2) {
                System.out.print("Opção inválida. Escolha 1 para Cara ou 2 para Coroa: ");
            }
        }


        int moeda = gerador.nextInt(2) + 1;
        System.out.println("Lançando a moeda...");
        timeSleep(2000);
        if (moeda == 1) {
            System.out.println("Deu Cara!");
        } else {
            System.out.println("Deu Coroa!");
        }
        quebraLinha();
        timeSleep(2000);
        if (moeda == escolhaMoeda) {
            System.out.println(ANSI_BLUE + personagens.get(escolha).getNome() + "(Você)" + " joga primeiro!" + ANSI_BLUE);
        } else {
            System.out.println(ANSI_RED + personagens.get(inimigo).getNome() + " joga primeiro!" + ANSI_RED);
        }
        quebraLinha();

        int VidaPersonagem = 100;
        int VidaInimigo = 100;

        System.out.println(ANSI_BLUE + personagens.get(escolha).getNome() + " Vida: " + VidaPersonagem + ANSI_BLUE);
        System.out.println(ANSI_RED + personagens.get(inimigo).getNome() + " Vida: " + VidaInimigo + ANSI_RED);
        System.out.println(ANSI_RESET);
        quebraLinha();
        timeSleep(2000);

        int habJogCooldown = 0;
        int habIniCooldown = 0;

        while (VidaPersonagem > 0 && VidaInimigo > 0) {
            int acaoJogador;
            if (moeda == escolhaMoeda) {
                if (VidaPersonagem <= 0 || VidaInimigo <= 0) {
                    // teste vida
                    if (VidaPersonagem <= 0 && VidaInimigo <= 0) {
                        System.out.println(ANSI_GREEN + "Empate! Ambos os personagens caíram." + ANSI_GREEN);
                        break;
                    }
                    if (VidaPersonagem <= 0) {
                        System.out.println(ANSI_RED + "Você foi derrotado por " + personagens.get(inimigo).getNome() + "!" + ANSI_RED);
                        break;
                    }
                    if (VidaInimigo <= 0) {
                        System.out.println(ANSI_BLUE + "Parabéns! Você derrotou " + personagens.get(inimigo).getNome() + "!" + ANSI_BLUE);
                        break;
                    }
                    break;
                }
                acao();
                acaoJogador = scanner.nextInt();
                System.out.println("Você escolheu a ação: " + acaoJogador
                );
                switch (acaoJogador) {
                    case 1:
                        try {
                            personagens.get(escolha).atacar();
                            int chanceCritico = gerador.nextInt(100);
                            if (chanceCritico < 50) {
                                VidaInimigo -= 20;
                            } else {
                                System.out.println(ANSI_RED + "Ataque crítico!" + ANSI_RED);
                                VidaInimigo -= 40;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao atacar: " + e.getMessage());
                        }
                    case 2:
                        try {
                            personagens.get(escolha).defender();
                            VidaPersonagem += 10;
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao defender: " + e.getMessage());
                        }
                    case 3:
                        try {
                            if (habJogCooldown > 0) {
                                System.out.println("Habilidade especial em cooldown! Perdeu a vez.");
                            } else {
                                personagens.get(escolha).usarHabilidadeEspecial();
                                int chanceCritico = gerador.nextInt(100);
                                if (chanceCritico < 50) {
                                    VidaInimigo -= 30;
                                } else {
                                    System.out.println(ANSI_RED + "Ataque crítico!" + ANSI_RED);
                                    VidaInimigo -= 60;
                                }
                                habJogCooldown = 2;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao usar habilidade especial: " + e.getMessage());
                        }
                    default:
                        System.out.println("Ação inválida! Perdeu a vez.");
                    }
                moeda = 4;
            } else {
                if (moeda == escolhaMoeda ) {
                    break;
                }
                if (VidaPersonagem <= 0 || VidaInimigo <= 0) {
                    // teste vida
                    if (VidaPersonagem <= 0 && VidaInimigo <= 0) {
                        System.out.println(ANSI_GREEN + "Empate! Ambos os personagens caíram." + ANSI_GREEN);
                        break;
                    }
                    if (VidaPersonagem <= 0) {
                        System.out.println(ANSI_RED + "Você foi derrotado por " + personagens.get(inimigo).getNome() + "!" + ANSI_RED);
                        break;
                    }
                    if (VidaInimigo <= 0) {
                        System.out.println(ANSI_BLUE + "Parabéns! Você derrotou " + personagens.get(inimigo).getNome() + "!" + ANSI_BLUE);
                        break;
                    }
                    break;
                }
                int acaoInimigo = gerador.nextInt(3) + 1;
                System.out.println(personagens.get(inimigo).getNome() +" escolheu a ação: " + acaoInimigo);
                switch (acaoInimigo) {
                    case 1:
                        try {
                            personagens.get(inimigo).atacar();
                            int chanceCritico = gerador.nextInt(100);
                            if (chanceCritico < 50) {
                                VidaPersonagem -= 20;
                            } else {
                                System.out.println(ANSI_RED + "Ataque crítico!" + ANSI_RED);
                                VidaPersonagem -= 40;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao atacar: " + e.getMessage());
                        }
                    case 2:
                        try {
                            personagens.get(inimigo).defender();
                            VidaInimigo += 10;
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao defender: " + e.getMessage());
                        }
                    case 3:
                        try {
                            if (habIniCooldown > 0) {
                                System.out.println("Habilidade especial em cooldown! Perdeu a vez.");
                            } else {
                                personagens.get(inimigo).usarHabilidadeEspecial();
                                int chanceCritico = gerador.nextInt(100);
                                if (chanceCritico < 50) {
                                    VidaPersonagem -= 30;
                                } else {
                                    System.out.println(ANSI_RED + "Ataque crítico!" + ANSI_RED);
                                    VidaPersonagem -= 60;
                                }
                                habIniCooldown = 2;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao usar habilidade especial: " + e.getMessage());
                        }
                }
                moeda = 3;
            }
            quebraLinha();
            System.out.println(ANSI_BLUE + personagens.get(escolha).getNome() + " Vida: " + VidaPersonagem + ANSI_BLUE);
            System.out.println(ANSI_RED + personagens.get(inimigo).getNome() + " Vida: " + VidaInimigo + ANSI_RED);
            System.out.println(ANSI_RESET);
            quebraLinha();
            timeSleep(2000);

            if (moeda == 3) {
                if (VidaPersonagem <= 0 || VidaInimigo <= 0) {
                    // teste vida
                    if (VidaPersonagem <= 0 && VidaInimigo <= 0) {
                        System.out.println(ANSI_GREEN + "Empate! Ambos os personagens caíram." + ANSI_GREEN);
                        break;
                    }
                    if (VidaPersonagem <= 0) {
                        System.out.println(ANSI_RED + "Você foi derrotado por " + personagens.get(inimigo).getNome() + "!" + ANSI_RED);
                        break;
                    }
                    if (VidaInimigo <= 0) {
                        System.out.println(ANSI_BLUE + "Parabéns! Você derrotou " + personagens.get(inimigo).getNome() + "!" + ANSI_BLUE);
                        break;
                    }
                    break;
                }
                acao();
                acaoJogador = scanner.nextInt();
                if (habJogCooldown > 0) {
                    System.out.println("Habilidade especial em cooldown: " + habJogCooldown + " turnos restantes.");
                }
                System.out.println("Você escolheu a ação: " + acaoJogador
                );
                switch (acaoJogador) {
                    case 1:
                        try {
                            personagens.get(escolha).atacar();
                            int chanceCritico = gerador.nextInt(100);
                            if (chanceCritico < 50) {
                                VidaInimigo -= 20;
                            } else {
                                System.out.println(ANSI_RED + "Ataque crítico!" + ANSI_RED);
                                VidaInimigo -= 40;
                            }
                        } catch (Exception e) {
                            System.out.println("Erro ao atacar: " + e.getMessage());
                        }

                        break;
                    case 2:
                        try {
                            personagens.get(escolha).defender();
                            VidaPersonagem += 10;
                        } catch (Exception e) {
                            System.out.println("Erro ao defender: " + e.getMessage());
                        }
                        break;
                    case 3:
                        try {
                            if (habJogCooldown > 0) {
                                System.out.println("Habilidade especial em cooldown! Perdeu a vez.");
                            } else {
                                personagens.get(escolha).usarHabilidadeEspecial();
                                int chanceCritico = gerador.nextInt(100);
                                if (chanceCritico < 50) {
                                    VidaInimigo -= 30;
                                } else {
                                    System.out.println(ANSI_RED + "Ataque crítico!" + ANSI_RED);
                                    VidaInimigo -= 60;
                                }
                                habJogCooldown = 2;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao usar habilidade especial: " + e.getMessage());
                        }
                        break;
                    default:
                        System.out.println("Ação inválida! Perdeu a vez.");
                        moeda = 4;
                        quebraLinha();
                        System.out.println(personagens.get(escolha).getNome() + " Vida: " + VidaPersonagem);
                        System.out.println(personagens.get(inimigo).getNome() + " Vida: " + VidaInimigo);
                        quebraLinha();
                        timeSleep(2000);
            }
            } else if (moeda == 4) {
                // teste vida
                if (VidaPersonagem <= 0 || VidaInimigo <= 0) {
                    if (VidaPersonagem <= 0 && VidaInimigo <= 0) {
                        System.out.println(ANSI_GREEN + "Empate! Ambos os personagens caíram." + ANSI_GREEN);
                        break;
                    }
                    if (VidaPersonagem <= 0) {
                        System.out.println(ANSI_RED + "Você foi derrotado por " + personagens.get(inimigo).getNome() + "!" + ANSI_RED);
                        break;
                    }
                    if (VidaInimigo <= 0) {
                        System.out.println(ANSI_BLUE + "Parabéns! Você derrotou " + personagens.get(inimigo).getNome() + "!" + ANSI_BLUE);
                        break;
                    }
                    break;
                }
                int acaoInimigo = gerador.nextInt(3) + 1;
                if (VidaPersonagem == 30 || VidaPersonagem == 20 || VidaPersonagem == 10) {
                    acaoInimigo = 3;
                }
                if (VidaInimigo <= 40) {
                    acaoInimigo = 2;
                }
                System.out.println("Inimigo escolheu a ação: " + acaoInimigo);
                switch (acaoInimigo) {
                    case 1:
                        try {
                            personagens.get(inimigo).atacar();
                            int chanceCritico = gerador.nextInt(100);
                            if (chanceCritico < 50) {
                                VidaPersonagem -= 20;
                            } else {
                                System.out.println(ANSI_RED + "Ataque crítico!" + ANSI_RED);
                                VidaPersonagem -= 40;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao atacar: " + e.getMessage());
                        }
                    case 2:
                        try {
                            personagens.get(inimigo).defender();
                            VidaInimigo += 10;
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao defender: " + e.getMessage());
                        }
                    case 3:
                        try {
                            if (habIniCooldown > 0) {
                                System.out.println("Habilidade especial em cooldown! Perdeu a vez.");
                            } else {
                                personagens.get(inimigo).usarHabilidadeEspecial();
                                int chanceCritico = gerador.nextInt(100);
                                if (chanceCritico < 50) {
                                    VidaPersonagem -= 30;
                                } else {
                                    System.out.println(ANSI_RED + "Ataque crítico!" + ANSI_RED);
                                    VidaPersonagem -= 60;
                                }
                                habIniCooldown = 2;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Erro ao usar habilidade especial: " + e.getMessage());
                        }
                        quebraLinha();
                        System.out.println(personagens.get(escolha).getNome() + " Vida: " + VidaPersonagem);
                        System.out.println(personagens.get(inimigo).getNome() + " Vida: " + VidaInimigo);
                        quebraLinha();
                        timeSleep(2000);
                }
            }
            if (habJogCooldown > 0) habJogCooldown--;
            if (habIniCooldown > 0) habIniCooldown--;

            timeSleep(2000);
            if (VidaPersonagem <= 0 && VidaInimigo <= 0) {
                System.out.println(ANSI_GREEN + "Empate! Ambos os personagens caíram." + ANSI_GREEN);
                break;
            }
            if (VidaPersonagem <= 0) {
                System.out.println(ANSI_RED + "Você foi derrotado por " + personagens.get(inimigo).getNome() + "!" + ANSI_RED);
                break;
            }
            if (VidaInimigo <= 0) {
                System.out.println(ANSI_BLUE + "Parabéns! Você derrotou " + personagens.get(inimigo).getNome() + "!" + ANSI_BLUE);
                break;
            }
            quebraLinha();
            System.out.println(personagens.get(escolha).getNome() + " Vida: " + VidaPersonagem);
            System.out.println(personagens.get(inimigo).getNome() + " Vida: " + VidaInimigo);
            quebraLinha();
        }


    }
}
