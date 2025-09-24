public class StringFuncs {
    public static void main(String[] args) {
        String myStr = "Hello World! My name is Zeynep. I am 23 years old.";

        //.charAt(n) : return the nth char in the string
        System.out.println(myStr.charAt(24));
        

        //.codePointAt(n) : return the nth char's unicode in the string
        System.out.println(myStr.codePointAt(3));


    }
}
