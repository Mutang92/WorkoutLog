import java.util.Scanner;

public class workoutlog {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		// one run = one or more sessions. each loop = one day's workout
		while (true) {
			// menu
			System.out.println("choose workout type:");
			System.out.println("1) push");
			System.out.println("2) pull");
			System.out.println("3) legs");
			System.out.println("4) quit");
			System.out.print("enter number: ");

			int choice = input.nextInt(); // reads the menu choice
			input.nextLine(); // eat leftover newline

			if (choice == 4) {
				System.out.println("good work. goodbye.");
				break;
			}

			// get week for this session
			System.out.print("what week number are you on (1-5)? ");
			int week = input.nextInt();
			input.nextLine(); // eat newline

			// pick exercises based on choice
			String[] exercises;
			if (choice == 1) {
				exercises = new String[]{"bench press", "fly", "skull crushers"};
			} else if (choice == 2) {
				exercises = new String[]{"pull ups", "rows", "curls", "deadlifts"};
			} else if (choice == 3) {
				exercises = new String[]{"squats", "deadlifts"};
			} else {
				System.out.println("invalid choice. try again.");
				continue;
			}

			// reps array matches exercise list
			int[] reps = new int[exercises.length];

			// collect reps
			for (int i = 0; i < exercises.length; i++) {
				System.out.print("enter reps for " + exercises[i] + ": ");
				reps[i] = input.nextInt();
			}
			input.nextLine(); // eat newline after last nextInt

			// apply week scaling: +1 rep per week after week 1
			for (int i = 0; i < reps.length; i++) {
				reps[i] += (week - 1);
			}

			// print summary
			String label = (choice == 1) ? "push" : (choice == 2) ? "pull" : "legs";
			System.out.println("\n" + label + " workout - week " + week);
			for (int i = 0; i < exercises.length; i++) {
				System.out.println(exercises[i] + ": " + reps[i] + " reps");
			}
			System.out.println();

			// ask to log another session
			System.out.print("log another day's workout? (y/n): ");
			String again = input.nextLine();
			if (!again.equalsIgnoreCase("y")) {
				System.out.println("cya.");
				break;
			}
			System.out.println(); // spacer before next loop
		}

		input.close();
	}
}

			