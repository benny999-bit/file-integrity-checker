import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class MainProgram {
	private IntegritySystem system;

	public MainProgram() {

	}

	public static void main(String[] args) throws IOException, NoSuchAlgorithmException {
		MainProgram main = new MainProgram();
		main.start();
	}

	public void start() throws IOException, NoSuchAlgorithmException {
		Scanner scanner = new Scanner(System.in);
		String mode = "MAIN";

		while (true) {
			if (mode.equals("MAIN")) {
				System.out.println("MAIN MENU: ");
				System.out.println("Type exit to stop.");
				System.out.println("");
				System.out.println("Enter database path all files will be saved on this path.");
				System.out.print(("Enter path here: "));
				String database = scanner.nextLine();
				if (database.equals("exit")) {
					break;
				}
				try {
					Path path = Paths.get(database);
					this.system = new IntegritySystem(path);
					mode = "SELECTION";
				} catch (InvalidPathException e) {
					System.err.println("Re-enter path check for incorrect spelling, symbols, or format.");
				}

			}

			if (mode.equals("SELECTION")) {
				System.out.println("Options: ");
				System.out.println();
				System.out.println("1. Add file ");
				System.out.println("2. Remove file");
				System.out.println("3. Check file");
				System.out.println("4. Exit");
				System.out.println();
				System.out.print("Choose an option: ");

				String input = scanner.nextLine();

				if (input.equals("1")) {
					if (handleAddFile(scanner)) {
						System.out.println("File successfully added to the system.");
					} else {
						System.out.println(
								"System was unable to add the file, would recommend checking the file in the check option.");
					}

				} else if (input.equals("2")) {
					if (handleRemoveFile(scanner)) {
						System.out.println("File successfully removed from the system.");
					} else {
						System.out.println(
								"System was unable to remove the file, would recommend checking the file in the check option.");
					}

				} else if (input.equals("3")) {
					String result = handleCheckFile(scanner);
					System.out.println(result);

				} else if (input.equals("4")) {
					System.out.println();
					System.out.println("GoodBye!");
					mode = "MAIN";
				}
			}

		}
		System.out.println();
	}

	public boolean handleAddFile(Scanner scanner) throws NoSuchAlgorithmException, IOException {
		System.out.print("Enter path here: ");
		String path = scanner.nextLine();
		return this.system.addFile(path);
	}

	public boolean handleRemoveFile(Scanner scanner) throws IOException {
		System.out.print("Enter path here: ");
		String path = scanner.nextLine();
		return this.system.removeFile(path);
	}

	public String handleCheckFile(Scanner scanner) throws NoSuchAlgorithmException, IOException {
		System.out.println("Enter path: ");
		String input = scanner.nextLine();
		return this.system.checkFile(input);
	}
}
