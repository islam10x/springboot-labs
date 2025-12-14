package org.horizon.springlab1.service;


import org.horizon.springlab1.dto.request.CreatePublisherRequest;
import org.horizon.springlab1.dto.response.PublisherResponse;
import org.horizon.springlab1.model.Publisher;
import org.horizon.springlab1.repository.PublisherRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PublisherService {
    private final PublisherRepository publisherRepository;
    public PublisherService(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }
    public void addPublisher(CreatePublisherRequest request) {
        Publisher publisher = new Publisher();
        publisher.setName(request.getName());
        publisher.setAddress(request.getAddress());
        publisherRepository.save(publisher);
    }
    public List<PublisherResponse> getAllPublishers() {
        List<PublisherResponse> responses = new ArrayList<>();

        for (Publisher publisher : publisherRepository.findAll()) {
            PublisherResponse r = new PublisherResponse();
            r.setId(publisher.getPublisher_id());
            r.setName(publisher.getName());
            r.setAddress(publisher.getAddress());
            responses.add(r);
        }

        return responses;
    }

}
