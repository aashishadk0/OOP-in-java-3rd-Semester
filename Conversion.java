//Program to implement type conversion and type casting
class Conversion{
	public void typeConversion(){
		int a=20;
		float b=a;
		System.out.println(b);
		}

	public void typeCasting(){
		float a = 22.3f;
		int b = (int) a;
		System.out.println(b);
	}

	public static void main(String args[]){
		Conversion c = new Conversion();
		c.typeConversion();
		c.typeCasting();
	}
}
		