public class studentmarks
{
  public static void main(String arg[])
  {
    //taking marks
    int Maths = 75;
    int English = 60;
    int C++ = 90;
    int Java = 85;
    
    //calculating total
    int total = Maths + English + C++ + Java;
    
    //calculating average
    float average = total/4.0f;
    System.out.println("average=" +average);
    
    //distinction using if else
    if (average >= 80) {
    System.out.println("Distinction");
    }
    else if (average >= 60) {
    System.out.println("First class");
    }
    else if (average >= 40) {
    System.out.println("second class");
    }
    else if (average >= 30) {
    System.out.println("Third class");
    }
    else {
    System.out.println("fail");
    }
  }
}
