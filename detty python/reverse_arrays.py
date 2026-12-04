def reverse_arrays(texts):
    reverse = [0] * len(texts)

    for index in range(len(texts) - 1, -1, -1):
        reverse[len(texts) - 1 - index] = texts[index]

    return reverse


name = ["basit", "alao", "oyeyemi"]
print(reverse_arrays(name))

