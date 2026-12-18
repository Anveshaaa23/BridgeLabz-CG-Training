#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    int day, month, year;
    char dash;
    cin >> day >> dash >> month >> dash >> year;

    int daysInMonth;
    if (month == 2) {
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            daysInMonth = 29;
        } else {
            daysInMonth = 28;
        }
    } else if (month == 4 || month == 6 || month == 9 || month == 11) {
        daysInMonth = 30;
    } else {
        daysInMonth = 31;
    }

    day++;
    if (day > daysInMonth) {
        day = 1;
        month++;
        if (month > 12) {
            month = 1;
            year++;
        }
    }

    cout << "Next Date: " << setfill('0') << setw(2) << day << "-"
         << setw(2) << month << "-" << setw(4) << year << endl;

    return 0;
}
