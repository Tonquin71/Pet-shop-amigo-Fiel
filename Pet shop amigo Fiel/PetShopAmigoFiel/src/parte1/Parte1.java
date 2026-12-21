package parte1;

import java.util.*;

public class Parte1 {

	public static void main(String[] args) {
		Conexao.conectar();
		Conexao.criarTabelas();
		Conexao.listarClientes();
		
		System.out.print("Sistema Pet Shop Amigo Fiel Iniciado Com Sucesso\n");

		Scanner scanner = new Scanner(System.in);
		String nomeCliente;
		int Opcao = -1;

		ClassAnimal[] animais = new ClassAnimal[20];

		animais[0] = new ClassAnimal("Luna", "Cachorro", "Golden Retriever", 4, 24.5);
		animais[1] = new ClassAnimal("Rex", "Cachorro", "Pastor Alemao", 6, 30.0);
		animais[2] = new ClassAnimal("Mel", "Gato", "Siames", 2, 4.2);

		System.out.println("**********************");

		System.out.print("Digite seu nome: ");
		nomeCliente = scanner.nextLine();
		System.out.print("Digite seu telefone: ");
		String telefoneCliente = scanner.nextLine();

		Cliente cliente = new Cliente(nomeCliente, telefoneCliente);
		int clienteId = Conexao.salvarCliente(nomeCliente, telefoneCliente);
		int quantidadeAnimais = 3;

		Hospedagem[] hospedagens = new Hospedagem[50];
		int quantidadeHospedagens = 0;

		servico[] servicos = new servico[50];
		int quantidadeServicos = 0;

		for (int i = 0; i < quantidadeAnimais; i++) {
			cliente.adicionarAnimal(animais[i]);
		}
		System.out.println("\nOla, " + cliente.nome + "!");
		System.out.println("Seja bem vindo ao Pet shop Amigo Fiel !");
		while (Opcao != 4) {

			System.out.print("\n ================= Menu Principal ===========");
			System.out.print("\n1 - Meus Animais");
			System.out.print("\n2 - Agendamentos de Serviços");
			System.out.print("\n3 - Area Profissional");
			System.out.print("\n4 - Sair");

			System.out.print("\nEscolha uma opcao: ");

			Opcao = Integer.parseInt(scanner.nextLine());

			switch (Opcao) {

			case 1:
				String opcaoAnimais = "-1";

				while (!opcaoAnimais.equals("0")) {
					System.out.println("\n====== MEUS ANIMAIS ========");
					System.out.println("1 - Consultar meus Animais");
					System.out.println("2 - Cadastrar meus Animais");
					System.out.println("0 - Voltar ao menu principal");
					System.out.print("Escolha uma opcao: ");
					opcaoAnimais = scanner.nextLine();

					switch (opcaoAnimais) {

					case "1":
						System.out.println("\n---- ANIMAIS CADASTRADOS ---");
						cliente.exibirAnimais();
						Conexao.listarAnimaisDoCliente(clienteId);
						break;

					case "2":
						if (quantidadeAnimais >= animais.length) {
							System.out.println("Limite de animais atingido.");
						} else {
							String nome;
							String especie;
							String raca;
							int idade;
							double peso;

							System.out.println("\n---- Cadastrar Animal ----");

							System.out.print("Nome: ");
							nome = scanner.nextLine();

							System.out.print("Especie: ");
							especie = scanner.nextLine();

							System.out.print("Raca: ");
							raca = scanner.nextLine();

							System.out.print("Idade em anos: ");
							idade = Integer.parseInt(scanner.nextLine());

							System.out.print("Peso em Kg: ");
							peso = Double.parseDouble(scanner.nextLine().replace(",", "."));

							ClassAnimal novoAnimal = new ClassAnimal(nome, especie, raca, idade, peso);
							animais[quantidadeAnimais] = novoAnimal;
							cliente.adicionarAnimal(novoAnimal);
							quantidadeAnimais++;
							Conexao.salvarAnimal(nome, especie, raca, idade, peso, clienteId);

							System.out.println("\nAnimal cadastrado com sucesso!");
						}
						break;

					case "0":
						System.out.println("Voltando ao menu principal...");
						break;

					default:
						System.out.println("Opcao invalida. Tente novamente.");
					}
				}
				break;

			case 2:
				String opcaoServico = "-1";

				while (!opcaoServico.equals("0")) {
					System.out.println("\n====== AGENDAMENTOS DE SERVICOS ======");
					System.out.println("1 - Agendar Banho");
					System.out.println("2 - Agendar Tosa");
					System.out.println("3 - Agendar Consulta Veterinaria");
					System.out.println("4 - Agendar Hospedagem");
					System.out.println("5 - Consultar Agendamentos");
					System.out.println("0 - Voltar ao menu principal");
					System.out.print("Escolha uma opcao: ");

					opcaoServico = scanner.nextLine();

					switch (opcaoServico) {

					case "1":
					case "2":
					case "3":
						String nomeAnimalServico;
						String dataServico;
						double valorServico;
						String tipoServico;

						if (opcaoServico.equals("1")) {
							tipoServico = "Banho";
						} else if (opcaoServico.equals("2")) {
							tipoServico = "Tosa";
						} else {
							tipoServico = "Consulta Veterinaria";
						}

						System.out.println("\n---- Agendar " + tipoServico + " ----");

						System.out.print("Nome do animal: ");
						nomeAnimalServico = scanner.nextLine();

						System.out.print("Data do servico: ");
						dataServico = scanner.nextLine();

						System.out.print("Valor do servico: R$ ");
						valorServico = Double.parseDouble(scanner.nextLine().replace(",", "."));

						if (quantidadeServicos >= servicos.length) {
							System.out.println("Limite de servicos atingido.");
						} else {
							servicos[quantidadeServicos] = new servico(nomeAnimalServico, tipoServico, dataServico,
									valorServico);

							quantidadeServicos++;
							Conexao.salvarServico(nomeAnimalServico, tipoServico, dataServico, valorServico, clienteId);

							System.out.println("\nServico agendado com sucesso!");
							servicos[quantidadeServicos - 1].exibirDados();
						}
						break;

					case "4":
						if (quantidadeHospedagens >= hospedagens.length) {
							System.out.println("Limite de hospedagens atingido.");
						} else {
							String nomeAnimal;
							String nomeClienteHospedagem;
							String dataInicio;
							int idade;
							int dias;

							System.out.println("\n---- Agendar Hospedagem ----");

							System.out.print("Nome do animal: ");
							nomeAnimal = scanner.nextLine();

							System.out.print("Nome do cliente: ");
							nomeClienteHospedagem = scanner.nextLine();

							System.out.print("Idade do animal: ");
							idade = Integer.parseInt(scanner.nextLine());

							System.out.print("Quantos dias ficara hospedado: ");
							dias = Integer.parseInt(scanner.nextLine());

							System.out.print("Data de inicio da hospedagem: ");
							dataInicio = scanner.nextLine();

							hospedagens[quantidadeHospedagens] = new Hospedagem(nomeAnimal, nomeClienteHospedagem,
									idade, dias, dataInicio);

							quantidadeHospedagens++;
							Conexao.salvarHospedagem(nomeAnimal, nomeClienteHospedagem, idade, dias, dataInicio, clienteId);

							System.out.println("\nHospedagem agendada com sucesso!");
						}
						break;

					case "5":
						System.out.println("\n====== AGENDAMENTOS CADASTRADOS ======");
						Conexao.listarServicosDoCliente(clienteId);
						Conexao.listarHospedagensDoCliente(clienteId);

						if (quantidadeServicos == 0 && quantidadeHospedagens == 0) {
							System.out.println("Nenhum agendamento cadastrado.");
						} else {
							for (int i = 0; i < quantidadeServicos; i++) {
								System.out.println("\n---- Servico " + (i + 1) + " ----");
								servicos[i].exibirDados();
							}

							for (int i = 0; i < quantidadeHospedagens; i++) {
								System.out.println("\n---- Hospedagem " + (i + 1) + " ----");
								hospedagens[i].exibirDados();
							}
						}
						break;

					case "0":
						System.out.println("Voltando ao menu principal...");
						break;

					default:
						System.out.println("Opcao invalida. Tente novamente.");
					}
				}
				break;

			case 3:
				String opcaoProfissional = "-1";

				while (!opcaoProfissional.equals("0")) {
					System.out.println("\n====== AREA PROFISSIONAL ======");
					System.out.println("1 - Consultar Hospedagens");
					System.out.println("2 - Consultar Agendamentos");
					System.out.println("3 - Consultar Clientes");
					System.out.println("4 - Consultar Animais Cadastrados");
					System.out.println("0 - Voltar ao menu principal");
					System.out.print("Escolha uma opcao: ");

					opcaoProfissional = scanner.nextLine();

					switch (opcaoProfissional) {

					case "1":
						String opcaoEspaco = "-1";

						while (!opcaoEspaco.equals("0")) {
							System.out.println("\n====== CONSULTAR HOSPEDAGENS ======");
							System.out.println("1 - Espaco 1 (0 a 10 anos)");
							System.out.println("2 - Espaco 2 (11 a 20 anos)");
							System.out.println("3 - Espaco 3 (21 anos ou mais)");
							System.out.println("0 - Voltar");
							System.out.print("Escolha um espaco: ");

							opcaoEspaco = scanner.nextLine();

							switch (opcaoEspaco) {

							case "1":
							case "2":
							case "3":
								int espacoEscolhido = Integer.parseInt(opcaoEspaco);
								boolean encontrou = false;

								System.out.println("\n====== ANIMAIS HOSPEDADOS ======");

								for (int i = 0; i < quantidadeHospedagens; i++) {
									if (hospedagens[i].espaco == espacoEscolhido) {
										hospedagens[i].exibirDados();
										encontrou = true;
									}
								}

								if (!encontrou) {
									System.out.println("Nenhum animal neste espaco.");
								}
								break;

							case "0":
								System.out.println("Voltando...");
								break;

							default:
								System.out.println("Opcao invalida.");
							}
						}
						break;

					case "2":
						System.out.println("\n====== AGENDAMENTOS CADASTRADOS ======");

						if (quantidadeServicos == 0 && quantidadeHospedagens == 0) {
							System.out.println("Nenhum agendamento cadastrado.");
						} else {
							for (int i = 0; i < quantidadeServicos; i++) {
								System.out.println("\n---- Servico " + (i + 1) + " ----");
								servicos[i].exibirDados();
							}

							for (int i = 0; i < quantidadeHospedagens; i++) {
								System.out.println("\n---- Hospedagem " + (i + 1) + " ----");
								hospedagens[i].exibirDados();
							}
						}
						break;

					case "3":
						System.out.println("\n====== CLIENTES CADASTRADOS ======");
						System.out.println("Nome: " + cliente.nome);
						System.out.println("Telefone: " + cliente.telefone);
						break;

					case "4":
						System.out.println("\n====== ANIMAIS CADASTRADOS ======");

						for (int i = 0; i < quantidadeAnimais; i++) {
							System.out.println("\n---- Animal " + (i + 1) + " ----");
							animais[i].exibirDados();
						}

						break;

					case "0":
						System.out.println("Voltando ao menu principal...");
						break;

					default:
						System.out.println("Opcao invalida. Tente novamente.");
					}
				}
				break;

			case 4:
				System.out.println("\nObrigado por utilizar nosso sistema!");
				System.out.println("Carregando...");
				break;

			default:
				System.out.print("\nOpcao invalida. Tente novamente.");
			}
		}
		scanner.close();
	}


}
