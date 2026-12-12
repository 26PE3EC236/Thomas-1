        import .io.*; //package
 class addd
{
public static void main(String[] args)throws IOException//main
    {

          int a,b;  
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter A  Number :");//printf
        a = Integer.parseInt(br.readLine());//scanf
        System.out.println(" ");
       System.out.print("Enter B Number :");
        b = Integer.parseInt(br.readLine());
       int r=a+b;
System.out.println(" the sum of a="+r);

    }
}



