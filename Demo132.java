class Demo132
{
	public static void main(String ar[])
	{
	int age =Integer.parseInt(ar[0]);
		if(age>18)
		{
			ArithmeticException ae=new ArithmeticException("invalide age is"+age);
		throw ae;
		
		}
		else{
			System.out.println("welcom");
			System.out.println("to my website ");
		}
			System.out.println("what is your name ");
	}
}