package _4PollingSystemThread2;
import java.util.List;
import java.util.ArrayList;

public class Design {
    private int code;
    private String name;
    private List<Long> votes;
    public Design(int code, String name) {
        this.code = code;
        this.name = name;
        this.votes = new ArrayList();
    }
    public int getCode() {
        return code;
    }
    public String getName() {
        return name;
    }
    public List<Long> getVotes() {
        return votes;
    }
}