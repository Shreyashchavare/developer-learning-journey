package corejava.basics.patterns;

class patterns {
    public void pattern1(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public void pattern2(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public void pattern3(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= i + 1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public void pattern4(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= i + 1; j++) {
                System.out.print(i + 1);
            }
            System.out.println();
        }
    }
    public void pattern5(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n - i + 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public void pattern6(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n- i + 1; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public void pattern7(int n) {
        for (int i = 0; i < n; i++) {
            //spaces
            for (int j = 0; j <(n - i -1); j++) {
                System.out.print(" ");
            }
            //stars
            for (int j = 0; j < 2*i +1; j++) {
                System.out.print("*");
            }
            //spaces
            for (int j = (n - i -1); j >= 1; j--) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public void pattern8(int n) {
        for (int i = 0; i < n; i++) {
            //space
            for (int j = 0; j <i; j++) {
                System.out.print(" ");
            }
            //stars
            for (int j = 0; j < 2 * n - (2 * i + 1); j++) {
                System.out.print("*");
            }
            //spaces
            for (int j = i; j >= 1; j--) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public void pattern9(int n) {
        pattern7(n);
        pattern8(n);
    }
    public void pattern10(int n) {
        for (int i = 1; i <= 2* n -1; i++) {
            int stars = i; 
            if (i >n) {
                stars = 2*n - i;
            }
            for (int j = 1; j <= stars; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public void pattern11(int n) {
        for (int i = 1; i <= n; i++) {
            int start = 1; 
            if (i % 2!=0) {
                start = 0;
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(start + " ");
                start = 1 - start;
            }
            System.out.println();
        }
    }
    public void pattern12(int n) {
        int spaces= 2*(n - 1); 
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
            spaces -= 2;
        }
    }
    public void pattern13(int n) {
        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }
    public void pattern14(int n) {
        for (int i = 1; i <= n; i++) {
            
            for (char ch = 'A'; ch <= 'A' + i - 1; ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public void pattern15(int n) {
        for (int i = 1; i <= n; i++) {
            
            for (char ch = 'A'; ch <= 'A' + n - i; ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public void pattern16(int n) {
        for (int i = 1; i <= n; i++) {
            char ch = (char)('A' + i - 1);
            for (int j = 1;j <= i; j++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public void pattern17(int n) {
        for (int i = 0; i < n; i++) { 
           //spaces
            for (int j = 1;j <= n-i-1; j++) {
                System.out.print(" ");
            }
            //chars
            char ch = 'A';
            int breakpoint = (2*i +1) /2;
            for (int j = 1  ;j <= 2*i + 1; j++) {
                System.out.print(ch);
                if(j <= breakpoint) {
                    ch++;
                } else {
                    ch--;
                }
            }
            //spaces
            for (int j = 1;j <= n-i-1; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public void pattern18(int n) {
        for (int i = 1; i <= n; i++) {
            char ch = (char)('A' + n - i);
            for (int j = 1; j <= i; j++) {
                System.out.print(ch + " ");
                ch--;
            }

            System.out.println();
        }
    }
    public void pattern19(int n) {
        for (int i = 1; i <= n; i++) {
            for (char ch = (char)('A' + n - 1); ch >= 'A' + n - i; ch--) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public void pattern20(int n) {
        for (int i = 1; i <= n; i++) {
            for (char ch = 'A'; ch <= 'A' + n - 1; ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public void pattern21(int n) {
        for (int i = 1; i <= n; i++) {
            for (char ch = 'A'; ch <= 'A' + n - 1; ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public void pattern22(int n) {
        for (int i = 1; i <= n; i++) {
            for (char ch = 'A'; ch <= 'A' + n - 1; ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

            patterns p = new patterns();
            p.pattern17(3);
            p.pattern17(5);

    }
}
