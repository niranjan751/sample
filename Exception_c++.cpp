#include<iostream>
#include<new>
using namespace std;
int main()
{
    try{
        int* arr = new int[100000000];
    cout << "Memory allocated successfully."<<endl;
    delete[] arr;
}
catch(const bad_alloc& e){
    cout << "Exception. Memory allocation failed!" << endl;
}
return 0;
}