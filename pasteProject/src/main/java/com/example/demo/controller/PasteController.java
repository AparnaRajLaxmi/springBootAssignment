//package com.example.demo.controller;
//
//import com.example.demo.entity.Paste;
//import com.example.demo.service.PasteService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Map;
//
//@Controller
//@RequestMapping
//public class PasteController {
//
//    private final PasteService service;
//
//    public PasteController(PasteService service) {
//        this.service = service;
//    }
//
//    @GetMapping("/api/healthz")
//    @ResponseBody
//    public Map<String, Boolean> health() {
//        return Map.of("ok", true);
//    }
//
//    @PostMapping(value = "/api/pastes", consumes = "application/json")
//    @ResponseBody
//    public ResponseEntity<?> createJson(@RequestBody Map<String, Object> req) {
//
//        String content = (String) req.get("content");
//        Integer ttl = (Integer) req.get("ttl_seconds");
//        Integer maxViews = (Integer) req.get("max_views");
//
//        if (content == null || content.isBlank()) {
//            return ResponseEntity.badRequest()
//                    .body(Map.of("error", "content is required"));
//        }
//
//        Paste paste = service.create(content, ttl, maxViews);
//
//        return ResponseEntity.ok(
//                Map.of(
//                        "id", paste.getId(),
//                        "url", "http://localhost:9090/p/" + paste.getId()
//                )
//        );
//    }
//    
//    @PostMapping(value = "/api/pastes", consumes = "application/x-www-form-urlencoded")
//    @ResponseBody
//    public ResponseEntity<?> createForm(
//            @RequestParam String content,
//            @RequestParam(required = false) Integer ttl_seconds,
//            @RequestParam(required = false) Integer max_views) {
//
//        if (content == null || content.isBlank()) {
//            return ResponseEntity.badRequest()
//                    .body("Content required");
//        }
//
//        Paste paste = service.create(content, ttl_seconds, max_views);
//
//        return ResponseEntity.ok(
//                "Paste created: http://localhost:9090/p/" + paste.getId()
//        );
//    }
//
//    @GetMapping("/api/pastes/{id}")
//    @ResponseBody
//    public ResponseEntity<?> fetchApi(@PathVariable Long id) {
//        try {
//            Paste paste = service.getValid(id);
//
//            return ResponseEntity.ok(
//                    Map.of(
//                            "content", paste.getContent(),
//                            "remaining_views",
//                            paste.getMaxViews() == null ? null :
//                                    paste.getMaxViews() - paste.getCurrentViews(),
//                            "expires_at", paste.getExpiresAt()
//                    )
//            );
//        } catch (Exception e) {
//            return ResponseEntity.status(404)
//                    .body(Map.of("error", "Paste not found or expired"));
//        }
//    }
//
//    @GetMapping("/p/{id}")
//    public String viewHtml(@PathVariable Long id, Model model) {
//        try {
//            Paste paste = service.getValid(id);
//            model.addAttribute("text", paste.getContent());
//            return "paste";
//        } catch (Exception e) {
//            return "404";
//        }
//    }
//
//    @GetMapping("/create")
//    public String createPage() {
//        return "create";
//    }
//}


package com.example.demo.controller;

import com.example.demo.entity.Paste;
import com.example.demo.service.PasteService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.Map;

@Controller
@RequestMapping
public class PasteController {

    private final PasteService service;

    public PasteController(PasteService service) {
        this.service = service;
    }

    @GetMapping("/api/healthz")
    @ResponseBody
    public Map<String, Boolean> health() {
        return Map.of("ok", true);
    }

    @PostMapping(value = "/api/pastes", consumes = "application/json")
    @ResponseBody
    public ResponseEntity<?> createJson(@RequestBody Map<String, Object> req) {

        String content = (String) req.get("content");
        Integer ttl = (Integer) req.get("ttl_seconds");
        Integer maxViews = (Integer) req.get("max_views");

        if (content == null || content.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "content is required"));
        }

        Paste paste = service.create(content, ttl, maxViews);

        String baseUrl = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .build()
                .toUriString();

        return ResponseEntity.ok(
                Map.of(
                        "id", paste.getId(),
                        "url", baseUrl + "/p/" + paste.getId()
                )
        );
    }

    @PostMapping(value = "/api/pastes", consumes = "application/x-www-form-urlencoded")
    @ResponseBody
    public ResponseEntity<?> createForm(
            @RequestParam String content,
            @RequestParam(required = false) Integer ttl_seconds,
            @RequestParam(required = false) Integer max_views) {

        if (content == null || content.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Content required");
        }

        Paste paste = service.create(content, ttl_seconds, max_views);

        String baseUrl = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .build()
                .toUriString();

        return ResponseEntity.ok(
                "Paste created: " + baseUrl + "/p/" + paste.getId()
        );
    }

    @GetMapping("/api/pastes/{id}")
    @ResponseBody
    public ResponseEntity<?> fetchApi(@PathVariable Long id) {
        try {
            Paste paste = service.getValid(id);

            return ResponseEntity.ok(
                    Map.of(
                            "content", paste.getContent(),
                            "remaining_views",
                            paste.getMaxViews() == null ? null :
                                    paste.getMaxViews() - paste.getCurrentViews(),
                            "expires_at", paste.getExpiresAt()
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", "Paste not found or expired"));
        }
    }

    @GetMapping("/p/{id}")
    public String viewHtml(@PathVariable Long id, Model model) {
        try {
            Paste paste = service.getValid(id);
            model.addAttribute("text", paste.getContent());
            return "paste";
        } catch (Exception e) {
            return "404";
        }
    }

    @GetMapping("/create")
    public String createPage() {
        return "create";
    }
}

