## Redis Java Demo

This is a small Java project that connects to a local Redis instance, creates 10,000 dummy `Person` objects, stores them in Redis as JSON, and reads them back.

#### Requirements 

- Java 17
- Maven
- Docker

#### Run Redis

```powershell
docker run -d --name redis-local -p 6379:6379 redis:latest
```

#### Run the App

```powershell
mvn compile
mvn exec:java
```

#### What the App Does

- Connects to Redis on `localhost:6379`
- Creates 10,000 `Person` objects
- Uses UUID-based Redis keys like `person:<uuid>`
- Stores each person as Redis JSON
- Reads the records back and prints a few samples

#### Main Files

- [src/main/java/com/example/RedisPersonApp.java](C:/Users/PC1/Desktop/Redis/src/main/java/com/example/RedisPersonApp.java)
- [src/main/java/com/example/Person.java](C:/Users/PC1/Desktop/Redis/src/main/java/com/example/Person.java)
- [pom.xml](C:/Users/PC1/Desktop/Redis/pom.xml)
