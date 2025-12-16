class AddSubtract{
    public void add(){
        int a=2,b=3,c;
        c=a+b;
        System.out.println("Sum = "+c);
    }
    public void sub(){
        int a=5,b=3,c;
        c=a-b;
        System.out.println("Difference = "+c);
    }
    public static void main(String args[]){
        AddSubtract as = new AddSubtract();
        as.add();
        as.sub();
    }
}