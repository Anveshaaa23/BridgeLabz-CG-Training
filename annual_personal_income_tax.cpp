#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    double income, baseTax;
    cin >> income;
    if (income <= 300000) {
        baseTax = 0;
    } else if (income <= 700000) {
        baseTax = (income - 300000) * 0.05;
    } else if (income <= 1200000) {
        baseTax = 400000 * 0.05 + (income - 700000) * 0.10;
    } else {
        baseTax = 400000 * 0.05 + 500000 * 0.10 + (income - 1200000) * 0.15;
    }

    double cess = baseTax * 0.04;
    double totalTax = baseTax + cess;
    double netIncome = income - totalTax;

    cout << fixed << setprecision(2);
    cout << "Base Tax       : Rs " << baseTax << endl;
    cout << "Cess (4%)      : Rs " << cess << endl;
    cout << "Total Tax      : Rs " << totalTax << endl;
    cout << "Net Take-Home  : Rs " << netIncome << endl;
    return 0;
}
