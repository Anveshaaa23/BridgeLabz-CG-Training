#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    int hour, minute;
    char colon;
    cin >> hour >> colon >> minute;

    double hourAngle = (hour % 12) * 30 + minute * 0.5;
    double minuteAngle = minute * 6;
    double angle = hourAngle - minuteAngle;

    if (angle < 0) {
        angle = -angle;
    }

    if (angle > 180) {
        angle = 360 - angle;
    }

    cout << fixed << setprecision(2);
    cout << "Smaller Angle: " << angle << " degrees" << endl;

    return 0;
}
