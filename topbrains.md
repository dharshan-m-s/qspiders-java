



public class Solution{

&#x20;   public static int findFibonacci(int n) {

&#x20;       // write your logic here,....

&#x20;

&#x20;       int a=0,b=1,c=0;

&#x20;       if(n==0)

&#x20;       return a;

&#x20;       else if(n==1)

&#x20;       return b;

&#x20;       int count=2;

&#x20;       while(true){

&#x20;           c=a+b;

&#x20;           if(count==n){

&#x20;               return c;

&#x20;           }

&#x20;           a=b;

&#x20;           b=c;

&#x20;           count++;



&#x20;       }

&#x20;   }

}











public class Solution{



&#x20;   public static int fact(int num){

&#x20;       int fac=1;

&#x20;       for(int i=num;i>=1;i--)

&#x20;       {

&#x20;           fac\*=i;

&#x20;       }

&#x20;       return fac;

&#x20;   }

&#x20;   public static boolean strongNumber(int num){

&#x20;       int sum=0;

&#x20;       int temp=num;

&#x20;       while(num!=0){

&#x20;           int d=num%10;

&#x20;           sum+=fact(d);

&#x20;           num/=10;

&#x20;       }

&#x20;       if(sum==temp)

&#x20;       return true;

&#x20;       return false;



&#x20;   }





}













public class Solution{



&#x20;   public  static boolean isAutomorphic(int n)

&#x20;   {

&#x20;       int sq=n\*n;

&#x20;       while(n!=0){

&#x20;           if(n%10 !=sq%10)

&#x20;               return false;

&#x20;           sq/=10;

&#x20;           n/=10;

&#x20;       }

&#x20;       return true;

&#x20;   }

}













public class Solution{

&#x20;   public static int largestDigit(int n) {

&#x20;       int max=0;

&#x20;       while(n!=0)

&#x20;       {

&#x20;           int d=n%10;

&#x20;           if(d>max)

&#x20;           max=d;

&#x20;           n/=10;

&#x20;       }

&#x20;       return max;

&#x20;   }

}









public class Solution{

&#x20;   private static boolean isPrime(int n) {

&#x20;       if (n<2)

&#x20;       return false;

&#x20;       for(int i=2;i<=Math.sqrt(n); i++) {

&#x20;           if (n % i == 0)

&#x20;           return false;

&#x20;       }

&#x20;       return true;

&#x20;   }

&#x20;    public static int nthPrimeWithLastDigit123(int N) {

&#x20;       int num=2,count=0;

&#x20;       while(true){

&#x20;           if(isPrime(num)){

&#x20;               int lst=num%10;

&#x20;               if(lst==1 || lst==2 || lst==3)

&#x20;               {

&#x20;                   count++;

&#x20;                   if(count==N)

&#x20;                   return num;

&#x20;               }

&#x20;           }

&#x20;           num++;

&#x20;       }

&#x20;    }

}













public class Solution{

&#x20;   public static boolean isTechNumber(int n) {

&#x20;       // Write your Code here.

&#x20;       int temp=n;

&#x20;       int digit=0;

&#x20;       while(temp!=0){

&#x20;        int d=temp%10;

&#x20;        digit++;

&#x20;        temp/=10;

&#x20;       }

&#x20;       if(digit%2!=0){

&#x20;           return false;

&#x20;       }

&#x20;        int quo=(int)Math.pow(10,digit/2);

&#x20;       int first=n/quo;

&#x20;       int last=n%quo;

&#x20;       int add=first+last;

&#x20;       int res=add\*add;

&#x20;       if(res==n)

&#x20;       return true;

&#x20;       return false;

&#x20;   }

}















public class Solution{

&#x20;   private static boolean isPrime(int n) {

&#x20;

&#x20;       for(int i=2;i<=n/2; i++) {

&#x20;           if (n%i==0)

&#x20;           return false;

&#x20;       }

&#x20;       return true;

&#x20;   }



&#x20;   public static boolean isPalindrome(int n){

&#x20;     int temp=n;

&#x20;     int rev=0;

&#x20;     while(temp!=0){

&#x20;        int d=temp%10;

&#x20;        rev=(rev\*10)+d;

&#x20;        temp/=10;

&#x20;     }

&#x20;     return n==rev;

&#x20;   }

&#x20;  public int palindromicPrime(int n){

&#x20;     n++;

&#x20;     while(true){

&#x20;        if(isPalindrome(n) \&\& isPrime(n))

&#x20;        {

&#x20;        return n;

&#x20;        }

&#x20;        n++;

&#x20;     }

&#x20;  }

}















public class Solution{

&#x20;   public static int findNthNumber(int n) {

&#x20;       // write your code here,....

&#x20;       if (n<1)

&#x20;       return -1;

&#x20;

&#x20;      int count=0,no=1;

&#x20;      while(count!=n){

&#x20;       if(no%2==0 \&\& no%3==0 \&\& no%4==0){

&#x20;           count++;

&#x20;       }

&#x20;       no++;

&#x20;      }

&#x20;      return --no;

&#x20;    } }

















public class Solution{

&#x20;    public static boolean isDisarium(int num){

&#x20;       int temp=num;

&#x20;       int powr=0;

&#x20;       int sum=0;

&#x20;       while(temp!=0){

&#x20;           int d=temp%10;

&#x20;           powr++;

&#x20;           temp/=10;

&#x20;       }

&#x20;       temp=num;

&#x20;       while(temp!=0){

&#x20;           int d=temp%10;

&#x20;           sum+=Math.pow(d,powr--);

&#x20;           temp/=10;



&#x20;       }

&#x20;       if(num==sum)

&#x20;       return true;

&#x20;       return false;

&#x20;    }

}















public class Solution{

&#x20;   public boolean isHappy(int n){

&#x20;       while(n>9 || n==7){

&#x20;           int sum=0;

&#x20;           while(n!=0){

&#x20;               int d=n%10;

&#x20;               sum+=(d\*d);

&#x20;               n/=10;

&#x20;           }

&#x20;           n=sum;

&#x20;       }

&#x20;       return n==1;

&#x20;   }

}

















public class Solution{

&#x20;   public static int pow(int a,int b){

&#x20;       int res=1;

&#x20;       for(int i=0;i<b;i++){

&#x20;           res\*=a;

&#x20;       }

&#x20;       return res;

&#x20;   }

&#x20;   public static boolean isKaprekar(int n) {

&#x20;       if(n==1)return true;

&#x20;       // write your code here

&#x20;       int square=n\*n;

&#x20;       int dig=0,temp=square;

&#x20;

&#x20;       while(temp!=0){

&#x20;

&#x20;           dig++;

&#x20;           temp/=10;

&#x20;       }

&#x20;       int q=pow(10,dig/2);

&#x20;       int first=square/q;

&#x20;       int last=square%q;

&#x20;       return (first+last)==n;

&#x20;   }

}





public class Solution{

&#x20;   public static int power(int a,int b){

&#x20;       int res=1;

&#x20;       for(int i=0;i<b;i++){

&#x20;           res\*=a;

&#x20;       }

&#x20;       return res;

&#x20;   }

&#x20;   public static boolean isTrimorphic(int n) {

&#x20;       int cube=power(n,3);

&#x20;       boolean res=true;

&#x20;       while(n!=0){

&#x20;           if(n%10 != cube%10){

&#x20;           res=false;

&#x20;           break;

&#x20;           }

&#x20;           n/=10;

&#x20;           cube/=10;

&#x20;

&#x20;       }

&#x20;       return res;

&#x20;   }

}











public class Solution{

&#x20;   public static boolean isPrime(int num){

&#x20;       if(num<2)

&#x20;       return false;

&#x20;       for(int i=2;i<=num/2;i++){

&#x20;           if(num%i==0)

&#x20;           return false;

&#x20;       }

&#x20;       return true;

&#x20;   }



&#x20;   public static int reverse(int num){

&#x20;       int rev=0;

&#x20;       while(num!=0){

&#x20;           rev=(rev\*10)+(num%10);

&#x20;           num/=10;

&#x20;       }

&#x20;       return rev;

&#x20;   }

&#x20;   public static boolean isEriP(int num){

&#x20;       return isPrime(num) \&\& isPrime(reverse(num));

&#x20;   }

}











public class Solution{

&#x20;   public static int conditionalDigitSum(int N){

&#x20;       int last=N%10;

&#x20;       int first=0;

&#x20;       int temp=N;

&#x20;       while(temp>=10)temp/=10;

&#x20;       first=temp;

&#x20;       int sum=0;

&#x20;       boolean ok=true;



&#x20;

&#x20;       int mid=N/10;

&#x20;

&#x20;       while(mid>=10){

&#x20;           int d=mid%10;

&#x20;           sum+=d;

&#x20;           if(!(d>first\&\&d<last))ok=false;

&#x20;           mid/=10;

&#x20;       }



&#x20;       if(first<last\&\&ok)return sum;

&#x20;       return first+last;

&#x20;   }

}















public class Solution{

&#x20;   public static int checkPrimePositionSum(int n){

&#x20;       int digits=0,temp=n;

&#x20;       while(temp>0){

&#x20;           digits++;

&#x20;           temp/=10;

&#x20;       }

&#x20;       int sumOdd=0,sumEven=0;

&#x20;       for(int pos=digits;pos>=1;pos--){

&#x20;           int digit=n%10;

&#x20;           if(pos%2==0)sumEven+=digit;

&#x20;           else sumOdd+=digit;

&#x20;           n/=10;

&#x20;       }

&#x20;       if(isPrime(sumOdd)||isPrime(sumEven))return 1;

&#x20;       else return 0;

&#x20;   }

&#x20;   private static boolean isPrime(int num){

&#x20;       if(num<2)return false;

&#x20;       for(int i=2;i\*i<=num;i++){

&#x20;           if(num%i==0)return false;

&#x20;       }

&#x20;       return true;

&#x20;   }

}

















public class Solution{

&#x20;   public static boolean isSmithNumber(int num){

&#x20;       if(isPrime(num))return false;

&#x20;       int sumDigits=sumOfDigits(num);

&#x20;       int sumFactors=0;

&#x20;       int temp=num;

&#x20;       for(int i=2;i<=temp/i;i++){

&#x20;           while(temp%i==0){

&#x20;               sumFactors+=sumOfDigits(i);

&#x20;               temp/=i;

&#x20;           }

&#x20;       }

&#x20;       if(temp>1)sumFactors+=sumOfDigits(temp);

&#x20;       return sumDigits==sumFactors;

&#x20;   }



&#x20;   private static boolean isPrime(int n){

&#x20;       if(n<2)return false;

&#x20;       for(int i=2;i\*i<=n;i++){

&#x20;           if(n%i==0)return false;

&#x20;       }

&#x20;       return true;

&#x20;   }



&#x20;   private static int sumOfDigits(int n){

&#x20;       int sum=0;

&#x20;       while(n>0){

&#x20;           sum+=n%10;

&#x20;           n/=10;

&#x20;       }

&#x20;       return sum;

&#x20;   }

}









public class Solution{

&#x20;   public static boolean checkDecreasing(int no){

&#x20;       int rev=0;

&#x20;       while(no>0){

&#x20;           rev=rev\*10+no%10;

&#x20;           no/=10;

&#x20;       }

&#x20;       int prev=rev%10;

&#x20;       rev/=10;

&#x20;       while(rev>0){

&#x20;           int curr=rev%10;

&#x20;           if(prev<=curr)return false;

&#x20;           prev=curr;

&#x20;           rev/=10;

&#x20;       }

&#x20;       return true;

&#x20;   }



}









public class Solution{

&#x20;   public int\[] searchRange(int\[] nums, int target) {

&#x20;       int start=-1,end=-1;

&#x20;       for(int i=0;i<nums.length;i++)

&#x20;       {

&#x20;           if(nums\[i]==target){

&#x20;           start=i;

&#x20;           break;

&#x20;           }

&#x20;       }

&#x20;       for(int i=nums.length-1;i>=0;i--){

&#x20;          if(nums\[i]==target){

&#x20;           end=i;

&#x20;           break;

&#x20;           }

&#x20;       }

&#x20;       return new int\[]{start,end};

&#x20;   }

}













public class Solution{

&#x20;   public static int missingNumber(int\[] a){

&#x20;       for(int i=0;i<=a.length;i++){

&#x20;           boolean res=false;

&#x20;           for(int j=0;j<a.length;j++){

&#x20;               if(i == a\[j]){

&#x20;                   res=true;

&#x20;                   break;

&#x20;               }

&#x20;           }

&#x20;           if(res==false){

&#x20;           return i;

&#x20;           }

&#x20;       }

&#x20;       return -1;

&#x20;   }

}













public class Solution

{

&#x20;   public static int\[] firstHalfInReverse(int a\[])

&#x20;    {

&#x20;       int arr\[]=new int\[a.length/2],j=0;

&#x20;       for(int i=(a.length/2)-1;i>=0;i--){

&#x20;           arr\[j++]=a\[i];

&#x20;       }

&#x20;       return arr;

&#x20;    }

}









public class Solution

{

&#x20;   public static boolean isPalindrome(int\[] arr)

&#x20;   {

&#x20;       // write your code here

&#x20;       int first=0,last=arr.length-1;

&#x20;       boolean res=true;

&#x20;       while(first<last){

&#x20;           if(arr\[first++] != arr\[last--]){

&#x20;               res=false;

&#x20;               break;

&#x20;               }

&#x20;

&#x20;       }

&#x20;       return res;

&#x20;   }

}













public class Solution

{

&#x20;   public static int\[] rightShiftByOne(int arr\[])

&#x20;   {

&#x20;       if(arr==null || arr.length<=1){

&#x20;       return arr;}

&#x20;       int n=arr.length,last=arr\[n-1];

&#x20;       for(int i=n-1;i>0;i--){

&#x20;           arr\[i]=arr\[i-1];

&#x20;       }

&#x20;       arr\[0]=last;

&#x20;       return arr;

&#x20;   }

}











public class Solution

{

&#x20;   public static int \[] segregateEvenOdd(int\[] a)

&#x20;   {

&#x20;       // write your code here

&#x20;       int left=0,right=a.length-1;

&#x20;       while(left<right){

&#x20;           while(left<right \&\& a\[left]%2==0)

&#x20;           left++;

&#x20;           while(left<right \&\& a\[right]%2==1)

&#x20;           right--;

&#x20;           if(left<right){

&#x20;               int temp=a\[left];

&#x20;               a\[left]=a\[right];

&#x20;               a\[right]=temp;

&#x20;           }

&#x20;       }

&#x20;       return a;

&#x20;   }

}













public class Solution

{

&#x20;   public static double averageOfFirstHalf(int a\[])

&#x20;   {

&#x20;       int sum=0;

&#x20;       for(int i=0;i<a.length/2;i++){

&#x20;           sum+=a\[i];

&#x20;       }

&#x20;       return (double)sum/(a.length/2);

&#x20;   }

}















public class Solution{

&#x20;    public static int searchInsert(int\[] nums, int target) {

&#x20;       int left=0,right=nums.length-1;

&#x20;       while(left<=right){

&#x20;           int mid=(left+right)/2;

&#x20;           if(nums\[mid]==target)

&#x20;             return mid;

&#x20;           else if(nums\[mid]<target)

&#x20;             left=mid+1;

&#x20;           else

&#x20;             right=mid-1;

&#x20;       }

&#x20;       return left;

&#x20;   }

}

















public class Solution

{

&#x20;    public static int maxOfFirstHalf(int a\[])

&#x20;    {

&#x20;       int max=a\[0];

&#x20;       for(int i=1;i<(a.length/2);i++){

&#x20;           if(a\[i]>max)

&#x20;           max=a\[i];

&#x20;       }

&#x20;       return max;

&#x20;    }

}













public class Solution

{

&#x20;   public static int\[] swapElements(int a\[], int index1, int index2)

&#x20;   {

&#x20;       int temp=a\[index1];

&#x20;       a\[index1]=a\[index2];

&#x20;       a\[index2]=temp;

&#x20;       return a;

&#x20;   }

}







public class Solution

{

&#x20;   public static int maxOfSecondHalf(int a\[])

&#x20;   {

&#x20;       int max=0;

&#x20;

&#x20;       for(int i=(a.length/2);i<a.length;i++){

&#x20;           if(max<a\[i])

&#x20;           max=a\[i];

&#x20;       }

&#x20;       return max;

&#x20;   }

}











public class Solution{

&#x20;   public int\[] moveZeroes(int\[] nums){

&#x20;       int ins=0;

&#x20;       for(int i=0;i<nums.length;i++){

&#x20;           if(nums\[i]!=0){

&#x20;               nums\[ins++]=nums\[i];

&#x20;           }

&#x20;       }

&#x20;       for(int i=ins;i<nums.length;i++)

&#x20;       nums\[i]=0;

&#x20;

&#x20;       return nums;



&#x20;   }

}













public class Solution

{

&#x20;   public static int\[] mergeArrays(int\[] arr1, int\[] arr2)

&#x20;   {

&#x20;       // write your code here

&#x20;       int l1=arr1.length,l2=arr2.length,l=0,r=0,res=0;

&#x20;       int\[] op=new int\[l1+l2];

&#x20;       while(l<l1 \&\& r<l2){

&#x20;           if(arr1\[l]<=arr2\[r]){

&#x20;               op\[res++]=arr1\[l++];

&#x20;           }

&#x20;           else{

&#x20;               op\[res++]=arr2\[r++];

&#x20;           }

&#x20;       }

&#x20;       while(l<l1) op\[res++]=arr1\[l++];

&#x20;       while(r<l2) op\[res++]=arr2\[r++];

&#x20;       return op;

&#x20;   }

}









public class Solution{

&#x20;   public static String moveOnesToFront(String s) {

&#x20;       char\[] arr=s.toCharArray();

&#x20;       int start=0,end=arr.length-1;

&#x20;       while(start<end){

&#x20;           if(arr\[start]=='1')

&#x20;              start++;

&#x20;           else if(arr\[end]=='0')

&#x20;              end--;

&#x20;           else{

&#x20;               char temp=arr\[start];

&#x20;               arr\[start++]=arr\[end];

&#x20;               arr\[end--]=temp;

&#x20;           }

&#x20;       }

&#x20;       return new String(arr);

&#x20;   }

}

