//Program to check whether the number is less than 10 and even or not.

class NumberCheck{
	public static void main(String args[]){
		NumberCheck nc = new NumberCheck();
		nc.lessThanAndEven(5);
		nc.lessThanAndEven(8);
	
	}

public void lessThanAndEven(int n){
	if(n<10){
		if(n%2==0){
			System.out.println(n+" is less than 10 and even.");
		}
		else{
			System.out.println(n+" is less than 10 but odd.");
		}
	}
}

}
