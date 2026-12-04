#include<iostream>
using namespace std;
inline int square(int num) {
	return num * num;
}
int main() {
	int num;
	cout << "Enter a number:";
	cin >> num;

    cout << "square of number: " << square(num) << "\n\n";
	return 0;
}