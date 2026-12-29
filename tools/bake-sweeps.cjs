// From the project root run node tools/bake-sweeps.cjs with a JDK on PATH.
// Sample model constructors and attack methods without loading Minecraft client classes.
const path=require('path'),os=require('os'),cp=require('child_process')
const project=process.cwd(),temp=require('fs').mkdtempSync(path.join(os.tmpdir(),'pn-sweep-'))
process.chdir(temp)
const fs=require('fs'),root=path.join(project,'src/main/java/net/lepidodendron/entity'),read=f=>fs.readFileSync(root+'/'+f+'.java','utf8').replace(/\r/g,'');
const names=["Vulcanodon","Patagotitan","Amargasaurus","Barosaurus","Nigersaurus","Sauroposeidon","Xinjiangtitan","Bajadasaurus","Demandasaurus","Fukuititan","Malawisaurus","Liaoningotitan","Tambatitanis","Apatosaurus","Europasaurus","Dicraeosaurus","Shunosaurus","Austrosaurus","Brachiosaurus","Camarasaurus","Diplodocus","Giraffatitan","Lusotitan","Mamenchisaurus","Omeisaurus","Phuwiangosaurus","Spinophorosaurus"]
const sweep=read('model/entity/SauropodNeckSweep').slice(read('model/entity/SauropodNeckSweep').indexOf('final class')).replaceAll('AdvancedModelRenderer','Part')
let src='import java.util.*;\n'+sweep+'\nclass Bake {\nstatic class Dummy {} \n'.replace('static class Dummy {}','');
src=src.replace('final class SauropodNeckSweep','class Part {float rotationPointX,rotationPointY,rotationPointZ,rotateAngleX,rotateAngleY,rotateAngleZ;void setRotationPoint(float x,float y,float z){rotationPointX=x;rotationPointY=y;rotationPointZ=z;}}\nfinal class SauropodNeckSweep')
src+='static void setRotateAngle(Part p,float x,float y,float z){p.rotateAngleX=x;p.rotateAngleY=y;p.rotateAngleZ=z;}\n'
let calls=[],rigs={};
for(let name of names){
let s=read('model/entity/Model'+name),e=read('EntityPrehistoricFlora'+name)
let dur=+e.match(/int getAttackLength\(\)\s*\{\s*return (\d+)/)[1],hit=+(e.match(/ATTACK_IMPACT_TICK = (\d+)/)||[0,16])[1]
let body=s.match(/void animAttack\([^\n]+\n([\s\S]*?)\n    \}/)?.[1]?.replace(/.*EntityPrehistoricFlora.*\n/g,'')||''
let sw=s.match(/attackSweep = (new SauropodNeckSweep[^;]+;)/)?.[1]
if(!sw&&!body)continue
let con=s.split('public Model'+name+'()')[1].split('updateDefaultPose();')[0]
let parts=[...con.matchAll(/this\.(\w+) = new AdvancedModelRenderer/g)].map(m=>m[1])
let init=con.split('\n').filter(l=>/^        this\.(\w+\.setRotationPoint|setRotateAngle)\(/.test(l)).map(l=>l.replace('this.','')).join('\n')
let parent={},boxes={}
for(let [,p,c] of con.matchAll(/this\.(\w+)\.addChild\((\w+)\)/g))parent[c]=p
for(let [,p,args] of con.matchAll(/this\.(\w+)\.cubeList.add\(new ModelBox\([^,]+, [^,]+, [^,]+, ([^)]+)\)/g)){
let a=args.split(',').slice(0,7).map(parseFloat);if(a.slice(3,6).every(x=>x>0))(boxes[p]??=[]).push(a)}
if(sw)body='SauropodNeckSweep '+sw.replace(/^new/,'attackSweep = new')+'\n'+s.match(/(?:float crouch = |float sweep = )?attackSweep.apply\([\s\S]*?\n        \}/)[0].slice(0,-1).replace('ee.getAnimationTick()','animTick').replace(/EntityPrehistoricFlora\w+\.ATTACK_IMPACT_TICK/,hit).replace('ee.ATTACK_ANIMATION.getDuration()',dur)
body=body.replaceAll('this.setRotateAngle','setRotateAngle');let use=parts.filter(p=>/^(neck|tail|head|jaw|hip|chest|body|mainbody)/i.test(p)&&!p.includes('Bone'))
for(let p of parts){for(let q=p;q;q=parent[q])if(/^(neck|tail|head|jaw|leftarm|rightarm|lefthand|righthand|upperarm|hand|lowerarm)/i.test(q)){if(!use.includes(p))use.push(p);break}}
for(let p of use)if(parent[p]&&!use.includes(parent[p]))use.push(parent[p])
let scaler=parseFloat(read('render/entity/Render'+name).match(/getScaler\(\)\s*\{\s*return ([^;]+)/)[1])
rigs[name]={dur,hit,parent,boxes,use,scaler}
src+='static class '+name+' {\nPart '+parts.map(p=>p+'=new Part()').join(',')+';\nvoid sample(float animTick){float partialTickTime=0;\n'+init+'\n'+body+'\nfor(Part p:new Part[]{'+use.join(',')+'})System.out.println(p.rotationPointX+" "+p.rotationPointY+" "+p.rotationPointZ+" "+p.rotateAngleX+" "+p.rotateAngleY+" "+p.rotateAngleZ);}}\n'
calls.push('for(int i=0;i<='+dur*4+';i++)new '+name+'().sample(i/4.0F);')
}
fs.writeFileSync('rigs.json',JSON.stringify(rigs));fs.writeFileSync('Bake.java',src+'public static void main(String[] args){'+calls.join('\n')+'}}')

cp.execFileSync('javac',['Bake.java'])
const poses=cp.execFileSync('java',['Bake'],{maxBuffer:64000000,encoding:'utf8'})
{
let j=0;const lines=poses.trim().split('\n');
const add=(a,b)=>a.map((x,i)=>x+b[i]),sub=(a,b)=>a.map((x,i)=>x-b[i]),mul=(a,t)=>a.map(x=>x*t),dot=(a,b)=>a.reduce((s,x,i)=>s+x*b[i],0),cross=([a,b,c],[x,y,z])=>[b*z-c*y,c*x-a*z,a*y-b*x]
function rot([x,y,z],[,,,a,b,c]){
let co=Math.cos,si=Math.sin;
[y,z]=[y*co(a)-z*si(a),z*co(a)+y*si(a)];[x,z]=[x*co(b)+z*si(b),z*co(b)-x*si(b)];return [x*co(c)-y*si(c),y*co(c)+x*si(c),z]}
let out={}
for(let [n,r] of Object.entries(rigs)){
let frames=[]
for(let t=0;t<=r.dur*4;t++){
let parts={};for(let p of r.use)parts[p]=lines[j++].split(' ').map(Number)
let boxes=[]
function group(p){for(let q=p;q;q=r.parent[q])if(/^(tail|neck|head|jaw|leftarm|rightarm|lefthand|righthand|upperarm|hand|lowerarm)/i.test(q))return q;return ''} for(let p of r.use)if(group(p))for(let [x,y,z,w,h,d,g] of r.boxes[p]||[]){
let center=[x+w/2,y+h/2,z+d/2],axes=[[1,0,0],[0,1,0],[0,0,1]]
for(let q=p;q;q=r.parent[q]){center=add(rot(center,parts[q]),parts[q]);axes=axes.map(v=>rot(v,parts[q]))}
const mirror=([x,y,z])=>[x,-y,-z]
boxes.push({p:group(p),part:p,c:mul(mirror(sub(center,[0,24,0])),r.scaler/16),a:axes.map(mirror),l:[w,h,d].map(k=>(k/2+g)*r.scaler/16)})}
frames.push(boxes)}
out[n]=frames

}
const windows={Apatosaurus:[15,25],Europasaurus:[15,23],Dicraeosaurus:[11,21],Shunosaurus:[10,18]}
const selected=names
const kicks=["Austrosaurus","Brachiosaurus","Camarasaurus","Diplodocus","Giraffatitan","Lusotitan","Mamenchisaurus","Omeisaurus","Phuwiangosaurus","Spinophorosaurus"]
let bytes=[]
const int=x=>{let b=Buffer.alloc(4);b.writeInt32BE(x);bytes.push(b)}
const float=x=>{if(!Number.isFinite(x))throw Error("Invalid geometry");let b=Buffer.alloc(4);b.writeFloatBE(x);bytes.push(b)}
int(selected.length)
for(let n of selected){
 const r=rigs[n],tail=n==='Dicraeosaurus'||n==='Shunosaurus'
 let [start,end]=windows[n]||(kicks.includes(n)?[8,n==="Austrosaurus"||n==="Phuwiangosaurus"?11:n==="Camarasaurus"?14:13]:null)||[Math.ceil(r.hit*.70),Math.floor(r.hit*1.30)]
 let frames=out[n].slice(start*4,end*4+1).map(f=>f.filter(b=>kicks.includes(n)?/^(leftArm[23]|leftHand|lowerarmleft|handleft)$/i.test(b.p):tail?/^tail/i.test(b.p):/^(neck|head|jaw)/i.test(b.p)))
 if(!frames[0].length)throw Error(n)
 int(n.length);bytes.push(Buffer.from(n));int(start);int(end);int(frames[0].length)
 for(let b of frames[0])b.l.forEach(float)
 for(let f of frames)for(let b of f){b.c.forEach(float);b.a.flat().forEach(float)}
}
fs.writeFileSync('sweeps.bin.gz',require('zlib').gzipSync(Buffer.concat(bytes)))
}
fs.copyFileSync('sweeps.bin.gz',path.join(project,'src/main/resources/assets/lepidodendron/sweeps.bin.gz'))
process.chdir(project)
fs.rmSync(temp,{recursive:true,force:true})
