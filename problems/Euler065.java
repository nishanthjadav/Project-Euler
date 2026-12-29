package problems;
import java.util.ArrayList;
import static problems.MyFunctions.*;
import java.math.BigInteger;
// class Fraction
// {
//         long numerator;
//         long denominator;

//         public long getNumerator()
//         {
//             return numerator;
//         }
//         public long getDenominator(){
//             return denominator;
//         }

//         public void setNumerator(long numerator){
//             this.numerator = numerator;
//         }
//         public void setDenominator(long denominator){
//             this.denominator = denominator;
//         }
//         public String toString()
//         {
//             if(denominator == 1)
//             {
//                 return String.valueOf(numerator);
//             }
//             return numerator + " / " + denominator;
//         }
//         public Fraction()
//         {
//             numerator = 1;
//             denominator = 1;
//         }
//         public Fraction(long x, long y)
//         {
//             this.numerator = x;
//             this.denominator = y;
//         }
// }
// class ComplexFraction
// {
//     long numerator;
//     Fraction denominator;

//     public long getNumerator()
//     {
//         return numerator;
//     }
//     public Fraction getDenominator(){
//         return denominator;
//     }

//     public void setNumerator(int numerator){
//             this.numerator = numerator;
//     }
//     public void setDenominator(Fraction denominator){
//             this.denominator = denominator;
//     }
//     public String toString()
//     {
//         if(denominator.getDenominator() == 1)
//         {
//             return numerator + " / " + denominator.getNumerator();
//         }
//         return numerator + " / " + "(" + denominator + ")";
//     }
//     public ComplexFraction()
//     {
//         numerator = 1;
//         denominator = new Fraction();
//     }
//     public ComplexFraction(long x, Fraction y)
//     {
//         this.numerator = x;
//         this.denominator = y;
//     }

// }
// public class Euler065 {
//     public static Fraction simplifyComplex(ComplexFraction x)
//     {
//        long numer = x.getNumerator() * x.getDenominator().getDenominator();
//        long denom = x.getDenominator().getNumerator();

//        Fraction res = new Fraction(numer, denom);
//        return simplify(res);
//     }
//     public static Fraction simplify(Fraction x)
//     {
//         long numer = x.getNumerator();
//         long denom = x.getDenominator();
        
//         long GCD = gcd(numer, denom);
//         numer /= GCD;
//         denom /= GCD;

//         x.setNumerator(numer);
//         x.setDenominator(denom);;
        
//         return x;
//     }

//     // public static Fraction simplify(Fraction x)
//     // {
//     //     Fraction res = new Fraction();
//     //     long numer = x.getNumerator();
//     //     long denom = x.getDenominator();

//     //     // e.g. 12/8
//     //     if(numer > denom)
//     //     {
//     //         for(long i = denom; i >= 2; i--)
//     //         {
//     //             if(numer % i == 0 && denom % i == 0)
//     //             {
//     //                 numer /= i;
//     //                 denom /= i;
//     //             }
//     //         }
//     //         res.setNumerator(numer);
//     //         res.setDenominator(denom);
//     //     } else if (numer < denom) // e.g. 8/12
//     //     {
//     //         for(long i = numer; i >= 2; i--)
//     //         {
//     //             if(numer % i == 0 && denom % i == 0)
//     //             {
//     //                 numer /= i;
//     //                 denom /= i;
//     //             }
//     //         }
//     //         res.setNumerator(numer);
//     //         res.setDenominator(denom);
//     //     } else{
//     //         return res;
//     //     }
//     //     return res;
//     // }

//     public static Fraction wholePlusFrac(long x, Fraction y)
//     {
//         Fraction res = new Fraction((x * y.getDenominator())+ y.getNumerator(), y.getDenominator());
//         return simplify(res);
//     }
//     public static int digSum(long x)
//     {
//         int sum = 0;
//         while(x > 0)
//         {
//             sum += (x % 10);
//             x /= 10;
//         }
//         return sum;
//     }
//     public static void main(String[] args) 
//     {
//         // sqrt2
//         // for(int n = 0; n <= 10; n++)
//         // {
//         //     Fraction base = new Fraction(1, 2);
//         //     for(int i = 0; i <= n; i++) 
//         //     {
//         //         if(i == n)
//         //         { 
//         //             System.out.println(wholePlusFrac(1, base));
//         //         } else{
//         //             base = simplifyComplex(new ComplexFraction(1, wholePlusFrac(2, base)));
//         //         }
//         //     }   
//         // }

//         // e
//         ArrayList<Integer> seq = new ArrayList<>();
//         seq.add(2);
//         seq.add(1);
//         seq.add(2);
//         int k = 2;
//         while(seq.size() < 105)
//         {
//             seq.add(1);
//             seq.add(1);
//             seq.add(k * 2);
//             k++;
//         }
//         for(int n = 0; n < 105; n++)
//         {
//             Fraction temp = new Fraction(1, seq.get(n));
//             for(int i = n; i >= 1; i--)
//             {
//                 temp = simplify(wholePlusFrac(seq.get(i - 1), temp));
//                 temp = simplifyComplex(new ComplexFraction(1, temp));
//             }
//             System.out.println(n+1+": "+simplifyComplex(new ComplexFraction(1, temp)));
//         }
//     }

// }

class Fraction
{
        BigInteger numerator;
        BigInteger denominator;

        public BigInteger getNumerator()
        {
            return numerator;
        }
        public BigInteger getDenominator(){
            return denominator;
        }

        public void setNumerator(BigInteger numerator){
            this.numerator = numerator;
        }
        public void setDenominator(BigInteger denominator){
            this.denominator = denominator;
        }
        public String toString()
        {
            if(denominator == BigInteger.ONE)
            {
                return String.valueOf(numerator);
            }
            return numerator + " / " + denominator;
        }
        public Fraction()
        {
            numerator = BigInteger.ONE;
            denominator = BigInteger.ONE;
        }
        public Fraction(BigInteger x, BigInteger y)
        {
            this.numerator = x;
            this.denominator = y;
        }
}
class ComplexFraction
{
    BigInteger numerator;
    Fraction denominator;

    public BigInteger getNumerator()
    {
        return numerator;
    }
    public Fraction getDenominator(){
        return denominator;
    }

    public void setNumerator(BigInteger numerator){
            this.numerator = numerator;
    }
    public void setDenominator(Fraction denominator){
            this.denominator = denominator;
    }
    public String toString()
    {
        if(denominator.getDenominator() == BigInteger.ONE)
        {
            return numerator + " / " + denominator.getNumerator();
        }
        return numerator + " / " + "(" + denominator + ")";
    }
    public ComplexFraction()
    {
        numerator = BigInteger.ONE;
        denominator = new Fraction();
    }
    public ComplexFraction(BigInteger x, Fraction y)
    {
        this.numerator = x;
        this.denominator = y;
    }

}
public class Euler065 {
    public static Fraction simplifyComplex(ComplexFraction x)
    {
       BigInteger numer = x.getNumerator().multiply(x.getDenominator().getDenominator());
       BigInteger denom = x.getDenominator().getNumerator();

       Fraction res = new Fraction(numer, denom);
       return simplify(res);
    }
    public static Fraction simplify(Fraction x)
    {
        BigInteger numer = x.getNumerator();
        BigInteger denom = x.getDenominator();
        
        BigInteger GCD = gcd(numer, denom);
        numer = numer.divide(GCD);
        denom = denom.divide(GCD);

        x.setNumerator(numer);
        x.setDenominator(denom);;
        
        return x;
    }

    // public static Fraction simplify(Fraction x)
    // {
    //     Fraction res = new Fraction();
    //     long numer = x.getNumerator();
    //     long denom = x.getDenominator();

    //     // e.g. 12/8
    //     if(numer > denom)
    //     {
    //         for(long i = denom; i >= 2; i--)
    //         {
    //             if(numer % i == 0 && denom % i == 0)
    //             {
    //                 numer /= i;
    //                 denom /= i;
    //             }
    //         }
    //         res.setNumerator(numer);
    //         res.setDenominator(denom);
    //     } else if (numer < denom) // e.g. 8/12
    //     {
    //         for(long i = numer; i >= 2; i--)
    //         {
    //             if(numer % i == 0 && denom % i == 0)
    //             {
    //                 numer /= i;
    //                 denom /= i;
    //             }
    //         }
    //         res.setNumerator(numer);
    //         res.setDenominator(denom);
    //     } else{
    //         return res;
    //     }
    //     return res;
    // }

    public static Fraction wholePlusFrac(BigInteger x, Fraction y)
    {
        Fraction res = new Fraction((x.multiply(y.getDenominator())).add(y.getNumerator()), y.getDenominator());
        return simplify(res);
    }
    public static BigInteger digSum(BigInteger x)
    {
        BigInteger sum = BigInteger.ZERO;
        while(x.compareTo(BigInteger.ZERO) == 1)
        {
            sum = sum.add((x.mod(BigInteger.valueOf(10))));
            x = x.divide(BigInteger.valueOf(10));
        }
        return sum;
    }
    public static void main(String[] args) 
    {
        // sqrt2
        // for(int n = 0; n <= 10; n++)
        // {
        //     Fraction base = new Fraction(1, 2);
        //     for(int i = 0; i <= n; i++) 
        //     {
        //         if(i == n)
        //         { 
        //             System.out.println(wholePlusFrac(1, base));
        //         } else{
        //             base = simplifyComplex(new ComplexFraction(1, wholePlusFrac(2, base)));
        //         }
        //     }   
        // }

        // e
        ArrayList<BigInteger> seq = new ArrayList<>();
        seq.add(BigInteger.TWO);
        seq.add(BigInteger.ONE);
        seq.add(BigInteger.TWO);
        int k = 2;
        while(seq.size() < 105)
        {
            seq.add(BigInteger.ONE);
            seq.add(BigInteger.ONE);
            seq.add(BigInteger.valueOf(k * 2));
            k++;
        }
        for(int n = 0; n < 105; n++)
        {
            Fraction temp = new Fraction(BigInteger.ONE, seq.get(n));
            for(int i = n; i >= 1; i--)
            {
                temp = simplify(wholePlusFrac(seq.get(i - 1), temp));
                temp = simplifyComplex(new ComplexFraction(BigInteger.ONE, temp));
            }
            System.out.println(n+1+": "+simplifyComplex(new ComplexFraction(BigInteger.ONE, temp)));
        }
        // 100th term: 6963524437876961749120273824619538346438023188214475670667
        BigInteger res = new BigInteger("6963524437876961749120273824619538346438023188214475670667");
        System.out.println(digSum(res));
    }

}
