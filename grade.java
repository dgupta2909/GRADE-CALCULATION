import java.util.*;
class grade
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of subjects");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the marks of subject "+(i+1));
            arr[i]=sc.nextInt();
        }
        double sum=0;
        for(int i=0;i<n;i++)
        {
            sum+=arr[i];
        }
        double avg=sum/n;
        System.out.println("The average marks is: "+avg);
    }
}