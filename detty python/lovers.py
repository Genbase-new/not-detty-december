def flowerPick(number,numbers):

	
	
	value=False
	if(number%2==0 and numbers%2!=0):
		return True
	if(number%2!=0 and numbers%2==0):
		return True
		
petals1=int(input("First lover,Enter numbers of petal: "))
petals2=int(input("Second lover,Enter numbers of petal:"))		
		
print(flowerPick(petals1,petals2))
	

