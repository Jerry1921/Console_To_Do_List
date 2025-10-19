import java.util.Objects;

public class Task {
    private static long idCounter = 100;
    private long id;
    private String message;
    private String date;

    public Task(String message, String date){
        this.id = generateId();
        this.message = message;
        this.date = date;
    }

    private synchronized long generateId(){
        return idCounter++;
    }

    public long getId(){
        return id;
    }

    public String getMessage(){
        return message;
    }

    public String getDate(){
        return date;
    }

    public String toString(){
        return "Task ID: " + id + ", Message: " + message + ", Date: " + date;
    }

    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof Task)) return false;
        Task other = (Task) obj;
        return this.id == other.id;
    }

    public int hashCode(){
        return Objects.hash(id);
    }
}
