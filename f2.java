while(true) {
    System.out.println("Enter first number:");
    double a = sc.nextDouble();

    System.out.println("Enter second number:");
    double b = sc.nextDouble();

    System.out.println("Choose operation (+ - * /) or x to exit:");
    char op = sc.next().charAt(0);

    if (op == 'x') break;

    double result = 0;

    if (op == '+') result = a + b;
    else if (op == '-') result = a - b;
    else if (op == '*') result = a * b;
    else if (op == '/') result = a / b;

    System.out.println("Result = " + result);
}
