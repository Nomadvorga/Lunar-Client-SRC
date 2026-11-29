"""Inert javap of installed javac lowering only; no target or fixture execution."""
from work import *

def main():
    for version in ['17.0.19.10','21.0.11.10','25.0.4.7']:
        jdk=pathlib.Path('C:/Program Files/Eclipse Adoptium')/('jdk-'+version+'-hotspot')
        pin([jdk/'bin/java.exe',jdk/'bin/javac.exe',jdk/'bin/javap.exe',jdk/'lib/modules',jdk/'lib/ct.sym',jdk/'release'])
        receipt=run('inspect-javac-'+version+'-Gen',[jdk/'bin/javap.exe','-p','-c','--module','jdk.compiler','com.sun.tools.javac.jvm.Gen'])
        lines=receipt['stdout'].splitlines();chunks=[]
        for i,line in enumerate(lines):
            if 'void genSync(' in line or 'visitSynchronized(' in line:chunks.append('\n'.join(lines[i:i+115]))
        save(EV/('javac-'+version+'-monitor-lowering.json'),{'chunks':chunks,'full_command_receipt':rel(EV/'commands'/('inspect-javac-'+version+'-Gen.json')),'inspection_only':True})
        print(version,'\n'.join(chunks))

if __name__=='__main__':main()
