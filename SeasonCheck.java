class SeasonCheck{
    public static void main(String args[]){
        int month = 1;
        if(month ==11||month==12||month==1)
        System.out.println("Winter Season");
        else if(month ==2||month==3||month==4)
        System.out.println("Autumn Season");
        else if(month ==5||month==6||month==7)
        System.out.println("Summer Season");
        else if(month ==8||month==9||month==10)
        System.out.println("Spring Season");
        else
        System.out.println("Your choice is incorrect.");
    }
}