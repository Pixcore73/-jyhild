import os,sys,struct,zlib
R=sys.argv[1]
def png(path,w,h,p):
 os.makedirs(os.path.dirname(path),exist_ok=True); raw=bytearray()
 for row in p:
  raw.append(0)
  for c in row: raw.extend(c)
 def ch(t,d): return struct.pack('>I',len(d))+t+d+struct.pack('>I',zlib.crc32(t+d)&0xffffffff)
 b=b'\x89PNG\r\n\x1a\n'+ch(b'IHDR',struct.pack('>2I5B',w,h,8,6,0,0,0))+ch(b'IDAT',zlib.compress(bytes(raw),9))+ch(b'IEND',b'')
 open(path,'wb').write(b)
def can(w,h): return [[(0,0,0,0) for x in range(w)] for y in range(h)]
def rect(p,x1,y1,x2,y2,c):
 for y in range(y1,y2):
  for x in range(x1,x2):
   if 0<=x<len(p[0]) and 0<=y<len(p): p[y][x]=(*c,255)
def dot(p,x,y,c):
 if 0<=x<len(p[0]) and 0<=y<len(p): p[y][x]=(*c,255)
def humanoid(name,base,hi,dark,eye):
 p=can(64,32)
 rect(p,0,0,32,16,dark); rect(p,1,1,31,15,base)
 rect(p,8,8,16,16,base); rect(p,9,9,15,11,hi); dot(p,10,13,eye); dot(p,13,13,eye)
 rect(p,16,16,40,32,dark); rect(p,17,17,39,31,base); rect(p,20,18,35,21,hi)
 rect(p,40,16,56,32,dark); rect(p,41,17,55,31,base); rect(p,44,18,49,21,hi)
 rect(p,0,16,16,32,dark); rect(p,1,17,15,31,base)
 # plate seams and small pixel highlights
 for y in range(22,30,3): dot(p,23,y,hi); dot(p,33,y,dark)
 png(os.path.join(R,'assets/pixsmod/textures/entity',name+'.png'),64,32,p)
pal={
 'metal_man_iron':((125,132,138),(207,214,218),(53,59,65)),
 'metal_man_copper':((151,83,48),(226,143,89),(63,38,29)),
 'metal_man_gold':((166,126,42),(244,207,93),(74,55,22)),
 'metal_man_silver':((166,181,188),(239,246,248),(68,79,87)),
 'metal_man_lead':((73,82,100),(137,149,168),(32,38,50)),
 'hell_demon':((42,28,43),(105,48,67),(13,13,22)),
 'living_fire':((47,34,73),(76,107,198),(14,17,37)),
 'pearler':((48,82,75),(117,190,156),(19,37,39))
}
for n,(b,h,d) in pal.items(): humanoid(n,b,h,d,(255,55,43) if n=='hell_demon' else (20,24,26))
# prize slime, a translucent-looking moss/gold cube texture
p=can(64,32); rect(p,0,0,64,32,(74,117,48))
for y in range(32):
 for x in range(64):
  if (x*5+y*7)%11<3: dot(p,x,y,(126,172,65))
  elif (x*3+y*2)%17==0: dot(p,x,y,(211,190,79))
rect(p,8,8,24,16,(106,150,54)); dot(p,13,12,(27,38,23)); dot(p,19,12,(27,38,23))
png(os.path.join(R,'assets/pixsmod/textures/entity/prize_slime.png'),64,32,p)
# segmented silverfish-like skins, colored as red and brown variants
for name,base,hi,dark in [('red_fish',(145,35,29),(220,83,64),(67,17,20)),('brown_fish',(103,65,35),(171,119,71),(48,34,23))]:
 p=can(64,32)
 for y in range(32):
  for x in range(64):
   if 7<=y<=24 and 4<=x<=60:
    band=(x//7)%2
    col=hi if (x+y)%9==0 else (base if band==0 else dark)
    dot(p,x,y,col)
 for x in range(8,60,7):
  rect(p,x,7,x+1,25,dark)
 rect(p,3,12,8,20,dark); rect(p,57,12,62,20,dark)
 dot(p,7,13,(240,220,190)); dot(p,7,18,(20,20,20))
 png(os.path.join(R,'assets/pixsmod/textures/entity',name+'.png'),64,32,p)
with open(os.path.join(R,'assets/pixsmod/lang/en_us.lang'),'a') as f:
 f.write('\nentity.pixsmod.hell_demon.name=Hell Demon\nentity.pixsmod.living_fire.name=Living Fire\nentity.pixsmod.metal_man.name=Metal Man\nentity.pixsmod.pearler.name=Pearler\nentity.pixsmod.prize_slime.name=Prize Slime\nentity.pixsmod.red_fish.name=Red Fish\nentity.pixsmod.brown_fish.name=Brown Fish\nentity.pixsmod.arrow_stalker.name=Arrow\n')

# iron chunk icon and model
p=can(16,16)
rect(p,3,7,13,12,(54,59,64)); rect(p,4,6,12,11,(142,149,155)); rect(p,6,5,11,9,(205,211,215))
png(os.path.join(R,'assets/pixsmod/textures/items/iron_chunk.png'),16,16,p)
os.makedirs(os.path.join(R,'assets/pixsmod/models/item'),exist_ok=True)
with open(os.path.join(R,'assets/pixsmod/models/item/iron_chunk.json'),'w') as f:
 import json
 json.dump({'parent':'item/generated','textures':{'layer0':'pixsmod:items/iron_chunk'}},f,indent=2)
with open(os.path.join(R,'assets/pixsmod/lang/en_us.lang'),'a') as f: f.write('item.iron_chunk.name=Iron Chunk\\n')
