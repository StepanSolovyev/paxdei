def call(long  TIMESTAMP){
  def date = new Date(TIMESTAMP * 1000L)
  return date.format("yyyy-MM-dd HH:mm:ss", TimeZone.getTimeZone("UTC"))
}
