package ci.amien.sa.controller;

import ci.amien.sa.Enum.TypeSentiment;
import ci.amien.sa.entites.Sentiment;
import ci.amien.sa.services.SentimentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.ACCEPTED;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(path = "sentiment", produces = APPLICATION_JSON_VALUE)
public class SentimentController {

    private SentimentService sentimentService;

    public SentimentController(SentimentService sentimentService) {
        this.sentimentService = sentimentService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    public Sentiment createSentiment(@RequestBody Sentiment sentiment){
        return this.sentimentService.createSentiment(sentiment);
    }

    @GetMapping
    public @ResponseBody List<Sentiment> search(@RequestParam(required = false) TypeSentiment type){
        return this.sentimentService.search(type);
    }

    @ResponseStatus(ACCEPTED)
    @DeleteMapping(path = "{id}")
    public void delete(@PathVariable int id){
        this.sentimentService.delete(id);
    }

}
