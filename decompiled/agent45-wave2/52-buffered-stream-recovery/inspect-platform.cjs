'use strict';
const L=require('./lib.cjs');
const cfg=L.load(L.owned+'/config.json');
L.input(cfg.jdk17+'/lib/ct.sym');
L.json(L.owned+'/runtime-lineage.json',{
  node:{executable:process.execPath,version:process.version,sha256:L.sha(L.input(process.execPath))},
  process_architecture:process.arch,platform:process.platform,
  qualification:'Installed executable/module-image/JVM and compiler signature inputs are pinned. This is not a byte inventory of every JDK runtime file.'
});
const jdk=L.run('javap-platform-io-jdk17',cfg.jdk17+'/bin/javap.exe',['-p','-s','java.io.InputStream','java.io.ByteArrayOutputStream']);
L.check(jdk.exit_code===0,'Platform API disassembly');
const lombok=L.run('javap-genuine-lombok-generated',cfg.jdk17+'/bin/javap.exe',['-classpath',L.abs(cfg.lombok),'-p','-s','-v','lombok.Generated']);
L.check(lombok.exit_code===0,'Genuine Lombok annotation disassembly');
L.check(L.read(jdk.stdout).includes('public int read(byte[]) throws java.io.IOException;'),'Platform read(byte[]) checked contract');
L.check(L.read(jdk.stdout).includes('public synchronized void write(byte[], int, int);'),'ByteArrayOutputStream.write has no checked exception declaration');
L.check(L.read(lombok.stdout).includes('java.lang.annotation.RetentionPolicy;.CLASS'),'Genuine Lombok CLASS retention');
console.log(JSON.stringify({status:'PLATFORM_AND_LOMBOK_INSPECTED',target_execution:false,receipts:2},null,2));
