

import RPi.GPIO as GPIO
import time
GPIO.setmode(GPIO.BOARD)
GPIO.setup(8,GPIO.IN)
GPIO.setup(10,GPIO.OUT)
GPIO.output(10,False)
y=0
dcount=0
while(True):
	x=GPIO.input(8)

	if(x==0):
		GPIO.output(10,True)
		print("Switch Pressed")
	else:
		GPIO.output(10,False)
		print("Switch Released")
