import groovy.json.JsonSlurper;

def call(){
  def API_RESPONSE = sh script:"curl -sL https://data-cdn.gaming.tools/paxdei/market/index.json", returnStdOut:true;
  // def KERYS_URLS = new JsonSlurper().parseText(API_RESPONSE)
  return API_RESPONSE;
}
