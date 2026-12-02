balance = 1000
value = True

while value:
    print("""
    ATM Menu
1. Deposit
2. Withdrawals
3. Check Balance
4. Exit
""")
    option = int(input("Choose an option: "))

    match option:
        case 1:
            deposit = float(input("Enter amount to deposit: "))
            if deposit > 0:
                balance += deposit
                print("Deposit successful, New balance is " + str(balance))
            else:
                print("Invalid deposit amount")

        case 2:
            withdrawal = float(input("Enter amount you want to withdraw: "))
            if withdrawal <= 0:
                print("You can't withdraw that amount")
            elif withdrawal > balance:
                print("Insufficient funds, Balance: " + str(balance))
            else:
                balance -= withdrawal
                print("Withdrawal successful, New balance: " + str(balance))

        case 3:
            print("Current balance: " + str(balance))

        case 4:
            value = False
            print("Thank you! Goodbye! See you soon")

      
