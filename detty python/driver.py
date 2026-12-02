
  
  
def deliveries(packages):
    initial_pay = 5000
    final_pay = 0
   
    

    if packages < 0 or packages > 100:
        print("You entered the wrong result")
    elif packages >= 70:
        final_pay = packages * 500 + initial_pay
    elif 60 <= packages <= 69:
        final_pay = packages * 250 + initial_pay
    elif 50 <= packages <= 59:
        final_pay = packages * 200 + initial_pay
    else:
        final_pay = packages * 160 + initial_pay

    return (f"Your Final pay for delivering {packages} packages is {final_pay}")
    
packages = int(input("How many packages did you deliver: "))
answer=deliveries(packages)
print(answer)    
    
