import groovy.json.JsonSlurper;

import paxdei.common;
import paxdei.common.apilist;


def call(){
  def API_RESPONSE = sh script:"curl -sL ${API_COMMON.buildURL()}", returnStdout: true;
  def SLURPER = new JsonSlurper().parseText(API_RESPONSE)
  return SLURPER.findAll{ it ==~ /.*tyr.*/ }.toString();
}
