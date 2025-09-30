package pakotne;
/*/uzdevumi :
1. Programas kods jēgpilni ir izdalīts metodēs
2. Programmas kods jēgpilni ir izdalīts vismaz divās atsevišķās klasēs
3. Programmā ieviesta galvenā izvēlne un nodrošināta sekojoša funkcionalitāte: Ievadīt audzēkņus,
Ievadīt kritērijus, Ievadīt kritēriju svarus, Ievadīt vērtējumus, Labot kritēriju, Labot kritērija svaru,
Labot iegūto vērtējumu, Aprēķināt gala vērtējumu, Saglabāt rezultātus failā, Nolasīt rezultatus no
faila
4. Jāizveido visas iespējamas parbaudes ievadītajiem datiem.
*/
import javax.swing.JOptionPane;
public class Main {
	public static void main(String[] args) {
		do {
		int izvele = Metodes.skaitlaParbaude("Ko vēlies darīt?\n"
				+ "0 - Apturēt\n"
				+ "1 - Ievadīt audzēkņus\n"
				+ "2 - Ievadīt kritērijus\n"
				+ "3 - Ievadīt kritēriju svarus\n"
				+ "4 - Ievadīt vērtējumus\n"
				+ "5 - Labot kritēriju\n"
				+ "6 - Labot kritērija svaru\n"
				+ "7 - Labot iegūto vērtējumu\n"
				+ "8 - Aprēķināt gala vērtējumu\n"
				+ "9 - Saglabāt rezultātus failā\n"
				+ "10 - Nolasīt rezultātus no faila", 0, 10);
		if(izvele == -1 || izvele == 0) {
			JOptionPane.showMessageDialog(null, "Programma apturēta!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
			break;
		}
		switch(izvele) {
		case 1:
			Metodes.audzeknuIevade();
			break;
		case 2:
			Metodes.kriterijuIevade();
			break;
		case 3:
			Metodes.kriterijuSvaraIevade();
			break;
		case 4:
			Metodes.vertejumuIevade();
			break;
		case 5:
			Metodes.kriterijaLabosana();
			break;
		case 6:
			Metodes.kriterijaSvaraLabosana();
			break;
		case 7:
			Metodes.vertejumaLabosana();
			break;
		case 8:
			Metodes.galaVertejumaAprekins();
			break;
		case 9:
			Metodes.saglabatFaila();
			break;
		case 10:
			Metodes.nolasitNoFaila();
			break;
		}
		}while(true);
	}
}
