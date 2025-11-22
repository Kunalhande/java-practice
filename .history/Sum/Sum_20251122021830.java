public class Sum{
    public static void main(String [] args){
        Calc n = new Calc();
         int firstSum = n.addNum(10,20);
         int second = n.addNum(1,20);
        System.out.println(n.firstSum);
                System.out.println(n.second);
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
