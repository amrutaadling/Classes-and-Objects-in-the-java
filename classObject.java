public class classObject {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.setColour("Blue");
        System.out.println(p1.colour);
        p1.setTip(5);
        System.out.println(p1.tip);
        p1.colour = "Red";
        System.out.println(p1.colour);
    }
}

class Pen {
    String colour;
    int tip;

    void setColour(String newColor) {
        colour = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
}
