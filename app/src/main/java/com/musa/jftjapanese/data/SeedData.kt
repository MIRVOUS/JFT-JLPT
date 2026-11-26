package com.musa.jftjapanese.data

object SeedData {
 val decks = listOf("Time/Numbers/Counters","Actions","Food","Shopping/Money","Housing/Chores","City/Transport","Body/Medical","Work/Workplace","Procedures/Rules","Weather/Leisure","People/Interaction","Appearance/Degree")
 // 54 pelajaran Irodori: Starter (A1) 1-18, Elementary 1 (A2.1) 19-36, Elementary 2 (A2.2) 37-54
 // Format: Judul Indonesia | Kategori Can-do | Pernyataan Can-do (Indonesia)
 val lessons = listOf(
  "Salam dan Perkenalan|People/Interaction|Saya bisa menyapa dan memperkenalkan diri secara sederhana",
  "Keluarga Saya|People/Interaction|Saya bisa menceritakan keluarga saya secara sederhana",
  "Makanan Kesukaan|Food|Saya bisa mengatakan makanan yang saya suka dan tidak suka",
  "Rumah Saya|Housing/Chores|Saya bisa menjelaskan rumah dan kamar saya",
  "Kegiatan Sehari-hari|Actions|Saya bisa menceritakan jadwal harian saya",
  "Pergi Keluar Bersama|Going Out|Saya bisa mengajak teman dan menentukan waktu bertemu",
  "Belanja|Shopping/Money|Saya bisa bertanya harga dan membeli barang",
  "Liburan yang Menyenangkan|Weather/Leisure|Saya bisa menceritakan pengalaman liburan",
  "Pekerjaan Saya|Working|Saya bisa menjelaskan pekerjaan saya secara sederhana",
  "Musim dan Cuaca|Weather/Leisure|Saya bisa membicarakan musim dan cuaca",
  "Makan di Luar|Food|Saya bisa memesan makanan di restoran",
  "Kota Saya|City/Transport|Saya bisa menjelaskan kota tempat tinggal saya",
  "Bahasa dan Budaya|People/Interaction|Saya bisa bertanya arti kata dalam bahasa Jepang",
  "Akhir Pekan|Weather/Leisure|Saya bisa menceritakan rencana akhir pekan",
  "Transportasi|City/Transport|Saya bisa bertanya cara pergi ke suatu tempat",
  "Belanja Online|Shopping/Money|Saya bisa menjelaskan barang yang ingin saya beli",
  "Kesehatan|Body/Medical|Saya bisa mengatakan kondisi badan saya",
  "Rencana Masa Depan|People/Interaction|Saya bisa menceritakan harapan dan rencana saya",
  "Pergi ke Kantor Pos|Procedures/Rules|Saya bisa mengirim paket dan bertanya prosedurnya",
  "Di Tempat Kerja 1|Working|Saya bisa memahami instruksi kerja sederhana",
  "Mencari Rumah|Housing/Chores|Saya bisa bertanya tentang sewa dan fasilitas rumah",
  "Peraturan di Asrama|Procedures/Rules|Saya bisa memahami peraturan tempat tinggal",
  "Belanja Pakaian|Shopping/Money|Saya bisa bertanya ukuran dan warna pakaian",
  "Masak Bersama|Food|Saya bisa menjelaskan cara memasak sederhana",
  "Naik Kereta|City/Transport|Saya bisa membaca jadwal dan membeli tiket kereta",
  "Ke Dokter|Body/Medical|Saya bisa menjelaskan gejala sakit kepada dokter",
  "Telepon dan Pesan|People/Interaction|Saya bisa meninggalkan pesan telepon sederhana",
  "Pekerjaan Rumah|Housing/Chores|Saya bisa membagi tugas bersih-bersih",
  "Hobi Saya|Weather/Leisure|Saya bisa menceritakan hobi dan alasannya",
  "Memberi Arahan|City/Transport|Saya bisa menunjukkan arah jalan",
  "Di Bank|Procedures/Rules|Saya bisa membuka rekening dan bertanya prosedurnya",
  "Rambut dan Penampilan|Appearance/Degree|Saya bisa menjelaskan penampilan dan perubahan gaya",
  "Membandingkan Barang|Appearance/Degree|Saya bisa membandingkan harga dan kualitas barang",
  "Acara dan Festival|Weather/Leisure|Saya bisa menjelaskan acara di kota saya",
  "Laporan Kerja Sederhana|Working|Saya bisa melaporkan pekerjaan yang sudah selesai",
  "Permintaan Izin|Working|Saya bisa meminta izin dan cuti secara sopan",
  "Keselamatan Kerja|Working|Saya bisa memahami tanda dan peringatan keselamatan",
  "Mesin dan Alat|Working|Saya bisa bertanya cara memakai alat dan mesin",
  "Jadwal Shift|Working|Saya bisa membaca jadwal shift dan mengonfirmasi jam kerja",
  "Rapat dan Instruksi|Working|Saya bisa memahami instruksi dan mencatat poin penting",
  "Pengumuman di Stasiun|City/Transport|Saya bisa memahami pengumuman transportasi",
  "Formulir dan Dokumen|Procedures/Rules|Saya bisa mengisi formulir pendaftaran",
  "Pemberitahuan Penting|Procedures/Rules|Saya bisa membaca pemberitahuan di tempat tinggal dan kerja",
  "Belanja Kebutuhan Harian|Shopping/Money|Saya bisa berbelanja dengan daftar dan anggaran",
  "Perbaikan Rumah|Housing/Chores|Saya bisa melaporkan kerusakan dan meminta perbaikan",
  "Kunjungan ke Rumah Sakit|Body/Medical|Saya bisa memahami petunjuk obat dan jadwal kontrol",
  "Makan Sehat|Food|Saya bisa menjelaskan menu dan kandungan makanan",
  "Rencana Perjalanan|Going Out|Saya bisa menyusun rencana perjalanan dan transportasi",
  "Cuaca Buruk dan Bencana|Weather/Leisure|Saya bisa memahami peringatan cuaca dan instruksi evakuasi",
  "Hubungan dengan Tetangga|People/Interaction|Saya bisa berbicara sopan dengan tetangga dan rekan",
  "Memberi Saran|Appearance/Degree|Saya bisa memberi saran dan pendapat dengan alasan",
  "Pengalaman Kerja|Working|Saya bisa menceritakan pengalaman dan kesulitan di tempat kerja",
  "Target Berikutnya|People/Interaction|Saya bisa menjelaskan target belajar dan pekerjaan berikutnya",
  "Menangani Keluhan Sederhana|Working|Saya bisa menerima keluhan sederhana dan meneruskannya ke atasan"
 ).map{ val p=it.split("|"); Triple(p[0],p[1],p[2]) }

 // Format: Jepang;kana;romaji;arti;deck
 val baseVocab = """
私;わたし;watashi;saya;People/Interaction
あなた;あなた;anata;anda/kamu;People/Interaction
友達;ともだち;tomodachi;teman;People/Interaction
家族;かぞく;kazoku;keluarga;People/Interaction
父;ちち;chichi;ayah (sendiri);People/Interaction
母;はは;haha;ibu (sendiri);People/Interaction
兄;あに;ani;kakak laki-laki (sendiri);People/Interaction
姉;あね;ane;kakak perempuan (sendiri);People/Interaction
弟;おとうと;otouto;adik laki-laki;People/Interaction
妹;いもうと;imouto;adik perempuan;People/Interaction
名前;なまえ;namae;nama;People/Interaction
仕事;しごと;shigoto;pekerjaan;Work/Workplace
会社;かいしゃ;kaisha;perusahaan/kantor;Work/Workplace
社員;しゃいん;shain;karyawan;Work/Workplace
上司;じょうし;joushi;atasan;Work/Workplace
同僚;どうりょう;douryou;rekan kerja;Work/Workplace
会議;かいぎ;kaigi;rapat;Work/Workplace
残業;ざんぎょう;zangyou;lembur;Work/Workplace
休み;やすみ;yasumi;libur/istirahat;Work/Workplace
給料;きゅうりょう;kyuuryou;gaji;Work/Workplace
工場;こうじょう;koujou;pabrik;Work/Workplace
道具;どうぐ;dougu;alat/perkakas;Work/Workplace
機械;きかい;kikai;mesin;Work/Workplace
安全;あんぜん;anzen;keselamatan/aman;Work/Workplace
危ない;あぶない;abunai;berbahaya;Work/Workplace
注意;ちゅうい;chuui;perhatian/hati-hati;Procedures/Rules
禁止;きんし;kinshi;larangan;Procedures/Rules
報告;ほうこく;houkoku;laporan/melaporkan;Work/Workplace
連絡;れんらく;renraku;kontak/memberi kabar;Work/Workplace
確認;かくにん;kakunin;konfirmasi/memeriksa;Work/Workplace
食べる;たべる;taberu;makan;Actions
飲む;のむ;nomu;minum;Actions
行く;いく;iku;pergi;Actions
来る;くる;kuru;datang;Actions
帰る;かえる;kaeru;pulang;Actions
起きる;おきる;okiru;bangun;Actions
寝る;ねる;neru;tidur;Actions
働く;はたらく;hataraku;bekerja;Actions
勉強する;べんきょうする;benkyou suru;belajar;Actions
会う;あう;au;bertemu;Actions
買う;かう;kau;membeli;Actions
売る;うる;uru;menjual;Actions
作る;つくる;tsukuru;membuat;Actions
読む;よむ;yomu;membaca;Actions
書く;かく;kaku;menulis;Actions
聞く;きく;kiku;mendengar/bertanya;Actions
話す;はなす;hanasu;berbicara;Actions
見る;みる;miru;melihat;Actions
歩く;あるく;aruku;berjalan kaki;Actions
走る;はしる;hashiru;berlari;Actions
泳ぐ;およぐ;oyogu;berenang;Actions
掃除する;そうじする;souji suru;membersihkan;Housing/Chores
洗濯する;せんたくする;sentaku suru;mencuci pakaian;Housing/Chores
料理する;りょうりする;ryouri suru;memasak;Food
教える;おしえる;oshieru;memberi tahu/mengajar;Actions
習う;ならう;narau;belajar dari guru;Actions
手伝う;てつだう;tetsudau;membantu;Actions
始める;はじめる;hajimeru;memulai;Actions
終わる;おわる;owaru;selesai;Actions
ご飯;ごはん;gohan;nasi/makanan;Food
水;みず;mizu;air;Food
お茶;おちゃ;ocha;teh;Food
パン;パン;pan;roti;Food
肉;にく;niku;daging;Food
魚;さかな;sakana;ikan;Food
野菜;やさい;yasai;sayuran;Food
果物;くだもの;kudamono;buah;Food
卵;たまご;tamago;telur;Food
牛乳;ぎゅうにゅう;gyuunyuu;susu;Food
美味しい;おいしい;oishii;enak;Food
辛い;からい;karai;pedas;Appearance/Degree
甘い;あまい;amai;manis;Appearance/Degree
店;みせ;mise;toko;Shopping/Money
お金;おかね;okane;uang;Shopping/Money
円;えん;en;yen;Shopping/Money
高い;たかい;takai;mahal/tinggi;Appearance/Degree
安い;やすい;yasui;murah;Appearance/Degree
新しい;あたらしい;atarashii;baru;Appearance/Degree
古い;ふるい;furui;lama/tua (benda);Appearance/Degree
大きい;おおきい;ookii;besar;Appearance/Degree
小さい;ちいさい;chiisai;kecil;Appearance/Degree
忙しい;いそがしい;isogashii;sibuk;Appearance/Degree
暇;ひま;hima;waktu luang;Weather/Leisure
天気;てんき;tenki;cuaca;Weather/Leisure
雨;あめ;ame;hujan;Weather/Leisure
雪;ゆき;yuki;salju;Weather/Leisure
暑い;あつい;atsui;panas (cuaca);Weather/Leisure
寒い;さむい;samui;dingin (cuaca);Weather/Leisure
家;いえ;ie;rumah;Housing/Chores
部屋;へや;heya;kamar;Housing/Chores
台所;だいどころ;daidokoro;dapur;Housing/Chores
鍵;かぎ;kagi;kunci;Housing/Chores
窓;まど;mado;jendela;Housing/Chores
町;まち;machi;kota/kawasan;City/Transport
駅;えき;eki;stasiun;City/Transport
電車;でんしゃ;densha;kereta;City/Transport
バス;バス;basu;bus;City/Transport
車;くるま;kuruma;mobil;City/Transport
道;みち;michi;jalan;City/Transport
橋;はし;hashi;jembatan;City/Transport
病院;びょういん;byouin;rumah sakit;Body/Medical
薬;くすり;kusuri;obat;Body/Medical
頭;あたま;atama;kepala;Body/Medical
目;め;me;mata;Body/Medical
耳;みみ;mimi;telinga;Body/Medical
手;て;te;tangan;Body/Medical
足;あし;ashi;kaki;Body/Medical
熱;ねつ;netsu;demam;Body/Medical
痛い;いたい;itai;sakit/nyeri;Body/Medical
今日;きょう;kyou;hari ini;Time/Numbers/Counters
明日;あした;ashita;besok;Time/Numbers/Counters
昨日;きのう;kinou;kemarin;Time/Numbers/Counters
午前;ごぜん;gozen;pagi (AM);Time/Numbers/Counters
午後;ごご;gogo;siang/sore (PM);Time/Numbers/Counters
今;いま;ima;sekarang;Time/Numbers/Counters
毎日;まいにち;mainichi;setiap hari;Time/Numbers/Counters
週;しゅう;shuu;minggu (durasi);Time/Numbers/Counters
月;つき;tsuki;bulan;Time/Numbers/Counters
年;とし;toshi;tahun;Time/Numbers/Counters
午前中;ごぜんちゅう;gozenchuu;sepanjang pagi;Time/Numbers/Counters
書類;しょるい;shorui;dokumen;Procedures/Rules
手続き;てつづき;tetsuzuki;prosedur;Procedures/Rules
住所;じゅうしょ;juusho;alamat;Procedures/Rules
電話;でんわ;denwa;telepon;People/Interaction
""".trimIndent().lines().filter{it.isNotBlank()}

 // Kosakata inti tambahan (daftar kedua) — format sama: Jepang;kana;romaji;arti;deck
 val baseVocab2 = """
赤い;あかい;akai;merah;Appearance/Degree
青い;あおい;aoi;biru;Appearance/Degree
白い;しろい;shiroi;putih;Appearance/Degree
黒い;くろい;kuroi;hitam;Appearance/Degree
黄色い;きいろい;kiiroi;kuning;Appearance/Degree
茶色;ちゃいろ;chairo;cokelat;Appearance/Degree
緑;みどり;midori;hijau;Appearance/Degree
明るい;あかるい;akarui;terang/ceria;Appearance/Degree
暗い;くらい;kurai;gelap;Appearance/Degree
重い;おもい;omoi;berat;Appearance/Degree
軽い;かるい;karui;ringan;Appearance/Degree
広い;ひろい;hiroi;luas;Appearance/Degree
狭い;せまい;semai;sempit;Appearance/Degree
長い;ながい;nagai;panjang;Appearance/Degree
短い;みじかい;mijikai;pendek;Appearance/Degree
早い;はやい;hayai;cepat (waktu);Appearance/Degree
遅い;おそい;osoi;lambat;Appearance/Degree
強い;つよい;tsuyoi;kuat;Appearance/Degree
弱い;よわい;yowai;lemah;Appearance/Degree
優しい;やさしい;yasashii;baik hati/mudah;People/Interaction
厳しい;きびしい;kibishii;ketat/keras;People/Interaction
有名;ゆうめい;yuumei;terkenal;People/Interaction
元気;げんき;genki;sehat/bersemangat;Body/Medical
病気;びょうき;byouki;penyakit/sakit;Body/Medical
怪我;けが;kega;luka/cedera;Body/Medical
咳;せき;seki;batuk;Body/Medical
鼻;はな;hana;hidung;Body/Medical
口;くち;kuchi;mulut;Body/Medical
歯;は;ha;gigi;Body/Medical
首;くび;kubi;leher;Body/Medical
肩;かた;kata;bahu;Body/Medical
腕;うで;ude;lengan;Body/Medical
胸;むね;mune;dada;Body/Medical
背中;せなか;senaka;punggung;Body/Medical
お腹;おなか;onaka;perut;Body/Medical
指;ゆび;yubi;jari;Body/Medical
爪;つめ;tsume;kuku;Body/Medical
血;ち;chi;darah;Body/Medical
骨;ほね;hone;tulang;Body/Medical
病院;びょういん;byouin;rumah sakit (daftar 2);Body/Medical
医者;いしゃ;isha;dokter;Body/Medical
看護師;かんごし;kangoshi;perawat;Body/Medical
患者;かんじゃ;kanja;pasien;Body/Medical
診察;しんさつ;shinsatsu;pemeriksaan dokter;Body/Medical
注射;ちゅうしゃ;chuusha;suntikan;Body/Medical
手術;しゅじゅつ;shujutsu;operasi;Body/Medical
保険証;ほけんしょう;hokenshou;kartu asuransi kesehatan;Procedures/Rules
受付;うけつけ;uketsuke;resepsionis/pendaftaran;Procedures/Rules
予約;よやく;yoyaku;reservasi/janji;Procedures/Rules
学校;がっこう;gakkou;sekolah;City/Transport
大学;だいがく;daigaku;universitas;City/Transport
図書館;としょかん;toshokan;perpustakaan;City/Transport
公園;こうえん;kouen;taman;Weather/Leisure
銀行;ぎんこう;ginkou;bank;Procedures/Rules
郵便局;ゆうびんきょく;yuubinkyoku;kantor pos;Procedures/Rules
市役所;しやくしょ;shiyakusho;balai kota;Procedures/Rules
交番;こうばん;kouban;pos polisi;Procedures/Rules
警察;けいさつ;keisatsu;polisi;Procedures/Rules
消防署;しょうぼうしょ;shoubousho;pemadam kebakaran;Procedures/Rules
信号;しんごう;shingou;lampu lalu lintas;City/Transport
交差点;こうさてん;kousaten;persimpangan;City/Transport
角;かど;kado;sudut (jalan);City/Transport
向かい;むかい;mukai;seberang;City/Transport
隣;となり;tonari;sebelah/bersebelahan;City/Transport
近く;ちかく;chikaku;dekat/sekitar;City/Transport
遠い;とおい;tooi;jauh;City/Transport
近い;ちかい;chikai;dekat;City/Transport
右;みぎ;migi;kanan;City/Transport
左;ひだり;hidari;kiri;City/Transport
前;まえ;mae;depan/sebelum;City/Transport
後ろ;うしろ;ushiro;belakang;City/Transport
上;うえ;ue;atas;Housing/Chores
下;した;shita;bawah;Housing/Chores
中;なか;naka;dalam/tengah;Housing/Chores
外;そと;soto;luar;Housing/Chores
入口;いりぐち;iriguchi;pintu masuk;Housing/Chores
出口;でぐち;deguchi;pintu keluar;Housing/Chores
階段;かいだん;kaidan;tangga;Housing/Chores
エレベーター;エレベーター;erebeetaa;lift/elevator;Housing/Chores
トイレ;トイレ;toire;toilet;Housing/Chores
お風呂;おふろ;ofuro;mandi/bak mandi;Housing/Chores
洗面所;せんめんじょ;senmenjo;tempat cuci muka;Housing/Chores
玄関;げんかん;genkan;pintu masuk rumah;Housing/Chores
ベランダ;ベランダ;beranda;balkon;Housing/Chores
布団;ふとん;futon;kasur Jepang;Housing/Chores
冷蔵庫;れいぞうこ;reizouko;kulkas;Housing/Chores
洗濯機;せんたくき;sentakuki;mesin cuci;Housing/Chores
エアコン;エアコン;eakon;AC;Housing/Chores
テレビ;テレビ;terebi;TV;Housing/Chores
掃除機;そうじき;soujiki;penyedot debu;Housing/Chores
ゴミ;ゴミ;gomi;sampah;Housing/Chores
傘;かさ;kasa;payung;Weather/Leisure
眼鏡;めがね;megane;kacamata;Appearance/Degree
帽子;ぼうし;boushi;topi;Appearance/Degree
服;ふく;fuku;pakaian;Shopping/Money
靴;くつ;kutsu;sepatu;Shopping/Money
鞄;かばん;kaban;tas;Shopping/Money
財布;さいふ;saifu;dompet;Shopping/Money
時計;とけい;tokei;jam (alat);Time/Numbers/Counters
携帯電話;けいたいでんわ;keitai denwa;telepon genggam;People/Interaction
パソコン;パソコン;pasokon;komputer/laptop;Work/Workplace
机;つくえ;tsukue;meja tulis;Work/Workplace
椅子;いす;isu;kursi;Work/Workplace
本棚;ほんだな;hondana;rak buku;Housing/Chores
鉛筆;えんぴつ;enpitsu;pensil;Work/Workplace
ボールペン;ボールペン;boorupen;pulpen;Work/Workplace
ノート;ノート;nooto;buku catatan;Work/Workplace
辞書;じしょ;jisho;kamus;People/Interaction
手帳;てちょう;techou;buku agenda;Work/Workplace
封筒;ふうとう;fuutou;amplop;Procedures/Rules
切手;きって;kitte;perangko;Procedures/Rules
荷物;にもつ;nimotsu;barang bawaan/paket;Procedures/Rules
段ボール;だんボール;danbooru;kardus;Work/Workplace
紐;ひも;himo;tali;Work/Workplace
鍵;かぎ;kagi;kunci (daftar 2);Housing/Chores
開ける;あける;akeru;membuka;Actions
閉める;しめる;shimeru;menutup;Actions
入る;はいる;hairu;masuk;Actions
出る;でる;deru;keluar;Actions
乗る;のる;noru;naik kendaraan;Actions
降りる;おりる;oriru;turun kendaraan;Actions
押す;おす;osu;menekan/mendorong;Actions
引く;ひく;hiku;menarik;Actions
持つ;もつ;motsu;memegang/membawa;Actions
置く;おく;oku;meletakkan;Actions
取る;とる;toru;mengambil;Actions
渡す;わたす;watasu;menyerahkan;Actions
受け取る;うけとる;uketoru;menerima (barang);Actions
送る;おくる;okuru;mengirim;Actions
届く;とどく;todoku;sampai (barang);Actions
探す;さがす;sagasu;mencari;Actions
見つける;みつける;mitsukeru;menemukan;Actions
忘れる;わすれる;wasureru;lupa;Actions
覚える;おぼえる;oboeru;mengingat/menghafal;Actions
考える;かんがえる;kangaeru;berpikir;Actions
知る;しる;shiru;mengetahui;Actions
分かる;わかる;wakaru;mengerti;Actions
思う;おもう;omou;berpikir/merasa;Actions
信じる;しんじる;shinjiru;percaya;Actions
選ぶ;えらぶ;erabu;memilih;Actions
決める;きめる;kimeru;memutuskan;Actions
比べる;くらべる;kuraberu;membandingkan;Actions
調べる;しらべる;shiraberu;memeriksa/meneliti;Actions
直す;なおす;naosu;memperbaiki;Actions
壊れる;こわれる;kowareru;rusak;Actions
汚れる;よごれる;yogoreru;menjadi kotor;Actions
濡れる;ぬれる;nureru;basah;Actions
乾く;かわく;kawaku;kering;Actions
燃える;もえる;moeru;terbakar;Actions
止まる;とまる;tomaru;berhenti;Actions
動く;うごく;ugoku;bergerak;Actions
働く;はたらく;hataraku;bekerja (daftar 2);Actions
休む;やすむ;yasumu;istirahat/absen;Actions
遊ぶ;あそぶ;asobu;bermain;Actions
歌う;うたう;utau;menyanyi;Actions
踊る;おどる;odoru;menari;Actions
笑う;わらう;warau;tertawa;Actions
泣く;なく;naku;menangis;Actions
怒る;おこる;okoru;marah;Actions
驚く;おどろく;odoroku;terkejut;Actions
困る;こまる;komaru;kesulitan/bingung;Actions
頑張る;がんばる;ganbaru;berusaha keras;Actions
負ける;まける;makeru;kalah;Actions
勝つ;かつ;katsu;menang;Actions
負う;おう;ou;memikul;Actions
急ぐ;いそぐ;isogu;bergegas;Actions
間に合う;まにあう;maniau;tepat waktu;Actions
遅れる;おくれる;okureru;terlambat;Actions
届ける;とどける;todokeru;mengantarkan;Actions
集める;あつめる;atsumeru;mengumpulkan;Actions
捨てる;すてる;suteru;membuang;Actions
拾う;ひろう;hirou;memungut;Actions
運ぶ;はこぶ;hakobu;membawa/mengangkut;Actions
並ぶ;ならぶ;narabu;berbaris;Actions
並べる;ならべる;naraberu;menyusun berbaris;Actions
数える;かぞえる;kazoeru;menghitung;Actions
測る;はかる;hakaru;mengukur;Actions
切る;きる;kiru;memotong;Actions
折る;おる;oru;melipat/mematahkan;Actions
破る;やぶる;yaburu;merobek;Actions
貼る;はる;haru;menempel;Actions
塗る;ぬる;nuru;mengoles/mengecat;Actions
磨く;みがく;migaku;menggosok/menyikat;Actions
拭く;ふく;fuku;menyeka/mengelap;Actions
洗う;あらう;arau;mencuci;Actions
干す;ほす;hosu;menjemur;Actions
畳む;たたむ;tatamu;melipat (pakaian);Actions
片付ける;かたづける;katadzukeru;merapikan;Actions
準備する;じゅんびする;junbi suru;menyiapkan;Actions
予約する;よやくする;yoyaku suru;memesan/reservasi;Actions
相談する;そうだんする;soudan suru;berkonsultasi;Actions
紹介する;しょうかいする;shoukai suru;memperkenalkan;Actions
案内する;あんないする;annai suru;memandu;Actions
説明する;せつめいする;setsumei suru;menjelaskan;Actions
質問する;しつもんする;shitsumon suru;bertanya;Actions
答える;こたえる;kotaeru;menjawab;Actions
頼む;たのむ;tanomu;meminta tolong;Actions
断る;ことわる;kotowaru;menolak;Actions
約束する;やくそくする;yakusoku suru;berjanji;Actions
心配する;しんぱいする;shinpai suru;khawatir;Actions
安心する;あんしんする;anshin suru;merasa lega;Actions
満足する;まんぞくする;manzoku suru;puas;Actions
""".trimIndent().lines().filter{it.isNotBlank()}

 // Format: pola;rumus;contoh JP;contoh romaji;contoh ID;kesalahan umum
 val grammarLines = listOf(
  "〜は〜です;A は B です;私は学生です;watashi wa gakusei desu;Saya adalah pelajar;Sering lupa partikel は (dibaca wa)",
  "〜も;N も;私も学生です;watashi mo gakusei desu;Saya juga pelajar;も menggantikan は, bukan ditumpuk setelah は",
  "〜の;N1 の N2;私の本です;watashi no hon desu;Ini buku saya;Jangan tertukar urutan pemilik dan benda",
  "これ/それ/あれ;これ は N です;これは辞書です;kore wa jisho desu;Ini adalah kamus;あれ untuk benda jauh dari kedua pihak",
  "この/その/あの;この N;この本は高いです;kono hon wa takai desu;Buku ini mahal;この harus diikuti kata benda",
  "ここ/そこ/あそこ;場所 は ここ です;トイレはそこです;toire wa soko desu;Toilet ada di sana;ここ untuk dekat pembicara",
  "〜に あります/います;N は 場所 に あります;机は部屋にあります;tsukue wa heya ni arimasu;Meja ada di kamar;います untuk makhluk hidup, あります untuk benda",
  "〜へ 行きます;場所 へ 行きます;学校へ行きます;gakkou e ikimasu;Saya pergi ke sekolah;へ dibaca e sebagai partikel arah",
  "〜に 行きます;場所 に 行きます;会社に行きます;kaisha ni ikimasu;Saya pergi ke kantor;に juga menandai tujuan",
  "〜で (transportasi);乗り物 で 行きます;電車で行きます;densha de ikimasu;Saya pergi naik kereta;Jangan pakai に untuk alat transportasi",
  "〜で (tempat aksi);場所 で V;家で勉強します;ie de benkyou shimasu;Saya belajar di rumah;で untuk tempat melakukan aksi, に untuk keberadaan",
  "〜と 一緒に;人 と 一緒に V;友達と一緒に行きます;tomodachi to issho ni ikimasu;Saya pergi bersama teman;と menandai teman seperjalanan",
  "〜から〜まで;場所 から 場所 まで;家から駅まで歩きます;ie kara eki made arukimasu;Saya berjalan dari rumah sampai stasiun;から titik awal, まで titik akhir",
  "〜時に;時間 に V;7時に起きます;shichi-ji ni okimasu;Saya bangun jam 7;Waktu spesifik pakai に, waktu relatif (今日) tidak",
  "〜を V;N を V;ご飯を食べます;gohan wo tabemasu;Saya makan nasi;を dibaca o, menandai objek",
  "〜に 会います;人 に 会います;友達に会います;tomodachi ni aimasu;Saya bertemu teman;会う memakai に, bukan を",
  "〜が 好きです;N が 好きです;魚が好きです;sakana ga suki desu;Saya suka ikan;Objek suka memakai が, bukan を",
  "〜が 上手/下手です;N が 上手です;歌が上手です;uta ga jouzu desu;(Dia) pandai menyanyi;上手 menyanjung orang lain, bukan diri sendiri secara langsung",
  "〜たいです;V-masu stem + たいです;日本へ行きたいです;nihon e ikitai desu;Saya ingin pergi ke Jepang;たい berkonjugasi seperti kata sifat-i",
  "〜に 行きます (tujuan);V-stem に 行きます;買い物に行きます;kaimono ni ikimasu;Saya pergi untuk berbelanja;Tujuan berupa kata benda aksi atau stem masu",
  "〜てください;V-te + ください;ちょっと待ってください;chotto matte kudasai;Tolong tunggu sebentar;Bentuk sopan untuk meminta",
  "〜ないでください;V-nai + でください;ここで写真を撮らないでください;koko de shashin wo toranaide kudasai;Tolong jangan memotret di sini;Untuk larangan sopan",
  "〜ても いいですか;V-te + もいいですか;入ってもいいですか;haitte mo ii desu ka;Bolehkah saya masuk?;Untuk meminta izin",
  "〜ては いけません;V-te + はいけません;ここでタバコを吸ってはいけません;koko de tabako wo sutte wa ikemasen;Dilarang merokok di sini;Aturan/larangan tegas",
  "〜なければ なりません;V-nai stem + ければなりません;薬を飲まなければなりません;kusuri wo nomanakereba narimasen;Saya harus minum obat;Kewajiban",
  "〜たことが あります;V-ta + ことがあります;日本へ行ったことがあります;nihon e itta koto ga arimasu;Saya pernah pergi ke Jepang;Pengalaman masa lalu",
  "〜たり〜たり します;V-ta り、V-ta り します;買い物したり映画を見たりします;kaimono shitari eiga wo mitari shimasu;Melakukan hal seperti belanja dan menonton film;Daftar contoh aktivitas",
  "〜前に;V-dict / N の + 前に;寝る前に歯を磨きます;neru mae ni ha wo migakimasu;Sebelum tidur saya menggosok gigi;Kata kerja selalu bentuk kamus sebelum 前に",
  "〜てから;V-te + から;手を洗ってから食べます;te wo aratte kara tabemasu;Setelah mencuci tangan, saya makan;Urutan aksi yang jelas",
  "〜ています;V-te + います;今、働いています;ima hataraite imasu;Sekarang saya sedang bekerja;Juga untuk status berlanjut (結婚しています)",
  "〜て いますか (profesi/status);V-te います;東京に住んでいます;toukyou ni sunde imasu;Saya tinggal di Tokyo;住む memakai に",
  "〜ましょう;V-masu stem + ましょう;一緒に行きましょう;issho ni ikimashou;Ayo pergi bersama;Ajakan sopan",
  "〜ましょうか;V + ましょうか;手伝いましょうか;tetsudaimashou ka;Mau saya bantu?;Menawarkan bantuan",
  "〜より〜のほうが;N1 より N2 のほうが A;電車よりバスのほうが安いです;densha yori basu no hou ga yasui desu;Bus lebih murah daripada kereta;Urutan perbandingan sering tertukar",
  "〜が 一番;N が 一番 A;日本料理が一番好きです;nihon ryouri ga ichiban suki desu;Masakan Jepang yang paling saya suka;Superlatif",
  "〜すぎます;V-stem/A stem + すぎます;食べすぎました;tabesugimashita;Saya makan terlalu banyak;Berlebihan, nuansa negatif",
  "〜やすい/にくい;V-stem + やすい/にくい;この道具は使いやすいです;kono dougu wa tsukaiyasui desu;Alat ini mudah digunakan;にくい = sulit dilakukan",
  "〜と思います;plain + と思います;明日は晴れると思います;ashita wa hareru to omoimasu;Saya pikir besok cerah;Kata sifat-na + だと思います",
  "〜と言いました;plain + と言いました;彼は来ると言いました;kare wa kuru to iimashita;Dia berkata akan datang;Kutipan tidak langsung",
  "〜かもしれません;plain + かもしれません;遅れるかもしれません;okureru kamo shiremasen;Mungkin saya terlambat;Kemungkinan sekitar 50%",
  "〜つもりです;V-dict + つもりです;来年帰るつもりです;rainen kaeru tsumori desu;Saya berencana pulang tahun depan;Niat yang sudah diputuskan",
  "〜予定です;N の/V-dict + 予定です;出張の予定です;shucchou no yotei desu;Jadwalnya perjalanan dinas;Jadwal resmi/terjadwal",
  "〜ば (kondisional);V-ba;安ければ買います;yasukereba kaimasu;Kalau murah, saya beli;Bentuk ba berbeda tiap kelompok kata kerja",
  "〜たら;V-ta + ら;仕事が終わったら連絡します;shigoto ga owattara renraku shimasu;Kalau pekerjaan selesai, saya akan menghubungi;たら paling serbaguna untuk 'kalau/setelah'",
  "〜ても;V-te + も;雨でも行きます;ame demo ikimasu;Meskipun hujan, saya tetap pergi;Konsesi",
  "〜ので;plain + ので;頭が痛いので休みます;atama ga itai node yasumimasu;Karena kepala sakit, saya istirahat;ので lebih sopan/halus dari から",
  "〜から (alasan);plain + から;忙しいから行けません;isogashii kara ikemasen;Karena sibuk, saya tidak bisa pergi;から juga berarti 'dari', perhatikan konteks",
  "〜のに;plain + ののに;約束したのに来ませんでした;yakusoku shita noni kimasen deshita;Padahal sudah janji, dia tidak datang;Nuansa kecewa/bertentangan",
  "〜ながら;V-stem + ながら;音楽を聞きながら働きます;ongaku wo kikinagara hatarakimasu;Saya bekerja sambil mendengarkan musik;Aksi utama adalah kata kerja kedua",
  "〜し;plain + し;安いし美味しいです;yasui shi oishii desu;Murah dan juga enak;Menyebut beberapa alasan",
  "〜かどうか;plain + かどうか;行くかどうか分かりません;iku ka dou ka wakarimasen;Saya tidak tahu jadi pergi atau tidak;Pertanyaan ya/tidak di dalam kalimat",
  "〜か (pertanyaan tak langsung);plain + か;どこにあるか教えてください;doko ni aru ka oshiete kudasai;Tolong beritahu di mana letaknya;Kata tanya + か",
  "〜ように なります;V-dict/nai + ようになります;日本語が話せるようになりました;nihongo ga hanaseru you ni narimashita;Saya jadi bisa berbicara bahasa Jepang;Perubahan kemampuan/keadaan",
  "〜ように します;V-dict/nai + ようにします;毎日運動するようにします;mainichi undou suru you ni shimasu;Saya berusaha berolahraga setiap hari;Usaha membiasakan diri",
  "〜させます (kausatif);V-causative;部下に報告させます;buka ni houkoku sasemasu;Saya menyuruh bawahan melapor;Kelompok kata kerja menentukan bentuk kausatif",
  "〜られます (pasif);V-passive;上司に褒められました;joushi ni homeraremashita;Saya dipuji atasan;Pasif juga untuk potensi dan kehormatan, perhatikan konteks",
  "〜られる (potensi);V-potential;日本語が話せます;nihongo ga hanasemasu;Saya bisa berbicara bahasa Jepang;Objek potensi memakai が",
  "〜て しまいます;V-te + しまいます;忘れてしまいました;wasurete shimaimashita;Saya terlanjur lupa;Selesai sepenuhnya / penyesalan",
  "〜て おきます;V-te + おきます;会議の前に資料をコピーしておきます;kaigi no mae ni shiryou wo kopii shite okimasu;Sebelum rapat saya fotokopi dokumen dulu;Persiapan untuk nanti",
  "〜て みます;V-te + みます;この道具を使ってみます;kono dougu wo tsukatte mimasu;Saya coba memakai alat ini;Mencoba melakukan",
  "〜て あげます/もらいます/くれます;V-te + memberi/menerima;友達に手伝ってもらいました;tomodachi ni tetsudatte moraimashita;Saya dibantu teman (menerima bantuan);Arah pemberian menentukan partikel",
  "〜はずです;plain + はずです;彼は来るはずです;kare wa kuru hazu desu;Seharusnya dia datang;Keyakinan berdasarkan bukti",
  "〜そうです (kabar);plain + そうです;明日は雨だそうです;ashita wa ame da sou desu;Katanya besok hujan;そうです kabar berbeda dengan そうです penampilan",
  "〜そうです (penampilan);V-stem/A stem + そうです;雨が降りそうです;ame ga furisou desu;Sepertinya akan hujan;Kata sifat-i buang い terakhir",
  "〜らしいです;plain + らしいです;彼は忙しいらしいです;kare wa isogashii rashii desu;Sepertinya dia sibuk (khas dia/kabar);Dugaan khas",
  "〜でしょうか;plain sopan + でしょうか;これはいくらでしょうか;kore wa ikura deshou ka;Ini harganya berapa ya? (sopan);Lebih sopan dari ですか",
  "〜なさい;V-stem + なさい;早く寝なさい;hayaku nenasai;Tidurlah lebih awal (perintah halus);Dari orang tua/guru",
  "〜こと (nominalisasi);V-dict + こと;大切なことは確認することです;taisetsu na koto wa kakunin suru koto desu;Hal yang penting adalah memeriksa;こと mengubah kata kerja jadi kata benda",
  "〜の (nominalisasi);plain + の;手伝ってくれたのは同僚です;tetsudatte kureta no wa douryou desu;Yang membantu saya adalah rekan kerja;の lebih kasual dari こと",
  "〜ため(に);V-dict/N の + ために;健康のために運動します;kenkou no tame ni undou shimasu;Saya berolahraga demi kesehatan;Tujuan/manfaat",
  "〜ように (tujuan);V-potential/nai + ように;忘れないようにメモします;wasurenai you ni memo shimasu;Saya mencatat agar tidak lupa;Tujuan dengan potensi/negatif",
  "敬語: いらっしゃいます;keigo sonkeigo;社長がいらっしゃいます;shachou ga irasshaimasu;Direktur ada/datang (hormat);いらっしゃる = いる/行く/来る versi hormat",
  "謙譲語: いたします;keigo kenjougo;私がいたします;watashi ga itashimasu;Saya yang akan melakukannya (rendah hati);いたします = します versi rendah hati",
  "〜ていただけますか;V-te + いただけますか;確認していただけますか;kakunin shite itadakemasu ka;Bisakah Anda memeriksanya? (sopan);Permintaan sangat sopan di tempat kerja",
  "〜ております;V-te + おります;今、確認しております;ima kakunin shite orimasu;Saat ini sedang saya periksa (rendah hati);おります = います versi rendah hati",
  "〜させていただきます;V-causative-te + いただきます;休ませていただきます;yasumasete itadakimasu;Izinkan saya beristirahat/libur;Izin sopan yang umum di kantor Jepang",
  "〜中で一番;N の中で;一年の中で冬が一番寒いです;ichinen no naka de fuyu ga ichiban samui desu;Di antara setahun, musim dingin paling dingin;Rentang perbandingan superlatif",
  "〜だけ/しか〜ない;N だけ / しか+negatif;これだけです;kore dake desu;Hanya ini saja;しか harus diikuti bentuk negatif",
  "〜ずつ;N + ずつ;少しずつ勉強します;sukoshi zutsu benkyou shimasu;Belajar sedikit demi sedikit;Distribusi merata",
  "〜おきに;N + おきに;一日おきに夜勤があります;ichinichi oki ni yakin ga arimasu;Ada shift malam setiap dua hari sekali;Interval berselang",
  "〜ばかり;V-ta + ばかり;始めたばかりです;hajimeta bakari desu;Baru saja mulai;Baru selesai melakukan",
  "〜ところです;V + ところです;今から出かけるところです;ima kara dekakeru tokoro desu;Saya baru akan berangkat sekarang;Tahap proses: akan/sedang/baru selesai",
  "〜間/間に;N の間(に);働いている間に電話がありました;hataraite iru aida ni denwa ga arimashita;Selama bekerja ada telepon masuk;間に = pada suatu titik selama durasi",
  "〜たばかり;V-ta + ばかり;日本に来たばかりです;nihon ni kita bakari desu;Saya baru saja tiba di Jepang;Jangan tertukar dengan だけ (hanya)",
  "〜ところへ/に;V + ところへ;出かけるところへ電話がありました;dekakeru tokoro e denwa ga arimashita;Tepat saat akan berangkat, ada telepon;Momen spesifik suatu tahap",
  "〜最中に;N の最中に;会議の最中です;kaigi no saichuu desu;Sedang di tengah-tengah rapat;最中 menekankan sedang berlangsung",
  "〜ついでに;V/N + ついでに;買い物のついでに郵便局へ行きます;kaimono no tsuide ni yuubinkyoku e ikimasu;Sekalian belanja, saya mampir ke kantor pos;Aksi sampingan yang sekalian dilakukan",
  "〜代わりに;V/N + 代わりに;私の代わりに同僚が行きます;watashi no kawari ni douryou ga ikimasu;Sebagai pengganti saya, rekan yang pergi;Pengganti atau kompensasi",
  "〜おかげで;plain/N の + おかげで;先生のおかげで合格しました;sensei no okage de goukaku shimashita;Berkat guru, saya lulus;Untuk hasil baik karena bantuan",
  "〜せいで;plain/N の + せいで;雨のせいで遅れました;ame no sei de okuremashita;Gara-gara hujan saya terlambat;Untuk hasil buruk (kebalikan おかげで)",
  "〜くせに;plain + くせに;知っているくせに教えてくれません;shitte iru kuse ni oshiete kuremasen;Padahal tahu, dia tidak mau memberi tahu;Nuansa menyalahkan",
  "〜っぽい;N/V-stem + っぽい;この色は子供っぽいです;kono iro wa kodomoppoi desu;Warna ini terkesan kekanak-kanakan;Kecenderungan/kesan mirip",
  "〜がる;stem kata sifat + がる;彼は寒がっています;kare wa samugatte imasu;Dia terlihat kedinginan;Perasaan orang ketiga ditunjukkan lewat perilaku",
  "〜たがる;V-stem + たがる;子供は外で遊びたがります;kodomo wa soto de asobitagari masu;Anak-anak ingin bermain di luar;Keinginan orang ketiga",
  "〜ほしい (benda);N が ほしいです;新しい道具がほしいです;atarashii dougu ga hoshii desu;Saya ingin alat baru;ほしい untuk benda, たい untuk aksi sendiri",
  "〜てほしい;V-te + ほしい;手伝ってほしいです;tetsudatte hoshii desu;Saya ingin kamu membantu;Keinginan agar orang lain melakukan",
  "〜ないと;V-nai + と (いけない);早く行かないと;hayaku ikanai to;Kalau tidak cepat pergi (bisa repot);Bentuk kasual dari なければなりません",
  "〜なくても いいです;V-nai stem + くてもいいです;明日は来なくてもいいです;ashita wa konakute mo ii desu;Besok tidak datang pun tidak apa-apa;Tidak wajib",
  "〜たほうが いいです;V-ta + ほうがいいです;薬を飲んだほうがいいです;kusuri wo nonda hou ga ii desu;Sebaiknya minum obat;Saran kuat",
  "〜ないほうが いいです;V-nai + ほうがいいです;無理しないほうがいいです;muri shinai hou ga ii desu;Sebaiknya jangan memaksakan diri;Saran untuk tidak melakukan",
  "〜ように 言われました;plain + ように言われました;休むように言われました;yasumu you ni iwaremashita;Saya disuruh beristirahat;Laporan perintah tidak langsung",
  "〜ことに なりました;V + ことになりました;来月転勤することになりました;raigetsu tenkin suru koto ni narimashita;Diputuskan saya pindah tugas bulan depan;Keputusan di luar diri (perusahaan dll)",
  "〜ことに しました;V + ことにしました;毎日記録することにしました;mainichi kiroku suru koto ni shimashita;Saya memutuskan mencatat setiap hari;Keputusan diri sendiri",
  "〜最中/うちに;V-te いる + うちに;若いうちに勉強します;wakai uchi ni benkyou shimasu;Selagi masih muda saya belajar;うちに = selagi kondisi masih berlaku",
  "〜とおりに;V/N + とおりに;説明のとおりに作ります;setsumei no toori ni tsukurimasu;Saya membuat sesuai penjelasan;Persis seperti contoh/instruksi",
  "〜まま;V-ta/N の + まま;靴のまま入らないでください;kutsu no mama hairanaide kudasai;Tolong jangan masuk dengan tetap memakai sepatu;Keadaan dibiarkan apa adanya",
  "〜きり;V-ta + きり;彼は出かけたきり帰りません;kare wa dekaketa kiri kaerimasen;Dia pergi dan tidak kembali lagi;Setelah itu tidak ada kelanjutan",
  "〜ぬきで;N + ぬきで;冗談ぬきで話します;joudan nuki de hanashimasu;Saya bicara tanpa bercanda;Mengecualikan sesuatu",
  "〜をはじめ;N + をはじめ;部長をはじめ全員参加します;buchou wo hajime zenin sanka shimasu;Kepala bagian dan semua orang ikut serta;Memberi contoh utama dari kelompok",
  "〜に対して;N + に対して;質問に対して答えます;shitsumon ni taishite kotaemasu;Menjawab terhadap pertanyaan;Sasaran sikap/tindakan",
  "〜について;N + について;安全について説明します;anzen ni tsuite setsumei shimasu;Saya menjelaskan tentang keselamatan;Topik pembahasan",
  "〜によって;N + によって;人によって意見が違います;hito ni yotte iken ga chigaimasu;Pendapat berbeda tergantung orangnya;Sebab/perantara/tergantung",
  "〜にとって;N + にとって;私にとって大切なことです;watashi ni totte taisetsu na koto desu;Bagi saya ini hal penting;Sudut pandang penilaian",
  "〜を中心に;N + を中心に;駅を中心に店が多いです;eki wo chuushin ni mise ga ooi desu;Di sekitar stasiun banyak toko;Pusat/titik tengah",
  "〜反面;plain + 反面;便利な反面危ないです;benri na hanmen abunai desu;Di satu sisi praktis, di sisi lain berbahaya;Dua sisi berlawanan",
  "〜一方(で);plain + 一方で;都市は便利な一方で人が多いです;toshi wa benri na ippou de hito ga ooi desu;Kota memang praktis, tetapi di sisi lain ramai;Kontras dua fakta",
  "〜代わりに (kompensasi);V + 代わりに;休む代わりに給料が減ります;yasumu kawari ni kyuuryou ga herimasu;Sebagai gantinya libur, gaji berkurang;Tukar-menukar",
  "〜最中に電話;N の最中に;食事の最中に電話がありました;shokuji no saichuu ni denwa ga arimashita;Di tengah makan ada telepon;Gangguan di tengah kegiatan",
  "〜ざるを得ない;V-nai stem + ざるを得ない;行かざるを得ません;ikazaru wo emasen;Terpaksa harus pergi;Sangat formal: tidak ada pilihan lain",
  "〜得る/得ない;V-stem + 得る;あり得ない話です;arienai hanashi desu;Cerita yang tidak mungkin;得る dibaca uru/eru tergantung konteks",
  "〜がち;N/V-stem + がち;病気がちです;byouki gachi desu;Sering sakit-sakitan;Kecenderungan negatif yang sering terjadi",
  "〜気味;N/V-stem + 気味;疲れ気味です;tsukare gimi desu;Agak lelah;Sedikit cenderung (negatif ringan)"
 )
 // Format: kanji;arti;on'yomi;kun'yomi;radikal;goresan;contoh (JP=ID dipisah koma)
 val kanjiLines = listOf(
  "日;hari, matahari;ニチ、ジツ;ひ、か;日;4;今日=hari ini, 日本=Jepang",
  "月;bulan;ゲツ、ガツ;つき;月;4;月曜日=Senin, 一月=Januari",
  "火;api;カ;ひ;火;4;火曜日=Selasa, 火事=kebakaran",
  "水;air;スイ;みず;水;4;水曜日=Rabu, 水=air",
  "木;kayu, pohon;モク、ボク;き;木;4;木曜日=Kamis, 木=pohon",
  "金;emas, uang;キン;かね;金;8;金曜日=Jumat, お金=uang",
  "土;tanah;ド;つち;土;3;土曜日=Sabtu, 土=tanah",
  "年;tahun;ネン;とし;干;6;今年=tahun ini, 来年=tahun depan",
  "時;waktu, jam;ジ;とき;日;10;時間=waktu, 何時=jam berapa",
  "分;menit, bagian;ブン、フン;わ(ける);刀;4;五分=5 menit, 分かる=mengerti",
  "今;sekarang;コン;いま;人;4;今日=hari ini, 今=sekarang",
  "午前;pagi hari;ゴゼン;—;牛;9;午前中=sepanjang pagi",
  "後;belakang, setelah;ゴ、コウ;あと、うし(ろ);彳;9;午後=siang, 後ろ=belakang",
  "前;depan, sebelum;ゼン;まえ;刀;9;名前=nama, 前=depan",
  "間;antara, selama;カン;あいだ、ま;門;12;時間=waktu, 間=antara",
  "週;minggu;シュウ;—;辵;11;今週=minggu ini, 週間=durasi minggu",
  "曜;hari dalam minggu;ヨウ;—;日;18;月曜日=Senin",
  "人;orang;ジン、ニン;ひと;人;2;日本人=orang Jepang, 三人=3 orang",
  "私;saya (privat);シ;わたし;禾;7;私=saya",
  "友;teman;ユウ;とも;又;4;友達=teman",
  "家;rumah, keluarga;カ、ケ;いえ、や;宀;10;家族=keluarga, 家=rumah",
  "父;ayah;フ;ちち;父;4;お父さん=ayah (orang lain)",
  "母;ibu;ボ;はは;母;5;お母さん=ibu (orang lain)",
  "子;anak;シ、ス;こ;子;3;子供=anak-anak, 女の子=anak perempuan",
  "男;laki-laki;ダン;おとこ;田;7;男の人=laki-laki",
  "女;perempuan;ジョ;おんな;女;3;女の人=perempuan",
  "学;belajar;ガク;まな(ぶ);子;8;学校=sekolah, 学生=pelajar",
  "校;sekolah;コウ;—;木;10;学校=sekolah",
  "生;hidup, lahir;セイ;い(きる)、う(まれる);生;5;学生=pelajar, 先生=guru",
  "先;sebelum, ujung;セン;さき;儿;6;先生=guru, 先週=minggu lalu",
  "語;bahasa, kata;ゴ;かた(る);言;14;日本語=bahasa Jepang, 言語=bahasa",
  "本;buku, asal;ホン;もと;木;5;本=buku, 日本=Jepang",
  "食;makan;ショク;た(べる);食;9;食べる=makan, 食事=makan (acara)",
  "飲;minum;イン;の(む);食;12;飲む=minum, 飲み物=minuman",
  "買;beli;バイ;か(う);貝;12;買う=membeli, 買い物=belanja",
  "売;jual;バイ;う(る);士;7;売る=menjual",
  "店;toko;テン;みせ;广;8;店=toko, 店員=pegawai toko",
  "円;yen, lingkaran;エン;まる(い);円;4;百円=100 yen, 円=yen",
  "高;tinggi, mahal;コウ;たか(い);高;10;高い=mahal/tinggi, 高校=SMA",
  "安;murah, tenang;アン;やす(い);宀;6;安い=murah, 安全=aman",
  "新;baru;シン;あたら(しい);斤;13;新しい=baru, 新聞=koran",
  "古;lama;コ;ふる(い);口;5;古い=lama",
  "大;besar;ダイ;おお(きい);大;3;大きい=besar, 大学=universitas",
  "小;kecil;ショウ;ちい(さい);小;3;小さい=kecil",
  "長;panjang, pemimpin;チョウ;なが(い);長;8;長い=panjang, 社長=direktur",
  "多;banyak;タ;おお(い);夕;6;多い=banyak",
  "少;sedikit;ショウ;すこ(し)、すく(ない);小;4;少し=sedikit",
  "早;cepat (waktu);ソウ;はや(い);日;6;早い=cepat/pagi sekali",
  "遅;lambat, terlambat;チ;おそ(い);辵;12;遅い=lambat, 遅れる=terlambat",
  "行;pergi;コウ、ギョウ;い(く)、ゆ(く);行;6;行く=pergi, 銀行=bank",
  "来;datang;ライ;く(る)、き(ます);木;7;来る=datang, 来週=minggu depan",
  "帰;pulang;キ;かえ(る);刀;10;帰る=pulang",
  "歩;berjalan;ホ;ある(く);止;8;歩く=berjalan kaki",
  "走;berlari;ソウ;はし(る);走;7;走る=berlari",
  "電;listrik;デン;—;雨;13;電車=kereta, 電話=telepon",
  "車; mobil, kendaraan;シャ;くるま;車;7;車=mobil, 電車=kereta",
  "駅;stasiun;エキ;—;馬;14;駅=stasiun",
  "道;jalan;ドウ;みち;辵;12;道=jalan, 水道=ledeng",
  "雨;hujan;ウ;あめ;雨;8;雨=hujan, 大雨=hujan deras",
  "天;langit;テン;あま;大;4;天気=cuaca",
  "気;udara, perasaan;キ;—;气;6;天気=cuaca, 元気=sehat",
  "暑;panas (cuaca);ショ;あつ(い);日;12;暑い=panas",
  "寒;dingin (cuaca);カン;さむ(い);宀;12;寒い=dingin",
  "山;gunung;サン;やま;山;3;山=gunung, 富士山=Gunung Fuji",
  "川;sungai;セン;かわ;川;3;川=sungai",
  "海;laut;カイ;うみ;水;9;海=laut",
  "空;langit, kosong;クウ;そら、あ(く);穴;8;空=langit, 空気=udara",
  "病;sakit;ビョウ;やまい;疒;10;病院=rumah sakit, 病気=penyakit",
  "院;institusi;イン;—;阜;10;病院=rumah sakit, 大学院=pascasarjana",
  "薬;obat;ヤク;くすり;艸;16;薬=obat",
  "医;kedokteran;イ;—;匚;7;医者=dokter",
  "目;mata;モク;め;目;5;目=mata",
  "耳;telinga;ジ;みみ;耳;6;耳=telinga",
  "口;mulut;コウ;くち;口;3;口=mulut, 入口=pintu masuk",
  "手;tangan;シュ;て;手;4;手=tangan, 上手=pandai",
  "足;kaki;ソク;あし、た(りる);足;7;足=kaki, 不足=kekurangan",
  "頭;kepala;トウ;あたま;頁;16;頭=kepala, 頭が痛い=sakit kepala",
  "体;tubuh;タイ;からだ;骨;7;体=tubuh, 体重=berat badan",
  "仕;melayani;シ;つか(える);人;5;仕事=pekerjaan",
  "事;hal, urusan;ジ;こと;亅;8;仕事=pekerjaan, 食事=makan",
  "会;bertemu;カイ;あ(う);人;6;会う=bertemu, 会社=perusahaan",
  "社;masyarakat, kuil;シャ;やしろ;示;7;会社=perusahaan, 神社=kuil",
  "員;anggota;イン;—;口;10;社員=karyawan, 店員=pegawai toko",
  "働;bekerja;ドウ;はたら(く);人;13;働く=bekerja",
  "休;istirahat;キュウ;やす(む);人;6;休む=istirahat, 休み=libur",
  "業;usaha, pekerjaan;ギョウ;わざ;木;13;残業=lembur, 授業=pelajaran kelas",
  "残;tersisa;ザン;のこ(る);歹;10;残業=lembur",
  "会;rapat (kaigi);カイ;—;人;6;会議=rapat",
  "議;diskusi;ギ;—;言;20;会議=rapat",
  "安;aman (anzen);アン;—;宀;6;安全=keselamatan",
  "全;semua;ゼン;すべ(て);入;6;安全=aman, 全部=semua",
  "注;menuang, perhatian;チュウ;そそ(ぐ);水;8;注意=hati-hati",
  "意;maksud;イ;—;心;13;注意=perhatian, 意見=pendapat",
  "報;berita, balas;ホウ;むく(いる);土;12;報告=laporan",
  "告;memberitahu;コク;つ(げる);口;7;報告=laporan",
  "連;menghubungkan;レン;つ(れる);辵;10;連絡=kontak",
  "絡;melibatkan;ラク;から(む);糸;12;連絡=kontak",
  "確;pasti;カク;たし(か);石;15;確認=konfirmasi",
  "認;mengakui;ニン;みと(める);言;14;確認=konfirmasi",
  "作;membuat;サク、サ;つく(る);人;7;作る=membuat, 作業=pekerjaan operasional",
  "読;membaca;ドク;よ(む);言;14;読む=membaca",
  "書;menulis;ショ;か(く);曰;10;書く=menulis, 書類=dokumen",
  "聞;mendengar;ブン、モン;き(く);耳;14;聞く=mendengar/bertanya",
  "話;berbicara;ワ;はな(す);言;13;話す=berbicara, 電話=telepon",
  "見;melihat;ケン;み(る);見;7;見る=melihat, 意見=pendapat",
  "起;bangun;キ;お(きる);走;10;起きる=bangun",
  "寝;tidur;シン;ね(る);宀;13;寝る=tidur",
  "勉;usaha keras;ベン;つと(める);力;10;勉強=belajar",
  "強;kuat;キョウ;つよ(い);弓;11;勉強=belajar, 強い=kuat",
  "教;mengajar;キョウ;おし(える);攵;11;教える=mengajar, 教室=ruang kelas",
  "習;belajar;シュウ;なら(う);羽;11;習う=belajar, 練習=latihan",
  "練;latihan;レン;ね(る);糸;14;練習=latihan",
  "掃;menyapu;ソウ;は(く);手;11;掃除=pembersihan",
  "除;menghilangkan;ジョ;のぞ(く);阜;10;掃除=pembersihan",
  "洗;mencuci;セン;あら(う);水;9;洗濯=cuci pakaian, 洗う=mencuci",
  "濯;bilas;タク;すす(ぐ);水;17;洗濯=cuci pakaian",
  "料;biaya, bahan;リョウ;—;斗;10;料理=masakan, 給料=gaji",
  "理;alasan, logika;リ;—;玉;11;料理=masakan, 理由=alasan",
  "給;gaji, suplai;キュウ;たま(う);糸;12;給料=gaji",
  "工;pengerjaan;コウ;—;工;3;工場=pabrik",
  "場;tempat;ジョウ;ば;土;12;工場=pabrik, 場所=tempat",
  "機;mesin, kesempatan;キ;はた;木;16;機械=mesin, 飛行機=pesawat",
  "械;peralatan;カイ;—;木;11;機械=mesin",
  "具;alat;グ;—;八;8;道具=alat",
  "始;mulai;シ;はじ(める);女;8;始める=memulai",
  "終;selesai;シュウ;お(わる);糸;11;終わる=selesai",
  "手続き;prosedur;—;—;—;0;手続き=prosedur (gabungan kanji)",
  "窓;jendela;ソウ;まど;穴;11;窓=jendela",
  "鍵;kunci;ケン;かぎ;金;17;鍵=kunci",
  "部;bagian;ブ;—;邑;11;部屋=kamar, 部長=kepala bagian",
  "屋;atap, toko;オク;や;尸;9;部屋=kamar, 本屋=toko buku",
  "台;meja, tumpuan;ダイ、タイ;うてな;口;5;台所=dapur, 一台=satu unit mesin",
  "所;tempat;ショ;ところ;戶;8;台所=dapur, 住所=alamat",
  "橋;jembatan;キョウ;はし;木;16;橋=jembatan",
  "町;kota kecil;チョウ;まち;田;7;町=kota",
  "熱;panas, demam;ネツ;あつ(い);火;15;熱=demam",
  "痛;sakit;ツウ;いた(い);疒;12;痛い=sakit, 頭痛=sakit kepala"
 )
 // Kanji tambahan (karakter:arti) — on/kun & contoh dilengkapi dari kosakata yang mengandung kanji ini di Seeder.
 val extraKanji = "春:musim semi,夏:musim panas,秋:musim gugur,冬:musim dingin,花:bunga,鳥:burung,魚:ikan,犬:anjing,猫:kucing,馬:kuda,牛:sapi,豚:babi,羊:domba,虫:serangga,森:hutan lebat,林:hutan,竹:bambu,米:beras,茶:teh,酒:sake/minuman beralkohol,肉:daging,卵:telur,野:lapangan,菜:sayuran/hidangan,果:buah/hasil,物:benda,品:barang,紙:kertas,本:buku (akar),画:gambar/goresan,映:memantulkan,音:suara,楽:senang/musik,歌:lagu,踊:tarian,泳:berenang,遊:bermain,運:nasib/membawa,動:bergerak,転:berputar/jatuh,自:diri sendiri,転:berputar,車:roda (akar),船:kapal,飛:terbang,機:mesin (akar),駅:stasiun (akar),店:toko (akar),銀:perak,行:pergi (akar),銀:perak (akar),銀行:bank (gabungan),病院:rumah sakit (gabungan),学校:sekolah (gabungan),先生:guru (gabungan),時間:waktu (gabungan),会社:perusahaan (gabungan),仕事:pekerjaan (gabungan),電話:telepon (gabungan),電車:kereta (gabungan),天気:cuaca (gabungan),日本:Jepang (gabungan),家族:keluarga (gabungan),友達:teman (gabungan),名前:nama (gabungan),今日:hari ini (gabungan),明日:besok (gabungan),昨日:kemarin (gabungan),毎日:setiap hari (gabungan),部屋:kamar (gabungan),安全:aman (gabungan),注意:hati-hati (gabungan),報告:laporan (gabungan),連絡:kontak (gabungan),確認:konfirmasi (gabungan),掃除:bersih-bersih (gabungan),洗濯:cuci (gabungan),料理:masakan (gabungan),給料:gaji (gabungan),工場:pabrik (gabungan),機械:mesin (gabungan),道具:alat (gabungan),会議:rapat (gabungan),残業:lembur (gabungan),住所:alamat (gabungan),書類:dokumen (gabungan),手続き:prosedur (gabungan),台所:dapur (gabungan),美味しい:enak (gabungan),忙しい:sibuk (gabungan),新しい:baru (gabungan),大きい:besar (gabungan),小さい:kecil (gabungan),高い:mahal (gabungan),安い:murah (gabungan),暑い:panas (gabungan),寒い:dingin (gabungan),痛い:sakit (gabungan),危ない:berbahaya (gabungan),禁止:larangan (gabungan),始める:memulai (gabungan),終わる:selesai (gabungan),手伝う:membantu (gabungan),働く:bekerja (gabungan),起きる:bangun (gabungan),帰る:pulang (gabungan),歩く:jalan (gabungan),走る:lari (gabungan),泳ぐ:renang (gabungan),作る:buat (gabungan),読む:baca (gabungan),書く:tulis (gabungan),聞く:dengar (gabungan),話す:bicara (gabungan),見る:lihat (gabungan),会う:bertemu (gabungan),買う:beli (gabungan),売る:jual (gabungan),食べる:makan (gabungan),飲む:minum (gabungan),教える:ajar (gabungan),習う:belajar (gabungan),勉強する:belajar (gabungan),石:batu,岩:batu besar,砂:pasir,鉄:besi,銅:tembaga,銀:perak (tunggal),鉛:timbal,炭:arang,油:minyak,塩:garam,砂糖:gula (gabungan),醤油:kecap asin (gabungan),味:rasa,香:aroma,色:warna,形:bentuk,丸:bulat,角:sudut,線:garis,点:titik,面:permukaan/wajah,表:permukaan/jadwal,裏:belakang/dalam,横:samping,縦:vertikal,斜:miring,直:lurus/langsung,曲:belok/melodi,折:lipat,切:potong,割:pecah/bagi,混:campur,別:pisah,合:gabung/cocok,結:ikat/simpul,解:lepas/pecahkan,続:lanjut,終:akhir (tunggal),始:awal (tunggal),変:berubah/aneh,化:berubah menjadi,成:menjadi/terbentuk,育:tumbuh/didik,産:melahirkan/produksi,死:mati,亡:meninggal,墓:makam,仏:buddha,神:dewa,寺:kuil buddha,社:kuil (akar),鳥:burung (tunggal),羽:sayap/bulu,鳴:berkicau/menangis hewan,声:suara,歌:lagu (tunggal),踊:menari (tunggal),絵:lukisan,写真:fotografi (gabungan),映画:film (gabungan),音楽:musik (gabungan)"
 val kanaHiragana = "あいうえおかきくけこさしすせそたちつてとなにぬねのはひふへほまみむめもやゆよらりるれろわをん"
 val kanaKatakana = "アイウエオカキクケコサシスセソタチツテトナニヌネノハヒフヘホマミムメモヤユヨラリルレロワヲン"
 val kanaRomaji = listOf("a","i","u","e","o","ka","ki","ku","ke","ko","sa","shi","su","se","so","ta","chi","tsu","te","to","na","ni","nu","ne","no","ha","hi","fu","he","ho","ma","mi","mu","me","mo","ya","yu","yo","ra","ri","ru","re","ro","wa","wo","n")
}
