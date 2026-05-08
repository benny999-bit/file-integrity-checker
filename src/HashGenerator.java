import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashGenerator {

	public HashGenerator() {
	}

	public String generateHash(String currentPath) throws NoSuchAlgorithmException, IOException {
		MessageDigest digest = MessageDigest.getInstance("SHA-256");
		Path path = Paths.get(currentPath);
		byte[] hash = digest.digest(Files.readAllBytes(path));
		StringBuilder result = new StringBuilder();
		for (byte b : hash) {
			String hexString = Integer.toHexString(0xff & b);
			if (hexString.length() == 1) {
				result.append("0");
			}
			result.append(hexString);
		}
		return result.toString();
	}
}
