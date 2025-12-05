#!/bin/sh

# 复制项目的文件到对应docker路径，便于一键生成镜像。
usage() {
	echo "Usage: sh copy.sh"
	exit 1
}


# copy sql
echo "begin copy sql "
#cp ../sql/proflowhub_20240305.sql ./mysql/db
#cp ../sql/proflowhub_nacos_20240423.sql ./mysql/db

# copy html
echo "begin copy html "
#cp -r ../proflowhub-ui/dist/** ./nginx/html/dist


# copy jar
echo "begin copy proflowhub-gateway "
cp ../proflowhub-gateway/target/proflowhub-gateway.jar ./proflowhub/gateway/jar

echo "begin copy proflowhub-auth "
cp ../proflowhub-auth/target/proflowhub-auth.jar ./proflowhub/auth/jar

echo "begin copy proflowhub-monitor "
cp ../proflowhub-monitor/target/proflowhub-monitor.jar  ./proflowhub/monitor/jar

echo "begin copy proflowhub-system "
cp ../proflowhub-modules/proflowhub-system/target/proflowhub-system.jar ./proflowhub/modules/system/jar

echo "begin copy proflowhub-job "
cp ../proflowhub-modules/proflowhub-job/target/proflowhub-job.jar ./proflowhub/modules/job/jar

echo "begin copy proflowhub-gen "
cp ../proflowhub-modules/proflowhub-gen/target/proflowhub-gen.jar ./proflowhub/modules/gen/jar

echo "begin copy proflowhub-project "
cp ../proflowhub-modules/proflowhub-project/target/proflowhub-project.jar ./proflowhub/modules/project/jar

echo "begin copy proflowhub-workflow "
cp ../proflowhub-modules/proflowhub-workflow/target/proflowhub-workflow.jar ./proflowhub/modules/workflow/jar

