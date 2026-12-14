import groovy.json.JsonSlurper;

def call(String JSON_URL,String ITEM_NAME){
  def API_RESPONSE = sh script:"curl -sL ${JSON_URL}", returnStdout: true;
  def SLURPER = new JsonSlurper().parseText(API_RESPONSE)
  def ITEMS_FOUND = SLURPER.findAll{ it ==~ /.*${ITEM_NAME}.*/ };
  def remap = ITEMS_FOUND.collect { it.subMap(['creation_date', 'last_seen','quantity','price'])}
  return remap;
}
/* item json format example
 {
    "id":"01a266a8-54ac-77f1-825a-f5296a433507",
    "avatar_hash":"e56e8eb20e16bded",
    "stall_hash":"cb4c914844db7f0a",
    "item_id":"item_material_ingot_gold",
    "creation_date":1797018637,
    "quantity":30,
    "price":1300,
    "world":"tyr",
    "domain":"kerys",
    "zone":"dolavon",
    "last_seen":1797282923}
*/
