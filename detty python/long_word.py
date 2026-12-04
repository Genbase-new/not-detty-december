def word_count(sentence):
    long_word = 0
    no_of_words = 0

    for letter in sentence:
        if letter == " ":
            if no_of_words > 5:
                long_word += 1
            no_of_words = 0
        else:
            no_of_words += 1
    if no_of_words > 5:
        long_word += 1

    return long_word


print(word_count("I" "will" "be" "fine""i" "have" "to" "survive"))

