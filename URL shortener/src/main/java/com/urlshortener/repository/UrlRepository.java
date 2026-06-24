package com.urlshortener.repository;

import com.google.cloud.firestore.*;
import com.urlshortener.model.Url;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UrlRepository {

    private static final String COLLECTION = "urls";

    @Autowired
    private Firestore firestore;

    public void save(Url url) throws Exception {
        firestore.collection(COLLECTION).document(url.getShortCode()).set(url);
    }

    public Url findByShortCode(String shortCode) throws Exception {
        DocumentReference docRef = firestore.collection(COLLECTION).document(shortCode);
        DocumentSnapshot snapshot = docRef.get().get();

        if (snapshot.exists()) {
            return snapshot.toObject(Url.class);
        }
        return null;

    }

    public void incrementClick(String shortCode) {
        firestore.collection(COLLECTION)
                .document(shortCode)
                .update("clickCount", FieldValue.increment(1));
    }
}
