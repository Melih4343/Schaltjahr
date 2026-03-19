import java.util.Scanner;

public class schaltjahr {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		int Schaltjahr;

		System.out.println("Geben sie Schaltjahr an");

		Schaltjahr = scanner.nextInt();

		Schaltjahr(Schaltjahr);

	}

	public static void Schaltjahr(int jahr) {

		if (jahr % 4 == 0 || jahr % 400 == 0 && jahr % 100 != 0) {
			System.out.println("Es ist ein schaltjahr");
		} else {
			System.out.println("Es ist kein schaltjahr");
		}

	}
}
