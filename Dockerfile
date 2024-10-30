FROM gradle:7.5.0-jdk17
LABEL authors="jordi"

# Set the working directory inside the container
WORKDIR /opt/app

# Copy the application jar to the container
COPY ./build/libs/JordiSemester3-0.0.1-SNAPSHOT.jar .

# Run the application
ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar jordisemester3-backend-0.0.1-SNAPSHOT.jar"]
