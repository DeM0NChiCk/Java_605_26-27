import static main.ExampleStatic.*;

public class Example2 {
    public static void main(String[] args) {
        ExampleStatis.main(args);

        main.ExampleStatic.main(args);
        add(1,2);

        ExampleStatis.add(1,3);
    }
}
