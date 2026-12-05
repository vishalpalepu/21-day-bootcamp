interface Polygon{
    void getArea(int length, int breadth);
    default void getSides(){
        System.out.println("No implementation");
    }
}
//interfaces help in creating abstraction in java 
// getArea() is the specification in the interface 
// any class implmenting the interfavce must also implement getArea() by using the default keyword 

// now we can add methods with implementation 
class Rectangle implements Polygon{
    public void getArea(int length, int breadth){
        System.out.println("The area of the Rectangle is " + (length * breadth));
    }

    public void getSides(int len,int breadth){
        System.out.println("length "+ len + ", breadth "+ breadth);
    }
}

class Main{
    public static void main(String []args){
        Rectangle rc = new Rectangle();
        rc.getArea(5, 5);
        rc.getSides(5, 5);
    }
}