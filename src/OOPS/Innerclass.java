package OOPS;



public class Innerclass {

     static class nest {
       static String name;

        public nest(String name) {
            this.name = name;
        }
    }

        static void main(String[] args) {


            nest obj1 = new nest("visvaesh");
            nest obj2 = new nest("santhosh");
            nest.name = "change";

            System.out.println(obj1.name);
            System.out.println(obj2.name);
        }

    }
