previous = 0
before_previous = 1

while before_previous <= 100:
    print(before_previous)

    fibonacci = previous + before_previous

    previous = before_previous
    before_previous = fibonacci
