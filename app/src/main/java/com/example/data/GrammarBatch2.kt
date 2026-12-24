package com.example.data

/**
 * Batch 2 of 4 (Formulas #33–#64): Tenses, Moods, Passive, Modal/Obligation, Clauses, Comparisons & Word Formation.
 * Verified for Finnish grammatical accuracy and common learner mistakes.
 */
internal val grammarBatch2: List<GrammarFormula> = listOf(
    GrammarFormula(
        id = "preesens_tulevaisuus",
        level = "A1",
        category = "Động từ & Thì",
        titleVi = "33. Thì hiện tại & diễn đạt tương lai (Preesens)",
        rulePattern = "Tiếng Phần Lan KHÔNG có thì tương lai riêng: dùng Preesens + trạng từ thời gian (huomenna, ensi viikolla) hoặc động từ aikoa + infinitiivi",
        memoryTipVi = "Muốn nói 'Ngày mai tôi sẽ đi', chỉ cần nói 'Menen huomenna' hoặc 'Aion mennä huomenna'.",
        examples = listOf(
            "Matkustan huomenna Ouluun." to "Ngày mai tôi sẽ đi Oulu.",
            "Aion hakea uutta työtä ensi kuussa." to "Tôi dự định xin việc mới vào tháng tới."
        ),
        commonMistakeVi = "❌ Tulen menemään (dịch máy từ tiếng Anh 'will go', nghe rất cứng) → ✅ Menen huomenna / Aion mennä."
    ),
    GrammarFormula(
        id = "imperfekti_myonteinen",
        level = "A2",
        category = "Động từ & Thì",
        titleVi = "34. Thì quá khứ đơn khẳng định (Imperfekti: dấu hiệu -i- / -si-)",
        rulePattern = "Chèn -i- trước đuôi ngôi (puhun → puhuin, asun → asuin, menen → menin); nhóm 4 đổi thành -si- (haluta → halusin)",
        memoryTipVi = "Quy tắc vàng nguyên âm trước -i-: e/i biến mất (luin, menin), a hay đổi thành o (ostaa → ostin nhưng antaa → annoin / maksaa → maksoin).",
        examples = listOf(
            "Kävin eilen lääkärissä." to "Hôm qua tôi đã đi khám bác sĩ.",
            "Hän halusi jäädä kotiin." to "Cô ấy đã muốn ở nhà."
        ),
        commonMistakeVi = "❌ minä ostoin / minä haluin → ✅ minä ostin / minä halusin (ostaa→ostin, nhóm 4 luôn có -si-)."
    ),
    GrammarFormula(
        id = "imperfekti_kielteinen",
        level = "A2",
        category = "Động từ & Thì",
        titleVi = "35. Thì quá khứ đơn phủ định (ei + -nut/-nyt / -neet)",
        rulePattern = "Số ít: en/et/ei + phân từ -nut/-nyt | Số nhiều: emme/ette/eivät + phân từ -neet",
        memoryTipVi = "Không dùng imperfekti khẳng định sau 'ei'! Luôn dùng NUT-partisiippi: số ít -nut/-nyt (en nähnyt), số nhiều -neet (emme nähneet).",
        examples = listOf(
            "En ehtinyt bussiin aamulla." to "Sáng nay tôi đã không kịp bắt xe buýt.",
            "Emme tienneet sitä." to "Chúng tôi đã không biết điều đó."
        ),
        commonMistakeVi = "❌ En menin / Emme mennyt → ✅ En mennyt / Emme menneet (số nhiều phủ định dùng -neet!)."
    ),
    GrammarFormula(
        id = "perfekti",
        level = "A2",
        category = "Động từ & Thì",
        titleVi = "36. Thì hoàn thành (Perfekti: olla + -nut/-nyt/-neet)",
        rulePattern = "olen / olet / on + -nut/-nyt | olemme / olette / ovat + -neet (phủ định: en ole + -nut, emme ole + -neet)",
        memoryTipVi = "Dùng khi hành động đã xảy ra trong quá khứ nhưng còn liên quan hiện tại, chưa nêu rõ mốc quá khứ cụ thể, hoặc trải nghiệm ('đã từng').",
        examples = listOf(
            "Olen asunut Suomessa kolme vuotta." to "Tôi đã sống ở Phần Lan được ba năm.",
            "Oletko koskaan käynyt Lapissa?" to "Bạn đã từng đến Lapland chưa?"
        ),
        commonMistakeVi = "❌ Olen käynyt eilen kaupassa → ✅ Kävin eilen kaupassa (có mốc quá khứ đã kết thúc như 'eilen' phải dùng Imperfekti)."
    ),
    GrammarFormula(
        id = "pluskvamperfekti",
        level = "B1",
        category = "Động từ & Thì",
        titleVi = "37. Thì quá khứ hoàn thành (Pluskvamperfekti: olin + -nut/-neet)",
        rulePattern = "olin / olit / oli + -nut/-nyt | olimme / olitte / olivat + -neet",
        memoryTipVi = "Diễn tả hành động đã xảy ra TRƯỚC một mốc hoặc hành động khác trong quá khứ.",
        examples = listOf(
            "Kun saavuin asemalle, juna oli jo lähtenyt." to "Khi tôi tới ga, tàu đã rời đi rồi.",
            "Hän ei ollut koskaan nähnyt lunta ennen Suomea." to "Anh ấy chưa từng thấy tuyết trước khi tới Phần Lan."
        ),
        commonMistakeVi = "❌ juna on jo lähtenyt (khi mệnh đề kia ở quá khứ 'saavuin') → ✅ juna oli jo lähtenyt."
    ),
    GrammarFormula(
        id = "konditionaali_preesens",
        level = "A2",
        category = "Thức động từ",
        titleVi = "38. Thức điều kiện hiện tại (Konditionaali: -isi-)",
        rulePattern = "Thân mạnh + -isi- + đuôi ngôi (haluta → haluaisin, saada → saisin, olla → olisin, mennä → menisin); ngôi hän không thêm đuôi",
        memoryTipVi = "Dùng để nói lịch sự (Saisinko kahvin?), giả định (Jos minulla olisi aikaa...), hoặc mong ước (Haluaisin oppia).",
        examples = listOf(
            "Saisinko yhden kahvin ja laskun, kiitos?" to "Cho tôi một ly cà phê và hóa đơn với ạ?",
            "Jos sataisi vähemmän, pyöräilisin töihin." to "Nếu trời ít mưa hơn, tôi sẽ đạp xe đi làm."
        ),
        commonMistakeVi = "❌ Jos sataa, pyöräilisin / minä haluisin (văn viết) → ✅ Jos sataisi, pyöräilisin / minä haluaisin."
    ),
    GrammarFormula(
        id = "konditionaali_perfekti",
        level = "B2",
        category = "Thức động từ",
        titleVi = "39. Thức điều kiện quá khứ (olisin + -nut/-neet — đã có thể / giá mà)",
        rulePattern = "olisin / olisit / olisi + -nut/-nyt | olisimme / olisitte / olisivat + -neet",
        memoryTipVi = "Dùng cho giả định trái với quá khứ hoặc lời tiếc nuối ('giá mà tôi đã...').",
        examples = listOf(
            "Olisin tullut juhliin, jos olisin tiennyt ajoissa." to "Tôi đã đến bữa tiệc rồi nếu tôi biết sớm hơn.",
            "Sinun olisi pitänyt kertoa minulle." to "Đáng lẽ bạn nên nói với tôi."
        ),
        commonMistakeVi = "❌ Jos tiesin, olisin tullut → ✅ Jos olisin tiennyt, olisin tullut (cả hai vế điều kiện quá khứ đều dùng olisi + -nut)."
    ),
    GrammarFormula(
        id = "imperatiivi_yksikko",
        level = "A1",
        category = "Thức động từ",
        titleVi = "40. Câu mệnh lệnh ngôi 'sinä' (Imperatiivi: khẳng định & älä)",
        rulePattern = "Khẳng định: thân ngôi minä bỏ -n (puhun → Puhu!, tulen → Tule!) | Phủ định: älä + cùng dạng đó (Älä mene!)",
        memoryTipVi = "Nhớ nhanh: dạng mệnh lệnh 'sinä' giống hệt động từ sau 'en' (en puhu → Puhu! / Älä puhu!). Tân ngữ toàn phần số ít KHÔNG có -n.",
        examples = listOf(
            "Ota sateenvarjo mukaan!" to "Nhớ mang theo ô nhé!",
            "Älä unohda avaimia pöydälle!" to "Đừng quên chìa khóa trên bàn nhé!"
        ),
        commonMistakeVi = "❌ Ota sateenvarjon! / Ei unohda! → ✅ Ota sateenvarjo! / Älä unohda!"
    ),
    GrammarFormula(
        id = "imperatiivi_monikko_teitittely",
        level = "A2",
        category = "Thức động từ",
        titleVi = "41. Câu mệnh lệnh số nhiều & kính ngữ 'Te' (-kaa/-kää, älkää)",
        rulePattern = "Khẳng định: thân nguyên mẫu + -kaa/-kää (tulkaa, istukaa, odottakaa) | Phủ định: älkää + thân + -ko/-kö (älkää unohtako)",
        memoryTipVi = "Dùng khi nói với nhiều người hoặc xưng hô lịch sự với người lạ/người lớn tuổi (Olkaa hyvä! = Xin mời!).",
        examples = listOf(
            "Tulkaa sisään ja istukaa!" to "Mời mọi người vào trong và ngồi xuống!",
            "Älkää unohtako näyttää lippua." to "Xin quý vị đừng quên xuất trình vé."
        ),
        commonMistakeVi = "❌ Älkää unohtakaa → ✅ Älkää unohtako (phủ định số nhiều đổi -kaa thành -ko/-kö)."
    ),
    GrammarFormula(
        id = "passiivi",
        level = "B1",
        category = "Bị động",
        titleVi = "42. Thể bị động hiện tại & quá khứ (Passiivi: -taan / -ttiin)",
        rulePattern = "Hiện tại: nhóm 1 thân yếu + -taan/-tään (puhutaan, luetaan); nhóm 2–6 + -daan/-laan/-naan/-taan | Quá khứ: -ttiin/-tiin (puhuttiin, tehtiin)",
        memoryTipVi = "Bị động tiếng Phần Lan không nêu tác nhân ('người ta làm gì'). Nhóm 1 đuôi -a/-ä đổi thành -e- trước -taan (antaa → annetaan, ottaa → otetaan)!",
        examples = listOf(
            "Suomessa puhutaan suomea ja ruotsia." to "Ở Phần Lan người ta nói tiếng Phần Lan và Thụy Điển.",
            "Talo rakennettiin vuonna 1995." to "Ngôi nhà được xây vào năm 1995."
        ),
        commonMistakeVi = "❌ antaa → annataan / ottaa → ottataan → ✅ annetaan / otetaan (nhóm 1 đuôi a/ä đổi thành e trước -taan)."
    ),
    GrammarFormula(
        id = "passiivi_kielteinen",
        level = "B1",
        category = "Bị động",
        titleVi = "43. Bị động phủ định (ei + bỏ -an/-än | quá khứ: ei + -ttu/-tty)",
        rulePattern = "Hiện tại: ei + bị động bỏ -an/-än (puhutaan → ei puhuta, tehdään → ei tehdä) | Quá khứ: ei + -ttu/-tty/-tu/-ty (ei puhuttu, ei tehty)",
        memoryTipVi = "Cực dễ nhớ: lấy bị động hiện tại cắt 2 chữ cuối (-an/-än) là ra phủ định hiện tại; quá khứ thì dùng phân từ bị động quá khứ (-ttu/-tu).",
        examples = listOf(
            "Täällä ei saa tupakoida, eikä sisällä polteta." to "Ở đây không được hút thuốc, và trong nhà không hút thuốc.",
            "Kokousta ei pidetty eilen." to "Cuộc họp đã không được tổ chức hôm qua."
        ),
        commonMistakeVi = "❌ Täällä ei puhutaan / ei tehtiin → ✅ Täällä ei puhuta / ei tehty."
    ),
    GrammarFormula(
        id = "passiivi_perfekti_konditionaali",
        level = "B2",
        category = "Bị động",
        titleVi = "44. Bị động hoàn thành & điều kiện (on tehty / tehtäisiin)",
        rulePattern = "Hoàn thành: on + -ttu/-tty/-tu/-ty (on ostettu, on tehty) | Điều kiện: -ttaisiin/-täisiin (tehtäisiin, mentäisiin)",
        memoryTipVi = "Thấy 'on + -ttu/-tu' trong tin tức và thông báo là biết ngay 'đã được làm xong' (Päätös on tehty = Quyết định đã được đưa ra).",
        examples = listOf(
            "Päätös on jo tehty." to "Quyết định đã được đưa ra rồi.",
            "Mitä tehtäisiin viikonloppuna?" to "Cuối tuần này chúng ta làm gì nhỉ?"
        ),
        commonMistakeVi = "❌ Päätös on tehtiin → ✅ Päätös on tehty (hoàn thành bị động dùng phân từ -ttu/-ty, không dùng -tiin)."
    ),
    GrammarFormula(
        id = "potentiaali",
        level = "B2",
        category = "Thức động từ",
        titleVi = "45. Thức phỏng đoán (Potentiaali: -ne- / lienee — có lẽ là)",
        rulePattern = "Thân nguyên mẫu + -ne- + đuôi ngôi (tulla → tullee, olla → lienee, voida → voinee)",
        memoryTipVi = "Rất hay xuất hiện trong báo chí Yle và văn bản trang trọng để diễn tả 'có lẽ, chắc là' (lienee = luultavasti on).",
        examples = listOf(
            "Hän lienee jo lähtenyt kotiin." to "Có lẽ anh ấy đã về nhà rồi.",
            "Lämpötila noussee huomenna." to "Nhiệt độ có thể sẽ tăng vào ngày mai."
        ),
        commonMistakeVi = "❌ hän olenee → ✅ hän lienee (động từ olla ở potentiaali bất quy tắc là lienee)."
    ),
    GrammarFormula(
        id = "nesessiivirakenne_taytyy",
        level = "A2",
        category = "Cấu trúc động từ",
        titleVi = "46. Cấu trúc bắt buộc (täytyy / pitää / on pakko + nguyên mẫu)",
        rulePattern = "Chủ ngữ ở Genetiivi (-n) + täytyy / pitää / on pakko + Động từ nguyên mẫu 1 (Minun täytyy mennä)",
        memoryTipVi = "Động từ täytyy/pitää LUÔN ở ngôi 3 số ít bất kể chủ ngữ là ai! Phủ định: 'ei tarvitse' (không cần) — KHÔNG dùng 'ei täyty'!",
        examples = listOf(
            "Minun täytyy herätä aikaisin huomenna." to "Ngày mai tôi phải dậy sớm.",
            "Sinun ei tarvitse maksaa nyt." to "Bạn không cần trả tiền ngay bây giờ."
        ),
        commonMistakeVi = "❌ Minä täytyn mennä / Minun ei täyty → ✅ Minun täytyy mennä / Minun ei tarvitse."
    ),
    GrammarFormula(
        id = "ma_infinitiivi",
        level = "B1",
        category = "Động từ & Infinitiivi",
        titleVi = "47. Động từ nguyên mẫu 3 hướng tới (mennä / tulla / oppia + -maan/-mään)",
        rulePattern = "Thân mạnh (ngôi he bỏ -vat) + -maan/-mään (nukkua → nukkumaan, syödä → syömään, opiskella → opiskelemaan)",
        memoryTipVi = "Đi sau động từ chuyển động (mennä, tulla, lähteä) và các động từ rủ/giúp/học (pyytää, auttaa, oppia, alkaa→ruveta).",
        examples = listOf(
            "Menen nukkumaan kello kymmenen." to "Tôi đi ngủ lúc 10 giờ.",
            "Opin ajamaan autoa viime kesänä." to "Tôi đã học lái ô tô mùa hè năm ngoái."
        ),
        commonMistakeVi = "❌ Menen nukkua / Opin ajaa → ✅ Menen nukkumaan / Opin ajamaan (sau mennä/oppia dùng -maan/-mään)."
    ),
    GrammarFormula(
        id = "olla_massa",
        level = "A2",
        category = "Động từ & Infinitiivi",
        titleVi = "48. Đang ở đâu làm gì (olla + -massa/-mässä)",
        rulePattern = "olla + thân mạnh + -massa/-mässä (olen syömässä, hän on nukkumassa)",
        memoryTipVi = "Nhấn mạnh hành động ĐANG diễn ra ngay lúc nói hoặc đang ở một nơi làm việc đó (Olen kaupassa ostamassa ruokaa).",
        examples = listOf(
            "Äiti on keittiössä tekemässä ruokaa." to "Mẹ đang ở trong bếp nấu ăn.",
            "Olemme parhaillaan katsomassa elokuvaa." to "Chúng tôi hiện đang xem phim."
        ),
        commonMistakeVi = "❌ Olen tekee ruokaa → ✅ Olen tekemässä ruokaa (thân mạnh teke- + -mässä)."
    ),
    GrammarFormula(
        id = "tulla_masta_lakata",
        level = "B1",
        category = "Động từ & Infinitiivi",
        titleVi = "49. Vừa làm gì xong / ngừng / cấm làm gì (-masta/-mästä)",
        rulePattern = "tulla / palata / lakata / kieltää / estää + thân mạnh + -masta/-mästä",
        memoryTipVi = "Bộ ba MA-infinitiivi giống hệt 3 cách địa điểm: mennä -maan (đi vào làm), olla -massa (đang làm), tulla -masta (làm xong đi ra).",
        examples = listOf(
            "Tulin juuri uimasta." to "Tôi vừa đi bơi về.",
            "Sade lakkasi satamasta." to "Trời đã tạnh mưa."
        ),
        commonMistakeVi = "❌ Tulin juuri uimaan (nhầm hướng đi/về) → ✅ Tulin juuri uimasta (đi về dùng -masta)."
    ),
    GrammarFormula(
        id = "alkaa_vs_ruveta",
        level = "A2",
        category = "Cấu trúc động từ",
        titleVi = "50. Phân biệt 'alkaa' và 'ruveta' (Bắt đầu làm gì)",
        rulePattern = "alkaa + nguyên mẫu 1 (alkaa sataa) | ruveta + -maan/-mään (rupeaa satamaan)",
        memoryTipVi = "Cả hai đều có nghĩa 'bắt đầu', nhưng trong chuẩn viết 'alkaa' đi với nguyên mẫu 1 (alkaa opiskella), còn 'ruveta' luôn đòi -maan/-mään!",
        examples = listOf(
            "Ulkona alkaa sataa lunta." to "Ngoài trời bắt đầu rơi tuyết.",
            "Rupean laittamaan ruokaa nyt." to "Tôi bắt đầu nấu cơm đây."
        ),
        commonMistakeVi = "❌ Rupean laittaa ruokaa → ✅ Rupean laittamaan ruokaa (ruveta luôn đi với -maan/-mään)."
    ),
    GrammarFormula(
        id = "voida_osata_saada_pystya",
        level = "A2",
        category = "Cấu trúc động từ",
        titleVi = "51. Phân biệt voida, osata, saada, pystyä (Có thể / biết / được phép)",
        rulePattern = "voida (có thể chung) | osata (biết kỹ năng) | saada (được phép) | pystyä + -maan (đủ năng lực/khả năng thực tế)",
        memoryTipVi = "Người Việt rất hay dùng 'voida' cho mọi chỗ 'có thể'. Hãy tách rõ: biết bơi = osaan uida; được phép ngồi = saanko istua; đủ sức làm = pystyn tekemään.",
        examples = listOf(
            "Osaatko uida ja ajaa autoa?" to "Bạn có biết bơi và lái xe không?",
            "En pysty tulemaan tänään, olen sairaana." to "Hôm nay tôi không thể đến được, tôi đang ốm."
        ),
        commonMistakeVi = "❌ En pysty tulla / Voitko uida? → ✅ En pysty tulemaan / Osaatko uida?"
    ),
    GrammarFormula(
        id = "sivulause_etta_koska",
        level = "A2",
        category = "Câu phức & Liên từ",
        titleVi = "52. Mệnh đề phụ với 'että' (rằng) và 'koska' (bởi vì)",
        rulePattern = "Mệnh đề chính + , + että / koska + Mệnh đề phụ (luôn có dấu phẩy TRƯỚC että và koska trong tiếng Phần Lan!)",
        memoryTipVi = "Quy tắc dấu câu tiếng Phần Lan rất rõ: luôn đặt dấu phẩy trước liên từ phụ thuộc (että, koska, jos, kun, vaikka).",
        examples = listOf(
            "Tiedän, että suomen kieli vaatii harjoittelua." to "Tôi biết rằng tiếng Phần Lan đòi hỏi luyện tập.",
            "Jään kotiin, koska minulla on kuumetta." to "Tôi ở nhà vì tôi bị sốt."
        ),
        commonMistakeVi = "❌ Tiedän että... (thiếu dấu phẩy khi viết chuẩn) → ✅ Tiedän, että..."
    ),
    GrammarFormula(
        id = "sivulause_jos_kun",
        level = "A2",
        category = "Câu phức & Liên từ",
        titleVi = "53. Phân biệt 'jos' (nếu) và 'kun' (khi)",
        rulePattern = "jos = điều kiện chưa chắc chắn | kun = thời điểm chắc chắn sẽ xảy ra hoặc đã xảy ra",
        memoryTipVi = "Đừng dịch nhầm 'khi nào tôi về nhà' thành 'jos': khi nói về việc chắc chắn sẽ xảy ra dùng 'kun' (Kun tulen kotiin, soitan sinulle).",
        examples = listOf(
            "Jos minulla on aikaa, tulen kahville." to "Nếu có thời gian, tôi sẽ tới uống cà phê.",
            "Kun aurinko paistaa, mieliala paranee." to "Khi mặt trời chiếu sáng, tâm trạng tốt hẳn lên."
        ),
        commonMistakeVi = "❌ Jos tulen kotiin illalla, syön → ✅ Kun tulen kotiin illalla, syön."
    ),
    GrammarFormula(
        id = "sivulause_vaikka_jotta",
        level = "B1",
        category = "Câu phức & Liên từ",
        titleVi = "54. Mệnh đề nhượng bộ 'vaikka' (mặc dù) và mục đích 'jotta' (để mà)",
        rulePattern = "vaikka + mệnh đề (không dùng thêm 'mutta' ở vế sau!) | jotta + mệnh đề (thường đi với konditionaali)",
        memoryTipVi = "Người Việt quen nói 'Mặc dù... nhưng...' nên hay thêm 'mutta' sau 'vaikka'. Trong tiếng Phần Lan CHỈ DÙNG 'vaikka', KHÔNG thêm 'mutta'!",
        examples = listOf(
            "Vaikka ulkona on kylmä, lähden lenkille." to "Mặc dù ngoài trời lạnh, tôi vẫn đi chạy bộ.",
            "Harjoittelen joka päivä, jotta pääsisin YKI-testistä läpi." to "Tôi luyện mỗi ngày để đỗ kỳ thi YKI."
        ),
        commonMistakeVi = "❌ Vaikka on kylmä, mutta lähden → ✅ Vaikka on kylmä, lähden (không dùng vaikka chung với mutta)."
    ),
    GrammarFormula(
        id = "ennen_kuin_sen_jalkeen_kun",
        level = "B1",
        category = "Câu phức & Liên từ",
        titleVi = "55. Mệnh đề thời gian 'ennen kuin' (trước khi) & 'sen jälkeen kun' (sau khi)",
        rulePattern = "Mệnh đề 1, ennen kuin + mệnh đề 2 | Sen jälkeen kun + mệnh đề 1, mệnh đề 2",
        memoryTipVi = "Nếu đi với danh từ thì dùng ennen + partitiivi (ennen työtä) và genetiivi + jälkeen (työn jälkeen); nếu đi với động từ có chủ ngữ thì dùng ennen kuin / sen jälkeen kun.",
        examples = listOf(
            "Pese kädet, ennen kuin syöt." to "Hãy rửa tay trước khi ăn.",
            "Sen jälkeen kun muutimme Suomeen, opimme hiihtämään." to "Sau khi chuyển đến Phần Lan, chúng tôi đã học trượt tuyết."
        ),
        commonMistakeVi = "❌ ennen syöt / jälkeen muutimme → ✅ ennen kuin syöt / sen jälkeen kun muutimme."
    ),
    GrammarFormula(
        id = "relatiivipronomini_joka_mika",
        level = "B1",
        category = "Câu phức & Liên từ",
        titleVi = "56. Đại từ quan hệ 'joka' vs. 'mikä' (mà / điều mà)",
        rulePattern = "joka thay cho MỘT danh từ đứng ngay trước (chia theo cách: jonka, jota, jossa, joilla) | mikä thay cho CẢ mệnh đề trước hoặc từ kaikki/so sánh nhất",
        memoryTipVi = "Mẹo YKI cực đắt giá: nếu chỉ cả câu phía trước ('Anh ấy đến muộn, ĐIỀU MÀ làm tôi bực'), bắt buộc dùng 'mikä', không dùng 'joka'!",
        examples = listOf(
            "Tämä on kaupunki, jossa asuin viisi vuotta." to "Đây là thành phố nơi tôi đã sống 5 năm.",
            "Sain uuden työpaikan, mikä on ihana uutinen!" to "Tôi có việc làm mới, điều đó thật là tin tuyệt vời!"
        ),
        commonMistakeVi = "❌ Sain työpaikan, joka on hyvä uutinen → ✅ Sain työpaikan, mikä on hyvä uutinen."
    ),
    GrammarFormula(
        id = "komparatiivi",
        level = "A2",
        category = "Trạng từ & So sánh",
        titleVi = "57. So sánh hơn của tính từ (Komparatiivi: -mpi + kuin)",
        rulePattern = "Thân yếu + -mpi (iso → isompi, helppo → helpompi); tính từ 2 âm tiết đuôi -a/-ä đổi thành -e- (vanha → vanhempi, kylmä → kylmempi)",
        memoryTipVi = "Ngoại lệ bắt buộc nhớ: hyvä → parempi (tốt hơn), pitkä → pidempi (dài hơn). Khi biến cách, -mpi đổi thành -mpa-/-mma- (paremman).",
        examples = listOf(
            "Tänään on lämpimämpää kuin eilen." to "Hôm nay ấm hơn hôm qua.",
            "Tämä kurssi on parempi kuin edellinen." to "Khóa học này tốt hơn khóa trước."
        ),
        commonMistakeVi = "❌ hyvampi / vanhampi → ✅ parempi / vanhempi (hyvä bất quy tắc; 2 âm tiết đuôi a/ä đổi thành e)."
    ),
    GrammarFormula(
        id = "superlatiivi",
        level = "A2",
        category = "Trạng từ & So sánh",
        titleVi = "58. So sánh nhất của tính từ (Superlatiivi: -in)",
        rulePattern = "Thân yếu + -in (vanha → vanhin, helppo → helpoin, suuri → suurin); hyvä → paras (thân parhaa-)",
        memoryTipVi = "Chú ý nguyên âm cuối a/ä/e/i thường rụng trước -in (kylmä → kylmin, kallis → kallein). Khi biến cách, -in đổi thành -impa-/-imma- (suurimmassa).",
        examples = listOf(
            "Helsinki on Suomen suurin kaupunki." to "Helsinki là thành phố lớn nhất Phần Lan.",
            "Tämä on paras kirja, jonka olen lukenut." to "Đây là cuốn sách hay nhất tôi từng đọc."
        ),
        commonMistakeVi = "❌ hyväin / suurissa kaupungissa → ✅ paras / suurimmassa kaupungissa."
    ),
    GrammarFormula(
        id = "sti_adverbi",
        level = "A2",
        category = "Trạng từ & So sánh",
        titleVi = "59. Trạng từ cách thức đuôi -sti (từ tính từ)",
        rulePattern = "Thân yếu của tính từ + -sti (helppo → helposti, nopea → nopeasti, rauhallinen → rauhallisesti)",
        memoryTipVi = "Ngoại lệ: hyvä → hyvin (tốt). Tính từ đuôi -nen luôn đổi thành -se- + -sti (todennäköisesti = nhiều khả năng là).",
        examples = listOf(
            "Hän puhuu suomea selkeästi ja rauhallisesti." to "Cô ấy nói tiếng Phần Lan rõ ràng và bình tĩnh.",
            "Pääsin kokeesta helposti läpi." to "Tôi đã vượt qua kỳ thi một cách dễ dàng."
        ),
        commonMistakeVi = "❌ Hän puhuu hyvästi (= tạm biệt!) → ✅ Hän puhuu hyvin (trạng từ của hyvä là hyvin, còn hyvästi nghĩa là vĩnh biệt!)."
    ),
    GrammarFormula(
        id = "yhdyssana",
        level = "A2",
        category = "Từ vựng & Cấu tạo từ",
        titleVi = "60. Từ ghép (Yhdyssana) & quy tắc dấu gạch nối",
        rulePattern = "Từ bổ nghĩa + Từ chính viết LIỀN (talvi + takki = talvitakki); đặt gạch nối '-' khi 2 nguyên âm giống nhau gặp nhau (linja-auto, ilma-alus)",
        memoryTipVi = "Trong tiếng Phần Lan, chỉ từ đứng CUỐI cùng mới chia cách (talvitakki → talvitakissa), từ bổ nghĩa phía trước giữ nguyên!",
        examples = listOf(
            "Matkustan linja-autolla lentokentälle." to "Tôi đi xe buýt đường dài ra sân bay.",
            "Tarvitsen uuden talvitakin." to "Tôi cần một chiếc áo khoác mùa đông mới."
        ),
        commonMistakeVi = "❌ talvi takki (tách rời) / linjaauto → ✅ talvitakki / linja-auto."
    ),
    GrammarFormula(
        id = "kongruenssi",
        level = "B1",
        category = "Cấu trúc câu",
        titleVi = "61. Đồng dạng tính từ & danh từ (Kongruenssi)",
        rulePattern = "Mọi đại từ chỉ định, tính từ và phân từ đứng trước danh từ PHẢI chia CÙNG CÁCH và CÙNG SỐ với danh từ đó",
        memoryTipVi = "Ngoại lệ hiếm gặp không đồng dạng: ensi (tới), viime (trước), eri (khác), pikku (nhỏ), koko (cả) — VD: ensi viikolla, koko päivän.",
        examples = listOf(
            "Asumme isossa valkoisessa talossa." to "Chúng tôi sống trong ngôi nhà lớn màu trắng.",
            "Ensi viikolla aloitan uuden kurssin." to "Tuần tới tôi bắt đầu khóa học mới."
        ),
        commonMistakeVi = "❌ iso valkoinen talossa → ✅ isossa valkoisessa talossa."
    ),
    GrammarFormula(
        id = "partikkeliverbi",
        level = "B1",
        category = "Động từ & Cụm động từ",
        titleVi = "62. Cụm động từ với tiểu từ (Partikkeliverbi: ottaa pois, tulla toimeen)",
        rulePattern = "Động từ + trạng từ hướng/trạng thái (pois, mukaan, kiinni, auki, läpi, toimeen, selvää)",
        memoryTipVi = "Học cả cụm như phrasal verb: ottaa selvää (tìm hiểu rõ), tulla toimeen (hòa hợp/xoay xở), päästä läpi (thi đỗ), mennä rikki (bị hỏng).",
        examples = listOf(
            "Otan selvää tästä asiasta huomenna." to "Ngày mai tôi sẽ tìm hiểu rõ việc này.",
            "Pesukone meni rikki eilen." to "Máy giặt bị hỏng hôm qua."
        ),
        commonMistakeVi = "❌ pesukone rikkoi (thiếu tân ngữ) → ✅ pesukone meni rikki (tự hỏng dùng mennä rikki)."
    ),
    GrammarFormula(
        id = "postpositiot_genetiivi",
        level = "A2",
        category = "15 Cách · Địa điểm",
        titleVi = "63. Hậu giới từ đi với Genetiivi (kanssa, jälkeen, lähellä, edessä, takana)",
        rulePattern = "Danh từ ở Genetiivi (-n) + Hậu giới từ (ystävän kanssa, talon edessä, koulun lähellä)",
        memoryTipVi = "Khác tiếng Anh/Việt đặt giới từ TRƯỚC, phần lớn từ chỉ vị trí tiếng Phần Lan đặt SAU danh từ ở Genetiivi (pöydän alla = dưới gầm bàn).",
        examples = listOf(
            "Kauppa on aseman lähellä." to "Cửa hàng ở gần nhà ga.",
            "Käyn kahvilla ystävän kanssa." to "Tôi đi uống cà phê cùng bạn."
        ),
        commonMistakeVi = "❌ lähellä asema / kanssa ystävä → ✅ aseman lähellä / ystävän kanssa."
    ),
    GrammarFormula(
        id = "prepositiot_partitiivi",
        level = "B1",
        category = "15 Cách · Địa điểm",
        titleVi = "64. Tiền giới từ đi với Partitiivi (ilman, ennen, keskellä, vastapäätä)",
        rulePattern = "Tiền giới từ + Danh từ ở Partitiivi (ilman sokeria, ennen kokousta, keskellä kaupunkia)",
        memoryTipVi = "Mẹo dễ nhớ: đứng TRƯỚC danh từ (prepositio) thường đòi Partitiivi, đứng SAU danh từ (postpositio) thường đòi Genetiivi!",
        examples = listOf(
            "Juon kahvin ilman sokeria." to "Tôi uống cà phê không đường.",
            "Asun keskellä kaupunkia." to "Tôi sống ngay giữa trung tâm thành phố."
        ),
        commonMistakeVi = "❌ ennen kokouksen / ilman sokerin → ✅ ennen kokousta / ilman sokeria."
    )
)
