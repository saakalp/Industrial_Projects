package com.batchtrack.BatchTrack.service;

import com.batchtrack.BatchTrack.Entity.BatchEntry;
import com.batchtrack.BatchTrack.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BatchEntryService
{
    @Autowired
    private BatchEntryRepository batchEntryRepository;

    public void saveEntry(BatchEntry batchEntry) {
        batchEntryRepository.save(batchEntry);
    }

    //R-> Read -> GET
    public List<BatchEntry>getAll()
    {
        return batchEntryRepository.findAll();
    }

    //R-> Read -> GET
    public Optional<BatchEntry> findById(ObjectId id)
    {
        return batchEntryRepository.findById(id);
    }

    //D -> Delete -> Delete
    public void deleteById(ObjectId id)
    {
        batchEntryRepository.deleteById(id);
    }
}
