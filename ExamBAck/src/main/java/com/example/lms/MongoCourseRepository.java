package com.example.lms;

import com.mongodb.ConnectionString;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.mongodb.client.model.Filters.eq;

public class MongoCourseRepository implements CourseRepository {
    private static final Logger log = LoggerFactory.getLogger(MongoCourseRepository.class);
    private final MongoClient client;
    private final MongoCollection<Document> collection;

    public MongoCourseRepository(String uri, String databaseName) {
        this.client = MongoClients.create(new ConnectionString(uri));
        MongoDatabase db = client.getDatabase(databaseName);
        this.collection = db.getCollection("courses");
    }

    @Override
    public Course create(Course course) {
        String id = course.getId() == null ? UUID.randomUUID().toString() : course.getId();
        Document doc = toDocument(new Course(id, course.getTitle(), course.getDescription(), course.getInstructor(), course.getDurationHours()));
        collection.insertOne(doc);
        return fromDocument(doc);
    }

    @Override
    public Optional<Course> findById(String id) {
        Document doc = collection.find(eq("_id", id)).first();
        return Optional.ofNullable(doc).map(this::fromDocument);
    }

    @Override
    public List<Course> findAll() {
        List<Course> list = new ArrayList<>();
        for (Document doc : collection.find()) {
            list.add(fromDocument(doc));
        }
        return list;
    }

    @Override
    public Course update(Course course) {
        Document replacement = toDocument(course);
        collection.replaceOne(eq("_id", course.getId()), replacement);
        return course;
    }

    @Override
    public boolean delete(String id) {
        return collection.deleteOne(eq("_id", id)).getDeletedCount() > 0;
    }

    private Document toDocument(Course course) {
        Document doc = new Document();
        doc.put("_id", course.getId());
        doc.put("title", course.getTitle());
        doc.put("description", course.getDescription());
        doc.put("instructor", course.getInstructor());
        doc.put("durationHours", course.getDurationHours());
        return doc;
    }

    private Course fromDocument(Document doc) {
        return new Course(
                doc.getString("_id"),
                doc.getString("title"),
                doc.getString("description"),
                doc.getString("instructor"),
                doc.getInteger("durationHours", 0)
        );
    }

    @Override
    public void close() {
        log.info("Closing Mongo client");
        client.close();
    }
}
