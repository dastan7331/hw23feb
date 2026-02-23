package rectangle;

import java.util.Scanner;

public class MainRectangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Rectangle obj = new Rectangle();
        System.out.println("width and height right now are: "+obj.getHeight()+" "+obj.getWidth());
        System.out.print("enter width: ");
        int width = sc.nextInt();
        obj.setWidth(width);
        System.out.println("width equal to: "+obj.getWidth());
        System.out.print("enter height: ");
        int height = sc.nextInt();
        obj.setHeight(height);
        System.out.println("height equal to: "+obj.getHeight());
        obj.findArea();
    }
}