package demo;

// Generic class
public class demo2<T> {

    // Generic data member of type T
    private T data;

    // Parameterized constructor
    public demo2(T data) {
        this.data = data;
    }

    // Getter method for data
    public T getData() {
        return data;
    }

    // Setter method for data
    public void setData(T data) {
        this.data = data;
    }

    // Main method of outer class
    public static void main(String[] args) {

        // Creating object of generic class demo2 with String type
        demo2<String> d1 = new demo2<String>("hello");

        // Printing data stored in object
        System.out.println(d1.getData());
    }

    // Static nested generic subclass
    // T is for parent class data type
    // P is for extra variable temp
    static class Subdemo<T, P> extends demo2<T> {

        // Extra generic variable of type P
        private P temp;

        // Constructor of subclass
        public Subdemo(T data, P temp) {

            // Calling parent class constructor
            super(data);

            // Initializing temp variable
            this.temp = temp;
        }

        // Getter method for temp
        public P getTemp() {
            return temp;
        }

        // Setter method for temp
        public void setTemp(P temp) {
            this.temp = temp;
        }

        // Main method of subclass
        public static void main(String[] args) {

            // Creating object of Subdemo
            // T = String, P = Integer
            Subdemo<String, Integer> sd =new Subdemo<String, Integer>("sans", 22);

            // Printing both inherited data and subclass temp
            System.out.println(sd.getData() + "\t" + sd.getTemp());
        }
    }
}