""" largest numbe.........................................................
a= int(input("enter the value ofa"))
b=int(input("enter the value ofb"))
c=int(input("enter the value ofc"))
if a>b and a>c:
    print("a is larget")
elif b>a and b>c:
    print("b is largest")
else:
    print("c is largest")    
 """   
""" leap year..........................................  
x= int(input("enter the vallue of y"))
if x%400==0:
    print(x,"leap year")
elif x%100==0:
    print(x,"not leap year")
elif x%4==0:
    print(x,"is leap year")
else:
    print(x,"is not leap year")            

"""
""" calculator...............................................................
x= float(input("enter the value x" ))
y=float(input("enter the value of y"))
z= input("enter the operators{+,-,*,/,//}")
if z=="+":
    print("addition",x+y)
elif z=="-":
    print("subtraction",x-y)  
else:
    print("enter wrong choice")
     
 """
"""armstrong no.............................. ..................
n = int(input("enter the no"))
sum =0
num =n
while n>0:
    digit = n%10
    sum +=digit**3
    n//=10
if num== sum:
    print("armstrong")
else:
    print("not armstrpng")    
palindrome no
x= int(input("enter the num"))
rev=0
number =x
while x>0:
    d=n%10
    rev= rev*10+d
    n=n//10
    if (number==rev):
        print("pallindrome") 
    else:
        print("not")         

"""
def string(str1):
    return str1[3]+ str1[1:3]+str1[ :1]
print(string("abcd"))

  
















