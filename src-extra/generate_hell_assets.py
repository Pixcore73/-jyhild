import os,json,struct,zlib,sys
R=sys.argv[1]
def img(path,w,h,p):
 os.makedirs(os.path.dirname(path),exist_ok=True); raw=bytearray()
 for row in p:
  raw.append(0)
  for c in row: raw.extend(c)
 def ch(t,d): return struct.pack('>I',len(d))+t+d+struct.pack('>I',zlib.crc32(t+d)&0xffffffff)
 out=b'\x89PNG\r\n\x1a\n'+ch(b'IHDR',struct.pack('>2I5B',w,h,8,6,0,0,0))+ch(b'IDAT',zlib.compress(bytes(raw),9))+ch(b'IEND',b'')
 open(path,'wb').write(out)
def canvas(w,h,c=(0,0,0,0)): return [[c for x in range(w)] for y in range(h)]
def put(p,x,y,c):
 if 0<=y<len(p) and 0<=x<len(p[0]): p[y][x]=(*c,255)
def rect(p,x1,y1,x2,y2,c):
 for y in range(y1,y2):
  for x in range(x1,x2): put(p,x,y,c)
def write(path,obj):
 os.makedirs(os.path.dirname(path),exist_ok=True)
 with open(path,'w') as f: json.dump(obj,f,indent=2)
base=(40,43,47); mid=(59,62,66); hi=(83,87,91); shadow=(25,28,32)
p=canvas(16,16)
for y in range(16):
 for x in range(16):
  c=[base,mid,hi,shadow][((x*7+y*11+x*y)%13)//4]
  put(p,x,y,c)
img(os.path.join(R,'assets/pixsmod/textures/blocks/hell_bedrock.png'),16,16,p)
for metal,c in {'copper':(177,91,45),'silver':(171,184,193),'lead':(104,112,127),'iron':(156,153,145),'gold':(218,174,55)}.items():
 p=canvas(16,16)
 for y in range(16):
  for x in range(16):
   c0=[base,mid,hi,shadow][((x*7+y*11+x*y)%13)//4]
   put(p,x,y,c0)
 for i in range(13):
  x=(i*7+3)%16; y=(i*11+2)%16
  put(p,x,y,c); put(p,(x+1)%16,y,tuple(min(255,v+35) for v in c))
 img(os.path.join(R,'assets/pixsmod/textures/blocks/bedrock_'+metal+'_ore.png'),16,16,p)
p=canvas(16,16)
for y in range(16):
 for x in range(16):
  if (x+y)%5==0: c=(120,86,34)
  elif (x*3+y*7)%6==0: c=(214,177,69)
  else: c=(174,135,48)
  put(p,x,y,c)
img(os.path.join(R,'assets/pixsmod/textures/blocks/sulfur.png'),16,16,p)
p=canvas(16,16)
for y in range(16):
 for x in range(16):
  if 6<=x<=9 and y>=4 and ((x+y)%3!=0):
   c=(24,39,103) if y>8 else (43,67,151)
   if (x+y)%4==0: c=(67,94,177)
   put(p,x,y,c)
for x in (5,10): put(p,x,10,(20,32,86))
img(os.path.join(R,'assets/pixsmod/textures/blocks/sulfur_fire.png'),16,16,p)
p=canvas(16,16)
rect(p,4,6,12,10,(42,46,51)); rect(p,5,5,11,9,(95,102,110))
rect(p,6,6,10,8,(160,165,171)); put(p,5,8,(30,34,38))
img(os.path.join(R,'assets/pixsmod/textures/items/bedrock_fragment.png'),16,16,p)
write(os.path.join(R,'assets/pixsmod/models/item/bedrock_fragment.json'),{'parent':'item/generated','textures':{'layer0':'pixsmod:items/bedrock_fragment'}})
blocks=['hell_bedrock','sulfur']+['bedrock_'+m+'_ore' for m in ('copper','silver','lead','iron','gold')]
for name in blocks:
 tex='pixsmod:blocks/'+name
 write(os.path.join(R,'assets/pixsmod/blockstates',name+'.json'),{'variants':{'normal':{'model':'pixsmod:'+name}}})
 write(os.path.join(R,'assets/pixsmod/models/block',name+'.json'),{'parent':'block/cube_all','textures':{'all':tex}})
 write(os.path.join(R,'assets/pixsmod/models/item',name+'.json'),{'parent':'pixsmod:block/'+name})
fire='pixsmod:blocks/sulfur_fire'
write(os.path.join(R,'assets/pixsmod/blockstates/sulfur_fire.json'),{'variants':{'normal':{'model':'pixsmod:sulfur_fire'}}})
write(os.path.join(R,'assets/pixsmod/models/block/sulfur_fire.json'),{'parent':'block/cross','textures':{'cross':fire}})
with open(os.path.join(R,'assets/pixsmod/lang/en_us.lang'),'a') as f:
 f.write('\nitem.bedrock_fragment.name=Bedrock Fragment\n')
 f.write('tile.hell_bedrock.name=Hell Bedrock\ntile.sulfur.name=Sulfur\ntile.sulfur_fire.name=Sulfur Fire\n')
 for m in ('copper','silver','lead','iron','gold'):
  f.write('tile.bedrock_'+m+'_ore.name=Bedrock '+m.title()+' Ore\n')
