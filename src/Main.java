import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;

 class main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Position3D point1 = new Position3D();
        Position3D point2 = new Position3D();
        Position3D point3 = new Position3D();
        Position3D point4 = new Position3D();
        Position3D point5 = new Position3D();

        System.out.println(point1.toString());
        System.out.println(point2.toString());
        System.out.println(point3.toString());
        System.out.println(point4.toString());
        System.out.println(point5.toString());


        //serialization
        try {
            FileOutputStream outFile = new FileOutputStream("points.dat");
            ObjectOutputStream out = new ObjectOutputStream(outFile);
            out.writeObject(point1.toString());
            out.writeObject(point2.toString());
            out.writeObject(point3.toString());
            out.writeObject(point4.toString());
            out.writeObject(point5.toString());
            out.close();
            outFile.close();
            System.out.print("Serialization Complete!");
            System.out.println("\n");
        } catch (IOException i) {
            throw new RuntimeException(i);
        }
            ArrayList<Object> list = new ArrayList<>();
        //deserialization
        try {
            FileInputStream inFile = new FileInputStream("points.dat");
            ObjectInputStream in = new ObjectInputStream(inFile);

            while(true) {
                try {
                    Object obj = in.readObject();
                    list.add(obj);
                } catch (EOFException e){
                    break;
                }
            }
            in.close();
            inFile.close();

            System.out.print("Deserialization Complete!");
            for(Object yer : list) {
                System.out.println(yer);
            }


        } catch (FileNotFoundException i) {
            throw new RuntimeException(i);
        }
    }
}