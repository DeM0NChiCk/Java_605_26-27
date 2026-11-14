public class test {
    public static void main(String[] args) {
        String s2 = "a a a a a a a  a";
        String[] s1 = s2.split(" ");
        int res = s1.length;
        System.out.println(res);

        String s3 = """
            a a a a a a 
             wewefeqw
             wefwefwef
             weffwefwe
             ewfewfewfewf%2$s
             a
            """.formatted("HELLO", "OLLEH");

//        res < 1 ? true : false
        System.out.println(s3);
    }
}
