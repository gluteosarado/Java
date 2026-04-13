
public class Main {
	public static void main(String[] args) {
		
		// Colocar classe mamíferos
		Mamiferos mamifero = new Mamiferos();
		mamifero.especie = "Elefante";
		mamifero.idade = 10;
		mamifero.peso = 5400.0;
		mamifero.habitat = "Savana";
		
		System.out.println("=======REGISTRO DE MAMÍFERO=======");
		System.out.println("Espécie: " + mamifero.especie);
		System.out.println("Idade: " + mamifero.idade);
		System.out.println("Peso: " + mamifero.peso);
		System.out.println("Habitat: " + mamifero.habitat);
		
		// Colocar classe bovinos herdando as variáveis
		Bovinos bovino = new Bovinos();
		bovino.especie = "Vaca";
		bovino.idade = 4;
		bovino.peso = 650.0;
		bovino.habitat = "Fazenda";
		bovino.raca = "Nelores";
		bovino.finalidade = "Carne";

		
		System.out.println("\n=======REGISTRO DE BOVINO=======");
		System.out.println("Espécie: " + bovino.especie);
		System.out.println("Idade: " + bovino.idade);
		System.out.println("Peso: " + bovino.peso);
		System.out.println("Habitat: " + bovino.habitat);
		System.out.println("Raça: " + bovino.raca);
		System.out.println("Finalidade: " + bovino.finalidade);

	}

	/* (non-Java-doc)
	 * @see java.lang.Object#Object()
	 */
	public Main() {
		super();
	}

}