package loop;

public class Whileloop {
	
	public void method1() {
		  int num = 7;
          long factorial = 1;
          int i = 1;
          while (i<=num){
              factorial = factorial*i;
              i++;
          }
          System.out.println("The factorial of 7 is: " + factorial);
	}
	public static void main(String[] args) {
		
		Whileloop obj1 = new Whileloop();
		obj1.method1();
		
	}

}
