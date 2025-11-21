public class Pen {
    public static void main(String [] args){
        pen p1 = new pen();
        p1.ChangeColor();
        p1.ChangeTip();
        System.out.println(p1.color);
        System.out.println(p1.Tip);

    }
}

class pen{

    String color;
    int Tip;

    void ChangeColor(){
        color = "red";
    }

    void ChangeTip(){
        Tip = 10;
    }
}

