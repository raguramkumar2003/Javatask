package basics;


//Typecasting  



public class task_19_08 {

	public static void main(String[] args) {
		int a=9;
		double doublenumber=a;
		System.out.println(doublenumber); //------------------------>widening casting
		
		 double b=33.55d;
		int intNumber=(int) b;
		System.out.println(intNumber); //------------------------------>narrow casting
		
		
		//-----------------------------------------------------------------------------------------------------------------------//
		
		//AutoBoxing 
		//------------------------------->conversion of primitve data type into object
		//becase of the collections lyk array list only store the obj
		
		
		
		
		byte z=44;
		short d=55;
		int a=19;
		long l=44;
		float e=44.44f;
		
		Integer intObj=a;
		Short shortObj=d;
		Byte byteObj=z;
		Long longOnbj=l;
		Float floatObj=e;
		
		System.out.println(a);
		System.out.println(d);
		System.out.println(z);
		System.out.println(l);
		System.out.println(e);
//		--------------------------------------------------------------------------------------
		
		int x=4;
		Integer y=x;
		System.out.println(y);
		
		
//		UnBoxing------------------------------------------------------
		Float f=44.4F;
		Float g=44.5F;
		
		float h=f+g;
		System.out.println(h);
		
		int r=(int)(f+g);
		System.out.println(r);
		
		
		
		
		
		
		
		
		
		
		
	}
}

 




