import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class IntegritySystem {
	private HashGenerator hash;
	private Path path;
	private HashMap<String, FileRecord> fileRecords;

	public IntegritySystem(Path path) throws IOException {
		this.fileRecords = new HashMap<>();
		this.hash = new HashGenerator();
		this.path = path;
		File file = this.path.toFile();
		if (file.createNewFile()) {
			this.fileRecords.clear();
		} else {
			List<String> lines = Files.readAllLines(path);
			for (String line : lines) {
				int index = line.indexOf("|");
				if (index == -1) {
					continue;
				}
				String currentPath = line.substring(0, index);
				String currentHash = line.substring(index + 1, line.length());
				if ((!currentPath.isBlank()) && (!currentHash.isBlank())) {
					FileRecord fileRecord = new FileRecord(currentPath, currentHash);
					this.fileRecords.put(currentPath, fileRecord);
				}
			}
		}

	}

	public boolean addFile(String currentPath) throws NoSuchAlgorithmException, IOException {
		File file = new File(currentPath);
		if (file.exists() && !this.fileRecords.containsKey(currentPath)) {
			String hash = this.hash.generateHash(currentPath);
			FileRecord fileRecord = new FileRecord(currentPath, hash);
			this.fileRecords.put(currentPath, fileRecord);
			saveDatabase();
			return true;
		}
		return false;
	}

	public boolean removeFile(String currentPath) throws IOException {
		if (this.fileRecords.containsKey(currentPath)) {
			this.fileRecords.remove(currentPath);
			saveDatabase();
			return true;
		}
		return false;
	}

	public void saveDatabase() throws IOException {
		List<String> lines = new ArrayList<>();
		for (FileRecord value : this.fileRecords.values()) {
			String filePath = value.getPath();
			String fileHash = value.getHash();
			lines.add(filePath + "|" + fileHash);
		}
		Files.write(this.path, lines);

	}

	public String checkFile(String currentPath) throws NoSuchAlgorithmException, IOException {
		File file = new File(currentPath);
		if (file.exists()) {
			if (this.fileRecords.containsKey(currentPath)) {
				String hash = this.hash.generateHash(currentPath);
				if (this.fileRecords.get(currentPath).getHash().equals(hash)) {
					return "File is being tracked in the system and has not been modified.";
				}
				return "File is being tracked in the system and has been modified.";
			}
			return "File is not being tracked in the system.";
		}
		return "File is missing in the computer.";
	}

	public FileRecord findFile(String currentPath) {
		return this.fileRecords.get(currentPath);
	}

}
