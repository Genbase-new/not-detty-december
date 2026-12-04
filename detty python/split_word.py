def to_sentences(texts):
    words = []
    word = ""
    for letter in texts:
        if letter == " ":
            words.append(word)
            word = ""
        else:
            word += letter
    words.append(word)
    return words
    
words= ["i love programming"]    
print(to_sentences(words))
