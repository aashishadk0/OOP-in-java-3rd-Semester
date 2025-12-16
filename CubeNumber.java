class CubeNumber{
    //Void method to calculate cube of any number by passing the numeber as argument.
    public void cube(int n){
        int cube = n*n*n;
        System.out.println("Cube of "+n+" is "+cube);
    }
    //Method which returns the cube of number. 
    public int cube(){
        int n=4,cube;
        cube = n*n*n;
        return cube;
    }
    //Main method
    public static void main(String args[]){
        //Making object named cn of CubeNumber class to call the methods.
        CubeNumber cn = new CubeNumber();
        cn.cube(2);
        System.out.println("Cube of 4 is "+ cn.cube());
    }
}

