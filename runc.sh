#!/bin/sh
# Run a class in package java111.project5 from classes on local desktop setup
#model: java -classpath classes java111.project5.PackageExercise
#ex) ./run5.sh demos VehicleFactoryTestDrive
#commandline: ./run5 ClassName, any args
java -classpath classes java111.challenges.$1 $2 $3 $4 $5 $6