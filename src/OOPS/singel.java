package OOPS;


// singleton class

public class singel {

    // singelton classes are the classes where the object for the class could only be created once.
    // so, we do not need to create objects so ..we prevent the constructor from running, so we keep it as private
    private singel() {
    }

    // obj(referenec) of type singel (class) , which returns the object
    static singel obj;

     // method which creates an object for the class only once , after one call , the other calls are just referneces to same object

    public static singel objgen() {

        // only when the object is null we create an object using new keyword and return it
         if(obj == null){
              obj = new singel();
         }

         // or when condition fails , we just return the already cretaed object .. so finally all refer to the same object
         return obj;
    }
    // ADDITIONAL NOTES:
    // The objects are cretaed during run-time
    // The static variables,methods,class run during compile time
}
