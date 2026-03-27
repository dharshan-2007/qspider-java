package general;
class Demo{
    public double areaOfCircle(double radius){
        return ((22.0/7)*radius*radius);
    }
}
class Demo1{
    public static void main(String[]args){
        Demo d=new Demo();
        
        System.out.println(d.areaOfCircle(10));
        }
    }