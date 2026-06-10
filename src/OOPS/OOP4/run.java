package OOPS.OOP4;

public class run extends accessmod {

    static void main(String[] args) {
        accessmod obj = new accessmod("visvaesh",true,56);
        obj.name ="unknown";
        obj.rollnum = 0;

        System.out.println(obj.getName());
        System.out.println(obj.getRollnum());
        System.out.println(obj.isPass());


    }
}