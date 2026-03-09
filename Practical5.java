class Practical5
{

	public static void main(String ar[]) 
	{

		int a=0;
		int b=1;
		int c; 
		int n=Integer.parseInt(ar[0]);
		System.out.print(a +" "+b); 
		for(int i=2;i<n;i++)

		{

			c=a+b; 
			System.out.print(" "+c); 
			a=b;
                        b=c;
		}

	}
}