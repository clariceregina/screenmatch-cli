package br.com.alura.screenmatch.service.translation;

import br.com.alura.screenmatch.service.ApiConsumption;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URLEncoder;

public class MyMemoryQuery {
    public static String getTranslation(String text) {

        ObjectMapper mapper = new ObjectMapper();
        ApiConsumption consumption = new ApiConsumption();
        String urlText = URLEncoder.encode(text);
        String urlLangpair = URLEncoder.encode("en|es-PE");
        String url = "https://api.mymemory.translated.net/get?q=" + urlText + "&langpair=" + urlLangpair;
        String json = consumption.getData(url);

        TranslationData translationData;
        try {
            translationData = mapper.readValue(json, TranslationData.class);
        } catch (
                JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return translationData.responseData().translatedText();
    }
}
