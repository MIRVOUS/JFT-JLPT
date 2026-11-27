package com.musa.jftjapanese.data

/**
 * Naskah asli per pelajaran (perbaikan konten review 1-2).
 * Setiap pelajaran punya dialog, bacaan, dan menyimak yang ditulis khusus untuk topiknya —
 * bukan templat yang diulang. Format baris sama seperti sebelumnya:
 * dialog/menyimak/tempat kerja: Pembicara|Jepang|Romaji|Indonesia
 * bacaan: Jepang|Romaji|Indonesia (tanpa pembicara, tampil sebagai teks bacaan)
 */
data class LessonScript(val lesson:Int, val dialogue:String, val reading:String, val listening:String, val workplace:String?=null)

object LessonContent {
 val scripts: List<LessonScript> = listOf(
  LessonScript(1,
   """
   田中|はじめまして。田中です。インドネシアから来ました。|hajimemashite. tanaka desu. indoneshia kara kimashita.|Perkenalkan. Saya Tanaka. Saya berasal dari Indonesia.
   佐藤|はじめまして。佐藤です。よろしくお願いします。|hajimemashite. satou desu. yoroshiku onegai shimasu.|Perkenalkan. Saya Sato. Mohon bantuannya.
   田中|佐藤さんは学生ですか。|satou-san wa gakusei desu ka.|Apakah Sato mahasiswa?
   佐藤|いいえ、会社員です。工場で働いています。|iie, kaishain desu. koujou de hataraite imasu.|Bukan, saya karyawan. Saya bekerja di pabrik.
   田中|そうですか。よろしくお願いします。|sou desu ka. yoroshiku onegai shimasu.|Oh begitu. Mohon bantuannya.
   """.trimIndent(),
   """
   私は田中です。インドネシアから来ました。|watashi wa tanaka desu. indoneshia kara kimashita.|Saya Tanaka. Saya berasal dari Indonesia.
   今、日本で働いています。日本語を勉強しています。|ima, nihon de hataraite imasu. nihongo wo benkyou shite imasu.|Sekarang saya bekerja di Jepang. Saya sedang belajar bahasa Jepang.
   どうぞよろしくお願いします。|douzo yoroshiku onegai shimasu.|Mohon bantuannya.
   """.trimIndent(),
   """
   先生|みなさん、おはようございます。今日から一緒に勉強します。|minasan, ohayou gozaimasu. kyou kara issho ni benkyou shimasu.|Selamat pagi semuanya. Mulai hari ini kita belajar bersama.
   先生|まず、名前を言ってください。|mazu, namae wo itte kudasai.|Pertama, sebutkan nama kalian.
   生徒|はい、分かりました。|hai, wakarimashita.|Baik, saya mengerti.
   """.trimIndent()),
  LessonScript(2,
   """
   佐藤|田中さんの家族は何人ですか。|tanaka-san no kazoku wa nan-nin desu ka.|Keluarga Tanaka ada berapa orang?
   田中|4人です。父と母と妹と私です。|yo-nin desu. chichi to haha to imouto to watashi desu.|Empat orang. Ayah, ibu, adik perempuan, dan saya.
   佐藤|お父さんは何をしていますか。|otousan wa nani wo shite imasu ka.|Ayah Anda bekerja apa?
   田中|父は農家です。妹は高校生です。|chichi wa nouka desu. imouto wa koukousei desu.|Ayah saya petani. Adik saya siswa SMA.
   佐藤|そうですか。仲がいい家族ですね。|sou desu ka. naka ga ii kazoku desu ne.|Begitu ya. Keluarga yang akrab ya.
   """.trimIndent(),
   """
   私の家族は4人です。父は農家で、野菜を作っています。|watashi no kazoku wa yo-nin desu. chichi wa nouka de, yasai wo tsukutte imasu.|Keluarga saya ada 4 orang. Ayah saya petani dan menanam sayuran.
   母は家の近くで小さな店をしています。妹は高校生です。|haha wa ie no chikaku de chiisana mise wo shite imasu. imouto wa koukousei desu.|Ibu saya membuka toko kecil di dekat rumah. Adik saya siswa SMA.
   家族はインドネシアに住んでいます。|kazoku wa indoneshia ni sunde imasu.|Keluarga saya tinggal di Indonesia.
   """.trimIndent(),
   """
   友達|週末、家族に電話しますか。|shuumatsu, kazoku ni denwa shimasu ka.|Akhir pekan, apakah kamu menelepon keluarga?
   私|はい、毎週日曜日に電話します。|hai, maishuu nichiyoubi ni denwa shimasu.|Ya, setiap hari Minggu saya menelepon.
   友達|お母さんは元気ですか。|okaasan wa genki desu ka.|Apakah ibumu sehat?
   """.trimIndent()),
  LessonScript(3,
   """
   佐藤|田中さんは何が好きですか。|tanaka-san wa nani ga suki desu ka.|Tanaka suka apa?
   田中|焼き魚が好きです。辛い食べ物も好きです。|yakizakana ga suki desu. karai tabemono mo suki desu.|Saya suka ikan bakar. Makanan pedas juga suka.
   佐藤|納豆はどうですか。|nattou wa dou desu ka.|Kalau natto bagaimana?
   田中|納豆はあまり好きじゃないです。|nattou wa amari suki ja nai desu.|Natto kurang saya suka.
   佐藤|じゃあ、今度一緒に焼き魚を食べましょう。|jaa, kondo issho ni yakizakana wo tabemashou.|Kalau begitu, lain kali ayo makan ikan bakar bersama.
   """.trimIndent(),
   """
   私は魚が好きです。特に焼き魚が好きです。|watashi wa sakana ga suki desu. toku ni yakizakana ga suki desu.|Saya suka ikan. Terutama ikan bakar.
   辛い食べ物も好きですが、納豆はあまり食べません。|karai tabemono mo suki desu ga, nattou wa amari tabemasen.|Makanan pedas juga saya suka, tetapi natto jarang saya makan.
   飲み物はお茶が好きです。|nomimono wa ocha ga suki desu.|Untuk minuman, saya suka teh.
   """.trimIndent(),
   """
   母|今日の夕ご飯は何がいいですか。|kyou no yuugohan wa nani ga ii desu ka.|Makan malam hari ini mau apa?
   私|魚が食べたいです。|sakana ga tabetai desu.|Saya ingin makan ikan.
   母|分かりました。焼き魚にしましょう。|wakarimashita. yakizakana ni shimashou.|Baik. Kita buat ikan bakar saja.
   """.trimIndent()),
  LessonScript(4,
   """
   佐藤|田中さんの家はどこですか。|tanaka-san no ie wa doko desu ka.|Rumah Tanaka di mana?
   田中|会社の近くです。アパートに住んでいます。|kaisha no chikaku desu. apaato ni sunde imasu.|Di dekat kantor. Saya tinggal di apartemen.
   佐藤|部屋は広いですか。|heya wa hiroi desu ka.|Kamarnya luas?
   田中|いいえ、狭いですが、静かで便利です。|iie, semai desu ga, shizuka de benri desu.|Tidak, sempit, tapi tenang dan praktis.
   佐藤|そうですか。いいですね。|sou desu ka. ii desu ne.|Begitu ya. Bagus itu.
   """.trimIndent(),
   """
   私のアパートは会社の近くにあります。部屋は一つです。|watashi no apaato wa kaisha no chikaku ni arimasu. heya wa hitotsu desu.|Apartemen saya ada di dekat kantor. Kamarnya satu.
   部屋は狭いですが、静かです。台所と小さい庭があります。|heya wa semai desu ga, shizuka desu. daidokoro to chiisai niwa ga arimasu.|Kamarnya sempit, tapi tenang. Ada dapur dan taman kecil.
   毎日歩いて会社へ行きます。|mainichi aruite kaisha e ikimasu.|Setiap hari saya berjalan kaki ke kantor.
   """.trimIndent(),
   """
   大家|部屋を見ますか。どうぞ入ってください。|heya wo mimasu ka. douzo haitte kudasai.|Mau melihat kamar? Silakan masuk.
   私|ありがとうございます。静かな部屋ですね。|arigatou gozaimasu. shizuka na heya desu ne.|Terima kasih. Kamar yang tenang ya.
   大家|窓が大きくて、明るいですよ。|mado ga ookikute, akarui desu yo.|Jendelanya besar, jadi terang.
   """.trimIndent()),
  LessonScript(5,
   """
   佐藤|田中さんは毎日何時に起きますか。|tanaka-san wa mainichi nan-ji ni okimasu ka.|Tanaka bangun jam berapa setiap hari?
   田中|朝5時に起きます。6時に家を出ます。|asa go-ji ni okimasu. roku-ji ni ie wo demasu.|Saya bangun jam 5 pagi. Jam 6 berangkat dari rumah.
   佐藤|仕事は何時までですか。|shigoto wa nan-ji made desu ka.|Kerja sampai jam berapa?
   田中|夕方5時までです。夜は日本語を勉強します。|yuugata go-ji made desu. yoru wa nihongo wo benkyou shimasu.|Sampai jam 5 sore. Malam hari saya belajar bahasa Jepang.
   佐藤|忙しいですね。|isogashii desu ne.|Sibuk sekali ya.
   """.trimIndent(),
   """
   私は朝5時に起きます。シャワーを浴びて、朝ご飯を食べます。|watashi wa asa go-ji ni okimasu. shawaa wo abite, asagohan wo tabemasu.|Saya bangun jam 5 pagi. Mandi, lalu sarapan.
   6時に家を出て、歩いて会社へ行きます。仕事は5時までです。|roku-ji ni ie wo dete, aruite kaisha e ikimasu. shigoto wa go-ji made desu.|Jam 6 berangkat dari rumah dan berjalan kaki ke kantor. Kerja sampai jam 5.
   夜は日本語を勉強して、10時に寝ます。|yoru wa nihongo wo benkyou shite, juu-ji ni nemasu.|Malam saya belajar bahasa Jepang, lalu tidur jam 10.
   """.trimIndent(),
   """
   上司|明日の朝はいつもより早く来てください。|ashita no asa wa itsumo yori hayaku kite kudasai.|Besok pagi tolong datang lebih awal dari biasanya.
   私|何時に来ますか。|nan-ji ni kimasu ka.|Jam berapa saya harus datang?
   上司|7時に来てください。|shichi-ji ni kite kudasai.|Tolong datang jam 7.
   """.trimIndent()),
  LessonScript(6,
   """
   田中|佐藤さん、日曜日に映画を見に行きませんか。|satou-san, nichiyoubi ni eiga wo mi ni ikimasen ka.|Sato, hari Minggu mau pergi nonton film?
   佐藤|いいですね。何時に会いますか。|ii desu ne. nan-ji ni aimasu ka.|Boleh. Ketemu jam berapa?
   田中|10時に駅で会いましょう。|juu-ji ni eki de aimashou.|Ayo ketemu jam 10 di stasiun.
   佐藤|分かりました。遅れないでくださいね。|wakarimashita. okurenaide kudasai ne.|Baik. Jangan terlambat ya.
   田中|大丈夫です。楽しみにしています。|daijoubu desu. tanoshimi ni shite imasu.|Tenang saja. Saya menantikannya.
   """.trimIndent(),
   """
   日曜日に友達と映画を見に行きます。10時に駅で会います。|nichiyoubi ni tomodachi to eiga wo mi ni ikimasu. juu-ji ni eki de aimasu.|Hari Minggu saya pergi nonton film dengan teman. Kami bertemu jam 10 di stasiun.
   映画のあとで、一緒に昼ご飯を食べます。|eiga no ato de, issho ni hirugohan wo tabemasu.|Setelah film, kami makan siang bersama.
   遅れないように、早く家を出ます。|okurenai you ni, hayaku ie wo demasu.|Agar tidak terlambat, saya berangkat dari rumah lebih awal.
   """.trimIndent(),
   """
   友達|すみません、少し遅れます。|sumimasen, sukoshi okuremasu.|Maaf, saya agak terlambat.
   私|大丈夫です。駅で待っています。|daijoubu desu. eki de matte imasu.|Tidak apa-apa. Saya menunggu di stasiun.
   友達|ありがとう。すぐ行きます。|arigatou. sugu ikimasu.|Terima kasih. Saya segera ke sana.
   """.trimIndent()),
  LessonScript(7,
   """
   店員|いらっしゃいませ。|irasshaimase.|Selamat datang.
   田中|すみません、この傘はいくらですか。|sumimasen, kono kasa wa ikura desu ka.|Permisi, payung ini berapa harganya?
   店員|1,200円です。|sen ni-hyaku en desu.|1.200 yen.
   田中|じゃあ、これをください。|jaa, kore wo kudasai.|Kalau begitu, saya ambil ini.
   店員|ありがとうございます。袋に入れますか。|arigatou gozaimasu. fukuro ni iremasu ka.|Terima kasih. Perlu dimasukkan kantong?
   """.trimIndent(),
   """
   今日はスーパーへ買い物に行きました。野菜と魚を買いました。|kyou wa suupaa e kaimono ni ikimashita. yasai to sakana wo kaimashita.|Hari ini saya pergi berbelanja ke supermarket. Saya membeli sayur dan ikan.
   全部で2,300円でした。傘も買いました。|zenbu de ni-sen san-byaku en deshita. kasa mo kaimashita.|Totalnya 2.300 yen. Saya juga membeli payung.
   明日は雨ですから、傘が必要です。|ashita wa ame desu kara, kasa ga hitsuyou desu.|Besok hujan, jadi payung diperlukan.
   """.trimIndent(),
   """
   店員|ポイントカードはありますか。|pointo kaado wa arimasu ka.|Apakah Anda punya kartu poin?
   私|いいえ、ありません。|iie, arimasen.|Tidak, saya tidak punya.
   店員|では、レシートです。ありがとうございました。|dewa, reshiito desu. arigatou gozaimashita.|Ini struknya. Terima kasih banyak.
   """.trimIndent()),
  LessonScript(8,
   """
   佐藤|田中さん、休みはどうでしたか。|tanaka-san, yasumi wa dou deshita ka.|Tanaka, liburannya bagaimana?
   田中|海へ行きました。とても楽しかったです。|umi e ikimashita. totemo tanoshikatta desu.|Saya pergi ke pantai. Sangat menyenangkan.
   佐藤|誰と行きましたか。|dare to ikimashita ka.|Pergi dengan siapa?
   田中|友達と行きました。泳いだり、魚を食べたりしました。|tomodachi to ikimashita. oyoidari, sakana wo tabetari shimashita.|Dengan teman. Kami berenang dan makan ikan.
   佐藤|いい休みでしたね。|ii yasumi deshita ne.|Liburan yang menyenangkan ya.
   """.trimIndent(),
   """
   先週の休みに海へ行きました。天気はとてもよかったです。|senshuu no yasumi ni umi e ikimashita. tenki wa totemo yokatta desu.|Liburan minggu lalu saya pergi ke pantai. Cuacanya sangat bagus.
   友達と泳いで、昼に魚を食べました。写真もたくさん撮りました。|tomodachi to oyoide, hiru ni sakana wo tabemashita. shashin mo takusan torimashita.|Saya berenang dengan teman dan makan ikan di siang hari. Saya juga mengambil banyak foto.
   とても楽しい一日でした。|totemo tanoshii ichinichi deshita.|Itu hari yang sangat menyenangkan.
   """.trimIndent(),
   """
   友達|写真を見せてください。|shashin wo misete kudasai.|Tolong tunjukkan fotonya.
   私|いいですよ。これは海の写真です。|ii desu yo. kore wa umi no shashin desu.|Boleh. Ini foto pantainya.
   友達|きれいですね。私も行きたいです。|kirei desu ne. watashi mo ikitai desu.|Indah ya. Saya juga ingin pergi.
   """.trimIndent()),
  LessonScript(9,
   """
   佐藤|田中さんはどんな仕事をしていますか。|tanaka-san wa donna shigoto wo shite imasu ka.|Tanaka bekerja sebagai apa?
   田中|工場で機械の点検をしています。|koujou de kikai no tenken wo shite imasu.|Saya memeriksa mesin di pabrik.
   佐藤|仕事は難しいですか。|shigoto wa muzukashii desu ka.|Pekerjaannya sulit?
   田中|最初は難しかったですが、今は慣れました。|saisho wa muzukashikatta desu ga, ima wa naremashita.|Awalnya sulit, tapi sekarang sudah terbiasa.
   佐藤|安全に気をつけてくださいね。|anzen ni ki wo tsukete kudasai ne.|Hati-hati soal keselamatan ya.
   """.trimIndent(),
   """
   私は工場で働いています。仕事は機械の点検です。|watashi wa koujou de hataraite imasu. shigoto wa kikai no tenken desu.|Saya bekerja di pabrik. Pekerjaan saya memeriksa mesin.
   朝、まず安全を確認します。それから点検を始めます。|asa, mazu anzen wo kakunin shimasu. sore kara tenken wo hajimemasu.|Pagi hari, pertama saya memeriksa keselamatan. Setelah itu mulai memeriksa mesin.
   仕事は大変ですが、やりがいがあります。|shigoto wa taihen desu ga, yarigai ga arimasu.|Pekerjaannya berat, tetapi memuaskan.
   """.trimIndent(),
   """
   上司|今日の作業は機械の点検です。|kyou no sagyou wa kikai no tenken desu.|Pekerjaan hari ini adalah memeriksa mesin.
   私|分かりました。何時までですか。|wakarimashita. nan-ji made desu ka.|Baik. Sampai jam berapa?
   上司|3時までに終わってください。|san-ji made ni owatte kudasai.|Tolong selesai sampai jam 3.
   """.trimIndent(),
   """
   上司|おはようございます。今日は3番の機械を点検します。|ohayou gozaimasu. kyou wa san-ban no kikai wo tenken shimasu.|Selamat pagi. Hari ini kita memeriksa mesin nomor 3.
   私|点検の前に電源を切りますか。|tenken no mae ni dengen wo kirimasu ka.|Sebelum memeriksa, apakah listriknya dimatikan?
   上司|はい、必ず切ってください。安全が第一です。|hai, kanarazu kitte kudasai. anzen ga daiichi desu.|Ya, wajib dimatikan. Keselamatan nomor satu.
   私|分かりました。終わったら報告します。|wakarimashita. owattara houkoku shimasu.|Baik. Setelah selesai saya melapor.
   """.trimIndent()),
  LessonScript(10,
   """
   佐藤|今日は寒いですね。|kyou wa samui desu ne.|Hari ini dingin ya.
   田中|ええ、雪が降っています。|ee, yuki ga futte imasu.|Ya, salju sedang turun.
   佐藤|明日の天気はどうですか。|ashita no tenki wa dou desu ka.|Cuaca besok bagaimana?
   田中|明日は晴れるそうです。でも、寒いそうです。|ashita wa hareru sou desu. demo, samui sou desu.|Katanya besok cerah. Tapi tetap dingin.
   佐藤|暖かい服を着てくださいね。|atatakai fuku wo kite kudasai ne.|Pakailah baju hangat ya.
   """.trimIndent(),
   """
   今日は雪が降っています。とても寒いです。|kyou wa yuki ga futte imasu. totemo samui desu.|Hari ini salju turun. Sangat dingin.
   明日は晴れますが、風が強いそうです。|ashita wa haremasu ga, kaze ga tsuyoi sou desu.|Besok akan cerah, tetapi katanya anginnya kencang.
   外へ出るときは、暖かい服を着てください。|soto e deru toki wa, atatakai fuku wo kite kudasai.|Saat keluar, pakailah baju hangat.
   """.trimIndent(),
   """
   アナウンス|明日の天気をお知らせします。明日は晴れのち曇りです。|ashita no tenki wo oshirase shimasu. ashita wa hare nochi kumori desu.|Berikut prakiraan cuaca besok. Besok cerah berawan.
   アナウンス|最高気温は15度です。暖かくしてお出かけください。|saikou kion wa juu-go do desu. atatakaku shite odekake kudasai.|Suhu tertinggi 15 derajat. Berpakaianlah hangat saat bepergian.
   """.trimIndent()),
  LessonScript(11,
   """
   店員|いらっしゃいませ。何名様ですか。|irasshaimase. nan-mei-sama desu ka.|Selamat datang. Untuk berapa orang?
   田中|2人です。禁煙席をお願いします。|futari desu. kin'enseki wo onegai shimasu.|Dua orang. Minta tempat duduk bebas rokok.
   店員|かしこまりました。メニューをどうぞ。|kashikomarimashita. menyuu wo douzo.|Baik. Ini menunya, silakan.
   田中|すみません、焼き魚定食を二つください。|sumimasen, yakizakana teishoku wo futatsu kudasai.|Permisi, minta dua paket ikan bakar.
   店員|お飲み物はどうしますか。|onomimono wa dou shimasu ka.|Minumnya bagaimana?
   """.trimIndent(),
   """
   今日は友達とレストランで昼ご飯を食べました。|kyou wa tomodachi to resutoran de hirugohan wo tabemashita.|Hari ini saya makan siang dengan teman di restoran.
   私は焼き魚定食を食べました。魚が新鮮で、とても美味しかったです。|watashi wa yakizakana teishoku wo tabemashita. sakana ga shinsen de, totemo oishikatta desu.|Saya makan paket ikan bakar. Ikannya segar dan sangat enak.
   全部で1,800円でした。また行きたいです。|zenbu de sen happyaku en deshita. mata ikitai desu.|Totalnya 1.800 yen. Saya ingin pergi lagi.
   """.trimIndent(),
   """
   店員|ご注文はお決まりですか。|gochuumon wa okimari desu ka.|Sudah memutuskan pesanan?
   私|はい、味噌ラーメンをください。|hai, miso raamen wo kudasai.|Ya, minta ramen miso.
   店員|かしこまりました。少々お待ちください。|kashikomarimashita. shoushou omachi kudasai.|Baik. Mohon tunggu sebentar.
   """.trimIndent()),
  LessonScript(12,
   """
   佐藤|田中さんの町はどんな町ですか。|tanaka-san no machi wa donna machi desu ka.|Kota tempat tinggal Tanaka seperti apa?
   田中|小さい町ですが、静かで住みやすいです。|chiisai machi desu ga, shizuka de sumiyasui desu.|Kota kecil, tapi tenang dan nyaman ditinggali.
   佐藤|駅から近いですか。|eki kara chikai desu ka.|Dekat dari stasiun?
   田中|はい、歩いて10分です。近くに公園もあります。|hai, aruite juppun desu. chikaku ni kouen mo arimasu.|Ya, jalan kaki 10 menit. Di dekatnya juga ada taman.
   佐藤|いい町ですね。|ii machi desu ne.|Kota yang bagus ya.
   """.trimIndent(),
   """
   私の町は小さくて静かです。駅から歩いて10分です。|watashi no machi wa chiisakute shizuka desu. eki kara aruite juppun desu.|Kota saya kecil dan tenang. Dari stasiun jalan kaki 10 menit.
   町の中心に公園があります。週末は家族連れが多いです。|machi no chuushin ni kouen ga arimasu. shuumatsu wa kazokuzure ga ooi desu.|Di pusat kota ada taman. Akhir pekan banyak keluarga yang datang.
   スーパーや銀行も近くて便利です。|suupaa ya ginkou mo chikakute benri desu.|Supermarket dan bank juga dekat, jadi praktis.
   """.trimIndent(),
   """
   住民|すみません、駅はどこですか。|sumimasen, eki wa doko desu ka.|Permisi, stasiun di mana?
   私|この道をまっすぐ行って、左です。|kono michi wo massugu itte, hidari desu.|Jalan lurus di jalan ini, lalu di sebelah kiri.
   住民|ありがとうございます。|arigatou gozaimasu.|Terima kasih.
   """.trimIndent()),
  LessonScript(13,
   """
   田中|先生、この言葉はどういう意味ですか。|sensei, kono kotoba wa dou iu imi desu ka.|Sensei, kata ini artinya apa?
   先生|それは「気をつける」という意味です。|sore wa "ki wo tsukeru" to iu imi desu.|Itu artinya "berhati-hati".
   田中|もう一度言ってください。|mou ichido itte kudasai.|Tolong ucapkan sekali lagi.
   先生|いいですよ。ゆっくり言いますね。|ii desu yo. yukkuri iimasu ne.|Boleh. Saya ucapkan pelan-pelan ya.
   田中|ありがとうございます。分かりました。|arigatou gozaimasu. wakarimashita.|Terima kasih. Saya mengerti.
   """.trimIndent(),
   """
   私は毎日日本語を勉強しています。分からない言葉は辞書で調べます。|watashi wa mainichi nihongo wo benkyou shite imasu. wakaranai kotoba wa jisho de shirabemasu.|Saya belajar bahasa Jepang setiap hari. Kata yang tidak saya mengerti saya cari di kamus.
   クラスでは先生に質問できます。友達と話す練習もします。|kurasu dewa sensei ni shitsumon dekimasu. tomodachi to hanasu renshuu mo shimasu.|Di kelas saya bisa bertanya kepada guru. Saya juga berlatih berbicara dengan teman.
   日本語は難しいですが、楽しいです。|nihongo wa muzukashii desu ga, tanoshii desu.|Bahasa Jepang sulit, tapi menyenangkan.
   """.trimIndent(),
   """
   先生|質問がありますか。|shitsumon ga arimasu ka.|Ada pertanyaan?
   私|はい、「頑張る」はどういう意味ですか。|hai, "ganbaru" wa dou iu imi desu ka.|Ya, "ganbaru" artinya apa?
   先生|「一生懸命する」という意味です。|isshoukenmei suru to iu imi desu.|Artinya "berusaha dengan sungguh-sungguh".
   """.trimIndent()),
  LessonScript(14,
   """
   佐藤|田中さん、週末は何をしますか。|tanaka-san, shuumatsu wa nani wo shimasu ka.|Tanaka, akhir pekan mau apa?
   田中|公園でジョギングをします。それから買い物をします。|kouen de jogingu wo shimasu. sore kara kaimono wo shimasu.|Saya joging di taman. Setelah itu belanja.
   佐藤|日曜日はどうですか。|nichiyoubi wa dou desu ka.|Kalau hari Minggu?
   田中|日曜日は部屋を掃除して、家族に電話します。|nichiyoubi wa heya wo souji shite, kazoku ni denwa shimasu.|Hari Minggu saya membersihkan kamar dan menelepon keluarga.
   佐藤|いい週末ですね。|ii shuumatsu desu ne.|Akhir pekan yang bagus ya.
   """.trimIndent(),
   """
   私の週末は忙しいです。土曜日は公園でジョギングをします。|watashi no shuumatsu wa isogashii desu. doyoubi wa kouen de jogingu wo shimasu.|Akhir pekan saya sibuk. Hari Sabtu saya joging di taman.
   日曜日は部屋を掃除して、洗濯をします。午後は家族に電話します。|nichiyoubi wa heya wo souji shite, sentaku wo shimasu. gogo wa kazoku ni denwa shimasu.|Hari Minggu saya membersihkan kamar dan mencuci pakaian. Sore hari menelepon keluarga.
   夜は映画を見て、ゆっくり休みます。|yoru wa eiga wo mite, yukkuri yasumimasu.|Malam hari menonton film dan beristirahat dengan santai.
   """.trimIndent(),
   """
   友達|週末、暇ですか。一緒に買い物に行きませんか。|shuumatsu, hima desu ka. issho ni kaimono ni ikimasen ka.|Akhir pekan, kamu senggang? Mau pergi belanja bersama?
   私|土曜日は大丈夫です。|doyoubi wa daijoubu desu.|Hari Sabtu bisa.
   友達|じゃあ、10時に会いましょう。|jaa, juu-ji ni aimashou.|Kalau begitu, ketemu jam 10 ya.
   """.trimIndent()),
  LessonScript(15,
   """
   田中|すみません、空港へはどうやって行きますか。|sumimasen, kuukou e wa dou yatte ikimasu ka.|Permisi, bagaimana cara pergi ke bandara?
   駅員|空港バスが便利です。駅前から出ています。|kuukou basu ga benri desu. ekimae kara dete imasu.|Bus bandara praktis. Berangkat dari depan stasiun.
   田中|どのくらいかかりますか。|dono kurai kakarimasu ka.|Butuh waktu berapa lama?
   駅員|40分ぐらいです。料金は1,000円です。|yonjuppun gurai desu. ryoukin wa sen en desu.|Sekitar 40 menit. Tarifnya 1.000 yen.
   田中|ありがとうございます。|arigatou gozaimasu.|Terima kasih.
   """.trimIndent(),
   """
   空港へは空港バスで行きます。バスは駅前から出ています。|kuukou e wa kuukou basu de ikimasu. basu wa ekimae kara dete imasu.|Ke bandara naik bus bandara. Bus berangkat dari depan stasiun.
   料金は1,000円で、40分かかります。朝は混みますから、早く出てください。|ryoukin wa sen en de, yonjuppun kakarimasu. asa wa komimasu kara, hayaku dete kudasai.|Tarifnya 1.000 yen dan butuh 40 menit. Pagi hari ramai, jadi berangkatlah lebih awal.
   チケットは運転手から買えます。|chiketto wa untenshu kara kaemasu.|Tiket bisa dibeli dari sopir.
   """.trimIndent(),
   """
   アナウンス|空港行きのバスは5分遅れています。|kuukou iki no basu wa go-fun okurete imasu.|Bus tujuan bandara terlambat 5 menit.
   アナウンス|お急ぎの方は電車をご利用ください。|oisogi no kata wa densha wo goriyou kudasai.|Bagi yang terburu-buru, silakan gunakan kereta.
   """.trimIndent()),
  LessonScript(16,
   """
   佐藤|田中さん、その靴は新しいですね。|tanaka-san, sono kutsu wa atarashii desu ne.|Tanaka, sepatu itu baru ya.
   田中|ええ、ネットで買いました。安かったです。|ee, netto de kaimashita. yasukatta desu.|Ya, saya beli online. Harganya murah.
   佐藤|サイズは大丈夫でしたか。|saizu wa daijoubu deshita ka.|Ukurannya pas?
   田中|少し大きかったです。でも交換できました。|sukoshi ookikatta desu. demo koukan dekimashita.|Agak kebesaran. Tapi bisa ditukar.
   佐藤|よかったですね。|yokatta desu ne.|Syukurlah.
   """.trimIndent(),
   """
   私はよくネットで買い物をします。先週、靴を買いました。|watashi wa yoku netto de kaimono wo shimasu. senshuu, kutsu wo kaimashita.|Saya sering berbelanja online. Minggu lalu saya membeli sepatu.
   サイズが少し大きかったですが、無料で交換できました。|saizu ga sukoshi ookikatta desu ga, muryou de koukan dekimashita.|Ukurannya agak besar, tetapi bisa ditukar gratis.
   三日で届きました。便利で安いです。|mikka de todokimashita. benri de yasui desu.|Sampai dalam tiga hari. Praktis dan murah.
   """.trimIndent(),
   """
   店員|お届けは三日から五日かかります。|otodoke wa mikka kara itsuka kakarimasu.|Pengiriman butuh tiga sampai lima hari.
   私|サイズ交換はできますか。|saizu koukan wa dekimasu ka.|Apakah bisa tukar ukuran?
   店員|はい、30日以内なら無料です。|hai, sanjuu-nichi inai nara muryou desu.|Ya, gratis jika dalam 30 hari.
   """.trimIndent()),
  LessonScript(17,
   """
   佐藤|田中さん、顔色が悪いですよ。大丈夫ですか。|tanaka-san, kaoiro ga warui desu yo. daijoubu desu ka.|Tanaka, wajahmu pucat. Kamu tidak apa-apa?
   田中|頭が痛いです。熱も少しあります。|atama ga itai desu. netsu mo sukoshi arimasu.|Kepala saya sakit. Demam juga sedikit.
   佐藤|今日は早退したほうがいいですよ。|kyou wa soutai shita hou ga ii desu yo.|Hari ini sebaiknya kamu pulang lebih awal.
   田中|そうします。上司に連絡します。|sou shimasu. joushi ni renraku shimasu.|Saya akan begitu. Saya hubungi atasan.
   佐藤|お大事に。|odaiji ni.|Semoga lekas sembuh.
   """.trimIndent(),
   """
   今日は頭が痛くて、熱があります。仕事を早退しました。|kyou wa atama ga itakute, netsu ga arimasu. shigoto wo soutai shimashita.|Hari ini kepala saya sakit dan demam. Saya pulang kerja lebih awal.
   家で薬を飲んで、ゆっくり休みます。|ie de kusuri wo nonde, yukkuri yasumimasu.|Di rumah saya minum obat dan beristirahat dengan cukup.
   明日も熱があれば、病院へ行きます。|ashita mo netsu ga areba, byouin e ikimasu.|Jika besok masih demam, saya akan ke rumah sakit.
   """.trimIndent(),
   """
   上司|体調が悪いときは、無理しないでください。|taichou ga warui toki wa, muri shinaide kudasai.|Saat kondisi badan tidak baik, jangan memaksakan diri.
   私|ありがとうございます。今日は早退します。|arigatou gozaimasu. kyou wa soutai shimasu.|Terima kasih. Hari ini saya pulang lebih awal.
   上司|分かりました。ゆっくり休んでください。|wakarimashita. yukkuri yasunde kudasai.|Baik. Beristirahatlah dengan cukup.
   """.trimIndent()),
  LessonScript(18,
   """
   佐藤|田中さんの将来の夢は何ですか。|tanaka-san no shourai no yume wa nan desu ka.|Apa impian masa depan Tanaka?
   田中|日本語をもっと勉強して、通訳になりたいです。|nihongo wo motto benkyou shite, tsuuyaku ni naritai desu.|Saya ingin belajar bahasa Jepang lebih giat dan menjadi penerjemah.
   佐藤|いい夢ですね。難しいですか。|ii yume desu ne. muzukashii desu ka.|Impian yang bagus. Sulitkah?
   田中|難しいですが、毎日頑張ります。|muzukashii desu ga, mainichi ganbarimasu.|Sulit, tapi saya berusaha setiap hari.
   佐藤|応援しています。|ouen shite imasu.|Saya mendukungmu.
   """.trimIndent(),
   """
   私の夢は通訳になることです。そのために日本語を勉強しています。|watashi no yume wa tsuuyaku ni naru koto desu. sono tame ni nihongo wo benkyou shite imasu.|Impian saya adalah menjadi penerjemah. Untuk itu saya belajar bahasa Jepang.
   来年、JLPTのN3を受けたいです。毎日漢字も練習します。|rainen, JLPT no N3 wo uketai desu. mainichi kanji mo renshuu shimasu.|Tahun depan saya ingin mengikuti JLPT N3. Setiap hari saya juga berlatih kanji.
   難しいですが、あきらめません。|muzukashii desu ga, akiramemasen.|Sulit, tetapi saya tidak menyerah.
   """.trimIndent(),
   """
   先生|将来のために、今から準備しましょう。|shourai no tame ni, ima kara junbi shimashou.|Untuk masa depan, ayo bersiap mulai sekarang.
   私|はい、毎日少しずつ勉強します。|hai, mainichi sukoshi zutsu benkyou shimasu.|Baik, saya akan belajar sedikit demi sedikit setiap hari.
   先生|その気持ちが大切です。|sono kimochi ga taisetsu desu.|Semangat itu yang penting.
   """.trimIndent()),
  LessonScript(19,
   """
   職員|いらっしゃいませ。ご用件は。|irasshaimase. goyouken wa.|Selamat datang. Ada keperluan apa?
   田中|インドネシアへ荷物を送りたいです。|indoneshia e nimotsu wo okuritai desu.|Saya ingin mengirim paket ke Indonesia.
   職員|この伝票に住所と名前を書いてください。|kono denpyou ni juusho to namae wo kaite kudasai.|Tolong tulis alamat dan nama di formulir ini.
   田中|料金はいくらですか。|ryoukin wa ikura desu ka.|Biayanya berapa?
   職員|船便で3,000円、航空便で6,500円です。|funabin de san-zen en, koukuubin de roku-sen go-hyaku en desu.|Lewat kapal 3.000 yen, lewat pesawat 6.500 yen.
   """.trimIndent(),
   """
   郵便局で荷物を送ります。伝票に住所と名前を書きます。|yuubinkyoku de nimotsu wo okurimasu. denpyou ni juusho to namae wo kakimasu.|Di kantor pos saya mengirim paket. Saya menulis alamat dan nama di formulir.
   船便は安いですが、一か月かかります。航空便は高いですが、一週間で届きます。|funabin wa yasui desu ga, ikkagetsu kakarimasu. koukuubin wa takai desu ga, isshuukan de todokimasu.|Lewat kapal murah, tapi butuh satu bulan. Lewat pesawat mahal, tapi sampai dalam seminggu.
   重さは2キロまでです。|omosa wa ni-kiro made desu.|Beratnya sampai 2 kilogram.
   """.trimIndent(),
   """
   職員|中身は何ですか。|nakami wa nan desu ka.|Isi paketnya apa?
   私|服と本です。食べ物は入っていません。|fuku to hon desu. tabemono wa haitte imasen.|Pakaian dan buku. Tidak ada makanan di dalamnya.
   職員|分かりました。こちらにサインをお願いします。|wakarimashita. kochira ni sain wo onegai shimasu.|Baik. Tolong tanda tangan di sini.
   """.trimIndent()),
  LessonScript(20,
   """
   上司|今日から新しい作業を覚えてください。|kyou kara atarashii sagyou wo oboete kudasai.|Mulai hari ini tolong pelajari pekerjaan baru.
   田中|はい。まず何をしますか。|hai. mazu nani wo shimasu ka.|Baik. Pertama saya harus apa?
   上司|この機械の使い方を佐藤さんに聞いてください。|kono kikai no tsukaikata wo satou-san ni kiite kudasai.|Tanyakan cara memakai mesin ini kepada Sato.
   田中|分かりました。分からないことは質問します。|wakarimashita. wakaranai koto wa shitsumon shimasu.|Baik. Hal yang tidak saya mengerti akan saya tanyakan.
   上司|いいですよ。安全に気をつけてください。|ii desu yo. anzen ni ki wo tsukete kudasai.|Bagus. Hati-hati soal keselamatan ya.
   """.trimIndent(),
   """
   今日から新しい作業が始まります。先輩が機械の使い方を教えてくれます。|kyou kara atarashii sagyou ga hajimarimasu. senpai ga kikai no tsukaikata wo oshiete kuremasu.|Mulai hari ini pekerjaan baru dimulai. Senior mengajari saya cara memakai mesin.
   分からないことは、すぐに質問します。メモを取ることも大切です。|wakaranai koto wa, sugu ni shitsumon shimasu. memo wo toru koto mo taisetsu desu.|Hal yang tidak dimengerti langsung saya tanyakan. Mencatat juga penting.
   安全を確認してから作業を始めます。|anzen wo kakunin shite kara sagyou wo hajimemasu.|Setelah memastikan keselamatan, saya mulai bekerja.
   """.trimIndent(),
   """
   先輩|このボタンを押すと、機械が止まります。|kono botan wo osu to, kikai ga tomarimasu.|Kalau tombol ini ditekan, mesin berhenti.
   私|危ないときは、このボタンを押しますね。|abunai toki wa, kono botan wo oshimasu ne.|Saat berbahaya, saya tekan tombol ini ya.
   先輩|そうです。迷ったら、すぐ止めてください。|sou desu. mayottara, sugu tomete kudasai.|Betul. Kalau ragu, segera hentikan.
   """.trimIndent(),
   """
   上司|作業の前に、今日の指示を確認します。|sagyou no mae ni, kyou no shiji wo kakunin shimasu.|Sebelum bekerja, kita periksa instruksi hari ini.
   上司|まず部品を数えて、それから組み立ててください。|mazu buhin wo kazoete, sore kara kumitatete kudasai.|Pertama hitung komponennya, setelah itu rakit.
   私|数は合わなかったら、どうしますか。|kazu wa awanakattara, dou shimasu ka.|Kalau jumlahnya tidak cocok, bagaimana?
   上司|すぐ私に報告してください。|sugu watashi ni houkoku shite kudasai.|Segera laporkan kepada saya.
   私|分かりました。|wakarimashita.|Baik, saya mengerti.
   """.trimIndent()),
  LessonScript(21,
   """
   不動産屋|どんな部屋をお探しですか。|donna heya wo osagashi desu ka.|Anda mencari kamar seperti apa?
   田中|駅から近くて、安い部屋を探しています。|eki kara chikakute, yasui heya wo sagashite imasu.|Saya mencari kamar yang dekat stasiun dan murah.
   不動産屋|家賃はいくらぐらいがいいですか。|yachin wa ikura gurai ga ii desu ka.|Sewanya kira-kira berapa yang diinginkan?
   田中|5万円ぐらいです。風呂とトイレが別がいいです。|go-man en gurai desu. furo to toire ga betsu ga ii desu.|Sekitar 50.000 yen. Saya ingin kamar mandi dan toilet terpisah.
   不動産屋|では、この部屋を見に行きましょう。|dewa, kono heya wo mi ni ikimashou.|Kalau begitu, ayo lihat kamar ini.
   """.trimIndent(),
   """
   私は新しい部屋を探しています。駅から近くて、静かな部屋がいいです。|watashi wa atarashii heya wo sagashite imasu. eki kara chikakute, shizuka na heya ga ii desu.|Saya sedang mencari kamar baru. Saya ingin yang dekat stasiun dan tenang.
   家賃は5万円ぐらいです。風呂とトイレは別がいいです。|yachin wa go-man en gurai desu. furo to toire wa betsu ga ii desu.|Sewanya sekitar 50.000 yen. Kamar mandi dan toilet sebaiknya terpisah.
   日当たりがいい部屋を見つけました。|hiatari ga ii heya wo mitsukemashita.|Saya menemukan kamar yang pencahayaan mataharinya bagus.
   """.trimIndent(),
   """
   不動産屋|この部屋は日当たりがいいですよ。|kono heya wa hiatari ga ii desu yo.|Kamar ini pencahayaan mataharinya bagus.
   私|静かですね。家賃はいくらですか。|shizuka desu ne. yachin wa ikura desu ka.|Tenang ya. Sewanya berapa?
   不動産屋|48,000円です。駅まで歩いて8分です。|yon-man hasssen en desu. eki made aruite happun desu.|48.000 yen. Ke stasiun jalan kaki 8 menit.
   """.trimIndent()),
  LessonScript(22,
   """
   管理人|寮のルールを説明します。|ryou no ruuru wo setsumei shimasu.|Saya akan menjelaskan peraturan asrama.
   管理人|夜11時以降は静かにしてください。|yoru juu-ichi ji ikou wa shizuka ni shite kudasai.|Setelah jam 11 malam harap tenang.
   田中|友達を部屋に呼んでもいいですか。|tomodachi wo heya ni yonde mo ii desu ka.|Bolehkah saya mengundang teman ke kamar?
   管理人|呼んでもいいですが、10時までです。|yonde mo ii desu ga, juu-ji made desu.|Boleh, tetapi sampai jam 10 malam.
   田中|分かりました。ルールを守ります。|wakarimashita. ruuru wo mamorimasu.|Baik. Saya akan mematuhi peraturan.
   """.trimIndent(),
   """
   寮にはルールがあります。夜11時以降は静かにしなければなりません。|ryou ni wa ruuru ga arimasu. yoru juu-ichi ji ikou wa shizuka ni shinakereba narimasen.|Asrama memiliki peraturan. Setelah jam 11 malam harus tenang.
   ゴミは決められた日に出します。火曜日と金曜日です。|gomi wa kimerareta hi ni dashimasu. kayoubi to kin'youbi desu.|Sampah dibuang pada hari yang ditentukan, yaitu Selasa dan Jumat.
   共用の場所はきれいに使ってください。|kyouyou no basho wa kirei ni tsukatte kudasai.|Gunakanlah tempat bersama dengan bersih.
   """.trimIndent(),
   """
   管理人|ゴミの出し方を確認してください。|gomi no dashikata wo kakunin shite kudasai.|Tolong periksa cara membuang sampah.
   私|燃えるゴミは火曜日ですね。|moeru gomi wa kayoubi desu ne.|Sampah yang bisa dibakar hari Selasa ya.
   管理人|そうです。朝8時までに出してください。|sou desu. asa hachi-ji made ni dashite kudasai.|Betul. Tolong buang sebelum jam 8 pagi.
   """.trimIndent()),
  LessonScript(23,
   """
   店員|いらっしゃいませ。何をお探しですか。|irasshaimase. nani wo osagashi desu ka.|Selamat datang. Anda mencari apa?
   田中|仕事用のシャツを探しています。|shigoto-you no shatsu wo sagashite imasu.|Saya mencari kemeja untuk kerja.
   店員|サイズは何ですか。|saizu wa nan desu ka.|Ukurannya apa?
   田中|Lサイズです。試着してもいいですか。|eru saizu desu. shichaku shite mo ii desu ka.|Ukuran L. Bolehkah saya mencobanya?
   店員|はい、試着室はあちらです。|hai, shichakushitsu wa achira desu.|Ya, ruang ganti di sebelah sana.
   """.trimIndent(),
   """
   今日はデパートでシャツを買いました。仕事用です。|kyou wa depaato de shatsu wo kaimashita. shigoto-you desu.|Hari ini saya membeli kemeja di department store. Untuk kerja.
   試着したら、サイズがちょうどよかったです。色は青にしました。|shichaku shitara, saizu ga choudo yokatta desu. iro wa ao ni shimashita.|Setelah dicoba, ukurannya pas. Saya memilih warna biru.
   値段は3,500円でした。|nedan wa san-zen go-hyaku en deshita.|Harganya 3.500 yen.
   """.trimIndent(),
   """
   店員|他の色もありますよ。青と白と黒です。|hoka no iro mo arimasu yo. ao to shiro to kuro desu.|Ada warna lain juga. Biru, putih, dan hitam.
   私|青をお願いします。|ao wo onegai shimasu.|Saya minta yang biru.
   店員|かしこまりました。|kashikomarimashita.|Baik.
   """.trimIndent()),
  LessonScript(24,
   """
   佐藤|今日は一緒にカレーを作りましょう。|kyou wa issho ni karee wo tsukurimashou.|Hari ini ayo membuat kari bersama.
   田中|私は野菜を切ります。|watashi wa yasai wo kirimasu.|Saya memotong sayurannya.
   佐藤|じゃあ、私は肉を炒めます。玉ねぎは小さく切ってください。|jaa, watashi wa niku wo itamemasu. tamanegi wa chiisaku kitte kudasai.|Kalau begitu, saya menumis dagingnya. Tolong potong bawang bombainya kecil-kecil.
   田中|分かりました。水はどのくらい入れますか。|wakarimashita. mizu wa dono kurai iremasu ka.|Baik. Airnya dimasukkan seberapa banyak?
   佐藤|コップ3杯ぐらいです。|koppu san-bai gurai desu.|Sekitar 3 gelas.
   """.trimIndent(),
   """
   今日は友達とカレーを作りました。まず野菜を切ります。|kyou wa tomodachi to karee wo tsukurimashita. mazu yasai wo kirimasu.|Hari ini saya membuat kari bersama teman. Pertama, sayuran dipotong.
   肉を炒めて、水と野菜を入れます。30分煮ます。|niku wo itamete, mizu to yasai wo iremasu. sanjuppun nimasu.|Daging ditumis, lalu masukkan air dan sayuran. Direbus 30 menit.
   最後にカレールーを入れます。とても美味しくできました。|saigo ni karee ruu wo iremasu. totemo oishiku dekimashita.|Terakhir masukkan bumbu kari. Hasilnya sangat enak.
   """.trimIndent(),
   """
   友達|カレーは辛いですか。|karee wa karai desu ka.|Karinya pedas?
   私|少し辛いです。水を飲みながら食べましょう。|sukoshi karai desu. mizu wo nominagara tabemashou.|Agak pedas. Ayo makan sambil minum air.
   友達|美味しいですね。おかわりしてもいいですか。|oishii desu ne. okawari shite mo ii desu ka.|Enak ya. Boleh tambah lagi?
   """.trimIndent()),
  LessonScript(25,
   """
   田中|すみません、新宿行きの電車は何番線ですか。|sumimasen, shinjuku iki no densha wa nan-bansen desu ka.|Permisi, kereta tujuan Shinjuku di jalur berapa?
   駅員|3番線です。次は10時15分発です。|san-bansen desu. tsugi wa juu-ji juu-go-fun hatsu desu.|Jalur 3. Kereta berikutnya berangkat jam 10.15.
   田中|新宿までどのくらいかかりますか。|shinjuku made dono kurai kakarimasu ka.|Sampai Shinjuku butuh berapa lama?
   駅員|急行で25分です。切符はあの機械で買えます。|kyuukou de ni-juu-go-fun desu. kippu wa ano kikai de kaemasu.|Dengan kereta ekspres 25 menit. Tiket bisa dibeli di mesin itu.
   田中|ありがとうございます。|arigatou gozaimasu.|Terima kasih.
   """.trimIndent(),
   """
   電車の時刻表の見方を覚えました。急行は速いですが、止まる駅が少ないです。|densha no jikokuhyou no mikata wo oboemashita. kyuukou wa hayai desu ga, tomaru eki ga sukunai desu.|Saya sudah hafal cara membaca jadwal kereta. Kereta ekspres cepat, tetapi stasiun berhentinya sedikit.
   新宿へは3番線の電車に乗ります。料金は320円です。|shinjuku e wa san-bansen no densha ni norimasu. ryoukin wa san-byaku ni-juu en desu.|Ke Shinjuku naik kereta di jalur 3. Tarifnya 320 yen.
   乗り換えるときは、表示を確認してください。|norikaeru toki wa, hyouji wo kakunin shite kudasai.|Saat berganti kereta, periksalah papan petunjuknya.
   """.trimIndent(),
   """
   アナウンス|まもなく3番線に新宿行きの急行が来ます。|mamonaku san-bansen ni shinjuku iki no kyuukou ga kimasu.|Sebentar lagi kereta ekspres tujuan Shinjuku tiba di jalur 3.
   アナウンス|黄色い線の内側でお待ちください。|kiiroi sen no uchigawa de omachi kudasai.|Mohon menunggu di sisi dalam garis kuning.
   """.trimIndent()),
  LessonScript(26,
   """
   医者|どうしましたか。|dou shimashita ka.|Anda kenapa?
   田中|昨日から喉が痛くて、咳が出ます。|kinou kara nodo ga itakute, seki ga demasu.|Sejak kemarin tenggorokan saya sakit dan batuk.
   医者|熱はありますか。|netsu wa arimasu ka.|Apakah ada demam?
   田中|37度5分です。|san-juu nana do go bu desu.|37,5 derajat.
   医者|風邪ですね。薬を出しますから、ゆっくり休んでください。|kaze desu ne. kusuri wo dashimasu kara, yukkuri yasunde kudasai.|Ini flu. Saya beri obat, beristirahatlah dengan cukup.
   """.trimIndent(),
   """
   病院では、まず受付で保険証を見せます。それから症状を説明します。|byouin dewa, mazu uketsuke de hokenshou wo misemasu. sore kara shoujou wo setsumei shimasu.|Di rumah sakit, pertama tunjukkan kartu asuransi di resepsionis. Setelah itu jelaskan gejalanya.
   先生は喉を見て、風邪だと言いました。薬は三日分です。|sensei wa nodo wo mite, kaze da to iimashita. kusuri wa mikka bun desu.|Dokter memeriksa tenggorokan dan mengatakan ini flu. Obatnya untuk tiga hari.
   薬は食後に飲んでください。|kusuri wa shokugo ni nonde kudasai.|Minumlah obat setelah makan.
   """.trimIndent(),
   """
   看護師|お薬の飲み方を説明します。|okusuri no nomikata wo setsumei shimasu.|Saya jelaskan cara minum obatnya.
   私|はい、お願いします。|hai, onegai shimasu.|Ya, silakan.
   看護師|一日三回、食後に飲んでください。|ichi-nichi san-kai, shokugo ni nonde kudasai.|Minum tiga kali sehari, setelah makan.
   """.trimIndent()),
  LessonScript(27,
   """
   田中|もしもし、佐藤さんですか。田中です。|moshi moshi, satou-san desu ka. tanaka desu.|Halo, apakah ini Sato? Saya Tanaka.
   佐藤の家族|佐藤は今出かけています。|satou wa ima dekakete imasu.|Sato sedang keluar sekarang.
   田中|では、伝言をお願いできますか。明日の会議は10時からです。|dewa, dengon wo onegai dekimasu ka. ashita no kaigi wa juu-ji kara desu.|Kalau begitu, boleh saya titip pesan? Rapat besok mulai jam 10.
   佐藤の家族|分かりました。伝えます。|wakarimashita. tsutaemasu.|Baik. Akan saya sampaikan.
   田中|ありがとうございます。失礼します。|arigatou gozaimasu. shitsurei shimasu.|Terima kasih. Permisi.
   """.trimIndent(),
   """
   電話で伝言を頼むときは、まず名前を言います。それから用件を短く伝えます。|denwa de dengon wo tanomu toki wa, mazu namae wo iimasu. sore kara youken wo mijikaku tsutaemasu.|Saat menitip pesan lewat telepon, pertama sebutkan nama. Lalu sampaikan keperluan dengan singkat.
   「明日の会議は10時からです」のように、大切なことをはっきり言います。|ashita no kaigi wa juu-ji kara desu no you ni, taisetsu na koto wo hakkiri iimasu.|Seperti "rapat besok mulai jam 10", sampaikan hal penting dengan jelas.
   最後に「よろしくお願いします」と言います。|saigo ni yoroshiku onegai shimasu to iimasu.|Terakhir ucapkan "mohon bantuannya".
   """.trimIndent(),
   """
   私|もしもし、田中さんはいらっしゃいますか。|moshi moshi, tanaka-san wa irasshaimasu ka.|Halo, apakah Tanaka ada?
   同僚|今、会議中です。後で電話するように伝えます。|ima, kaigichuu desu. ato de denwa suru you ni tsutaemasu.|Sekarang sedang rapat. Akan saya sampaikan agar menelepon balik nanti.
   私|ありがとうございます。お願いします。|arigatou gozaimasu. onegai shimasu.|Terima kasih. Mohon bantuannya.
   """.trimIndent()),
  LessonScript(28,
   """
   佐藤|今日は大掃除ですね。分担を決めましょう。|kyou wa oosouji desu ne. buntan wo kimemashou.|Hari ini bersih-bersih besar ya. Ayo tentukan pembagian tugasnya.
   田中|私は窓を拭きます。|watashi wa mado wo fukimasu.|Saya mengelap jendela.
   佐藤|じゃあ、私は床を掃除します。ゴミは誰が出しますか。|jaa, watashi wa yuka wo souji shimasu. gomi wa dare ga dashimasu ka.|Kalau begitu, saya membersihkan lantai. Sampahnya siapa yang membuang?
   田中|私が出します。終わったら教えてください。|watashi ga dashimasu. owattara oshiete kudasai.|Saya yang membuang. Beri tahu saya kalau sudah selesai.
   佐藤|分かりました。頑張りましょう。|wakarimashita. ganbarimashou.|Baik. Ayo semangat.
   """.trimIndent(),
   """
   今日は寮の大掃除です。窓を拭く人、床を掃除する人、ゴミを出す人に分かれます。|kyou wa ryou no oosouji desu. mado wo fuku hito, yuka wo souji suru hito, gomi wo dasu hito ni wakaremasu.|Hari ini bersih-bersih besar asrama. Dibagi menjadi orang yang mengelap jendela, membersihkan lantai, dan membuang sampah.
   掃除の道具は倉庫にあります。終わったら道具を戻します。|souji no dougu wa souko ni arimasu. owattara dougu wo modoshimasu.|Alat bersih-bersih ada di gudang. Setelah selesai, alat dikembalikan.
   みんなですると、早く終わります。|minna de suru to, hayaku owarimasu.|Kalau dikerjakan bersama, cepat selesai.
   """.trimIndent(),
   """
   管理人|掃除が終わったら、私に連絡してください。|souji ga owattara, watashi ni renraku shite kudasai.|Kalau bersih-bersih sudah selesai, hubungi saya.
   私|はい、分かりました。|hai, wakarimashita.|Baik, saya mengerti.
   管理人|道具は元の場所に戻してください。|dougu wa moto no basho ni modoshite kudasai.|Tolong kembalikan alat ke tempat semula.
   """.trimIndent()),
  LessonScript(29,
   """
   佐藤|田中さんの趣味は何ですか。|tanaka-san no shumi wa nan desu ka.|Apa hobi Tanaka?
   田中|写真を撮ることです。週末は公園で撮ります。|shashin wo toru koto desu. shuumatsu wa kouen de torimasu.|Memotret. Akhir pekan saya memotret di taman.
   佐藤|どうして写真が好きですか。|doushite shashin ga suki desu ka.|Kenapa suka fotografi?
   田中|きれいな景色を残したいからです。|kirei na keshiki wo nokoshitai kara desu.|Karena ingin mengabadikan pemandangan yang indah.
   佐藤|今度、写真を見せてください。|kondo, shashin wo misete kudasai.|Lain kali tunjukkan fotonya ya.
   """.trimIndent(),
   """
   私の趣味は写真を撮ることです。週末、公園や町で撮ります。|watashi no shumi wa shashin wo toru koto desu. shuumatsu, kouen ya machi de torimasu.|Hobi saya memotret. Akhir pekan saya memotret di taman dan di kota.
   季節の花や夕方の空が好きです。撮った写真は家族に送ります。|kisetsu no hana ya yuugata no sora ga suki desu. totta shashin wa kazoku ni okurimasu.|Saya suka bunga musiman dan langit sore. Foto yang diambil saya kirim ke keluarga.
   写真を見ると、家族も喜びます。|shashin wo miru to, kazoku mo yorokobimasu.|Melihat foto itu, keluarga juga senang.
   """.trimIndent(),
   """
   友達|この写真、すごいですね。どこで撮りましたか。|kono shashin, sugoi desu ne. doko de torimashita ka.|Foto ini luar biasa. Diambil di mana?
   私|川の近くです。朝早く撮りました。|kawa no chikaku desu. asa hayaku torimashita.|Di dekat sungai. Saya ambil pagi-pagi sekali.
   友達|色がとてもきれいです。|iro ga totemo kirei desu.|Warnanya sangat indah.
   """.trimIndent()),
  LessonScript(30,
   """
   旅行者|すみません、市役所へはどう行きますか。|sumimasen, shiyakusho e wa dou ikimasu ka.|Permisi, bagaimana cara pergi ke balai kota?
   田中|この道をまっすぐ行って、二つ目の信号を右に曲がってください。|kono michi wo massugu itte, futatsume no shingou wo migi ni magatte kudasai.|Jalan lurus di jalan ini, lalu di lampu lalu lintas kedua belok kanan.
   旅行者|歩いてどのくらいですか。|aruite dono kurai desu ka.|Jalan kaki berapa lama?
   田中|15分ぐらいです。橋を渡った先にあります。|juu-go-fun gurai desu. hashi wo watatta saki ni arimasu.|Sekitar 15 menit. Letaknya setelah menyeberangi jembatan.
   旅行者|ありがとうございました。|arigatou gozaimashita.|Terima kasih banyak.
   """.trimIndent(),
   """
   道を教えるときは、目印を言うと分かりやすいです。|michi wo oshieru toki wa, mejirushi wo iu to wakariyasui desu.|Saat menunjukkan jalan, lebih mudah dipahami kalau menyebutkan penanda.
   「信号を右に曲がる」「橋を渡る」のように、順番に説明します。|shingou wo migi ni magaru, hashi wo wataru no you ni, junban ni setsumei shimasu.|Jelaskan berurutan, seperti "belok kanan di lampu lalu lintas", "menyeberangi jembatan".
   最後に時間を伝えると親切です。|saigo ni jikan wo tsutaeru to shinsetsu desu.|Terakhir, menyampaikan waktu tempuh akan lebih membantu.
   """.trimIndent(),
   """
   旅行者|コンビニは近くにありますか。|konbini wa chikaku ni arimasu ka.|Apakah ada minimarket di dekat sini?
   私|はい、あの交差点を左に曲がるとあります。|hai, ano kousaten wo hidari ni magaru to arimasu.|Ya, belok kiri di persimpangan itu lalu ada.
   旅行者|ありがとうございます。|arigatou gozaimasu.|Terima kasih.
   """.trimIndent()),
  LessonScript(31,
   """
   職員|いらっしゃいませ。ご用件を伺います。|irasshaimase. goyouken wo ukagaimasu.|Selamat datang. Silakan keperluan Anda.
   田中|口座を開きたいです。|kouza wo hirakitai desu.|Saya ingin membuka rekening.
   職員|在留カードと印鑑はありますか。|zairyuu kaado to inkan wa arimasu ka.|Apakah ada kartu izin tinggal dan stempel nama?
   田中|カードはありますが、印鑑はまだです。|kaado wa arimasu ga, inkan wa mada desu.|Kartunya ada, tapi stempelnya belum.
   職員|では、サインでも大丈夫です。この用紙に書いてください。|dewa, sain demo daijoubu desu. kono youshi ni kaite kudasai.|Kalau begitu, tanda tangan juga bisa. Tolong isi formulir ini.
   """.trimIndent(),
   """
   銀行で口座を開きます。在留カードが必要です。|ginkou de kouza wo hirakimasu. zairyuu kaado ga hitsuyou desu.|Di bank saya membuka rekening. Kartu izin tinggal diperlukan.
   用紙に住所と電話番号を書きます。暗証番号は4桁の数字です。|youshi ni juusho to denwa bangou wo kakimasu. anshou bangou wa yon-keta no suuji desu.|Di formulir saya menulis alamat dan nomor telepon. PIN-nya 4 digit angka.
   通帳とカードは一週間で届きます。|tsuuchou to kaado wa isshuukan de todokimasu.|Buku tabungan dan kartu sampai dalam seminggu.
   """.trimIndent(),
   """
   職員|暗証番号を入力してください。|anshou bangou wo nyuuryoku shite kudasai.|Tolong masukkan PIN Anda.
   私|はい。終わりました。|hai. owarimashita.|Baik. Sudah selesai.
   職員|ありがとうございます。通帳をお渡しします。|arigatou gozaimasu. tsuuchou wo owatashi shimasu.|Terima kasih. Ini buku tabungannya saya serahkan.
   """.trimIndent()),
  LessonScript(32,
   """
   美容師|今日はどうしますか。|kyou wa dou shimasu ka.|Hari ini mau bagaimana?
   田中|短く切ってください。前髪は少し残してください。|mijikaku kitte kudasai. maegami wa sukoshi nokoshite kudasai.|Tolong potong pendek. Poni depan sisakan sedikit.
   美容師|横はどうしますか。|yoko wa dou shimasu ka.|Sampingnya bagaimana?
   田中|横も短くしてください。仕事があるので、すっきりしたいです。|yoko mo mijikaku shite kudasai. shigoto ga aru node, sukkiri shitai desu.|Samping juga pendekkan. Karena ada pekerjaan, saya ingin terlihat rapi.
   美容師|分かりました。では始めます。|wakarimashita. dewa hajimemasu.|Baik. Kalau begitu saya mulai.
   """.trimIndent(),
   """
   今日は美容院で髪を切りました。前と横を短くしました。|kyou wa biyouin de kami wo kirimashita. mae to yoko wo mijikaku shimashita.|Hari ini saya potong rambut di salon. Bagian depan dan samping dipendekkan.
   仕事の前に切りましたから、気分もすっきりしました。|shigoto no mae ni kirimashita kara, kibun mo sukkiri shimashita.|Karena dipotong sebelum bekerja, perasaan saya juga jadi segar.
   料金は2,000円でした。|ryoukin wa ni-sen en deshita.|Biayanya 2.000 yen.
   """.trimIndent(),
   """
   美容師|長さはこれぐらいでいいですか。|nagasa wa kore gurai de ii desu ka.|Panjangnya segini cukup?
   私|はい、ちょうどいいです。|hai, choudo ii desu.|Ya, pas.
   美容師|では、洗いますね。|dewa, araimasu ne.|Kalau begitu, saya cuci ya.
   """.trimIndent()),
  LessonScript(33,
   """
   佐藤|新しい道具を買いたいです。どちらがいいですか。|atarashii dougu wo kaitai desu. dochira ga ii desu ka.|Saya ingin membeli alat baru. Yang mana yang lebih baik?
   田中|こちらのほうが軽くて使いやすいです。|kochira no hou ga karukute tsukaiyasui desu.|Yang ini lebih ringan dan mudah digunakan.
   佐藤|値段はどうですか。|nedan wa dou desu ka.|Harganya bagaimana?
   田中|少し高いですが、長く使えます。安いほうはすぐ壊れました。|sukoshi takai desu ga, nagaku tsukaemasu. yasui hou wa sugu kowaremashita.|Agak mahal, tapi bisa dipakai lama. Yang murah cepat rusak.
   佐藤|じゃあ、軽いほうにします。|jaa, karui hou ni shimasu.|Kalau begitu, saya pilih yang ringan.
   """.trimIndent(),
   """
   道具を買うときは、値段だけではなく、重さと使いやすさを比べます。|dougu wo kau toki wa, nedan dake dewa naku, omosa to tsukaiyasusa wo kurabemasu.|Saat membeli alat, yang dibandingkan bukan hanya harga, tapi juga berat dan kemudahan pemakaian.
   安い道具はすぐ壊れることがあります。高い道具は長く使えます。|yasui dougu wa sugu kowareru koto ga arimasu. takai dougu wa nagaku tsukaemasu.|Alat murah kadang cepat rusak. Alat mahal bisa dipakai lama.
   仕事で毎日使うものは、いいものを選んだほうがいいです。|shigoto de mainichi tsukau mono wa, ii mono wo eranda hou ga ii desu.|Untuk barang yang dipakai bekerja setiap hari, sebaiknya pilih yang bagus.
   """.trimIndent(),
   """
   店員|この二つは同じ値段です。|kono futatsu wa onaji nedan desu.|Dua barang ini harganya sama.
   私|どちらが軽いですか。|dochira ga karui desu ka.|Yang mana yang lebih ringan?
   店員|青いほうが軽いです。|aoi hou ga karui desu.|Yang biru lebih ringan.
   """.trimIndent()),
  LessonScript(34,
   """
   佐藤|今週の土曜日、町で祭りがありますよ。|konshuu no doyoubi, machi de matsuri ga arimasu yo.|Sabtu minggu ini ada festival di kota.
   田中|何時からですか。|nan-ji kara desu ka.|Mulai jam berapa?
   佐藤|夕方6時からです。踊りと花火があります。|yuugata roku-ji kara desu. odori to hanabi ga arimasu.|Mulai jam 6 sore. Ada tarian dan kembang api.
   田中|一緒に行ってもいいですか。|issho ni itte mo ii desu ka.|Boleh saya ikut pergi?
   佐藤|もちろんです。駅で会いましょう。|mochiron desu. eki de aimashou.|Tentu saja. Ayo bertemu di stasiun.
   """.trimIndent(),
   """
   今週の土曜日、町で夏祭りがあります。夕方6時から始まります。|konshuu no doyoubi, machi de natsumatsuri ga arimasu. yuugata roku-ji kara hajimarimasu.|Sabtu minggu ini ada festival musim panas di kota. Mulai jam 6 sore.
   祭りでは踊りが見られます。店もたくさん出ます。|matsuri dewa odori ga miraremasu. mise mo takusan demasu.|Di festival bisa melihat tarian. Banyak juga stan makanan.
   最後に花火が上がります。とても楽しみです。|saigo ni hanabi ga agarimasu. totemo tanoshimi desu.|Terakhir ada kembang api. Saya sangat menantikannya.
   """.trimIndent(),
   """
   アナウンス|祭りの日は、駅前が混みます。バスをご利用ください。|matsuri no hi wa, ekimae ga komimasu. basu wo goriyou kudasai.|Pada hari festival, area depan stasiun akan ramai. Silakan gunakan bus.
   アナウンス|花火は8時からです。|hanabi wa hachi-ji kara desu.|Kembang api mulai jam 8 malam.
   """.trimIndent()),
  LessonScript(35,
   """
   田中|上司、昨日の作業が終わりました。報告します。|joushi, kinou no sagyou ga owarimashita. houkoku shimasu.|Pak, pekerjaan kemarin sudah selesai. Saya laporkan.
   上司|ご苦労様。問題はありましたか。|gokurousama. mondai wa arimashita ka.|Terima kasih atas kerja kerasnya. Ada masalah?
   田中|部品が三つ足りませんでした。今日届くそうです。|buhin ga mittsu tarimasen deshita. kyou todoku sou desu.|Komponennya kurang tiga. Katanya tiba hari ini.
   上司|分かりました。届いたらすぐ作業してください。|wakarimashita. todoitara sugu sagyou shite kudasai.|Baik. Kalau sudah tiba, segera kerjakan.
   田中|はい、分かりました。|hai, wakarimashita.|Baik, saya mengerti.
   """.trimIndent(),
   """
   報告をするときは、まず終わったことを伝えます。次に問題があれば伝えます。|houkoku wo suru toki wa, mazu owatta koto wo tsutaemasu. tsugi ni mondai ga areba tsutaemasu.|Saat melapor, pertama sampaikan bahwa pekerjaan selesai. Berikutnya sampaikan jika ada masalah.
   「部品が三つ足りません」のように、数を正確に言うことが大切です。|buhin ga mittsu tarimasen no you ni, kazu wo seikaku ni iu koto ga taisetsu desu.|Menyampaikan jumlah dengan tepat, seperti "komponennya kurang tiga", itu penting.
   最後に次の作業を確認します。|saigo ni tsugi no sagyou wo kakunin shimasu.|Terakhir, konfirmasi pekerjaan berikutnya.
   """.trimIndent(),
   """
   上司|今日の進み具合はどうですか。|kyou no susumiguai wa dou desu ka.|Kemajuan hari ini bagaimana?
   私|予定の8割が終わりました。|yotei no hachiwari ga owarimashita.|Sudah selesai 80 persen dari rencana.
   上司|分かりました。無理せず続けてください。|wakarimashita. muri sezu tsuzukete kudasai.|Baik. Lanjutkan tanpa memaksakan diri.
   """.trimIndent(),
   """
   私|報告します。午前の点検は全部終わりました。|houkoku shimasu. gozen no tenken wa zenbu owarimashita.|Saya melapor. Pemeriksaan pagi sudah selesai semua.
   上司|異常はありましたか。|ijou wa arimashita ka.|Ada keanehan?
   私|2番の機械から小さい音がします。|ni-ban no kikai kara chiisai oto ga shimasu.|Mesin nomor 2 mengeluarkan bunyi kecil.
   上司|分かりました。午後にもう一度確認しましょう。|wakarimashita. gogo ni mou ichido kakunin shimashou.|Baik. Sore nanti kita periksa sekali lagi.
   """.trimIndent()),
  LessonScript(36,
   """
   田中|すみません、来週の金曜日に休みを取りたいです。|sumimasen, raishuu no kin'youbi ni yasumi wo toritai desu.|Permisi, saya ingin mengambil libur hari Jumat minggu depan.
   上司|理由は何ですか。|riyuu wa nan desu ka.|Alasannya apa?
   田中|市役所へ行かなければなりません。|shiyakusho e ikanakereba narimasen.|Saya harus pergi ke balai kota.
   上司|分かりました。有給の申請書を出してください。|wakarimashita. yuukyuu no shinseisho wo dashite kudasai.|Baik. Tolong serahkan formulir pengajuan cuti berbayar.
   田中|ありがとうございます。今日出します。|arigatou gozaimasu. kyou dashimasu.|Terima kasih. Saya serahkan hari ini.
   """.trimIndent(),
   """
   休みを取りたいときは、早めに上司に伝えます。理由も簡単に説明します。|yasumi wo toritai toki wa, hayame ni joushi ni tsutaemasu. riyuu mo kantan ni setsumei shimasu.|Saat ingin mengambil libur, sampaikan kepada atasan lebih awal. Jelaskan juga alasannya secara singkat.
   有給休暇には申請書が必要です。前の日までに提出します。|yuukyuu kyuuka ni wa shinseisho ga hitsuyou desu. mae no hi made ni teishutsu shimasu.|Untuk cuti berbayar diperlukan formulir pengajuan. Serahkan sebelum hari H.
   代わりの人に仕事を伝えておくと安心です。|kawari no hito ni shigoto wo tsutaete oku to anshin desu.|Menyampaikan pekerjaan kepada pengganti akan membuat tenang.
   """.trimIndent(),
   """
   上司|金曜日の休み、確認しました。|kin'youbi no yasumi, kakunin shimashita.|Libur hari Jumat sudah saya konfirmasi.
   私|ありがとうございます。木曜日までに作業を終わらせます。|arigatou gozaimasu. mokuyoubi made ni sagyou wo owarasemasu.|Terima kasih. Pekerjaan akan saya selesaikan sampai hari Kamis.
   上司|お願いします。|onegai shimasu.|Tolong ya.
   """.trimIndent(),
   """
   私|すみません、明日の午後、早退してもいいですか。|sumimasen, ashita no gogo, soutai shite mo ii desu ka.|Permisi, besok sore bolehkah saya pulang lebih awal?
   上司|どうしましたか。|dou shimashita ka.|Ada apa?
   私|病院へ行かなければなりません。|byouin e ikanakereba narimasen.|Saya harus pergi ke rumah sakit.
   上司|分かりました。体に気をつけてください。|wakarimashita. karada ni ki wo tsukete kudasai.|Baik. Jaga kesehatanmu ya.
   """.trimIndent()),
  LessonScript(37,
   """
   上司|作業の前に、安全の確認をします。|sagyou no mae ni, anzen no kakunin wo shimasu.|Sebelum bekerja, kita periksa keselamatan.
   上司|ヘルメットと手袋を必ず着けてください。|herumetto to tebukuro wo kanarazu tsukete kudasai.|Wajib pakai helm dan sarung tangan.
   田中|この場所は立入禁止ですか。|kono basho wa tachiiri kinshi desu ka.|Apakah tempat ini dilarang masuk?
   上司|はい、危ないですから入らないでください。|hai, abunai desu kara hairanaide kudasai.|Ya, berbahaya, jadi jangan masuk.
   田中|分かりました。注意します。|wakarimashita. chuui shimasu.|Baik. Saya akan berhati-hati.
   """.trimIndent(),
   """
   工場には安全のルールがあります。ヘルメットと手袋を必ず着けます。|koujou ni wa anzen no ruuru ga arimasu. herumetto to tebukuro wo kanarazu tsukemasu.|Pabrik memiliki aturan keselamatan. Helm dan sarung tangan wajib dipakai.
   「立入禁止」の標識がある場所には入りません。危ないと思ったら、すぐ上司に言います。|tachiiri kinshi no hyoushiki ga aru basho ni wa hairimasen. abunai to omottara, sugu joushi ni iimasu.|Tempat yang ada tanda "dilarang masuk" tidak boleh dimasuki. Jika merasa berbahaya, segera beritahu atasan.
   安全は仕事の基本です。|anzen wa shigoto no kihon desu.|Keselamatan adalah dasar pekerjaan.
   """.trimIndent(),
   """
   先輩|そこの床は濡れています。気をつけてください。|soko no yuka wa nurete imasu. ki wo tsukete kudasai.|Lantai di sana basah. Hati-hati ya.
   私|ありがとうございます。ゆっくり歩きます。|arigatou gozaimasu. yukkuri arukimasu.|Terima kasih. Saya akan berjalan pelan.
   先輩|滑ると危ないですからね。|suberu to abunai desu kara ne.|Kalau terpeleset berbahaya, kan.
   """.trimIndent(),
   """
   上司|今日は避難訓練があります。|kyou wa hinan kunren ga arimasu.|Hari ini ada latihan evakuasi.
   上司|ベルが鳴ったら、非常口から外へ出てください。|beru ga nattara, hijouguchi kara soto e dete kudasai.|Kalau bel berbunyi, keluarlah lewat pintu darurat.
   私|走ってもいいですか。|hashitte mo ii desu ka.|Bolehkah berlari?
   上司|走らないでください。押さないで、落ち着いてください。|hashiranaide kudasai. osanaide, ochitsuite kudasai.|Jangan berlari. Jangan mendorong, tetaplah tenang.
   私|分かりました。|wakarimashita.|Baik, saya mengerti.
   """.trimIndent()),
  LessonScript(38,
   """
   先輩|この機械の使い方は知っていますか。|kono kikai no tsukaikata wa shitte imasu ka.|Kamu tahu cara memakai mesin ini?
   田中|まだです。教えてください。|mada desu. oshiete kudasai.|Belum. Tolong ajari saya.
   先輩|まず、このレバーを下ろします。次にボタンを押します。|mazu, kono rebaa wo oroshimasu. tsugi ni botan wo oshimasu.|Pertama, turunkan tuas ini. Berikutnya tekan tombolnya.
   田中|止めるときはどうしますか。|tomeru toki wa dou shimasu ka.|Saat menghentikan bagaimana?
   先輩|赤いボタンを押してください。終わったら掃除もします。|akai botan wo oshite kudasai. owattara souji mo shimasu.|Tekan tombol merah. Setelah selesai, bersihkan juga.
   """.trimIndent(),
   """
   機械を使う前に、説明書を読みます。分からないボタンは押さないでください。|kikai wo tsukau mae ni, setsumeisho wo yomimasu. wakaranai botan wa osanaide kudasai.|Sebelum memakai mesin, bacalah buku panduannya. Tombol yang tidak dimengerti jangan ditekan.
   作業の後は機械を掃除します。油を差すことも忘れません。|sagyou no ato wa kikai wo souji shimasu. abura wo sasu koto mo wasuremasen.|Setelah bekerja, mesin dibersihkan. Jangan lupa juga memberi oli.
   道具は決められた場所に戻します。|dougu wa kimerareta basho ni modoshimasu.|Alat dikembalikan ke tempat yang ditentukan.
   """.trimIndent(),
   """
   先輩|ドライバーを取ってください。|doraibaa wo totte kudasai.|Tolong ambilkan obeng.
   私|このドライバーですか。|kono doraibaa desu ka.|Obeng yang ini?
   先輩|そうです。ありがとう。|sou desu. arigatou.|Betul. Terima kasih.
   """.trimIndent(),
   """
   上司|機械から変な音がしたら、すぐ止めてください。|kikai kara hen na oto ga shitara, sugu tomete kudasai.|Kalau mesin mengeluarkan bunyi aneh, segera hentikan.
   私|止めたあとはどうしますか。|tometa ato wa dou shimasu ka.|Setelah dihentikan, bagaimana?
   上司|私を呼んでください。自分で直そうとしないでください。|watashi wo yonde kudasai. jibun de naosou to shinaide kudasai.|Panggil saya. Jangan mencoba memperbaikinya sendiri.
   私|分かりました。|wakarimashita.|Baik, saya mengerti.
   """.trimIndent()),
  LessonScript(39,
   """
   田中|すみません、来週のシフトを教えてください。|sumimasen, raishuu no shifuto wo oshiete kudasai.|Permisi, tolong beritahu shift minggu depan.
   上司|来週は夜勤です。夜8時から朝5時までです。|raishuu wa yakin desu. yoru hachi-ji kara asa go-ji made desu.|Minggu depan shift malam. Dari jam 8 malam sampai jam 5 pagi.
   田中|休憩は何時ですか。|kyuukei wa nan-ji desu ka.|Istirahatnya jam berapa?
   上司|12時から1時間です。シフト表は掲示板にあります。|juu-ni-ji kara ichi-jikan desu. shifutohyou wa keijiban ni arimasu.|Dari jam 12 selama 1 jam. Tabel shift ada di papan pengumuman.
   田中|ありがとうございます。確認します。|arigatou gozaimasu. kakunin shimasu.|Terima kasih. Akan saya periksa.
   """.trimIndent(),
   """
   シフト表は掲示板にあります。来週は夜勤の週です。|shifutohyou wa keijiban ni arimasu. raishuu wa yakin no shuu desu.|Tabel shift ada di papan pengumuman. Minggu depan adalah minggu shift malam.
   夜勤は夜8時から朝5時までです。休憩は12時から1時間です。|yakin wa yoru hachi-ji kara asa go-ji made desu. kyuukei wa juu-ni-ji kara ichi-jikan desu.|Shift malam dari jam 8 malam sampai jam 5 pagi. Istirahat dari jam 12 selama 1 jam.
   変更があるときは、早めに連絡が来ます。|henkou ga aru toki wa, hayame ni renraku ga kimasu.|Jika ada perubahan, akan ada pemberitahuan lebih awal.
   """.trimIndent(),
   """
   同僚|金曜日のシフトを代わってもらえませんか。|kin'youbi no shifuto wo kawatte moraemasen ka.|Bisakah kamu menggantikan shift saya hari Jumat?
   私|金曜日は大丈夫です。でも上司に確認してください。|kin'youbi wa daijoubu desu. demo joushi ni kakunin shite kudasai.|Hari Jumat saya bisa. Tapi tolong konfirmasi ke atasan.
   同僚|分かりました。ありがとう。|wakarimashita. arigatou.|Baik. Terima kasih.
   """.trimIndent(),
   """
   上司|来月のシフト希望があれば、20日までに出してください。|raigetsu no shifuto kibou ga areba, hatsuka made ni dashite kudasai.|Jika ada permintaan shift bulan depan, serahkan sebelum tanggal 20.
   私|夜勤は希望できますか。|yakin wa kibou dekimasu ka.|Apakah shift malam bisa diminta?
   上司|できます。用紙に書いてください。|dekimasu. youshi ni kaite kudasai.|Bisa. Tulis di formulirnya.
   私|分かりました。|wakarimashita.|Baik, saya mengerti.
   """.trimIndent()),
  LessonScript(40,
   """
   上司|会議を始めます。今日の議題は来月の予定です。|kaigi wo hajimemasu. kyou no gidai wa raigetsu no yotei desu.|Rapat dimulai. Agenda hari ini adalah rencana bulan depan.
   上司|来月は注文が多いです。残業があるかもしれません。|raigetsu wa chuumon ga ooi desu. zangyou ga aru kamoshiremasen.|Bulan depan pesanan banyak. Mungkin ada lembur.
   田中|残業はどのくらいですか。|zangyou wa dono kurai desu ka.|Lemburnya seberapa banyak?
   上司|一日2時間ぐらいです。詳しくは金曜日に伝えます。|ichi-nichi ni-jikan gurai desu. kuwashiku wa kin'youbi ni tsutaemasu.|Sekitar 2 jam sehari. Detailnya saya sampaikan hari Jumat.
   田中|分かりました。|wakarimashita.|Baik, saya mengerti.
   """.trimIndent(),
   """
   会議では来月の予定が決まりました。注文が多いので、残業があります。|kaigi dewa raigetsu no yotei ga kimarimashita. chuumon ga ooi node, zangyou ga arimasu.|Dalam rapat, rencana bulan depan sudah diputuskan. Karena pesanan banyak, akan ada lembur.
   残業は一日2時間ぐらいです。詳しいことは金曜日に分かります。|zangyou wa ichi-nichi ni-jikan gurai desu. kuwashii koto wa kin'youbi ni wakarimasu.|Lembur sekitar 2 jam sehari. Detailnya akan diketahui hari Jumat.
   質問があれば、会議のときに聞いてください。|shitsumon ga areba, kaigi no toki ni kiite kudasai.|Jika ada pertanyaan, tanyakan saat rapat.
   """.trimIndent(),
   """
   上司|指示が分からなかったら、その場で聞いてください。|shiji ga wakaranakattara, sono ba de kiite kudasai.|Kalau instruksinya tidak dimengerti, tanyakan saat itu juga.
   私|はい、その場で確認します。|hai, sono ba de kakunin shimasu.|Baik, akan saya konfirmasi saat itu juga.
   上司|後で困るより、そのほうがいいです。|ato de komaru yori, sono hou ga ii desu.|Itu lebih baik daripada kesulitan belakangan.
   """.trimIndent(),
   """
   上司|今日の指示です。午前は梱包、午後は検品をしてください。|kyou no shiji desu. gozen wa konpou, gogo wa kenpin wo shite kudasai.|Ini instruksi hari ini. Pagi lakukan pengepakan, sore lakukan pemeriksaan barang.
   私|検品はどのラインですか。|kenpin wa dono rain desu ka.|Pemeriksaan di lini yang mana?
   上司|Bラインです。間違えないでください。|B rain desu. machigaenaide kudasai.|Lini B. Jangan sampai salah.
   私|分かりました。Bラインですね。|wakarimashita. B rain desu ne.|Baik. Lini B ya.
   """.trimIndent()),
  LessonScript(41,
   """
   旅行者|すみません、この電車は東京へ行きますか。|sumimasen, kono densha wa toukyou e ikimasu ka.|Permisi, apakah kereta ini pergi ke Tokyo?
   駅員|いいえ、これは反対方向です。東京行きは向かいの2番線です。|iie, kore wa hantai houkou desu. toukyou iki wa mukai no ni-bansen desu.|Tidak, ini arah sebaliknya. Yang ke Tokyo di jalur 2 di seberang.
   旅行者|発車は何時ですか。|hassha wa nan-ji desu ka.|Berangkatnya jam berapa?
   駅員|あと5分で発車します。急いでください。|ato go-fun de hassha shimasu. isoide kudasai.|Berangkat 5 menit lagi. Tolong cepat.
   旅行者|ありがとうございます。|arigatou gozaimasu.|Terima kasih.
   """.trimIndent(),
   """
   駅の案内表示の見方。行き先と発車時刻が表示されます。|eki no annai hyouji no mikata. ikisaki to hassha jikoku ga hyouji saremasu.|Cara membaca papan informasi stasiun. Tujuan dan jam keberangkatan ditampilkan.
   遅れている電車には「遅れ」と表示されます。分からないときは駅員に聞いてください。|okurete iru densha ni wa okure to hyouji saremasu. wakaranai toki wa ekiin ni kiite kudasai.|Kereta yang terlambat ditandai "terlambat". Jika tidak mengerti, tanyakan kepada petugas stasiun.
   ホームの番号も確認しましょう。|hoomu no bangou mo kakunin shimashou.|Periksa juga nomor peronnya.
   """.trimIndent(),
   """
   アナウンス|電車が遅れています。お詫びいたします。|densha ga okurete imasu. owabi itashimasu.|Kereta mengalami keterlambatan. Kami mohon maaf.
   アナウンス|次の電車は10分後に到着します。|tsugi no densha wa juppun go ni touchaku shimasu.|Kereta berikutnya tiba 10 menit lagi.
   """.trimIndent()),
  LessonScript(42,
   """
   職員|この申込書に記入してください。|kono moushikomisho ni kinyuu shite kudasai.|Tolong isi formulir pendaftaran ini.
   田中|名前はローマ字で書きますか。|namae wa roomaji de kakimasu ka.|Namanya ditulis dengan huruf latin?
   職員|はい、パスポートと同じように書いてください。|hai, pasupooto to onaji you ni kaite kudasai.|Ya, tulislah sama seperti di paspor.
   田中|生年月日はここですね。|seinengappi wa koko desu ne.|Tanggal lahir di sini ya.
   職員|そうです。書き終わったら、窓口に出してください。|sou desu. kakiowattara, madoguchi ni dashite kudasai.|Betul. Kalau sudah selesai ditulis, serahkan ke loket.
   """.trimIndent(),
   """
   申込書には名前、住所、生年月日を書きます。名前はパスポートと同じローマ字です。|moushikomisho ni wa namae, juusho, seinengappi wo kakimasu. namae wa pasupooto to onaji roomaji desu.|Di formulir pendaftaran ditulis nama, alamat, dan tanggal lahir. Nama ditulis dengan huruf latin sama seperti paspor.
   間違えたら、二重線を引いて書き直します。|machigaetara, nijuusen wo hiite kakinaoshimasu.|Jika salah, coret dengan dua garis dan tulis ulang.
   分からない欄は空けて、職員に聞いてください。|wakaranai ran wa akete, shokuin ni kiite kudasai.|Kolom yang tidak dimengerti kosongkan, lalu tanyakan kepada petugas.
   """.trimIndent(),
   """
   職員|電話番号の欄が空いています。|denwa bangou no ran ga aite imasu.|Kolom nomor telepon masih kosong.
   私|すみません、今書きます。|sumimasen, ima kakimasu.|Maaf, saya tulis sekarang.
   職員|書き終わったら、印鑑を押してください。|kakiowattara, inkan wo oshite kudasai.|Kalau sudah selesai, tolong bubuhkan stempel.
   """.trimIndent()),
  LessonScript(43,
   """
   管理人|大切なお知らせがあります。来週、水道の点検があります。|taisetsu na oshirase ga arimasu. raishuu, suidou no tenken ga arimasu.|Ada pemberitahuan penting. Minggu depan ada pemeriksaan saluran air.
   田中|何時から何時までですか。|nan-ji kara nan-ji made desu ka.|Dari jam berapa sampai jam berapa?
   管理人|午前9時から12時までです。その間、水が使えません。|gozen ku-ji kara juu-ni-ji made desu. sono aida, mizu ga tsukaemasen.|Dari jam 9 pagi sampai jam 12. Selama itu air tidak bisa dipakai.
   田中|分かりました。前の日に水を用意します。|wakarimashita. mae no hi ni mizu wo youi shimasu.|Baik. Sehari sebelumnya saya siapkan air.
   管理人|よろしくお願いします。|yoroshiku onegai shimasu.|Mohon kerjasamanya.
   """.trimIndent(),
   """
   お知らせ：来週の火曜日、水道の点検があります。午前9時から12時まで、水が使えません。|oshirase: raishuu no kayoubi, suidou no tenken ga arimasu. gozen ku-ji kara juu-ni-ji made, mizu ga tsukaemasen.|Pemberitahuan: Selasa minggu depan ada pemeriksaan saluran air. Dari jam 9 sampai 12, air tidak bisa dipakai.
   前の日までに、水を用意してください。ご協力をお願いします。|mae no hi made ni, mizu wo youi shite kudasai. gokyouryoku wo onegai shimasu.|Siapkanlah air sebelum hari tersebut. Terima kasih atas kerjasamanya.
   質問は管理人までお願いします。|shitsumon wa kanrinin made onegai shimasu.|Pertanyaan silakan ke pengelola.
   """.trimIndent(),
   """
   アナウンス|明日の朝、ガス点検があります。|ashita no asa, gasu tenken ga arimasu.|Besok pagi ada pemeriksaan gas.
   アナウンス|10時までに家にいてください。|juu-ji made ni ie ni ite kudasai.|Mohon berada di rumah sebelum jam 10.
   """.trimIndent()),
  LessonScript(44,
   """
   店員|いらっしゃいませ。|irasshaimase.|Selamat datang.
   田中|洗剤とトイレットペーパーを探しています。|senzai to toiretto peepaa wo sagashite imasu.|Saya mencari deterjen dan tisu toilet.
   店員|洗剤は3番の棚、ペーパーは隣です。|senzai wa san-ban no tana, peepaa wa tonari desu.|Deterjen di rak nomor 3, tisunya di sebelahnya.
   田中|今日は特売日ですか。|kyou wa tokubai bi desu ka.|Apakah hari ini hari obral?
   店員|はい、ペーパーは2割引きです。|hai, peepaa wa ni-wari biki desu.|Ya, tisunya diskon 20 persen.
   """.trimIndent(),
   """
   今日は日用品を買いました。洗剤、石鹸、トイレットペーパーです。|kyou wa nichiyouhin wo kaimashita. senzai, sekken, toiretto peepaa desu.|Hari ini saya membeli kebutuhan harian: deterjen, sabun, dan tisu toilet.
   特売の日だったので、安く買えました。全部で1,500円でした。|tokubai no hi datta node, yasuku kaemashita. zenbu de sen go-hyaku en deshita.|Karena hari obral, saya bisa membeli dengan murah. Totalnya 1.500 yen.
   重いものは週末に買うことにします。|omoi mono wa shuumatsu ni kau koto ni shimasu.|Barang yang berat akan saya beli di akhir pekan.
   """.trimIndent(),
   """
   店員|袋は有料ですが、いりますか。|fukuro wa yuuryou desu ga, irimasu ka.|Kantongnya berbayar, apakah perlu?
   私|はい、一枚ください。|hai, ichi-mai kudasai.|Ya, minta satu.
   店員|3円です。ありがとうございます。|san en desu. arigatou gozaimasu.|3 yen. Terima kasih.
   """.trimIndent()),
  LessonScript(45,
   """
   大家|部屋のことで何かありますか。|heya no koto de nanika arimasu ka.|Ada apa soal kamar?
   田中|すみません、お湯が出ません。|sumimasen, oyu ga demasen.|Maaf, air panasnya tidak keluar.
   大家|いつからですか。|itsu kara desu ka.|Sejak kapan?
   田中|昨日の夜からです。見てもらえますか。|kinou no yoru kara desu. mite moraemasu ka.|Sejak tadi malam. Bisakah diperiksa?
   大家|分かりました。明日の午前中に修理の人を呼びます。|wakarimashita. ashita no gozenchuu ni shuuri no hito wo yobimasu.|Baik. Besok pagi saya panggil tukang perbaikan.
   """.trimIndent(),
   """
   部屋のお湯が出なくなりました。大家さんに連絡しました。|heya no oyu ga denaku narimashita. ooyasan ni renraku shimashita.|Air panas di kamar tidak keluar lagi. Saya menghubungi pemilik rumah.
   大家さんは明日の午前中に修理の人を呼ぶと言いました。|ooyasan wa ashita no gozenchuu ni shuuri no hito wo yobu to iimashita.|Pemilik rumah bilang akan memanggil tukang perbaikan besok pagi.
   修理の間、友達の部屋でシャワーを借ります。|shuuri no aida, tomodachi no heya de shawaa wo karimasu.|Selama perbaikan, saya menumpang mandi di kamar teman.
   """.trimIndent(),
   """
   修理の人|お湯の機械を確認しました。部品を替えます。|oyu no kikai wo kakunin shimashita. buhin wo kaemasu.|Mesin pemanas air sudah saya periksa. Komponennya akan saya ganti.
   私|どのくらいかかりますか。|dono kurai kakarimasu ka.|Butuh waktu berapa lama?
   修理の人|30分ぐらいで終わります。|sanjuppun gurai de owarimasu.|Selesai dalam waktu sekitar 30 menit.
   """.trimIndent()),
  LessonScript(46,
   """
   医者|今日はどうしましたか。|kyou wa dou shimashita ka.|Hari ini Anda kenapa?
   田中|腰が痛いです。重い物を持ったあとからです。|koshi ga itai desu. omoi mono wo motta ato kara desu.|Pinggang saya sakit. Sejak setelah mengangkat barang berat.
   医者|いつから痛いですか。|itsu kara itai desu ka.|Sejak kapan sakitnya?
   田中|三日前からです。|mikka mae kara desu.|Sejak tiga hari yang lalu.
   医者|レントゲンを撮りましょう。無理をしないでください。|rentogen wo torimashou. muri wo shinaide kudasai.|Ayo kita rontgen. Jangan memaksakan diri.
   """.trimIndent(),
   """
   腰が痛いので、大きな病院へ行きました。受付で紹介状を見せました。|koshi ga itai node, ookina byouin e ikimashita. uketsuke de shoukaijou wo misemashita.|Karena pinggang sakit, saya pergi ke rumah sakit besar. Di resepsionis saya menunjukkan surat rujukan.
   レントゲンを撮って、先生の話を聞きました。骨は大丈夫でした。|rentogen wo totte, sensei no hanashi wo kikimashita. hone wa daijoubu deshita.|Saya dirontgen dan mendengarkan penjelasan dokter. Tulangnya tidak apa-apa.
   一週間、重い物を持たないでくださいと言われました。|isshuukan, omoi mono wo motanaide kudasai to iwaremashita.|Saya dibilang jangan mengangkat barang berat selama seminggu.
   """.trimIndent(),
   """
   看護師|今日は注射をします。少し痛いですよ。|kyou wa chuusha wo shimasu. sukoshi itai desu yo.|Hari ini akan disuntik. Agak sakit ya.
   私|分かりました。お願いします。|wakarimashita. onegai shimasu.|Baik. Silakan.
   看護師|終わりました。今日はお風呂に入らないでください。|owarimashita. kyou wa ofuro ni hairanaide kudasai.|Sudah selesai. Hari ini jangan mandi berendam.
   """.trimIndent()),
  LessonScript(47,
   """
   佐藤|田中さんは最近、野菜を食べていますか。|tanaka-san wa saikin, yasai wo tabete imasu ka.|Akhir-akhir ini Tanaka makan sayur?
   田中|ええ、毎食サラダを食べるようにしています。|ee, maishoku sarada wo taberu you ni shite imasu.|Ya, saya usahakan makan salad setiap kali makan.
   佐藤|どうしてですか。|doushite desu ka.|Kenapa?
   田中|健康のために、油の多い物は減らしました。|kenkou no tame ni, abura no ooi mono wa herashimashita.|Demi kesehatan, makanan berlemak saya kurangi.
   佐藤|いい習慣ですね。私も見習います。|ii shuukan desu ne. watashi mo minaraimasu.|Kebiasaan yang baik. Saya juga akan menirunya.
   """.trimIndent(),
   """
   健康のために、食事に気をつけています。野菜を多く食べて、油の多い物は減らします。|kenkou no tame ni, shokuji ni ki wo tsukete imasu. yasai wo ooku tabete, abura no ooi mono wa herashimasu.|Demi kesehatan, saya memperhatikan makanan. Saya banyak makan sayur dan mengurangi makanan berlemak.
   朝は必ず食べます。水も一日によく飲みます。|asa wa kanarazu tabemasu. mizu mo ichi-nichi ni yoku nomimasu.|Sarapan selalu saya makan. Air juga banyak saya minum dalam sehari.
   寝る前の食べ過ぎにも注意します。|neru mae no tabesugi ni mo chuui shimasu.|Saya juga berhati-hati agar tidak makan berlebihan sebelum tidur.
   """.trimIndent(),
   """
   先生|バランスのいい食事が大切です。|baransu no ii shokuji ga taisetsu desu.|Makanan dengan gizi seimbang itu penting.
   私|野菜と魚を中心に食べます。|yasai to sakana wo chuushin ni tabemasu.|Saya makan dengan berpusat pada sayur dan ikan.
   先生|いいですね。その調子で続けてください。|ii desu ne. sono choushi de tsuzukete kudasai.|Bagus. Lanjutkan seperti itu.
   """.trimIndent()),
  LessonScript(48,
   """
   佐藤|夏休みはどこへ行きますか。|natsuyasumi wa doko e ikimasu ka.|Liburan musim panas mau pergi ke mana?
   田中|京都へ行きたいです。お寺を見たいです。|kyouto e ikitai desu. otera wo mitai desu.|Saya ingin pergi ke Kyoto. Saya ingin melihat kuil.
   佐藤|ホテルは予約しましたか。|hoteru wa yoyaku shimashita ka.|Hotelnya sudah dipesan?
   田中|まだです。今週予約します。新幹線も調べなければなりません。|mada desu. konshuu yoyaku shimasu. shinkansen mo shirabenakereba narimasen.|Belum. Minggu ini saya pesan. Shinkansen juga harus saya cari tahu.
   佐藤|楽しい旅行になるといいですね。|tanoshii ryokou ni naru to ii desu ne.|Semoga jadi perjalanan yang menyenangkan.
   """.trimIndent(),
   """
   夏休みに京都へ旅行します。ホテルは駅の近くを予約しました。|natsuyasumi ni kyouto e ryokou shimasu. hoteru wa eki no chikaku wo yoyaku shimashita.|Liburan musim panas saya bepergian ke Kyoto. Hotel yang saya pesan di dekat stasiun.
   行きたい場所は三つあります。お寺と川と古い町並みです。|ikitai basho wa mittsu arimasu. otera to kawa to furui machinami desu.|Ada tiga tempat yang ingin saya kunjungi: kuil, sungai, dan kawasan kota tua.
   新幹線の切符は早めに買うと安いです。|shinkansen no kippu wa hayame ni kau to yasui desu.|Tiket shinkansen lebih murah kalau dibeli lebih awal.
   """.trimIndent(),
   """
   職員|京都行きの切符ですね。窓側がいいですか。|kyouto iki no kippu desu ne. madogawa ga ii desu ka.|Tiket tujuan Kyoto ya. Mau di sisi jendela?
   私|はい、窓側をお願いします。|hai, madogawa wo onegai shimasu.|Ya, minta sisi jendela.
   職員|10時発の指定席が取れました。|juu-ji hatsu no shiteiseki ga toremashita.|Kursi reservasi keberangkatan jam 10 sudah didapat.
   """.trimIndent()),
  LessonScript(49,
   """
   佐藤|台風が来るそうですよ。|taifuu ga kuru sou desu yo.|Katanya topan akan datang.
   田中|いつですか。|itsu desu ka.|Kapan?
   佐藤|明日の夜だそうです。電車が止まるかもしれません。|ashita no yoru da sou desu. densha ga tomaru kamoshiremasen.|Katanya besok malam. Kereta mungkin berhenti beroperasi.
   田中|今日のうちに買い物をしておきます。|kyou no uchi ni kaimono wo shite okimasu.|Saya akan berbelanja hari ini selagi bisa.
   佐藤|水と食料を用意してくださいね。|mizu to shokuryou wo youi shite kudasai ne.|Siapkan air dan makanan ya.
   """.trimIndent(),
   """
   明日の夜、台風が来ます。強い風と大雨に注意してください。|ashita no yoru, taifuu ga kimasu. tsuyoi kaze to ooame ni chuui shite kudasai.|Besok malam topan akan datang. Waspadalah terhadap angin kencang dan hujan lebat.
   電車が止まることがあります。早めに帰りましょう。|densha ga tomaru koto ga arimasu. hayame ni kaerimashou.|Kereta bisa berhenti beroperasi. Pulanglah lebih awal.
   水と食料と懐中電灯を用意してください。|mizu to shokuryou to kaichuu dentou wo youi shite kudasai.|Siapkan air, makanan, dan senter.
   """.trimIndent(),
   """
   アナウンス|台風のため、明日の電車は遅れる可能性があります。|taifuu no tame, ashita no densha wa okureru kanousei ga arimasu.|Karena topan, kereta besok kemungkinan terlambat.
   アナウンス|最新情報を確認してください。|saishin jouhou wo kakunin shite kudasai.|Tolong periksa informasi terbaru.
   """.trimIndent()),
  LessonScript(50,
   """
   隣の人|こんにちは。引っ越してきた田中さんですか。|konnichiwa. hikkoshite kita tanaka-san desu ka.|Halo. Apakah Anda Tanaka yang baru pindah?
   田中|はい、田中です。先週引っ越しました。|hai, tanaka desu. senshuu hikkoshimashita.|Ya, saya Tanaka. Saya pindah minggu lalu.
   隣の人|何か困ったことがあれば、声をかけてください。|nanika komatta koto ga areba, koe wo kakete kudasai.|Kalau ada kesulitan, silakan sapa saya.
   田中|ありがとうございます。ゴミの日を教えてください。|arigatou gozaimasu. gomi no hi wo oshiete kudasai.|Terima kasih. Tolong beritahu hari buang sampah.
   隣の人|燃えるゴミは火曜日と金曜日です。|moeru gomi wa kayoubi to kin'youbi desu.|Sampah yang bisa dibakar hari Selasa dan Jumat.
   """.trimIndent(),
   """
   先週、新しいアパートに引っ越しました。隣の人に挨拶しました。|senshuu, atarashii apaato ni hikkoshimashita. tonari no hito ni aisatsu shimashita.|Minggu lalu saya pindah ke apartemen baru. Saya menyapa tetangga sebelah.
   隣の人は親切で、ゴミの日を教えてくれました。|tonari no hito wa shinsetsu de, gomi no hi wo oshiete kuremashita.|Tetangga saya baik dan memberitahu hari buang sampah.
   夜は静かにして、迷惑をかけないようにします。|yoru wa shizuka ni shite, meiwaku wo kakenai you ni shimasu.|Malam hari saya menjaga ketenangan agar tidak mengganggu.
   """.trimIndent(),
   """
   隣の人|すみません、夜遅くに洗濯機の音が聞こえます。|sumimasen, yoru osoku ni sentakuki no oto ga kikoemasu.|Maaf, larut malam terdengar suara mesin cuci.
   私|すみません、気をつけます。|sumimasen, ki wo tsukemasu.|Maaf, saya akan berhati-hati.
   隣の人|ありがとうございます。|arigatou gozaimasu.|Terima kasih.
   """.trimIndent()),
  LessonScript(51,
   """
   佐藤|最近、仕事で疲れています。|saikin, shigoto de tsukarete imasu.|Akhir-akhir ini saya lelah karena pekerjaan.
   田中|無理しないほうがいいですよ。休みを取りませんか。|muri shinai hou ga ii desu yo. yasumi wo torimasen ka.|Sebaiknya jangan memaksakan diri. Bagaimana kalau mengambil libur?
   佐藤|そうしたいですが、忙しくて。|sou shitai desu ga, isogashikute.|Saya ingin begitu, tapi sibuk.
   田中|上司に相談してみたらどうですか。|joushi ni soudan shite mitara dou desu ka.|Bagaimana kalau berkonsultasi dengan atasan?
   佐藤|そうします。ありがとう。|sou shimasu. arigatou.|Saya akan begitu. Terima kasih.
   """.trimIndent(),
   """
   友達が疲れているときは、休むように勧めます。「無理しないほうがいいです」と言います。|tomodachi ga tsukarete iru toki wa, yasumu you ni susumemasu. muri shinai hou ga ii desu to iimasu.|Saat teman kelelahan, saya sarankan beristirahat. Saya katakan "sebaiknya jangan memaksakan diri".
   一人で悩まないで、上司や友達に相談することも大切です。|hitori de nayamanaide, joushi ya tomodachi ni soudan suru koto mo taisetsu desu.|Tidak merenung sendiri dan berkonsultasi dengan atasan atau teman juga penting.
   寝不足のときは、早く寝るように言います。|nebusoku no toki wa, hayaku neru you ni iimasu.|Saat kurang tidur, saya sarankan tidur lebih awal.
   """.trimIndent(),
   """
   同僚|腰が痛いんですが、どうしたらいいですか。|koshi ga itai n desu ga, dou shitara ii desu ka.|Pinggang saya sakit, sebaiknya bagaimana?
   私|重い物を持たないほうがいいです。病院へ行ってみたらどうですか。|omoi mono wo motanai hou ga ii desu. byouin e itte mitara dou desu ka.|Sebaiknya jangan mengangkat barang berat. Bagaimana kalau pergi ke rumah sakit?
   同僚|そうします。ありがとう。|sou shimasu. arigatou.|Saya akan begitu. Terima kasih.
   """.trimIndent()),
  LessonScript(52,
   """
   上司|田中さん、日本で働いて一年ですね。どうですか。|tanaka-san, nihon de hataraite ichi-nen desu ne. dou desu ka.|Tanaka, sudah setahun bekerja di Jepang ya. Bagaimana?
   田中|最初は言葉が分からなくて大変でした。|saisho wa kotoba ga wakaranakute taihen deshita.|Awalnya saya tidak mengerti bahasa, jadi berat.
   上司|今はどうですか。|ima wa dou desu ka.|Sekarang bagaimana?
   田中|今は作業も早くなりました。先輩にたくさん教えてもらいました。|ima wa sagyou mo hayaku narimashita. senpai ni takusan oshiete moraimashita.|Sekarang pekerjaan saya juga lebih cepat. Saya banyak diajari senior.
   上司|よく頑張りましたね。これからもよろしく。|yoku ganbarimashita ne. kore kara mo yoroshiku.|Kamu sudah berusaha dengan baik. Selanjutnya mohon kerjasamanya juga.
   """.trimIndent(),
   """
   日本で働いて一年が経ちました。最初は言葉も仕事も分かりませんでした。|nihon de hataraite ichi-nen ga tachimashita. saisho wa kotoba mo shigoto mo wakarimasen deshita.|Sudah setahun saya bekerja di Jepang. Awalnya bahasa maupun pekerjaan tidak saya mengerti.
   先輩が優しく教えてくれて、今は一人で作業できます。|senpai ga yasashiku oshiete kurete, ima wa hitori de sagyou dekimasu.|Senior mengajari dengan baik, dan sekarang saya bisa bekerja sendiri.
   経験を積んで、もっと上手になりたいです。|keiken wo tsunde, motto jouzu ni naritai desu.|Saya ingin menumpuk pengalaman dan menjadi lebih mahir.
   """.trimIndent(),
   """
   後輩|先輩、どうしたら作業が早くなりますか。|senpai, dou shitara sagyou ga hayaku narimasu ka.|Senior, bagaimana agar pekerjaan jadi lebih cepat?
   私|順番を決めて、道具を近くに置くといいですよ。|junban wo kimete, dougu wo chikaku ni oku to ii desu yo.|Tentukan urutannya, dan letakkan alat di dekatmu, itu bagus.
   後輩|ありがとうございます。やってみます。|arigatou gozaimasu. yatte mimasu.|Terima kasih. Akan saya coba.
   """.trimIndent(),
   """
   上司|来月から後輩の指導をお願いできますか。|raigetsu kara kouhai no shidou wo onegai dekimasu ka.|Mulai bulan depan, bisakah saya minta kamu membimbing junior?
   私|はい、頑張ります。分かりやすく教えます。|hai, ganbarimasu. wakariyasuku oshiemasu.|Baik, saya akan berusaha. Saya akan mengajari dengan cara yang mudah dipahami.
   上司|頼りにしています。|tanomi ni shite imasu.|Saya mengandalkanmu.
   """.trimIndent()),
  LessonScript(53,
   """
   佐藤|田中さん、次の目標は何ですか。|tanaka-san, tsugi no mokuhyou wa nan desu ka.|Tanaka, apa target berikutnya?
   田中|今年中にJLPTのN4に合格したいです。|konnen juu ni JLPT no N4 ni goukaku shitai desu.|Saya ingin lulus JLPT N4 tahun ini.
   佐藤|そのために何をしていますか。|sono tame ni nani wo shite imasu ka.|Untuk itu kamu melakukan apa?
   田中|毎日30分、漢字と文法を勉強しています。|mainichi sanjuppun, kanji to bunpou wo benkyou shite imasu.|Setiap hari 30 menit saya belajar kanji dan tata bahasa.
   佐藤|きっと合格できますよ。|kitto goukaku dekimasu yo.|Kamu pasti bisa lulus.
   """.trimIndent(),
   """
   私の次の目標はJLPT N4に合格することです。試験は12月です。|watashi no tsugi no mokuhyou wa JLPT N4 ni goukaku suru koto desu. shiken wa juu-ni-gatsu desu.|Target saya berikutnya adalah lulus JLPT N4. Ujiannya bulan Desember.
   毎日30分勉強します。週末は模擬試験をします。|mainichi sanjuppun benkyou shimasu. shuumatsu wa mogi shiken wo shimasu.|Setiap hari saya belajar 30 menit. Akhir pekan saya mengerjakan ujian simulasi.
   弱いところを繰り返し復習します。|yowai tokoro wo kurikaeshi fukushuu shimasu.|Bagian yang lemah saya ulangi dan pelajari lagi.
   """.trimIndent(),
   """
   先生|目標を決めたら、計画を立てましょう。|mokuhyou wo kimetara, keikaku wo tatemashou.|Kalau target sudah ditentukan, ayo buat rencana.
   私|はい、一週間の計画を作りました。|hai, isshuukan no keikaku wo tsukurimashita.|Baik, saya sudah membuat rencana satu minggu.
   先生|無理のない計画が一番です。|muri no nai keikaku ga ichiban desu.|Rencana yang tidak memaksakan adalah yang terbaik.
   """.trimIndent()),
  LessonScript(54,
   """
   お客さん|すみません、この商品は壊れています。|sumimasen, kono shouhin wa kowarete imasu.|Maaf, produk ini rusak.
   田中|申し訳ありません。すぐ確認します。|moushiwake arimasen. sugu kakunin shimasu.|Mohon maaf. Akan segera saya periksa.
   お客さん|交換できますか。|koukan dekimasu ka.|Bisakah ditukar?
   田中|はい、新しい物と交換します。レシートはありますか。|hai, atarashii mono to koukan shimasu. reshiito wa arimasu ka.|Ya, akan saya tukar dengan yang baru. Apakah ada struknya?
   お客さん|はい、これです。ありがとう。|hai, kore desu. arigatou.|Ya, ini. Terima kasih.
   """.trimIndent(),
   """
   お客さんから苦情があったときは、まず謝ります。次に状況を確認します。|okyakusan kara kujou ga atta toki wa, mazu ayamarimasu. tsugi ni joukyou wo kakunin shimasu.|Saat ada keluhan dari pelanggan, pertama mintalah maaf. Berikutnya periksa situasinya.
   交換できるかどうかを伝えます。自分で判断できないときは、上司を呼びます。|koukan dekiru ka dou ka wo tsutaemasu. jibun de handan dekinai toki wa, joushi wo yobimasu.|Sampaikan apakah bisa ditukar atau tidak. Saat tidak bisa memutuskan sendiri, panggil atasan.
   最後まで丁寧に対応することが大切です。|saigo made teinei ni taiou suru koto ga taisetsu desu.|Menangani dengan sopan sampai akhir itu penting.
   """.trimIndent(),
   """
   お客さん|注文した物と違います。|chuumon shita mono to chigaimasu.|Ini berbeda dengan yang saya pesan.
   私|申し訳ありません。すぐ正しい物をお持ちします。|moushiwake arimasen. sugu tadashii mono wo omochi shimasu.|Mohon maaf. Segera saya bawakan yang benar.
   お客さん|お願いします。|onegai shimasu.|Tolong ya.
   """.trimIndent(),
   """
   私|上司、お客さんから苦情がありました。|joushi, okyakusan kara kujou ga arimashita.|Pak, ada keluhan dari pelanggan.
   上司|どんな内容ですか。|donna naiyou desu ka.|Isinya seperti apa?
   私|商品が壊れていたそうです。交換で対応しました。|shouhin ga kowarete ita sou desu. koukan de taiou shimashita.|Katanya produknya rusak. Sudah saya tangani dengan penukaran.
   上司|分かりました。報告書に書いてください。|wakarimashita. houkokusho ni kaite kudasai.|Baik. Tolong tulis di laporan.
   """.trimIndent())
 )
}
