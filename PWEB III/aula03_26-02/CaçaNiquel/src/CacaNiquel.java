import java.util.Random;
import java.util.Scanner;


public class CacaNiquel {
	public static void main(String[] args) {

		 String[] simbolos = {"🍒", "🍋", "🔔", "⭐", "💎"};
		Random random = new Random();
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("--- JOGO DA VIRGINIA -----");
		
		while(true)
		{
			System.out.println("\nPressione ENTER para girar...");
			scanner.nextLine();
			
			
			String rolo1 = simbolos[random.nextInt(simbolos.length)];
			String rolo2 = simbolos[random.nextInt(simbolos.length)];
			String rolo3 = simbolos[random.nextInt(simbolos.length)];
			
			System.out.println("| " + rolo1 + " | " + rolo2 + " | " + rolo3 + " | ");
			
			if(rolo1.equals(rolo2) && rolo2.equals(rolo3))
			{
				System.out.println("TIGRINHO PAGOOOU!!!!!");
			} else if(rolo1.equals(rolo2) || rolo2.equals(rolo3) || rolo1.equals(rolo3)) {
				System.out.println("QUASSEEE JOGA DE NOVO!!!!!");
			}else
			{
				System.out.println("PERDEU DINHERIO OTARIOKKKKKKKKKKKKKKKKKKKKK");
			}
			
			System.out.println("Deseja jogar novamente? (s/n)");	
			String reposta = scanner.nextLine();
			
			if(!reposta.equalsIgnoreCase("s")) {
				break;
			}
		}
		
		scanner.close();
		System.out.println("KKKKKKOBRIGADO POR DEIXAR A WINPINK MAIS RICA ");
		
	}
}
