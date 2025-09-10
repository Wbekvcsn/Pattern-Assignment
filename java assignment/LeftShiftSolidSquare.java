 class Loops4 {
    public static void main(String[] args)
    {
        int i,j,k;
        for(i=1;i<=5;i++)
        {


            for(j=1;j<=5;j++)
            {
                System.out.print("*");
            }
            System.out.println();
            for(k=1;k<=i;k++){
            System.out.print(" ");}
        }
    }
}