
public class ArrayExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//int[] a=new int[3];
		int a[]=new int[3];
		a[0]=10;
		a[1]=20;
		a[2]=30;
		
		
		//System.out.println(a[1]);
		
		/*for(int i:a)
		{
			System.out.println(i);
		}*/
		
		/*
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		*/
		
		// 2 dimentional array
		
		int b[][]=new int[3][2];
		b[0][0]=10;
		b[0][1]=20;
		b[1][0]=30;
		b[1][1]=40;
		b[2][0]=50;
		b[2][1]=60;
		
		for(int i=0;i<b.length;i++)
		{
			for(int j=0;j<b[i].length;j++)
			{
			System.out.println(b[i][j]);
			}
		}
		
		System.out.println("===============================");
		int p[]={1,2,3,4,5,6,78,9,0};
		for(int q:p)
		{
			System.out.println(q);
		}
		
		

	}

}
