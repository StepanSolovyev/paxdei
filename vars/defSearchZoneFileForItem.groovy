import groovy.json.JsonSlurper;

def call(String JSON_URL,String ITEM_NAME){
  def API_RESPONSE = sh script:"curl -sL ${JSON_URL}", returnStdout: true;
  def SLURPER = new JsonSlurper().parseText(API_RESPONSE)
  def ITEMS_FOUND = SLURPER.findAll{ it ==~ /.*${ITEM_NAME}.*/ };
  return ITEMS_FOUND.collect { it.subMap(['creation_date', 'last_seen','quantity','price'])};
}
