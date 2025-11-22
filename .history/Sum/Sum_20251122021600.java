public class Sum{
    public static void main(String [] args){
        Calc n = new Calc();
        n.addNum(10,20);
         n.addNum(1,20);
        System.out.println(n.c);
                System.out.println(n.c);
    }
}

class Calc{
    int a;
    int b;
    int c;

    int addNum(int a, int b){
        c = a+b;
        return c;
    }
}
