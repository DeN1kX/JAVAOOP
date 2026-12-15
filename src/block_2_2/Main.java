package block_2_2;

import java.util.FormatFlagsConversionMismatchException;

public class Main {
    public static void main(String[] args) {
        Gun gun = new Gun(6);
        gun.reloading(6);
        for(int i = 0; i < gun.getMaxBullets(); i++){
            gun.shoot();
        }


        Bird sparrow = new Sparrow();
        Bird cuckoo = new Cuckoo();
        Bird parrot = new Parrot("Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.");


        System.out.println();
        sparrow.sing();
        System.out.println();
        cuckoo.sing();
        System.out.println();
        parrot.sing();


        Figure Circle = new Circle(5);
        System.out.println(Circle.area());
        Figure Square = new Square(4);
        System.out.println(Square.area());
        Figure Rectangle = new Rectangle(3,6);
        System.out.println(Rectangle.area());
        Figure Triangle = new Triangle(3,4,5);
        System.out.println(Triangle.area());

    }
}
