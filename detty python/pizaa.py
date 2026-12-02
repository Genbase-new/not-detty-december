guest_numbers = int(input("Enter the guest number: "))
sapa_size = 4
small_money = 6
big_boys = 8
odogwu = 12


left_overs = 0
box_numbers = 0
price = 0


pizza_menu = """
Enter Pizza Types
1. Sapa Size
2. Small Money
3. Big Boys
4. Odogwu
"""
print(pizza_menu)
pizza_menu_option = int(input())

match pizza_menu_option:
    case 1:
        if guest_numbers % sapa_size == 0:
            box_numbers = guest_numbers // sapa_size
        else:
            box_numbers = guest_numbers // sapa_size + 1
        left_overs = box_numbers * sapa_size - guest_numbers
        price = box_numbers * 2500
    case 2:
        if guest_numbers % small_money == 0:
            box_numbers = guest_numbers // small_money
        else:
            box_numbers = guest_numbers // small_money + 1
        left_overs = box_numbers * small_money - guest_numbers
        price = box_numbers * 2900
    case 3:
        if guest_numbers % big_boys == 0:
            box_numbers = guest_numbers // big_boys
        else:
            box_numbers = guest_numbers // big_boys + 1
        left_overs = box_numbers * big_boys - guest_numbers
        price = box_numbers * 4000
    case 4:
        if guest_numbers % odogwu == 0:
            box_numbers = guest_numbers // odogwu
        else:
            box_numbers = guest_numbers // odogwu + 1
        left_overs = box_numbers * odogwu - guest_numbers
        price = box_numbers * 5200
    case _:
        print("Invalid input")

print("The Number of boxes of pizza to buy " + str(box_numbers))
print("The left overs " + str(left_overs))
print("The price is " + str(price))
