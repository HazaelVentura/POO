#numeros = []
#for x in range (0, 10, 1):
#    numeros.append(x)
#print (numeros[5])
nombre = input ("Ingresa tu nombre: ")
edad = int (input ("ingresa tu edad: "))

precios=[{'Boleto': '1er barrido', 'Precio': 1250.89}, {'Boleto':'2do barrido', 'Precio': 1959.89}]
for precio in precios:
    print (precio['Boleto'], precio['Precio'])
print (nombre)
print (edad)
