package org.horizon.springlab1.service;

import org.horizon.springlab1.dto.request.CreateTagRequest;
import org.horizon.springlab1.dto.response.TagResponse;
import org.horizon.springlab1.model.Tag;
import org.horizon.springlab1.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TagService {
    private final TagRepository tagRepository;
    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }
    public void addTag(CreateTagRequest request) {
        Tag tag = new Tag();
        tag.setName(request.getName());
        tagRepository.save(tag);
    }
    public List<TagResponse> getAllTags() {
        List<TagResponse> responses = new ArrayList<>();

        for (Tag tag : tagRepository.findAll()) {
            TagResponse r = new TagResponse();
            r.setId(tag.getTag_id());
            r.setName(tag.getName());
            responses.add(r);
        }

        return responses;
    }


}
