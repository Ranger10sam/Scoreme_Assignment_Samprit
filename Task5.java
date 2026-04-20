import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.*;

public class Task5 {

    private static final Logger logger = LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {
        try {
            // FIX: Use proper exception for validation
            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {
            // FIX: Expected validation errors logged at WARN
            logger.warn("Validation failed: {}", e.getMessage());
            return new ValidationResult(false); // FIX: avoid returning null

        } catch (Exception e) {
            // FIX: Unexpected errors logged properly and rethrown
            logger.error("Unexpected error during validation", e);
            throw e;
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX: null-safe check
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {
                // FIX: Do not swallow exception, log it
                logger.error("Error processing document", e);
            }
        }
    }

    private ValidationResult runValidationRules(String content) {
        return new ValidationResult(true); // placeholder
    }

    private void saveResult(ValidationResult r) {
        // placeholder
    }
}
