package com.musa.jftjapanese.util

/**
 * Data urutan goresan KanjiVG (perbaikan bug A8).
 * File SVG asli KanjiVG dibundel di assets/kanjivg/<kode heksadesimal 5 digit>.svg,
 * misalnya 日 (U+65E5) -> kanjivg/065e5.svg. Setiap elemen <path> di dalam SVG adalah
 * satu goresan, dan urutan elemen di dokumen adalah urutan goresan yang benar.
 */
object KanjiSvg {
 /** Nama berkas aset untuk satu karakter kanji tunggal; null jika bukan satu karakter. */
 fun assetPath(character: String): String? {
  val ch = character.singleOrNull() ?: return null
  return "kanjivg/" + ch.code.toString(16).padStart(5, '0') + ".svg"
 }

 private val pathRegex = Regex("""<path[^>]*\sd="([^"]+)"""")
 private val numberPosRegex = Regex("""<text transform="matrix\(1 0 0 1 ([\d.]+) ([\d.]+)\)"[^>]*>(\d+)</text>""")

 /** Daftar data path (atribut d) per goresan, sesuai urutan goresan. */
 fun strokePaths(svgText: String): List<String> =
  pathRegex.findAll(svgText).map{ it.groupValues[1] }.toList()

 /** Posisi label nomor goresan dari KanjiVG: Triple(nomor, x, y) dalam koordinat viewBox 109x109. */
 fun strokeNumberPositions(svgText: String): List<Triple<Int, Float, Float>> =
  numberPosRegex.findAll(svgText).map{
   Triple(it.groupValues[3].toInt(), it.groupValues[1].toFloat(), it.groupValues[2].toFloat())
  }.toList()
}
