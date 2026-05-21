#!/bin/bash

echo "-------------- Pridesys dynamic API CI/CD ---------------"
#var=`cd /home/rajuan/OfficeProjects/Pridebook_mahmud/pride-book-pro-backend/com.pridesyserp.app; JAVA_HOME=/opt/jdk8/jdk1.8.0_301 /usr/local/netbeans-12.5/netbeans/java/maven/bin/mvn clean install`
#echo $var
#gnome-terminal --tab -e "htop" --tab -e "top"
# gnome-terminal -- sh -c "bash -c \"!!; exec bash\""
# ssh prde@192.168.111.161

# SCRIPTS='cd /home/prde/garments-production/production/pb-gateway-erp/app; ls'
# test='-t 'bash -l -c "ls;bash"''
# for SCRIPT in ${SCRIPTS} ; do
#     echo ${SCRIPT}
# done

rmtpasswrd=juba13
sshpass -p $rmtpasswrd ssh -o StrictHostKeyChecking=no prde@192.168.111.161 -t 'bash -l -c "cd /home/prde/garments-production/production/pb-gateway-erp/app; ls; mv test.txt test.txt_'`date +%d%m%Y_%H:%M_rajuan`'; bash"'

# for SCRIPT in ${SCRIPTS} ; do
#     echo ${SCRIPT}
# done
exit
# gnome-terminal --tab --title=localTab -- bash -c "sshpass -p$rmtpasswrd scp -o UserKnownHostsFile=/dev/null -o StrictHostKeyChecking=no /home/rajuan/OfficeProjects/Pridebook_mahmud/pride-book-pro-backend/com.pridesyserp.app/target/test.txt prde@192.168.111.161:/home/prde/garments-production/production/pb-gateway-erp/app ;bash"
gnome-terminal --tab "sshpass -p$rmtpasswrd scp -o UserKnownHostsFile=/dev/null -o StrictHostKeyChecking=no /home/rajuan/OfficeProjects/Pridebook_mahmud/pride-book-pro-backend/com.pridesyserp.app/target/test.txt prde@192.168.111.161:/home/prde/garments-production/production/pb-gateway-erp/app"
# SCP - copy the script file from Current Directory to Remote Server 
# sshpass -p$rmtpasswrd scp -o UserKnownHostsFile=/dev/null -o StrictHostKeyChecking=no /home/rajuan/OfficeProjects/Pridebook_mahmud/pride-book-pro-backend/com.pridesyserp.app/target/test.txt prde@192.168.111.161:/home/prde/garments-production/production/pb-gateway-erp/app
# Take Rest for 5 Seconds
	sleep 5
	exit
sshpass -p $rmtpasswrd ssh -o StrictHostKeyChecking=no prde@192.168.111.161 -t 'bash -l -c "cd /home/prde/garments-production/production/pb-gateway-erp/app; ls; bash"'	
# # cd /home/prde/garments-production/production/pb-gateway-erp/app
# # ls
# echo "File upload done"
# ls