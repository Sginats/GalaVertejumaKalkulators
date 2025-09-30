package pakotne;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
public class Saglabat {

	public static void saglabatDatus(String[] studenti, String[] kriteriji, int[] kriterijaSvars, int[][] kriterijaVertejums, double[] semestraVertejums, String fileName) {
		try (PrintWriter writer = new PrintWriter(new File(fileName))) {
			// Saglabā audzēkņu vārdus un uzvārdus
			writer.println("Audzēkņi:");
			for (String students : studenti) {
				writer.println(students);
			}
			// Saglabā kritērijus
			writer.println("Kritēriji:");
			for (String kriterijs : kriteriji) {
				writer.println(kriterijs);
			}
			// Saglabā kritēriju svarus
			writer.println("Kritēriju svari:");
			for (int svars : kriterijaSvars) {
				writer.println(svars);
			}
			// Saglabā vērtējumus
			writer.println("Vērtējumi:");
			for (int i = 0; i < kriterijaVertejums.length; i++) {
				for (int j = 0; j < kriterijaVertejums[i].length; j++) {
					writer.print(kriterijaVertejums[i][j] + " ");
				}
				writer.println();
			}
			// Saglabā gala vērtējumus
			writer.println("Gala vērtējumi:");
			for (double galaVertejums : semestraVertejums) {
				writer.println(galaVertejums);
			}
			System.out.println("Dati saglabāti failā: " + fileName);
		} catch (FileNotFoundException e) {
			System.out.println("Kļūda saglabājot datus: " + e.getMessage());
		}
	}
}
