class Loops5{
    public static void main(String[] args)
    {
        int i,j=1,k;
        for(i=1;i<=5;i++)
        {
            for(k=5;k>=i;k--){
                System.out.print(" ");}

            for(j=1;j<=5;j++)
            {
                System.out.print("*");
            }
            System.out.println();

        }
    }
}