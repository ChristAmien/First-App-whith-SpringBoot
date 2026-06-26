package ci.amien.sa.services;

import ci.amien.sa.Enum.TypeSentiment;
import ci.amien.sa.entites.Sentiment;
import ci.amien.sa.entites.Users;
import ci.amien.sa.repositorie.SentimentRepositorie;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SentimentService {

    private UsersServices userService;
    private SentimentRepositorie sentimentRepositorie;

    public SentimentService(UsersServices userService, SentimentRepositorie sentimentRepositorie) {
        this.userService = userService;
        this.sentimentRepositorie = sentimentRepositorie;
    }


    public Sentiment createSentiment(Sentiment sentiment){

        if(sentiment.getUser() == null){
            throw new RuntimeException("Le user est null dans le sentiment");
        }

        Users user = this.userService.readsOrCreate(sentiment.getUser());

        sentiment.setUser(user);

        if (sentiment.getTexte().contains("pas")){
            sentiment.setType(TypeSentiment.NEGATIF);
        }else {
            sentiment.setType(TypeSentiment.POSITIF);
        }
        return this.sentimentRepositorie.save(sentiment);
    }

    public List<Sentiment> search(TypeSentiment type) {
        if(type == null) {
            return this.sentimentRepositorie.findAll();
        }else{
            return this.sentimentRepositorie.findByType(type);
        }
    }

    public void delete(int id) {
        this.sentimentRepositorie.deleteById(id);
    }

}