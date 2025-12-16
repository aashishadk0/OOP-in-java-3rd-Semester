class AddMultiply{
    public void addNumbers(){
        int a=3,b=5,c;
        c=a+b;
        System.out.println("Sum of Two numbers is "+c);
    }
    public void multiplyNumbers(int a, int b){
        int c;
        c=a*b;
        System.out.println("Product of Two numbers is "+c);
    }
    public static void main(String args[]){
        AddMultiply am = new AddMultiply();
        am.addNumbers();
        am.multiplyNumbers(3,5);
    }
}