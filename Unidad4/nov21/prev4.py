def numeracion():
    for x in range(0,50,5):
        print (x)
def edad():
    edad = int (input("Ingresa tu edad: "))
    if (edad <=17):
        print ("Eres menor de edad")
    else:
        print ("Eres mayor de edad")
def suma():
    a = int (input("Da un numero: "))
    b = int (input("Da otro numero: "))
    r = a + b;
    print ("El resutaldo de la suma es: ", r)

x = 1

while (x!=0):
    print ("1 - numeracion")
    print ("2 - edad")
    print ("3 - suma")
    print ("0 - Salir")
    x = int (input("||Que opcion deseas hacer||"))

    if (x==1):
        numeracion()

    if (x==2):
        edad()

    if (x==3):
        suma()
