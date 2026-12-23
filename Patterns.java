import java.util.Scanner;

public class Patterns {
    void patterns10(int n) {
            for(int i=1;i<=2*n-1;i++) {
                int stars = i;
                if(i > n) stars = 2*n-i;
                for(int j = 1;j<=stars;j++) {
                    System.out.print("*");
                }
                System.out.println();
                

            }
    }
    void patterns11(int n) {
        int start = 1;
        for(int i =0;i<n;i++) {
            if(i % 2==0) start = 1;
            else start = 0; 
            for(int j=0;j<=i;j++) {
                System.out.print(start);
                start = 1 - start;
            }
            System.out.println();
        }
    }
    void patterns12(int n) {
        int space = 2*(n-1);
        for(int i = 1;i<=n;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print(j);
            }

            for(int j=1;j<=space;j++) {
                System.out.print(" ");
            }

            for(int j=i;j>=1; j--) {
                System.out.print(j);
            }
            System.out.println();
            space -= 2;
        }
    }
    void patterns13(int n) {
        int num = 1;
        for(int i = 1;i<=n;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print(num );
                num ++;
            }
            System.out.println();
        }
    }
    void patterns14(int n) {
        for(int i=0;i<n;i++) {
            for(char ch = 'A';ch<='A' +i;ch++) {
                System.out.print(ch );
            }
            System.out.println();
        }
    }
    void patterns15(int n) {
        for(int i=0;i<n;i++) {
            for(char ch = 'A';ch<='A'+ n-i-1;ch++) {
                System.out.print(ch );
            }
            System.out.println();
        }
    }
    void patterns16(int n) {
        for(int i=0;i<n;i++) {
            char ch = (char) ('A' + i);
            for(int j=0;j<=i;j++) {
                System.out.print(ch );
            }
            System.out.println();
        }
    }
    void patterns17(int n) {
        for(int i=0;i<n;i++) {
            for(int j=0;j<=n-i-1;j++) {
                System.out.print(" ");
            }

            char ch = 'A';
            int breakpoint = (2*i+1)/2;
            for(int j=1;j<=2*i+1;j++) {
                System.out.print(ch );
                if(j <= breakpoint) ch++;
                else ch--;
            }

            for(int j=0;j<n-i-1;j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    void patterns18(int n) {
        for(int i=0;i<n;i++) {
            for(char ch = (char)('E'-i);ch<='E';ch++) {
                System.out.print(ch );
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int t;
        Scanner sc = new Scanner(System.in);
        t = sc.nextInt();
        Patterns p = new Patterns();
        for(int i=0;i<t;i++) {
            int n= sc.nextInt();
            p.patterns18(n);
        }

       /* for(int i = 0; i< 4;i++) {        ****
            for(int j = 0; j < 4; j++) {    ****
                System.out.print("*");      ****
            }                               ****
            System.out.println();
        } */

       /*   *
            **
            ***
            ****
        
       for(int i = 0; i<4 ; i++) {         
            for(int j = 0 ; j< i+1;j++) {      
                System.out.print("*");
            }
            System.out.println();
        } */

        /*  1
            12
            123
            1234
        for(int i=1;i<=4;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print(j);
            }
            System.out.println();
        }*/

        /* 
            1
            22
            333
            4444
        for(int i=1;i<=4;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print(i);
            }
            System.out.println();
        }*/

        /* 
        * * * * 
        * * * 
        * * 
        * 
        for(int i=1;i<=4;i++) {
            for(int j=0;j<4-i+1;j++) {
                System.out.print("* ");
            }
            System.out.println();
        } */

        /*  
             *     
            ***    
           *****   
          *******            
        for(int i=0;i<4;i++) {
            for(int j=0;j<4-i+1;j++) {
                System.out.print(" ");
            }

            for(int j=0;j<2*i+1;j++) {
                System.out.print("*");
            }

            for(int j=0;j<4-i+1;j++) {
                System.out.print(" ");
            }
            System.out.println();
        } */

    }
}
