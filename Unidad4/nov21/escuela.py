alumnos=[]
def registrarAlumnos():
    a = input ('Ingresa un nombre: ')
    b = int(input('Ingresa la edad: '))
    c = int(input('Ingresa el id: '))
    return {'nombre':a, 'edad':b, 'id':c}
def lista():
    print ("\n|| LISTA ||")
    for alumno in alumnos:
        print (alumno['nombre'], alumno['edad'], alumno['id'])
def eliminar():
    x = int(input('Que posicion deseas eliminar: '))
    alumnos.pop(y)
opc = 1
while(opc!=0):
    print ("\n1-Registrar alumno")
    print ("2-Consultar alumnos")
    print ("3-Eliminar alumno")
    print ("0-Salir")
    opc = int(input("\nIngresa una opcion: "))
    if (opc==1):
        estudiante = registrarAlumnos()
##      print (estudiante)
        alumnos.append (estudiante)
##      print (alumnos[0]['nombre'])
    if (opc==2):
        lista()
    if (opc==3):
        eliminar()
