package in.das.rev2.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.das.rev2.models.re.Rule;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Component
public class RuleRepository {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final String FILE_NAME = "rules.json";

    public List<Rule> getAllRules() {
        try {
            ClassPathResource resource = new ClassPathResource(FILE_NAME);
            InputStream inputStream = resource.getInputStream();
            return objectMapper.readValue(inputStream, new TypeReference<List<Rule>>() {});
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
