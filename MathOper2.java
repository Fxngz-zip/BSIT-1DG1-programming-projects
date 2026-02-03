import java.util.*;

class MathOper2
{
    static Scanner gimme = new Scanner(System.in);
    public static void main(String[]CHU)
    {
    int N1 = 0;
    int N2 = 0;

    System.out.print("Enter 1st No:   ");
    N1 = gimme.nextInt();
    System.out.print("Enter 2nd No:   ");
    N2 = gimme.nextInt();
    System.out.println("===============================");

    int sum, diff, prod, quot, rem;

    //sum = N1 + N2;
    System.out.println("Sum         =   " + Sum(N1, N2));
    //diff = N1 - N2;
    System.out.println("Difference  =   " + Diff(N1, N2));
    //prod = N1 * N2;
    System.out.println("Product     =   " + Prod(N1, N2));
    //quot = N1 / N2;
    System.out.println("Quotient    =   " + Quot(N1, N2));
    //rem = N1 % N2;
    System.out.println("Remainder   =   " + Rem(N1, N2));
    }

static int Sum(int x, int y)     {    return x+y;    }
static int Diff(int x, int y)    {    return x-y;    }
static int Prod(int x, int y)    {    return x*y;    }
static int Quot(int x, int y)    {    return x/y;    }
static int Rem(int x, int y)     {    return x%y;    }
}
