import random

def random_roll():
	return random.randint(1,6)

def dice_roll(rolls):
	frequency=[0,0,0,0,0,0,0,0,0,0,0,0,0]
	for roll in range(rolls):
		frequency[random_roll()+random_roll()]+=1
	return frequency
	
def table(frequency):
	for sum in range(2, len(frequency)):
		print(sum,frequency[sum])
		
table(dice_roll(36_000_000))
