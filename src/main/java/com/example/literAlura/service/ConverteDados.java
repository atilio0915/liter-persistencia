package service;

public class ConverteDados implements IConverteDados {
    private ObjectMapper mapper = newObjectMapper();

    @Override
    public <T> T obterDados(String json, Class<T> classe ){
        try{
            return mapper.readValue(json, classe);
        }catch(JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
// tentamos converter o json recebido para uma clsse caso nao consiga trate com uam exceção
}
