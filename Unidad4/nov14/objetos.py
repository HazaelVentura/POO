p1={'nombre':'jiro', 'edad': 19, 'peso': 90.5, 'estatura': 1.50}
#print (p1['nombre'], p1['edad'], p1['peso'], p1['estatura'])
p2={'nombre':'hazael', 'edad': 38, 'peso': 120.5, 'estatura': 2.10}
#print (p2['nombre'], p2['edad'], p2['peso'], p2['estatura'])
p3={'nombre':'vladi', 'edad': 20, 'peso': 80.5, 'estatura': 1.80}
#print (p3['nombre'], p3['edad'], p3['peso'], p3['estatura'])

personas=[]
personas.append(p1)
personas.append(p2)
personas.append(p3)
#print (personas[2]['edad'])
for persona in personas:
    print (persona ['nombre'], persona['edad'], persona['peso'], persona['estatura'])
  #  print (persona ['edad'])
 #   print (persona ['peso'])
#    print (persona ['estatura'])
