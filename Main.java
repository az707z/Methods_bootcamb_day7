//Q-1:
static void  com(int n1,int n2,int n3){
    if(n1 < n2 && n1 < n3){
        System.out.println(n1 + " Is the smallest !");
    }
    if(n2 < n1 && n2 < n3){
        System.out.println(n2 + " Is the smallest !");
    }
    if(n3 < n1 && n3 < n2){
        System.out.println(n3 + " Is the smallest !");
    }

}
//Q-2
static void check(int n){
if(n > 0){
    System.out.println("The number is positive.");
}
if(n < 0 ){
    System.out.println("The number is negative.");
}
if(n == 0 ){
    System.out.println("The number is zero.");
}
}

void main() {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a three number : ");
    int n1 = input.nextInt();
    int n2 = input.nextInt();
    int n3 = input.nextInt();
com(n1,n2,n3);
System.out.println("Enter a number to check :");
int number = input.nextInt();
check(number);
System.out.println("1.A password must have at least ten charactores.\n" +
        "2.A password consists of only letters and digits. \n"
  + "3.A password must contain at least tow digits.\n" +
        "Enter a password (You are agreeing to the above Terms and Conditions.):");
    input.nextLine();
String pas = input.nextLine();
pass(pas);
}
//Q-3:
static void pass(String pas) {

    int n = 0;
    int l = 0;

    for (int i = 0; i < pas.length(); i++) {

        char c = pas.charAt(i);

        if (c >= '0' && c <= '9') {
            n++;
        }
        else if ((c >= 'a' && c <= 'z') ||
                (c >= 'A' && c <= 'Z')) {
            l++;
        }
    }

    if (pas.length() >=8 && n >= 2
            && n + l == pas.length()) {

        System.out.println("Valid password");

    } else {
        System.out.println("Invalid password");
    }
}



