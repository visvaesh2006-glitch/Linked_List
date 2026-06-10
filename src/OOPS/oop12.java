package OOPS;

import static java.util.Collections.swap;

public class oop12 {

    void main() {
        // primitives cannot be initialized with new keyword ... because primitives like(int,float,double..)
        // does not take memory like objects . primitives get stored in stack memory , where as objects get stored in heap memory

        //Reference
        numbers one = new numbers();
        // as two is assigned to one .. both the references (one,two) point to the same object , so the change in one refelcts in two
        numbers two = one;
        one.name = "num1";
        //System.out.println(two.name);

        //we can also use new keyword to assign primitive ( actually it is not primitive , it is a WRAPPER CLASS )
        Integer num = new Integer(45);
        // here the Integer (wrapper class) is assigned with a value 45 and Integer class consist of  in-built methods in it
        //System.out.println(num);

        //pass by value
        int a = 2;
        int b = 3;
        Integer a1 = 2;
        Integer b1 = 3;


        swap(a1,b1);
        //swap(a, b);
        //System.out.println(a1+" "+b1);



        // final keyword
        // when final keyword is used before primitives , the value assigned to it cannot be changed or re-assigned
        // but in-case of ref and objects ... the value of the obj pointed by a ref could be "change", but reference cannot be re-assigned
        final int x = 10;
        //x = 11;

        final numbers hundred = new numbers();
        //although , we have use final key before the numbers class,,, we can change the defined property of that class
        hundred.name = "two";
        // but we could not re-assign the object when final key is used before the class
        //hundred = new numbers();
        System.out.println(hundred.name);









    }
    // In this case object's referenece variable is being passed
    void swap(Integer a1, Integer b1) {
        Integer temp = a1;
        a1 = b1;
        b1 = temp;
    }

    // here the a,b defined inside the argument is seperate primitive.. it is not same as the passed values ... so the value does not get swapped . Also pass by reference does not exist in java (for security purpose)
    // but in case of a referece variable (object) we can make change in original object ( as we have seen in recursion,arraylist)
    // But,even after we use objects and ref variables (Integer class) the values does not get swapped , because Integer is a final class ... so the values could not be changed
    class numbers{
        String name;

        numbers(){
            this.name = "one";
        }

    }

}
