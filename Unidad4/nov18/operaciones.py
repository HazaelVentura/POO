def suma():
    x = int(input("dame un numero: "))
    y = int(input("dame un numero: "))
    r = (x + y)
    print ("La suma es: ", r, "\n")

def resta():
    x = int(input("dame un numero: "))
    y = int(input("dame un numero: "))
    r = (x - y)
    print ("La resta es: ",r, "\n")

def multiplicacion():
    x = int(input("dame un numero: "))
    y = int(input("dame un numero: "))
    r = (x * y)
    print ("La suma es: ", r, "\n")

def division():
    x = int(input("dame un numero: "))
    y = int(input("dame un numero: "))
    r = (x / y)
    print ("La resta es: ",r, "\n")

opc = 1
while (opc !=0):
    print ('0 - Salir ')
    print ('1 - Suma')
    print ('2 - Resta')
    print ('3 - Multiplicacion')
    print ('4 - Division')
    opc = int(input("Ingresa una opcion: "))
    if (opc >=5):
        print ("||OPCION INVALIDA, SELECCIONE UN NUMERO VALIDO||\n")
    if (opc==1):
        suma()
    if (opc==2):
        resta()
    if (opc==3):
        multiplicacion()
    if (opc==4):
        division()
