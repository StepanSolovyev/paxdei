import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

def call(def LINUXDATE){
  def formatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH)
  ZonedDateTime zdt = ZonedDateTime.parse(LINUXDATE, formatter)
  return zdt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
}
