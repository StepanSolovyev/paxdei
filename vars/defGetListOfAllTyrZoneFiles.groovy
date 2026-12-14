import groovy.json.JsonSlurper;

import paxdei.common;

def call(){
  def API_RESPONSE = sh script:"curl -sL https://data-cdn.gaming.tools/paxdei/market/index.json", returnStdout: true;
  def SLURPER = new JsonSlurper().parseText(API_RESPONSE)
  return SLURPER.findAll{ it ==~ /.*tyr.*/ }.toString();
}
