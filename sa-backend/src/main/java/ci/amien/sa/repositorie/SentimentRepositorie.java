package ci.amien.sa.repositorie;

import ci.amien.sa.Enum.TypeSentiment;
import ci.amien.sa.entites.Sentiment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SentimentRepositorie extends JpaRepository<Sentiment, Integer> {
    List<Sentiment> findByType(TypeSentiment type);
}
