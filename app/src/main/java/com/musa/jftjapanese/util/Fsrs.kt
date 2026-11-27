package com.musa.jftjapanese.util
import com.musa.jftjapanese.data.SrsCard
enum class Grade{ AGAIN, HARD, GOOD, EASY }
/** FSRS-like scheduler: interval tumbuh dari stability, Again mengulang 10 menit. */
object Fsrs {
 fun review(card:SrsCard, grade:Grade, now:Long=System.currentTimeMillis()): SrsCard {
  val day=86400000L
  card.reps++
  when(grade){
   Grade.AGAIN->{ card.lapses++; card.stability=maxOf(0.3, card.stability*0.5); card.difficulty=minOf(10.0,card.difficulty+0.5); card.dueEpoch=now+10*60*1000; card.state="relearning" }
   Grade.HARD->{ card.stability=maxOf(1.0, card.stability*1.2); card.difficulty=minOf(10.0,card.difficulty+0.2); card.dueEpoch=now+(card.stability*day).toLong(); card.state="review" }
   Grade.GOOD->{ card.stability=if(card.reps<=1) 2.5 else card.stability*2.2; card.dueEpoch=now+(card.stability*day).toLong(); card.state="review" }
   Grade.EASY->{ card.stability=if(card.reps<=1) 4.0 else card.stability*3.2; card.difficulty=maxOf(1.0,card.difficulty-0.3); card.dueEpoch=now+(card.stability*day).toLong(); card.state="review" }
  }
  return card
 }
 /** Label pratinjau: kapan kartu ini akan muncul lagi bila dinilai dengan [grade]. Tidak mengubah kartu asli. */
 fun previewLabel(card:SrsCard, grade:Grade, now:Long=System.currentTimeMillis()): String {
  val probe = review(card.copy(), grade, now)
  val ms = probe.dueEpoch - now
  return when {
   ms < 60*60*1000L -> "${maxOf(1L, ms/60000)} menit"
   ms < 86400000L -> "${maxOf(1L, ms/3600000)} jam"
   else -> { val d = ms/86400000.0; if(d % 1.0 == 0.0) "${d.toInt()} hari" else "%.1f hari".format(d).replace('.', ',') }
  }
 }
}
