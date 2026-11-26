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
}
