
import java.util.ArrayList;
class Mystack{
    private ArrayList<String> items = new ArrayList<>();

    public void push(String page){
        items.add(page);
    }

    public String pop() {
        return items.remove(items.size() - 1);
    }

    public String peek() {
        return items.get(items.size() -1 );
    }

}

public class Geeks44 {
    public static void main(String[] args) {
        Mystack history = new Mystack();
        history.push("Home");
        history.push("Courses");
        history.push("Unit 1 Notes");

        System.out.println(history.peek());
        history.pop();
        System.out.println(history.peek());
    }

}