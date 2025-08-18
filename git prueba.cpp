#include <iostream>
#include <string>
#include <cmath>
using namespace std;

int main()
{
    double a, b;
    string op;
    cout << "Calculadora: Ingrese dos números y un operador (+, -, *, /) : ";
    cin >> a >> op >> b;
    if (op == "+")
        cout << "Resultado: " << a + b << endl;
    else if (op == "-")
        cout << "Resultado: " << a - b << endl;
    else if (op == "*")
        cout << "Resultado: " << a * b << endl;
    else if (op == "/")
    {
        if (b != 0)
            cout << "Resultado: " << a / b << endl;
        else
            cout << "Error: División por cero" << endl;
    }
    else if (op == "^")
        cout << "Resultado: " << pow(a, b) << endl;

    else
        cout << "Error: Operador inválido" << endl;

    return 0;
}