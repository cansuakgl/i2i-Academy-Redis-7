package com.example;
import com.google.gson.Gson;
import java.util.List;
import java.util.UUID;
import redis.clients.jedis.HostAndPort;
import redis.clients.jedis.UnifiedJedis;

public class RedisPersonApp {
    private static final String REDIS_HOST = "localhost";
    private static final int REDIS_PORT = 6379;
    private static final int PERSON_COUNT = 10_000;
    private static final Gson GSON = new Gson();

    public static void main(String[] args) {
        try (UnifiedJedis jedis = new UnifiedJedis(new HostAndPort(REDIS_HOST, REDIS_PORT))) {
            String pong = jedis.ping();
            System.out.println("Connected to Redis. PING response: " + pong);

            jedis.flushDB();

            String[] personKeys = new String[PERSON_COUNT];
            long insertStart = System.currentTimeMillis();
            for (int i = 0; i < PERSON_COUNT; i++) {
                String id = UUID.randomUUID().toString();
                Person person = new Person(id, "Person " + (i + 1), 18 + ((i + 1) % 50));
                String key = "person:" + person.getId();

                jedis.jsonSet(key, GSON.toJson(person));
                personKeys[i] = key;
            }
            long insertEnd = System.currentTimeMillis();
            System.out.println("Inserted " + PERSON_COUNT + " Person objects in " + (insertEnd - insertStart) + " ms.");

            long fetchStart = System.currentTimeMillis();
            List<String> sampleKeys = List.of(
                personKeys[0],
                personKeys[PERSON_COUNT / 2],
                personKeys[PERSON_COUNT - 1]
            );
            for (String key : personKeys) {
                if (sampleKeys.contains(key)) {
                    Person person = jedis.jsonGet(key, Person.class);
                    System.out.println("Fetched sample: " + person);
                }
            }
            long fetchEnd = System.currentTimeMillis();
            System.out.println("Retrieved " + PERSON_COUNT + " Person objects in " + (fetchEnd - fetchStart) + " ms.");
        }
    }
}
