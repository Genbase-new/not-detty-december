number = 0
stars = ""

while number != 22:

    number = int(input("Enter your number: "))

    if number > 1 and number < 15:

        rows = 0

        while rows < number:
            stars += "*"
            rows += 1

        stars += "\n"

print(stars)
