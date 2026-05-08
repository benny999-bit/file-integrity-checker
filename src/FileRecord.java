import java.util.Objects;

public class FileRecord {
	private String path;
	private String hash;

	public FileRecord(String path, String hash) {
		this.path = path;
		this.hash = hash;
	}

	public String getPath() {
		return this.path;
	}

	public String getHash() {
		return this.hash;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof FileRecord other)) {
			return false;
		}

		return this.path.equals(other.path);
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.path);
	}

}
