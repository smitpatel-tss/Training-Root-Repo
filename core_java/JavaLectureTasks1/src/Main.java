import com.tss.TempClass;
import com.tss.oop.Box;
import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//
//        Scanner scanner=new Scanner(System.in);
//        Box box1=new Box();
//        Box box2=new Box();
//        Box box3=new Box();
//
//        Box [] pointers={box1,box2,box3};
//
//        for(int i=1;i<=pointers.length;i++){
//            System.out.println("Enter details for Box "+i);
//            System.out.println("Enter Height:");
//            double height=scanner.nextDouble();
//            pointers[i-1].setHeight(height);
//
//            System.out.println("Enter Width:");
//            double width=scanner.nextDouble();
//            pointers[i-1].setWidth(width);
//
//            System.out.println("Enter Depth:");
//            double depth=scanner.nextDouble();
//            pointers[i-1].setDepth(depth);
//        }
//
//        for(int i=1;i<=pointers.length;i++){
//            System.out.println("\n------Your Box "+i+"-----");
//            pointers[i-1].printBox();
//            System.out.println("Volume of Box "+i +" :"+pointers[i-1].calculateVolume());
//
//        }
//
//    }
//}

//class Example {
//    static int count = 10;
//}
//
//public class Main {
//    public static void main(String[] args) {
////        Example obj = new Example();
//
//        TempClass obj = new TempClass();
//
//        // Accessing static variable using object reference
//        System.out.println(obj.var11);
//    }
//}

class Animal{
//    void show(){
//        System.out.println("ANimal");
//    }


}
class Dog extends Animal{
//    void show(){
//        System.out.println("Dog");
//    }
}

public class Main{
    public static void main(String[] args) {
        Animal a=new Animal();
        Dog d=(Dog)a;

//        d.show();

    }
}
