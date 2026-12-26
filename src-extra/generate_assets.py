import os,sys,json,struct,zlib
R=sys.argv[1]
M={'copper':((184,105,54),(238,166,105),(94,48,27)),'silver':((174,184,188),(245,248,248),(76,88,96)),'lead':((91,100,116),(151,161,177),(42,49,61))}
def image(path,w,h,p):
 os.makedirs(os.path.dirname(path),exist_ok=True); raw=bytearray()
 for row in p:
  raw.append(0)
  for c in row: raw.extend(c)
 def ch(t,d): return struct.pack('>I',len(d))+t+d+struct.pack('>I',zlib.crc32(t+d)&0xffffffff)
 b=b'\x89PNG\r\n\x1a\n'+ch(b'IHDR',struct.pack('>2I5B',w,h,8,6,0,0,0))+ch(b'IDAT',zlib.compress(bytes(raw),9))+ch(b'IEND',b'')
 open(path,'wb').write(b)
def canvas(w,h): return [[(0,0,0,0) for x in range(w)] for y in range(h)]
def rect(p,x1,y1,x2,y2,c):
 for y in range(max(0,y1),min(len(p),y2)):
  for x in range(max(0,x1),min(len(p[0]),x2)): p[y][x]=(*c,255)
def dot(p,x,y,c):
 if 0<=y<len(p) and 0<=x<len(p[0]): p[y][x]=(*c,255)
def icon(m,k,pal):
 b,h,d=pal; p=canvas(16,16); wood=(112,75,43); wh=(164,119,69); black=(42,35,29)
 if k=='ingot': rect(p,4,5,12,11,d); rect(p,5,4,12,10,b); rect(p,6,5,11,7,h); dot(p,5,8,h)
 elif k in ('helmet','chestplate','leggings','boots'):
  if k=='helmet': rect(p,4,4,12,10,d); rect(p,5,3,11,9,b); rect(p,6,4,10,6,h); rect(p,5,9,11,10,black)
  elif k=='chestplate': rect(p,3,4,13,12,d); rect(p,4,4,12,11,b); rect(p,5,5,11,7,h); rect(p,2,5,4,9,d); rect(p,12,5,14,9,d)
  elif k=='leggings': rect(p,4,3,12,7,b); rect(p,4,7,7,13,d); rect(p,9,7,12,13,d); rect(p,5,4,11,6,h)
  else: rect(p,4,5,7,12,d); rect(p,9,5,12,12,d); rect(p,4,9,8,13,b); rect(p,8,9,12,13,b); rect(p,5,9,7,10,h); rect(p,9,9,11,10,h)
 elif k=='sword':
  for t in range(8): dot(p,12-t,2+t,h); dot(p,11-t,2+t,b)
  rect(p,3,10,7,12,d); dot(p,4,13,wood); dot(p,3,14,black)
 else:
  for t in range(8): dot(p,4+t,13-t,wood); dot(p,5+t,13-t,wh)
  if k=='pickaxe': rect(p,4,3,13,5,d); rect(p,5,2,12,4,b); rect(p,7,2,11,3,h)
  elif k=='shovel': rect(p,9,2,13,7,d); rect(p,10,2,12,6,b); dot(p,10,3,h)
  elif k=='axe': rect(p,3,3,8,8,d); rect(p,4,3,8,7,b); rect(p,5,3,7,4,h)
  elif k=='hoe': rect(p,5,4,12,6,d); rect(p,6,3,12,5,b); rect(p,8,3,11,4,h)
 image(os.path.join(R,'assets/pixsmod/textures/items',m+'_'+k+'.png'),16,16,p)
def armor(m,n,pal):
 b,h,d=pal
 for layer in (1,2):
  p=canvas(64,32)
  if layer==1:
   rect(p,0,0,16,14,d); rect(p,1,1,15,13,b); rect(p,3,2,13,5,h)
   rect(p,16,16,40,32,d); rect(p,17,17,39,31,b); rect(p,20,18,35,21,h)
   rect(p,40,16,56,32,d); rect(p,41,17,55,31,b); rect(p,44,18,49,21,h)
   rect(p,0,16,16,32,d); rect(p,1,17,15,31,b)
  else:
   for x in (0,16):
    rect(p,x,0,x+16,16,d); rect(p,x+1,1,x+15,15,b); rect(p,x+4,2,x+12,5,h)
    rect(p,x,16,x+16,32,d); rect(p,x+1,17,x+15,31,b)
  image(os.path.join(R,'assets/pixsmod/textures/models/armor',m+'_layer_'+str(layer)+'.png'),64,32,p)
def write(path,obj):
 os.makedirs(os.path.dirname(path),exist_ok=True); open(path,'w').write(json.dumps(obj,indent=2))
lang=[]
for m,pal in M.items():
 ing=m+'_ingot'; icon(m,'ingot',pal)
 write(os.path.join(R,'assets/pixsmod/models/item',ing+'.json'),{'parent':'item/generated','textures':{'layer0':'pixsmod:items/'+ing}})
 lang.append('item.'+ing+'.name='+m.title()+' Ingot')
 tools=['pickaxe','shovel','axe','sword','hoe']; armorparts=['helmet','chestplate','leggings','boots']
 for k in tools+armorparts:
  n=m+'_'+k; icon(m,k,pal)
  write(os.path.join(R,'assets/pixsmod/models/item',n+'.json'),{'parent':'item/handheld' if k in tools else 'item/generated','textures':{'layer0':'pixsmod:items/'+n}})
  lang.append('item.'+n+'.name='+m.title()+' '+k.title())
 armor(m,m,pal)
 write(os.path.join(R,'assets/pixsmod/recipes',ing+'.json'),{'type':'minecraft:crafting_shaped','pattern':['NNN','NNN','NNN'],'key':{'N':{'item':'pixsmod:'+m+'_nugget'}},'result':{'item':'pixsmod:'+ing}})
 write(os.path.join(R,'assets/pixsmod/recipes',m+'_nuggets.json'),{'type':'minecraft:crafting_shapeless','ingredients':[{'item':'pixsmod:'+ing}],'result':{'item':'pixsmod:'+m+'_nugget','count':9}})
 mat={'item':'pixsmod:'+ing}; stick={'item':'minecraft:stick'}
 rec={'pickaxe':(['MMM',' S ',' S '],{'M':mat,'S':stick}),'shovel':(['M','S','S'],{'M':mat,'S':stick}),'axe':(['MM','MS',' S'],{'M':mat,'S':stick}),'sword':(['M','M','S'],{'M':mat,'S':stick}),'hoe':(['MM',' S',' S'],{'M':mat,'S':stick}),'helmet':(['MMM','M M'],{'M':mat}),'chestplate':(['M M','MMM','MMM'],{'M':mat}),'leggings':(['MMM','M M','M M'],{'M':mat}),'boots':(['M M','M M'],{'M':mat})}
 for k,(pattern,key) in rec.items():
  write(os.path.join(R,'assets/pixsmod/recipes',m+'_'+k+'.json'),{'type':'minecraft:crafting_shaped','pattern':pattern,'key':key,'result':{'item':'pixsmod:'+m+'_'+k}})
with open(os.path.join(R,'assets/pixsmod/lang/en_us.lang'),'a') as f: f.write('\n'+'\n'.join(lang)+'\n')

# Iron and gold medium nuggets refine through the same ordinary-nugget economy.
for metal,vanilla_ingot in [('iron','iron_ingot'),('gold','gold_ingot')]:
 write(os.path.join(R,'assets/pixsmod/recipes',metal+'_ingot.json'),{'type':'minecraft:crafting_shaped','pattern':['NNN','NNN','NNN'],'key':{'N':{'item':'pixsmod:'+metal+'_nugget'}},'result':{'item':'minecraft:'+vanilla_ingot}})
 write(os.path.join(R,'assets/pixsmod/recipes',metal+'_nuggets.json'),{'type':'minecraft:crafting_shapeless','ingredients':[{'item':'minecraft:'+vanilla_ingot}],'result':{'item':'pixsmod:'+metal+'_nugget','count':9}})
