package workshop_1;

public class Rectangle {
   
    private int width;
    private int height;

  
    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

   
    @Override
    public String toString() {
        return "Rectangle Dimensions → Width: " + width + ", Height: " + height;
    }

  
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(8, 5);
        System.out.println(rect);
    }
}
