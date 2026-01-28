package com.example.demo.service;



	import com.example.demo.entity.Paste;
	import com.example.demo.repository.PasteRepository;
	import org.springframework.stereotype.Service;
	import org.springframework.transaction.annotation.Transactional;

	import java.time.LocalDateTime;

	@Service
	public class PasteService {

	    private final PasteRepository repo;

	    public PasteService(PasteRepository repo) {
	        this.repo = repo;
	    }

	    public Paste create(String content, Integer ttl, Integer maxViews) {
	        Paste p = new Paste();
	        p.setContent(content);
	        p.setCreatedAt(LocalDateTime.now());
	        p.setCurrentViews(0);
	        p.setMaxViews(maxViews);

	        if (ttl != null) {
	            p.setExpiresAt(LocalDateTime.now().plusSeconds(ttl));
	        }
	        return repo.save(p);
	    }

	    @Transactional
	    public Paste getValid(Long id) {
	        Paste p = repo.findById(id).orElseThrow();

	        if (p.getExpiresAt() != null &&
	            LocalDateTime.now().isAfter(p.getExpiresAt())) {
	            throw new RuntimeException();
	        }

	        if (p.getMaxViews() != null &&
	            p.getCurrentViews() >= p.getMaxViews()) {
	            throw new RuntimeException();
	        }

	        p.setCurrentViews(p.getCurrentViews() + 1);
	        return p;
	    }
	}




