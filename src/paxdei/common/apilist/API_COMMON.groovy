package paxdei.common.apilist;

abstract class API_COMMON{
  public static final String buildURL(String API_NAME, String FUNCTION_NAME){
    return "https://"+API_NAME+FUNCTION_NAME
  }
}
