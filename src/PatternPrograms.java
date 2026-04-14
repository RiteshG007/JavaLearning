
public class PatternPrograms {

	public static void main(String[] args) {
		
		/*
		 0  X  X  X  X 

		 X  0  X  X  X 

		 X  X  0  X  X 

		 X  X  X  0  X 

		 X  X  X  X  0*/
	
		/*int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if(i==j)
					System.out.print(" 0 ");
				else
					System.out.print(" X ");
			}
			System.out.println("\n");
		}*/
		
		//============================================
		/*
		*      * 

		  *   *  

		    *   

		  *   *  

		 *     * 
		 */
		
		/*int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if(i==j || i+j==n+1)
					System.out.print(" * ");
				else
					System.out.print(" ");
			}
			System.out.println("\n");
		
		}*/
		//========================================
		
		/*
		 *  *  *  *  * 

		 *           * 

		 *           * 

		 *           * 

		 *  *  *  *  *
		*/
		
		/*int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if(i==1 || j==1 || i==n || j==n)
					System.out.print(" * ");
				else
					System.out.print("   ");
			}
			System.out.println("\n");
		
		}*/
		
		//================================
		
		/*
      * 

    * * * 

  * * * * * 

* * * * * * *
		*/
		
		/*int n=4, z=1;
		for(int i=1; i<=n; i++)
		{
			for(int j=n-1; j>=i; j--)
			{
				System.out.print("  ");
			}
			for(int k=1; k<=z; k++)
			{
				System.out.print("* ");
			}
			z+=2;
			System.out.println("\n");
				
		}*/
		
		//=======================
		
					
		//=========================
		
		/*
		* 
		* * 
		* * * 
		* * * * 
		* * * * *
		*/
		
		 /*int rows = 5;

		    for (int i = 1; i <= rows; i++) 
		    {
		      for (int j = 1; j <= i; j++) 
		      {
		        System.out.print("* ");
		      }
		      System.out.println();
		    }*/
				
				//==========================
		
		/*
		* * * * *
		* * * *
		* * * 
		* *
		*
		**/
		
		/*int rows = 5;

	    for (int i = rows; i >= 1; i--) {
	      for (int j = 1; j <= i; j++) {
	        System.out.print("* ");
	      }
	      System.out.println();
	    }*/
		
		//Program for matrix 
				/*1 2 3
				4 5 6
				7 8 9*/
				
				/*int i,j,k;
				
				for(i=1;i<=3;i++)
				{
					System.out.print(i+" ");
				}
				System.out.println();
				
				for(j=4;j<=6;j++)
				{
					System.out.print(j+" ");
				}
				System.out.println();
				
				for(k=7;k<=9;k++)
				{
					System.out.print(k+" ");
				}
				*/
				
				
			/*	//Program for matrix 
				1
				12
				123
				1234
				12345*/
				
				/*int i;
				
				for(i=1;i<=5;i++)
				{
					for(int j=1;j<=i;j++)
						System.out.print(j);
					System.out.println();
				}
				*/
				
				/*//Program for matrix
				1
				12
				123
				1234
				12345
				1234
				123
				12
				1*/
				
				
				/*int i;
				
				for(i=1;i<=5;i++)
				{
					for(int j=1;j<=i;j++)
						System.out.print(j);
					System.out.println();
						
				}
				for(i=5;i>=1;i--)
				{
					for(int j=1;j<i;j++)
					System.out.print(j);
					System.out.println();
								
				}*/
				
				
				/*//program for matrix 
				100
				010
				001*/
				
				/*Scanner scan=new Scanner(System.in);
				
				System.out.println("Please enter number for matrix:");
				int num=scan.nextInt();
				
				int row,col;
					
				for(row=1;row<=num;row++)
				{
					for(col=1;col<=num;col++)
					{
						if(row==col)
							System.out.print(1+ "");
						else
							System.out.print(0+ "");
					}
					System.out.println();
				}*/
				
				
				/*
				A
				B B
				C C C
				D D D D
				E E E E E
				*/
				
				/*char last = 'E', alphabet = 'A';

			    for (int i = 1; i <= (last - 'A' + 1); i++) 
			    {
			      for (int j = 1; j <= i; j++) 
			      {
			        System.out.print(alphabet + " ");
			      }
			      alphabet++;

			      System.out.println();
			    }*/
				
				/*
				1 2 3 4 5
				1 2 3 4 
				1 2 3
				1 2
				1
				*/
				
				/*int rows=5;
				
				for(int i=rows; i>=1; i--)
				{
					for (int j=1; j<=i; j++)
					{
						System.out.print(j+" " );
					}
					System.out.println("\n");
				}*/
				
				//=====================
				
				/*
		1
		2 3
		4 5 6
		7 8 9 10
				 */
				
				/* int rows = 4, number = 1;

			    for(int i = 1; i <= rows; i++) {

			      for(int j = 1; j <= i; j++) {
			        System.out.print(number + " ");
			        ++number;
			      }

			      System.out.println();
			    }*/
		
		
		
		//Program to print star pattern
				/*
				*
				**
				***
				****
				******/
				
				/*int i,j;
				for(i=1;i<=6;i++)
				{
					for(j=1;j<i;j++)
					{
						System.out.print("*");
					}
					System.out.println();
				}*/
				
				
				//Program to print 12345 pattern
				/*1
				12
				123
				1234
				12345*/
				
				
				/*int i,j;
				for(i=1;i<=6;i++)
				{
					for(j=1;j<i;j++)
					{
						System.out.print(j);
					}
					System.out.println();
				}*/
		

	}

}
