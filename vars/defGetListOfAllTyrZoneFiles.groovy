import groovy.json.JsonSlurper;

import paxdei.common;
import paxdei.common.apilist;

def call(){
  def API_RESPONSE = sh 
    script:"curl -sL ${PAXDEI_GAMING_TOOLS.buildURL(API_URL_LIST.PAXDEI_GAMING_TOOLS,PAXDEI_GAMING_TOOLS.GET_ALL_MARKETS)}", returnStdout: true;
  def SLURPER = new JsonSlurper().parseText(API_RESPONSE)
  return SLURPER.findAll{ it ==~ /.*tyr.*/ }.toString();
}
