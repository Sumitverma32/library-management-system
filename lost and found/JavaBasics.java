

public class JavaBasics {
   // public static void Butterfly(int n){
   //    //1st half
//       for (int i=1;i<=n;i++){
//    for(int j=1;j<=i;j++){
//       System.out.print("*");
//    }
//    for(int j=1;j<=2*(n-i);j++){
//       System.out.print(" ");
     
//    }
   
//    for(int j=1;j<=i;j++){
//       System.out.print("*");
//    }
//    System.out.println();
// }
//  //2nd half
//  for (int i=n;i>=1;i--){
//     for(int j=i;j>=1;j--){
//    System.out.print("*");
//    }
//     for(int j=2*(n-i);j>=1;j--){
//       System.out.print(" ");
     
//    }
//     for(int j=i;j>=1;j--){
//       System.out.print("*");
//    }
//    System.out.println();
//    }
// }

// public static void solidRhombus(int n){
//    for(int i=1;i<=n;i++){
//       for(int j=1;j<=n-i;j++){
//          System.out.print(" ");
//       }
//       for(int j=1;j<=5;j++){
//          if(j==1||i==1||i==n||j==n){
//            System.out.print("*"); 
//          }
//          else{
//            System.out.print(" "); 
//          }
       
//       }
//       System.out.println();
//    }
// }
public static void Diamond(int n){
   for(int i=1;i<=n;i++){
      for(int j=1;j<=n-i;j++){
         System.out.print(" ");
      }
      for(int j=1;j<=(2*i)-1;j++){
         System.out.print("*");
      }
      
      System.out.println();
   }
   for(int i=n;i>=1;i--){
      for(int j=1;j<=n-i;j++){
         System.out.print(" ");
      }
      for(int j=1;j<=(2*i)-1;j++){
         System.out.print("*");
      }

      System.out.println();
   }

}
 public static void main(String args[]){

   Diamond(4);
 
  
 }}
 
