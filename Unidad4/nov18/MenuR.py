opc = 1
while (opc !=0):
    print ('0 - Salir ')
    print ('1 - Suma')
    print ('2 - Resta')
    opc = int(input("Ingresa una opcion: "))
    if (opc >=3):
        print ("||OPCION INVALIDA, SELECCIONE UN NUMERO VALIDO||\n")
    if (opc==1):
        x = int(input("dame un numero: "))
        y = int(input("dame un numero: "))
        r = (x + y)
        print ("La suma es: ", r, "\n")
    if (opc==2):
        x = int(input("dame un numero: "))
        y = int(input("dame un numero: "))
        r = (x - y)
        print ("La resta es: ",r, "\n")
