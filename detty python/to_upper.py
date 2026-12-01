def to_upper(word):
	text=""
	lower="abcdefghijklmnopqrstuvwxyz"
	upper="ABCDEFGHIJKLMNOPQRSTUVWXYZ"
	
	for letter in word:
		if letter in lower:
			text+=upper[lower.index(letter)]
		else:
		    text+=letter
			
	return text;
	
print(to_upper("the lord is good"))	
