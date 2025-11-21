public class Pen {
    public static void main(String [] args){
    PenClass p1 = new PenClass();
    p1.changeColor("blue");
    p1.changeTip(5);
        System.out.println(p1.color);
        System.out.println(p1.Tip);

    }
}

class PenClass{

    String color;
    int Tip;

    void changeColor(String newColor){
        color = newColor;
    }

    void changeTip(int newTip){
        Tip = newTip;
    }
}

