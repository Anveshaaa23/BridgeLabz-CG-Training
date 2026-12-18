#include <iostream>
#include <iomanip>
#include <string>
using namespace std;

int main() {
    char zone;
    double weight, rate;
    string hazardous, priority;

    cin >> zone >> weight >> hazardous >> priority;

    // Select the rate for the destination zone.
    if (zone == 'N') {
        rate = 12;
    } else if (zone == 'S') {
        rate = 15;
    } else if (zone == 'E') {
        rate = 18;
    } else if (zone == 'W') {
        rate = 14;
    } else {
        cout << "Invalid zone" << endl;
        return 0;
    }

    double baseCharge = weight * rate;
    double heavyFee = 0;
    double hazardFee = 0;

    if (weight > 50) {
        heavyFee = baseCharge * 0.10;
    }

    if (hazardous == "Yes") {
        hazardFee = 500;
    }

    // Apply the priority multiplier after adding the surcharges.
    double total = baseCharge + heavyFee + hazardFee;
    if (priority == "Yes") {
        total = total * 1.25;
    }

    cout << fixed << setprecision(2);
    cout << "Zone Base Charge  : Rs " << baseCharge << endl;
    cout << "Heavy Fee (10%)   : Rs " << heavyFee << endl;
    cout << "Hazard Escort Fee : Rs " << hazardFee << endl;
    cout << "Priority Total    : Rs " << total << endl;

    return 0;
}
