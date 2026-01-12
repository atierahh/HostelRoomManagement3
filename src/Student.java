import java.io.Serializable;

public class Student implements Serializable {
    private String name;
    private String id;
    private String password;

    public Student(String name, String id, String password) {
        this.name = name;
        this.id = id;
        this.password = password;
    }

    // GETTER
    public String getName() { return name; }
    public String getId() { return id; }
    public String getPassword() { return password; }

    // SETTER
    public void setName(String name) { this.name = name; }
    public void setId(String id) { this.id = id; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return name + " (" + id + ")";
    }
}
