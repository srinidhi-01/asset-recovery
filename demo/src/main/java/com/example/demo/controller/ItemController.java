package com.example.demo.controller;

import com.example.demo.dto.ClaimRequest;
import com.example.demo.model.Item;
import com.example.demo.repository.ItemRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemRepository repo;

    // =========================
    // GET ALL ITEMS
    // =========================
    @GetMapping
    public List<Item> getAllItems() {
        return repo.findAll();
    }

    // =========================
    // GET SINGLE ITEM BY ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        Item item = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        return ResponseEntity.ok(item);
    }

    // =========================
    // GET QUESTIONS FOR ITEM
    // =========================
    @GetMapping("/{id}/questions")
    public ResponseEntity<?> getQuestions(@PathVariable Long id) {

        Item item = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (!"Found".equalsIgnoreCase(item.getType().trim())) {
            return ResponseEntity.badRequest().body("No questions for lost items");
        }

        return ResponseEntity.ok(
                new QuestionsResponse(
                        item.getQuestion1(),
                        item.getQuestion2(),
                        item.getQuestion3()
                )
        );
    }

    // =========================
    // ADD ITEM WITH IMAGE
    // =========================
    @PostMapping
    public Item addItem(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("type") String type,
            @RequestParam("location") String location,
            @RequestParam("image") MultipartFile file,

            @RequestParam(required = false) String finderName,
            @RequestParam(required = false) String finderEmail,
            @RequestParam(required = false) String finderPhone,

            @RequestParam(required = false) String question1,
            @RequestParam(required = false) String question2,
            @RequestParam(required = false) String question3,

            @RequestParam(required = false) String answer1,
            @RequestParam(required = false) String answer2,
            @RequestParam(required = false) String answer3

    ) throws IOException {

        // --------------------------
        // SAVE IMAGE
        // --------------------------
        String uploadDir = "uploads/";
        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Files.copy(file.getInputStream(), uploadPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);

        // --------------------------
        // CREATE ITEM
        // --------------------------
        Item item = new Item();
        item.setTitle(title.trim());
        item.setDescription(description.trim());
        item.setType(type.trim());
        item.setLocation(location.trim());
        item.setImageUrl(fileName);
        item.setClaimed(false);

        // Only set finder info, questions, answers if type is "Found"
        if ("Found".equalsIgnoreCase(type.trim())) {

            // =====================
            // BACKEND SAFETY CHECK
            // =====================
            if (question1 == null || question1.isBlank() ||
                question2 == null || question2.isBlank() ||
                question3 == null || question3.isBlank() ||
                answer1 == null || answer1.isBlank() ||
                answer2 == null || answer2.isBlank() ||
                answer3 == null || answer3.isBlank()) {

                throw new RuntimeException("All questions and answers are required for Found items");
            }

            // Set finder info
            item.setFinderName(finderName != null ? finderName.trim() : null);
            item.setFinderEmail(finderEmail != null ? finderEmail.trim() : null);
            item.setFinderPhone(finderPhone != null ? finderPhone.trim() : null);

            // Set questions and answers
            item.setQuestion1(question1.trim());
            item.setQuestion2(question2.trim());
            item.setQuestion3(question3.trim());

            item.setAnswer1(answer1.trim());
            item.setAnswer2(answer2.trim());
            item.setAnswer3(answer3.trim());
        }

        return repo.save(item);
    }

    // =========================
    // VERIFY & CLAIM ITEM
    // =========================
    @PostMapping("/{id}/claim")
    public ResponseEntity<?> claimItem(
            @PathVariable Long id,
            @RequestBody ClaimRequest request) {

        Item item = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (!"Found".equalsIgnoreCase(item.getType().trim())) {
            return ResponseEntity.badRequest().body("Cannot claim a lost item");
        }

        boolean correct =
                item.getAnswer1() != null &&
                item.getAnswer2() != null &&
                item.getAnswer3() != null &&
                item.getAnswer1().trim().equalsIgnoreCase(request.getAnswer1().trim()) &&
                item.getAnswer2().trim().equalsIgnoreCase(request.getAnswer2().trim()) &&
                item.getAnswer3().trim().equalsIgnoreCase(request.getAnswer3().trim());

        if (!correct) {
            return ResponseEntity.badRequest().body("Wrong answers");
        }

        item.setClaimed(true);
        repo.save(item);

        return ResponseEntity.ok(
                new ContactResponse(
                        item.getFinderName(),
                        item.getFinderEmail(),
                        item.getFinderPhone()
                )
        );
    }

    // =========================
    // CONTACT RESPONSE CLASS
    // =========================
    static class ContactResponse {

        private String finderName;
        private String finderEmail;
        private String finderPhone;

        public ContactResponse(String finderName, String finderEmail, String finderPhone) {
            this.finderName = finderName;
            this.finderEmail = finderEmail;
            this.finderPhone = finderPhone;
        }

        public String getFinderName() {
            return finderName;
        }

        public String getFinderEmail() {
            return finderEmail;
        }

        public String getFinderPhone() {
            return finderPhone;
        }
    }

    // =========================
    // QUESTIONS RESPONSE CLASS
    // =========================
    static class QuestionsResponse {

        private String question1;
        private String question2;
        private String question3;

        public QuestionsResponse(String question1, String question2, String question3) {
            this.question1 = question1;
            this.question2 = question2;
            this.question3 = question3;
        }

        public String getQuestion1() {
            return question1;
        }

        public String getQuestion2() {
            return question2;
        }

        public String getQuestion3() {
            return question3;
        }
    }
    // =========================
// DELETE ITEM BY ID
// =========================
@DeleteMapping("/{id}")
public ResponseEntity<?> deleteItem(@PathVariable Long id) {

    Item item = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Item not found"));

    // Optional: Delete image file also
    try {
        Path imagePath = Paths.get("uploads/").resolve(item.getImageUrl());
        Files.deleteIfExists(imagePath);
    } catch (IOException e) {
        e.printStackTrace();
    }

    repo.deleteById(id);

    return ResponseEntity.ok("Item deleted successfully");
}

}
