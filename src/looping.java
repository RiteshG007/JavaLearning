import java.util.Scanner;


public class looping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for(int i=1;i<=100;i++)
		{
		System.out.println(i);			
		}
	

		
		/*
		for(int i=100;i>=1;i--)
		{
		System.out.println(i);			
		}*/
		
		
		/*
		int i=1;
		while(i<=10)
		{
			System.out.println(i);
			i++;
		}*/
		
		/*
		int i=1;
		do
		{
			System.out.println(i);
			i=i+1;
		}
		while(i<=10);
		
		
		*/
		
		
		/*Scanner scan=new Scanner(System.in);
		System.out.println("Pls enter starting postion");
		int i=scan.nextInt();
		
		System.out.println("Pls enter end postion");
		int j=scan.nextInt();
		
		for(int p=i;p<=j;p++)
		{
			System.out.println(p);
		}
		
		
		
Q-		2,4,6,8....20
		
		2 * 1 =2
		2 * 2 = 4
		.......
		
		2 * 10 =20
		
code:	for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
  OR	 
  		int i = 2;

        while (i <= 20) {
            System.out.print(i + " ");
            i += 2;
        }
        
   OR
   		for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
            
            
		
		
Q-		1 2 3
		4 5 6
		7 8 9
		
Code- 
		int num = 1;

        for (int i = 1; i <= 3; i++) {          // rows
            for (int j = 1; j <= 3; j++) {      // columns
                System.out.print(num + " ");
                num++;
            }
            System.out.println(); // move to next line
        }
		
		
Q-		1 0 0
		0 1 0
		0 0 1
		
Code- 
		int n = 3;

        for (int i = 1; i <= n; i++) {          // rows
            for (int j = 1; j <= n; j++) {      // columns

                if (i == j) {
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
		
		
Q-		*
		**
		***
		****
		*****
Code-
	 	int n = 5;

        for (int i = 1; i <= n; i++) {      // rows
            for (int j = 1; j <= i; j++) {  // columns
                System.out.print("*");
            }
            System.out.println(); // next line
        }
        
        
		
Q-		1
		12
		123
		1234
		12345
Code-
		int n = 5;

        for (int i = 1; i <= n; i++) {        // rows
            for (int j = 1; j <= i; j++) {    // columns
                System.out.print(j);
            }
            System.out.println(); // next line
        }
		
		
		
Q-		1
		12
		123
		1234
		12345
		1234
		123
		12
		1
		
Code-
		 int n = 5;

        // Upper part
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Lower part
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
        
		
		*/
		
		
	}

}
