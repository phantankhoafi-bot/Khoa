package com.example.data

/**
 * Batch 1 of 4 (Formulas #1–#32): A1–A2 Foundation, Phonology, K-P-T, Verb Types, 15 Cases & Pronouns.
 * Verified for Finnish grammatical accuracy (vowel harmony, K-P-T, case endings, and natural examples).
 */
internal val grammarBatch1: List<GrammarFormula> = listOf(
    GrammarFormula(
        id = "vokaaliharmonia",
        level = "A1",
        category = "Nền tảng & Biến âm",
        titleVi = "1. Hòa âm nguyên âm (Vokaaliharmonia: a/o/u ↔ ä/ö/y)",
        rulePattern = "Từ có a, o, u → gắn đuôi sau (-ssa, -lla, -a) | Từ chỉ có ä, ö, y hoặc e, i → gắn đuôi trước (-ssä, -llä, -ä)",
        memoryTipVi = "e và i là nguyên âm trung tính; nếu đi chung với a/o/u thì theo nhóm a/o/u (taloissa), còn đứng một mình thì theo ä/ö/y (kielessä).",
        examples = listOf(
            "talossa (a, o → -ssa) | kylässä (y, ä → -ssä)" to "trong nhà | ở làng",
            "Helsingissä (chỉ có e, i → -ssä)" to "ở Helsinki"
        ),
        commonMistakeVi = "❌ Helsingissa / keittiössa → ✅ Helsingissä / keittiössä (từ có ö hoặc chỉ có e, i phải dùng -ssä)."
    ),
    GrammarFormula(
        id = "kpt_suora",
        level = "A2",
        category = "Nền tảng & Biến âm",
        titleVi = "2. Biến âm K-P-T thuận (Mạnh → Yếu)",
        rulePattern = "kk→k | pp→p | tt→t | k→∅ | p→v | t→d | nt→nn | nk→ng | lt→ll | rt→rr | mp→mm",
        memoryTipVi = "Xảy ra ở danh từ/động từ nhóm 1 khi gắn đuôi đóng âm tiết như -n, -t, -ssa, -sta, -lla (trừ illatiivi và partitiivi số ít).",
        examples = listOf(
            "pankki → pankissa | katto → katon" to "ngân hàng → trong ngân hàng | mái nhà → của mái nhà",
            "antaa → annan | nukkua → nukun" to "cho → tôi cho | ngủ → tôi ngủ"
        ),
        commonMistakeVi = "❌ pankkissa / minä nukkun → ✅ pankissa / minä nukun (âm tiết đóng bắt buộc hạ bậc yếu)."
    ),
    GrammarFormula(
        id = "kpt_kaanteinen",
        level = "B1",
        category = "Nền tảng & Biến âm",
        titleVi = "3. Biến âm K-P-T ngược (Yếu → Mạnh)",
        rulePattern = "k→kk | p→pp | t→tt | ∅→k | v→p | d→t | nn→nt | ng→nk | ll→lt | rr→rt | mm→mp",
        memoryTipVi = "Xảy ra ở động từ nhóm 3, 4, 6 và danh từ/tính từ đuôi -e, -as/-äs, -is, -in, -ton/-tön: dạng gốc đang yếu, khi chia phình mạnh lên.",
        examples = listOf(
            "tavata → tapaan | levätä → lepään" to "gặp gỡ → tôi gặp | nghỉ ngơi → tôi nghỉ",
            "osoite → osoitteen | rikas → rikkaan" to "địa chỉ → của địa chỉ | giàu → của người giàu"
        ),
        commonMistakeVi = "❌ minä tavaan / osoiten → ✅ minä tapaan / osoitteen (nhóm 4 và danh từ -e biến âm ngược lên bậc mạnh)."
    ),
    GrammarFormula(
        id = "verbityyppi_1",
        level = "A1",
        category = "Động từ & Thì",
        titleVi = "4. Động từ nhóm 1 (Đuôi -Va/-Vä: puhua, asua, lukea)",
        rulePattern = "Bỏ -a/-ä cuối → gắn đuôi ngôi (-n, -t, kéo dài nguyên âm, -mme, -tte, -vat/-vät); áp dụng K-P-T thuận ở 4 ngôi trừ hän/he",
        memoryTipVi = "Ngôi 3 số ít (hän) kéo dài nguyên âm cuối (puhuu, lukee) và luôn giữ bậc mạnh (hän nukkuu, hän antaa).",
        examples = listOf(
            "Minä luen kirjaa, hän lukee lehteä." to "Tôi đọc sách, cô ấy đọc báo.",
            "Me asumme Espoossa." to "Chúng tôi sống ở Espoo."
        ),
        commonMistakeVi = "❌ hän luke / hän nukun → ✅ hän lukee / hän nukkuu (ngôi 3 số ít kéo dài nguyên âm và giữ bậc mạnh)."
    ),
    GrammarFormula(
        id = "verbityyppi_2",
        level = "A1",
        category = "Động từ & Thì",
        titleVi = "5. Động từ nhóm 2 (Đuôi -da/-dä: syödä, juoda, voida)",
        rulePattern = "Bỏ -da/-dä → gắn đuôi ngôi; ngôi hän KHÔNG kéo dài nguyên âm; không có K-P-T",
        memoryTipVi = "Nhóm 2 rất gọn: syödä → syön, syöt, hän syö (KHÔNG viết syöö!). Động từ tehdä (teen) và nähdä (näen) là ngoại lệ có K-P-T.",
        examples = listOf(
            "Hän juo kahvia ja syö pullaa." to "Anh ấy uống cà phê và ăn bánh ngọt.",
            "Voinko maksaa kortilla?" to "Tôi có thể trả bằng thẻ không?"
        ),
        commonMistakeVi = "❌ hän juoo / hän syöö → ✅ hän juo / hän syö (nhóm 2 ngôi 3 không nhân đôi nguyên âm)."
    ),
    GrammarFormula(
        id = "verbityyppi_3",
        level = "A1",
        category = "Động từ & Thì",
        titleVi = "6. Động từ nhóm 3 (Đuôi -la/-lä, -na/-nä, -ra/-rä, -sta/-stä)",
        rulePattern = "Bỏ 2 chữ cuối + thêm -e- → gắn đuôi ngôi (tulla → tulen, mennä → menen, nousta → nousen); K-P-T ngược ở cả 6 ngôi",
        memoryTipVi = "Mọi ngôi đều có thân -e- (hän tulee, he tulevat). Với kuunnella → kuuntelen (ll→lt theo K-P-T ngược).",
        examples = listOf(
            "Opiskelen suomea joka päivä." to "Tôi học tiếng Phần Lan mỗi ngày.",
            "Hän kuuntelee musiikkia." to "Cô ấy đang nghe nhạc."
        ),
        commonMistakeVi = "❌ minä opiskelan / kuunnelen → ✅ minä opiskelen / kuuntelen (nhóm 3 thêm -e- và nâng K-P-T ngược)."
    ),
    GrammarFormula(
        id = "verbityyppi_4",
        level = "A1",
        category = "Động từ & Thì",
        titleVi = "7. Động từ nhóm 4 (Đuôi -Vta/-Vtä: haluta, tavata, siivota)",
        rulePattern = "Bỏ -t- trước -a/-ä (haluta → halua-) + đuôi ngôi; ngôi hän giữ nguyên -aa/-ää nếu kết thúc bằng a/ä, ngược lại thêm -a/-ä",
        memoryTipVi = "Chú ý ngôi hän: haluta → hän haluaa (a+a), pelata → hän pelaa (KHÔNG viết pelaaa — không bao giờ có 3 nguyên âm giống nhau!).",
        examples = listOf(
            "Haluamme varata ajan lääkärille." to "Chúng tôi muốn đặt lịch bác sĩ.",
            "Hän pelaa jalkapalloa ja siivoaa kotona." to "Anh ấy chơi bóng đá và dọn nhà."
        ),
        commonMistakeVi = "❌ hän pelaaa / minä halutan → ✅ hän pelaa / minä haluan (bỏ t và tối đa 2 nguyên âm giống nhau)."
    ),
    GrammarFormula(
        id = "verbityyppi_5",
        level = "A2",
        category = "Động từ & Thì",
        titleVi = "8. Động từ nhóm 5 (Đuôi -ita/-itä: tarvita, valita, häiritä)",
        rulePattern = "Bỏ -ta/-tä + thêm -tse- → gắn đuôi ngôi (tarvita → tarvitsen, valita → valitsee); không có K-P-T",
        memoryTipVi = "Nhớ mẹo 'nhóm 5 có TSE': tarvita → tarvitsen (cần), valita → valitsen (chọn), mainita → mainitsen (nhắc tới).",
        examples = listOf(
            "Tarvitsen uuden talvitakin." to "Tôi cần một chiếc áo khoác mùa đông mới.",
            "Hän valitsee vihreän paidan." to "Cô ấy chọn chiếc áo màu xanh lá."
        ),
        commonMistakeVi = "❌ minä tarvitan / tarvian → ✅ minä tarvitsen (nhóm 5 bắt buộc chèn -tse-)."
    ),
    GrammarFormula(
        id = "verbityyppi_6",
        level = "B1",
        category = "Động từ & Thì",
        titleVi = "9. Động từ nhóm 6 (Đuôi -eta/-etä: vanheta, lämmetä, paeta)",
        rulePattern = "Bỏ -ta/-tä + thêm -ne- → gắn đuôi ngôi; K-P-T ngược (lämmetä → lämpenen, paeta → pakenen)",
        memoryTipVi = "Thường diễn tả sự biến đổi trạng thái (trở nên nóng hơn, già đi, khỏe hơn: parantua / parata → paranen).",
        examples = listOf(
            "Ilma lämpenee keväällä." to "Thời tiết ấm dần lên vào mùa xuân.",
            "Päivä pitenee maaliskuussa." to "Ban ngày dài ra vào tháng Ba."
        ),
        commonMistakeVi = "❌ ilma lämmenee / lämpetää → ✅ ilma lämpenee (nhóm 6 dùng -ne- và nâng K-P-T ngược mm→mp)."
    ),
    GrammarFormula(
        id = "kieltoverbi_ei",
        level = "A1",
        category = "Động từ & Thì",
        titleVi = "10. Phủ định hiện tại với động từ phủ định (en, et, ei, emme, ette, eivät)",
        rulePattern = "en / et / ei / emme / ette / eivät + thân ngôi 1 bỏ -n (puhun → en puhu, nukun → hän ei nuku)",
        memoryTipVi = "Trong tiếng Phần Lan, chính từ 'ei' chia ngôi; động từ chính đứng ở thân yếu (như ngôi minä bỏ -n) cho CẢ 6 NGÔI!",
        examples = listOf(
            "En puhu vielä sujuvasti, mutta harjoittelen." to "Tôi chưa nói trôi chảy, nhưng tôi đang luyện tập.",
            "Hän ei nuku hyvin yöllä." to "Anh ấy không ngủ ngon vào ban đêm."
        ),
        commonMistakeVi = "❌ hän ei nukkuu / he eivät menevät → ✅ hän ei nuku / he eivät mene (động từ sau ei KHÔNG chia ngôi)."
    ),
    GrammarFormula(
        id = "nominatiivi_yksikko_monikko",
        level = "A1",
        category = "15 Cách · Biến cách",
        titleVi = "11. Danh cách số ít & số nhiều (Nominatiivi & t-monikko)",
        rulePattern = "Số ít: dạng từ điển (talo, kirja) | Số nhiều: thân yếu + -t (talot, kirjat, pankki → pankit, huone → huoneet)",
        memoryTipVi = "Số nhiều nominatiivi luôn có đuôi -t và dùng cùng thân yếu với genetiivi (talo → talon → talot; nainen → naisen → naiset).",
        examples = listOf(
            "Lapset leikkivät pihalla." to "Lũ trẻ đang chơi ngoài sân.",
            "Kaupat ovat auki sunnuntaina." to "Các cửa hàng mở cửa vào Chủ nhật."
        ),
        commonMistakeVi = "❌ kauppat ovat auki → ✅ kaupat ovat auki (t-monikko đóng âm tiết nên áp dụng K-P-T thuận pp→p)."
    ),
    GrammarFormula(
        id = "genetiivi_omistus",
        level = "A1",
        category = "15 Cách · Biến cách",
        titleVi = "12. Sở hữu cách (Genetiivi: -n)",
        rulePattern = "Thân yếu + -n (Suomi → Suomen, kauppa → kaupan, asukas → asukkaan)",
        memoryTipVi = "Đứng TRƯỚC danh từ bị sở hữu ('Suomen lippu' = cờ Phần Lan) và đứng trước hầu hết hậu giới từ (kanssa, jälkeen, lähellä).",
        examples = listOf(
            "Suomen kesä on valoisa." to "Mùa hè Phần Lan rất sáng.",
            "Tulen kotiin työn jälkeen." to "Tôi về nhà sau giờ làm."
        ),
        commonMistakeVi = "❌ kirja opiskelijan / työn kanssa → ✅ opiskelijan kirja (chủ sở hữu đứng trước danh từ chính)."
    ),
    GrammarFormula(
        id = "partitiivi_yksikko",
        level = "A1",
        category = "15 Cách · Biến cách",
        titleVi = "13. Bộ phận cách số ít (Partitiivi: -a/-ä, -ta/-tä, -tta/-ttä)",
        rulePattern = "1 nguyên âm ngắn → +a/ä (taloa) | 2 nguyên âm hoặc phụ âm → +ta/tä (maata, puhelinta) | đuôi -e → +tta/ttä (huonetta)",
        memoryTipVi = "Partitiivi số ít KHÔNG biến âm K-P-T thuận (pankkia, kattoa). Từ đuôi -nen đổi thành -sta/-stä (naista, ihmistä).",
        examples = listOf(
            "Juon aamulla kahvia ja vettä." to "Buổi sáng tôi uống cà phê và nước.",
            "Minulla on kaksi kissaa ja kolme huonetta." to "Tôi có hai con mèo và ba phòng."
        ),
        commonMistakeVi = "❌ kaksi kissat / pankia → ✅ kaksi kissaa / pankkia (sau số đếm ≥ 2 luôn dùng partitiivi số ít, không hạ K-P-T)."
    ),
    GrammarFormula(
        id = "partitiivi_monikko",
        level = "A2",
        category = "15 Cách · Biến cách",
        titleVi = "14. Bộ phận cách số nhiều (Monikon partitiivi: -ia/-iä, -ja/-jä, -ita/-itä)",
        rulePattern = "Thân số nhiều -i- + -a/-ä hoặc -ta/-tä (taloja, kirjoja, kukkia, opiskelijoita, huoneita)",
        memoryTipVi = "Dùng cho số lượng không xác định (paljon kirjoja), câu tồn tại số nhiều (Pöydällä on omenoita) và chủ từ chất liệu/số nhiều phủ định.",
        examples = listOf(
            "Suomessa on paljon järviä ja metsiä." to "Ở Phần Lan có rất nhiều hồ và rừng.",
            "En tunne vielä uusia naapureita." to "Tôi chưa quen những người hàng xóm mới."
        ),
        commonMistakeVi = "❌ paljon järvet → ✅ paljon järviä (sau paljon, vähän, useita dùng monikon partitiivi; riêng 'monta' luôn đi với partitiivi số ít: monta järveä)."
    ),
    GrammarFormula(
        id = "inessiivi_missa",
        level = "A1",
        category = "15 Cách · Địa điểm",
        titleVi = "15. Cách Inessiivi (Ở bên trong: -ssa/-ssä)",
        rulePattern = "Thân yếu + -ssa/-ssä (talo → talossa, pankki → pankissa, Suomi → Suomessa)",
        memoryTipVi = "Trả lời câu hỏi 'Missä?' (ở đâu, bên trong không gian kín) và dùng cho tháng trong năm (tammikuussa = vào tháng Giêng).",
        examples = listOf(
            "Asun kerrostalossa Tampereella." to "Tôi sống trong chung cư ở Tampere.",
            "Kurssi alkaa syyskuussa." to "Khóa học bắt đầu vào tháng Chín."
        ),
        commonMistakeVi = "❌ Tamperessa / pankkissa → ✅ Tampereella / pankissa (một số thành phố Phần Lan dùng -lla/-llä như Tampereella, Vantaalla)."
    ),
    GrammarFormula(
        id = "elatiivi_mista",
        level = "A1",
        category = "15 Cách · Địa điểm",
        titleVi = "16. Cách Elatiivi (Từ bên trong ra / về chủ đề gì: -sta/-stä)",
        rulePattern = "Thân yếu + -sta/-stä (kauppa → kaupasta, koti → kodista, elokuva → elokuvasta)",
        memoryTipVi = "Trả lời 'Mistä?' (từ đâu ra, nói về cái gì, làm bằng chất liệu gì, thích cái gì: tykätä/pitää + -sta/-stä).",
        examples = listOf(
            "Tulen juuri kaupasta." to "Tôi vừa đi siêu thị về.",
            "Puhumme suomen kielestä." to "Chúng tôi đang nói về tiếng Phần Lan."
        ),
        commonMistakeVi = "❌ tulen kaupassa / tykkään kahvi → ✅ tulen kaupasta / tykkään kahvista."
    ),
    GrammarFormula(
        id = "illatiivi_mihin",
        level = "A2",
        category = "15 Cách · Địa điểm",
        titleVi = "17. Cách Illatiivi (Đi vào bên trong / hướng tới: -Vn, -hVn, -seen)",
        rulePattern = "1 nguyên âm ngắn → kéo dài + n (taloon, kouluun) | 1 âm tiết / 2 nguyên âm → -hVn (maahan, työhön) | đuôi -e → -seen (huoneeseen)",
        memoryTipVi = "Trả lời 'Mihin?' (vào đâu?), luôn giữ bậc MẠNH (pankkiin, kauppaan). Số nhiều dùng -hin / -siin (kauppoihin, huoneisiin).",
        examples = listOf(
            "Menen illalla kirjastoon." to "Buổi tối tôi đi vào thư viện.",
            "Saavumme Helsinkiin kello viisi." to "Chúng tôi đến Helsinki lúc 5 giờ."
        ),
        commonMistakeVi = "❌ menen kaupaan / huoneen → ✅ menen kauppaan / huoneeseen (illatiivi giữ bậc mạnh, từ -e dùng -seen)."
    ),
    GrammarFormula(
        id = "adessiivi_milla",
        level = "A1",
        category = "15 Cách · Địa điểm",
        titleVi = "18. Cách Adessiivi (Trên bề mặt / công cụ / sở hữu: -lla/-llä)",
        rulePattern = "Thân yếu + -lla/-llä (pöytä → pöydällä, bussi → bussilla, minä → minulla)",
        memoryTipVi = "4 nghĩa vàng của -lla/-llä: (1) trên bề mặt/ngoài trời (pöydällä, torilla), (2) phương tiện/công cụ (bussilla, kortilla), (3) sở hữu (minulla on), (4) thời điểm (aamulla, kesällä).",
        examples = listOf(
            "Menen töihin bussilla." to "Tôi đi làm bằng xe buýt.",
            "Avaimet ovat pöydällä." to "Chìa khóa ở trên bàn."
        ),
        commonMistakeVi = "❌ menen bussissa töihin → ✅ menen bussilla töihin (phương tiện đi lại dùng -lla/-llä)."
    ),
    GrammarFormula(
        id = "ablatiivi_milta",
        level = "A2",
        category = "15 Cách · Địa điểm",
        titleVi = "19. Cách Ablatiivi (Từ trên mặt xuống / từ ai đó / cảm giác: -lta/-ltä)",
        rulePattern = "Thân yếu + -lta/-ltä (asema → asemalta, ystävä → ystävältä, hyvä → hyvältä)",
        memoryTipVi = "Đi với động từ nhận/hỏi từ người khác (saada/kysyä ystävältä) và động từ giác quan (näyttää/maistua/kuulostaa hyvältä).",
        examples = listOf(
            "Sain viestin opettajalta." to "Tôi nhận được tin nhắn từ giáo viên.",
            "Tämä keitto maistuu todella hyvältä!" to "Món súp này nếm thật ngon!"
        ),
        commonMistakeVi = "❌ keitto maistuu hyvä → ✅ keitto maistuu hyvältä (maistua, näyttää, tuntua luôn đòi -lta/-ltä)."
    ),
    GrammarFormula(
        id = "allatiivi_mille",
        level = "A2",
        category = "15 Cách · Địa điểm",
        titleVi = "20. Cách Allatiivi (Lên bề mặt / đưa cho ai: -lle)",
        rulePattern = "Thân yếu + -lle (pöytä → pöydälle, asema → asemalle, ystävä → ystävälle)",
        memoryTipVi = "Không cần đổi a/ä vì đuôi -lle chỉ có nguyên âm trung tính e! Dùng khi đưa/nói/gửi cho người nào đó (antaa/soittaa/lähettää + -lle).",
        examples = listOf(
            "Lähetin sähköpostin vuokranantajalle." to "Tôi đã gửi email cho chủ nhà.",
            "Laita laukku pöydälle." to "Hãy đặt túi lên bàn."
        ),
        commonMistakeVi = "❌ soitin ystävää / ystävän → ✅ soitin ystävälle (soittaa = gọi điện cho ai luôn dùng -lle)."
    ),
    GrammarFormula(
        id = "essiivi_mina",
        level = "B1",
        category = "15 Cách · Biến cách",
        titleVi = "21. Cách Essiivi (Với tư cách là / vào thứ ngày nào: -na/-nä)",
        rulePattern = "Thân MẠNH + -na/-nä (opettaja → opettajana, maanantai → maanantaina, lapsi → lapsena)",
        memoryTipVi = "Dùng cho: (1) ngày trong tuần & năm (tiistaina, tänä vuonna), (2) vai trò/trạng thái tạm thời (työskentelen sairaanhoitajana, olen väsyneenä).",
        examples = listOf(
            "Työskentelen kokkina ravintolassa." to "Tôi làm việc với vai trò đầu bếp ở nhà hàng.",
            "Tapaamme perjantaina kello kuusi." to "Chúng ta gặp nhau vào thứ Sáu lúc 6 giờ."
        ),
        commonMistakeVi = "❌ maanantaissa / kokina → ✅ maanantaina / kokkina (essiivi dùng thân mạnh và dùng cho các thứ trong tuần)."
    ),
    GrammarFormula(
        id = "translatiivi_miksi",
        level = "B1",
        category = "15 Cách · Biến cách",
        titleVi = "22. Cách Translatiivi (Biến đổi thành / dự định đến hạn / ngôn ngữ: -ksi)",
        rulePattern = "Thân yếu + -ksi (opettaja → opettajaksi, hyvä → hyväksi, suomi → suomeksi)",
        memoryTipVi = "Diễn tả sự thay đổi (tulla/muuttua + -ksi), hạn chót (perjantaiksi = trước thứ Sáu), và 'bằng ngôn ngữ nào' (suomeksi, vietnamiksi).",
        examples = listOf(
            "Miten tämä sanotaan suomeksi?" to "Cái này nói bằng tiếng Phần Lan thế nào?",
            "Ilma muuttui kylmäksi." to "Thời tiết đã trở nên lạnh."
        ),
        commonMistakeVi = "❌ suomella / opiskelen lääkäri → ✅ suomeksi / opiskelen lääkäriksi."
    ),
    GrammarFormula(
        id = "abessiivi_ilman",
        level = "B2",
        category = "15 Cách · Biến cách",
        titleVi = "23. Cách Abessiivi (Không có / không làm gì: -tta/-ttä)",
        rulePattern = "Thân yếu + -tta/-ttä (raha → rahatta, syy → syyttä) và đặc biệt hay gặp ở động từ -matta/-mättä",
        memoryTipVi = "Với danh từ văn nói hay dùng 'ilman + partitiivi' (ilman rahaa), còn trong động từ (-matta/-mättä) thì CỰC kỳ thông dụng ở B1–B2.",
        examples = listOf(
            "Hän lähti kotoa syömättä aamupalaa." to "Anh ấy rời khỏi nhà mà chưa ăn sáng.",
            "Pärjään hyvin ilman autoa / autotta." to "Tôi xoay xở tốt mà không cần ô tô."
        ),
        commonMistakeVi = "❌ ilman autolla → ✅ ilman autoa (ilman luôn đi với partitiivi, không đi với -lla)."
    ),
    GrammarFormula(
        id = "komitatiivi_kanssa",
        level = "B2",
        category = "15 Cách · Biến cách",
        titleVi = "24. Cách Komitatiivi (Cùng với — văn viết trang trọng: -ine- + sở hữu)",
        rulePattern = "Thân số nhiều + -ine- + hậu tố sở hữu (vaimoineen, perheineen, suurine ikkunoineen)",
        memoryTipVi = "Thường gặp trên báo chí và văn viết B2; trong giao tiếp hằng ngày dùng 'genetiivi + kanssa' (perheensä kanssa).",
        examples = listOf(
            "Presidentti saapui puolisoineen." to "Tổng thống đến cùng phu nhân/phu quân.",
            "Talo suurine ikkunoineen on valoisa." to "Ngôi nhà với những khung cửa sổ lớn rất sáng."
        ),
        commonMistakeVi = "❌ puolisoine (thiếu hậu tố sở hữu) → ✅ puolisoineen (danh từ ở komitatiivi luôn gắn hậu tố sở hữu)."
    ),
    GrammarFormula(
        id = "instruktiivi_keino",
        level = "B2",
        category = "15 Cách · Biến cách",
        titleVi = "25. Cách Instruktiivi (Bằng cách / thành ngữ cố định: -in)",
        rulePattern = "Thân số nhiều + -in (jalan = đi bộ, omin käsin = bằng chính đôi tay, kaksin = hai người, näin = thế này)",
        memoryTipVi = "Không tự chế mới mà học theo cụm cố định cực phổ biến: jalan (đi bộ), omin silmin (tận mắt), kaikin tavoin (bằng mọi cách).",
        examples = listOf(
            "Menen kouluun jalan." to "Tôi đi bộ đến trường.",
            "Näin sen omin silmin." to "Tôi đã thấy tận mắt điều đó."
        ),
        commonMistakeVi = "❌ menen jalalla kouluun → ✅ menen jalan / kävellen kouluun."
    ),
    GrammarFormula(
        id = "omistusrakenne_minulla_on",
        level = "A1",
        category = "Cấu trúc câu",
        titleVi = "26. Cấu trúc sở hữu 'Có / Không có' (Minulla on / ei ole)",
        rulePattern = "Khẳng định: Chủ sở hữu (-lla/-llä) + on + Danh từ | Phủ định: Chủ sở hữu (-lla/-llä) + ei ole + Partitiivi",
        memoryTipVi = "Động từ 'olla' trong cấu trúc sở hữu LUÔN chia ở ngôi 3 số ít 'on' (kể cả khi sở hữu nhiều vật: Minulla on kaksi autoa).",
        examples = listOf(
            "Minulla on uusi pyörä." to "Tôi có một chiếc xe đạp mới.",
            "Meillä ei ole vielä koiraa." to "Nhà tôi vẫn chưa có chó."
        ),
        commonMistakeVi = "❌ Minulla ei ole auto / Minulla ovat kaksi lasta → ✅ Minulla ei ole autoa / Minulla on kaksi lasta."
    ),
    GrammarFormula(
        id = "omistusliite",
        level = "B1",
        category = "15 Cách · Biến cách",
        titleVi = "27. Hậu tố sở hữu (Omistusliite: -ni, -si, -nsa/-nsä, -mme, -nne)",
        rulePattern = "Gắn sau danh từ + đuôi cách (talo + ssa + ni = talossani; kirja + nsa = kirjansa); bỏ chữ -n/-t cuối trước khi gắn",
        memoryTipVi = "Ngôi 3 có 2 dạng: -nsa/-nsä dùng mọi nơi, còn -Vn (kéo dài nguyên âm cuối + n) dùng sau mọi đuôi cách kết thúc nguyên âm ngắn (talossaan = trong nhà của anh ấy).",
        examples = listOf(
            "Unohdin puhelimeni kotiin." to "Tôi quên điện thoại của mình ở nhà.",
            "Hän rakastaa perhettään." to "Cô ấy yêu gia đình của mình."
        ),
        commonMistakeVi = "❌ unohdin puhelimenni → ✅ unohdin puhelimeni (đuôi -n của genetiivi/akkusatiivi bị nuốt trước hậu tố sở hữu)."
    ),
    GrammarFormula(
        id = "demonstratiivipronominit",
        level = "A1",
        category = "Đại từ & Số từ",
        titleVi = "28. Đại từ chỉ định (tämä/nämä, tuo/nuo, se/ne)",
        rulePattern = "Gần người nói: tämä (này) / nämä | Xa: tuo (kia) / nuo | Đã nhắc tới / khẩu ngữ: se (đó) / ne",
        memoryTipVi = "Đại từ chỉ định đứng trước danh từ PHẢI chia cùng cách với danh từ (tässä talossa, tuosta kirjasta, niillä ihmisillä).",
        examples = listOf(
            "Tämä kahvi on kuumaa, mutta tuo tee on kylmää." to "Cà phê này nóng, còn trà kia lạnh.",
            "Asun tässä talossa." to "Tôi sống trong ngôi nhà này."
        ),
        commonMistakeVi = "❌ tämä talossa / tuo kirjasta → ✅ tässä talossa / tuosta kirjasta (phải đồng dạng cách)."
    ),
    GrammarFormula(
        id = "kysymyssanat",
        level = "A1",
        category = "Đại từ & Số từ",
        titleVi = "29. Từ để hỏi cơ bản & biến cách của mikä/kuka",
        rulePattern = "Mikä (cái gì) → mitä, minkä, missä, mistä, mihin | Kuka (ai) → ketä, kenen, kenellä, kenelle",
        memoryTipVi = "Thân biến cách của kuka là kene- (trừ partitiivi: ketä). Không dùng 'mikä' cho người (dùng kuka).",
        examples = listOf(
            "Kenelle sinä soitat?" to "Bạn đang gọi điện cho ai?",
            "Mistä kaupungista olet kotoisin?" to "Bạn đến từ thành phố nào?"
        ),
        commonMistakeVi = "❌ Kukalle sinä soitat? → ✅ Kenelle sinä soitat? (thân biến cách của kuka là kene-)."
    ),
    GrammarFormula(
        id = "refleksiivipronomini_itse",
        level = "B1",
        category = "Đại từ & Số từ",
        titleVi = "30. Đại từ phản thân 'itse' (tự mình / bản thân)",
        rulePattern = "itse + đuôi cách + hậu tố sở hữu (itseni, itseäni, itselleni, itseensä)",
        memoryTipVi = "Khi là tân ngữ hoặc đi với cách, 'itse' bắt buộc gắn hậu tố sở hữu theo chủ ngữ (Ostan itselleni takin = Tôi mua áo cho bản thân).",
        examples = listOf(
            "Tein tämän kakun itse." to "Tôi tự làm chiếc bánh này.",
            "Hän huolehtii itsestään hyvin." to "Cô ấy chăm sóc bản thân rất tốt."
        ),
        commonMistakeVi = "❌ hän huolehtii itsestä → ✅ hän huolehtii itsestään (phải gắn hậu tố sở hữu tương ứng chủ ngữ)."
    ),
    GrammarFormula(
        id = "objekti_totaali",
        level = "B1",
        category = "Tân ngữ (Objekti)",
        titleVi = "31. Tân ngữ toàn phần (Totaaliobjekti: -n / nominatiivi / -t)",
        rulePattern = "Khẳng định + hành động hoàn tất: số ít → -n (luin kirjan) | sau bị động/mệnh lệnh/täytyy → nominatiivi (Lue kirja!) | số nhiều → -t (ostin kengät)",
        memoryTipVi = "Cực quan trọng ở B1: Sau câu mệnh lệnh (Osta lippu!), bị động (Kirja luetaan) và cấu trúc täytyy (Minun täytyy ostaa lippu), tân ngữ toàn phần số ít KHÔNG có -n!",
        examples = listOf(
            "Ostin uuden puhelimen eilen." to "Hôm qua tôi đã mua một chiếc điện thoại mới.",
            "Minun täytyy ostaa uusi puhelin." to "Tôi phải mua một chiếc điện thoại mới."
        ),
        commonMistakeVi = "❌ Minun täytyy ostaa uuden puhelimen → ✅ Minun täytyy ostaa uusi puhelin (sau täytyy tân ngữ toàn phần bỏ -n)."
    ),
    GrammarFormula(
        id = "objekti_partitiivi",
        level = "A2",
        category = "Tân ngữ (Objekti)",
        titleVi = "32. Tân ngữ bộ phận (Partitiiviobjekti: -a/-ä, -ta/-tä)",
        rulePattern = "Dùng khi: (1) Câu phủ định (ei), (2) Hành động đang diễn ra/chưa xong, (3) Vật không đếm được, (4) Động từ partitiivi (rakastaa, auttaa, odottaa, katsoa)",
        memoryTipVi = "Thấy 'ei' là 99% tân ngữ phải chuyển sang Partitiivi! So sánh: Luen kirjaa (đang đọc) vs. Luen kirjan (đọc hết).",
        examples = listOf(
            "En ymmärrä tätä sanaa." to "Tôi không hiểu từ này.",
            "Autan ystävää muutossa." to "Tôi giúp bạn chuyển nhà."
        ),
        commonMistakeVi = "❌ En ostanut kirjan → ✅ En ostanut kirjaa (câu phủ định luôn dùng Partitiivi cho tân ngữ)."
    )
)
