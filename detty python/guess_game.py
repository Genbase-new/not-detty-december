gameGuess = 0
secretCode = 21
count = 0

while gameGuess != secretCode:
    gameGuess = int(input("Enter your guess: "))

    if gameGuess == secretCode:
        print("Yay, you got it right")
    elif gameGuess > secretCode:
        print("Opps,you had an higher guess")
    else:
        print("Opps,you had an lower guess")
