public class Pen {
    public static void main(String [] args){
    PenClass p1 = new PenClass();
    p1.changeColor();
    p1.changeTip();
        System.out.println(p1.color);
        System.out.println(p1.Tip);

    }
}

class PenClass{

    String color;
    int Tip;

    void changeColor(){
        color = "red";
    }

    void changeTip(){
        Tip = 10;
    }
}

