public class DataTypes {
    public static void main(String[] args) {
        String s1 = 3 + 3 + "Apple";
        String s2 = "Apple" + 3 + 3 ;
        String s3 = null;

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3+"*****");

        char c1 = 'A';
        System.out.println(c1);
        System.out.println(c1+1);


        final int idNumber = 123321;
        int idNumber2 = 456654;
        System.out.println(idNumber);
        System.out.println(idNumber+1);


        System.out.println(idNumber2);
        idNumber2++;
        System.out.println(idNumber2);

        float myFloatNum = 5.99f;
        System.out.println(myFloatNum);

        var a = 3;
        var b= "4";
        var c = Integer.parseInt(b)+1;
        System.out.println(a);
        System.out.println(b);

        System.out.println(a+b);
        System.out.println(b+a);

        System.out.println(c);

        System.out.println(c+a);
        System.out.println(a+c);

        System.out.println(c+b);
        System.out.println(b+c);



        //Widening Casting: küçükten büyüğe : byte-short-char-ınt-long-double-float
        short sh1 = 3;
        double db1 = sh1;
        System.out.println(db1);

        //Narrowing Casting : tam tersi manuel yapman lazım
        double db2 =4.92;
        int i1 = (int) db2;
        System.out.println(i1);

        int x = 5;       
        x = x << 3; // 5 * 2^3 = 40
        System.out.println(x);


        int x2 = 5;       
        x2 = x2 >> 3;  // 5 / 2^3 = 0 integer bölümüne göre
        System.out.println(x2);
    }
}
