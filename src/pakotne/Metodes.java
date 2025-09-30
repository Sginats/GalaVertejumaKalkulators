package pakotne;

import java.util.regex.Pattern;

import javax.swing.JOptionPane;

/*/uzdevumi :
1. Programas kods jēgpilni ir izdalīts metodēs
2. Programmas kods jēgpilni ir izdalīts vismaz divās atsevišķās klasēs
3. Programmā ieviesta galvenā izvēlne un nodrošināta sekojoša funkcionalitāte: Ievadīt audzēkņus,
Ievadīt kritērijus, Ievadīt kritēriju svarus, Ievadīt vērtējumus, Labot kritēriju, Labot kritērija svaru,
Labot iegūto vērtējumu, Aprēķināt gala vērtējumu, Saglabāt rezultātus failā, Nolasīt rezultatus no
faila
4. Jāizveido visas iespējamas parbaudes ievadītajiem datiem.

*/
public class Metodes {
	public	static String ievade;
	static String virknesParbaude(String zinojums, String noklusejums) {
		String virkne;
		do {
			virkne = JOptionPane.showInputDialog(zinojums, noklusejums);
			if(virkne == null)
				return null;
		}while(!Pattern.matches("^[\\p{L} .]+$", virkne));
		return virkne;
	}
	public	static int skaitlaParbaude(String zinojums, int min, int max) {
		int skaitlis;
		while(true) {
			ievade = JOptionPane.showInputDialog(null, zinojums, 
					"Datu ievade", JOptionPane.INFORMATION_MESSAGE); 
			if(ievade == null)
				return -1;
			try {
				skaitlis = Integer.parseInt(ievade);
				if(skaitlis < min || skaitlis > max) {
					JOptionPane.showMessageDialog(null, 
					"Norādīts nederīgs intervāls", "Nekorekti dati",
					JOptionPane.WARNING_MESSAGE);
					continue;
				}
				
				return skaitlis;
			}catch(NumberFormatException e) {
				JOptionPane.showMessageDialog(null,
					"Netika ievadīts vesels skaitlis", "Nekorekti dati",
					JOptionPane.WARNING_MESSAGE);
			}
		}
	}
	public static void audzeknuIevade() {
		int studSk;
		do {
			studSk = skaitlaParbaude("Cik studentiem aprēķināsi gala vērtējumu?", 1, Integer.MAX_VALUE);
			if(studSk == -1)
				return;
		}while(studSk<1);
		String[] studenti = new String[studSk];
		
		for(int i=0; i<studenti.length; i++) {
			do {
				studenti[i] = virknesParbaude("Ievadi "+(i+1)+". studentu vārdu", "");
				if(studenti[i] == null)
					return;
			} while(!studenti[i].matches("^[\\p{L} ]+$"));
		}
}
	public static void kriterijuIevade() {
		int kritSk;
		do {
			kritSk = skaitlaParbaude("Kāds būs kritēriju skaits?", 1, Integer.MAX_VALUE);
			if(kritSk == -1)
				return;
		}while(kritSk<1);
		String[] kriteriji = new String[kritSk];
		
		for(int i=0; i<kriteriji.length; i++) {
			do {
				kriteriji[i] = virknesParbaude("Ievadi "+(i+1)+". kritēriju", "");
				if(kriteriji[i] == null)
					return;
			} while(!kriteriji[i].matches("^[\\p{L} ]+$"));
		}
	}
static void kriterijuSvaraIevade() {
	int kritSk;
	do {
		kritSk = skaitlaParbaude("Kāds būs kritēriju skaits?", 1, Integer.MAX_VALUE);
		if(kritSk == -1)
			return;
	}while(kritSk<1);
	int[] kriterijaSvars = new int[kritSk];
	int maxSvars = 100;
	
	for(int i=0; i<kriterijaSvars.length; i++) {
		do {
			kriterijaSvars[i] = skaitlaParbaude("Ievadi "+(i+1)+". kritērija svaru (max: "+maxSvars+")", 1, maxSvars);
			if(kriterijaSvars[i] == -1)
				return;
		}while(kriterijaSvars[i]<1 || kriterijaSvars[i]>maxSvars);
		maxSvars -= kriterijaSvars[i];
	}
}
static void vertejumuIevade() {
	int studSk;
	do {
		studSk = skaitlaParbaude("Cik studentiem aprēķināsi gala vērtējumu?", 1, Integer.MAX_VALUE);
		if(studSk == -1)
			return;
	}while(studSk<1);
	String[] studenti = new String[studSk];
	
	int kritSk;
	do {
		kritSk = skaitlaParbaude("Kāds būs kritēriju skaits?", 1, Integer.MAX_VALUE);
		if(kritSk == -1)
			return;
	}while(kritSk<1);
	int[][] kriterijaVertejums = new int[studSk][kritSk];
	
	for(int i=0; i<studenti.length; i++) {
		for(int j=0; j<kriterijaVertejums[i].length; j++) {
			kriterijaVertejums[i][j] = skaitlaParbaude("Ievadi "+(i+1)+". studenta "+(j+1)+". kritērija vērtējumu (0-100)", 0, 100);
			if(kriterijaVertejums[i][j] == -1)
				return;
		}
	}
}
static void kriterijaLabosana() {
	int kritSk;
	do {
		kritSk = skaitlaParbaude("Kāds būs jaunais kritēriju skaits?", 1, Integer.MAX_VALUE);
		if(kritSk == -1)
			return;
	}while(kritSk<1);
	String[] kriteriji = new String[kritSk];
	
	for(int i=0; i<kriteriji.length; i++) {
		do {
			kriteriji[i] = virknesParbaude("Ievadi "+(i+1)+". kritēriju", "");
			if(kriteriji[i] == null)
				return;
		} while(!kriteriji[i].matches("^[\\p{L} ]+$"));
	}
		
	}
static void kriterijaSvaraLabosana() {
	int kritSk;
	do {
		kritSk = skaitlaParbaude("Kāds būs jaunais kritēriju skaits?", 1, Integer.MAX_VALUE);
		if(kritSk == -1)
			return;
	}while(kritSk<1);
	int[] kriterijaSvars = new int[kritSk];
	int maxSvars = 100;
	
	for(int i=0; i<kriterijaSvars.length; i++) {
		do {
			kriterijaSvars[i] = skaitlaParbaude("Ievadi "+(i+1)+". kritērija svaru (max: "+maxSvars+")", 1, maxSvars);
			if(kriterijaSvars[i] == -1)
				return;
		}while(kriterijaSvars[i]<1 || kriterijaSvars[i]>maxSvars);
		maxSvars -= kriterijaSvars[i];
	}
  }
static void vertejumaLabosana() {
	int studSk;
	do {
		studSk = skaitlaParbaude("Cik studentiem aprēķināsi gala vērtējumu?", 1, Integer.MAX_VALUE);
		if(studSk == -1)
			return;
	}while(studSk<1);
	String[] studenti = new String[studSk];
	
	int kritSk;
	do {
		kritSk = skaitlaParbaude("Kāds būs kritēriju skaits?", 1, Integer.MAX_VALUE);
		if(kritSk == -1)
			return;
	}while(kritSk<1);
	int[][] kriterijaVertejums = new int[studSk][kritSk];
	
	for(int i=0; i<studenti.length; i++) {
		for(int j=0; j<kriterijaVertejums[i].length; j++) {
			kriterijaVertejums[i][j] = skaitlaParbaude("Ievadi "+(i+1)+". studenta "+(j+1)+". kritērija vērtējumu (0-100)", 0, 100);
			if(kriterijaVertejums[i][j] == -1)
				return;
		}
	}
}
}
