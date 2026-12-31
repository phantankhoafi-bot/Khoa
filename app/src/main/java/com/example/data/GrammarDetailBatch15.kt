package com.example.data

/**
 * Batch 15 of 16 (Formulas #113–#120):
 * Clitics -han/-pa, negative conjunction eikä, correlatives, indirect questions, zero person, evaluation/emphasis, telling time, days/months/seasons.
 */
internal val grammarDetailBatch15: Map<String, GrammarFormulaDetail> = mapOf(
    "liitepartikkeli_han_pa" to GrammarFormulaDetail(
        formulaId = "liitepartikkeli_han_pa",
        meaningAndUsageVi = """
            Hậu tố sắc thái -han / -hän và -pa / -pä (cùng -s) là "gia vị cảm xúc" độc đáo của tiếng Phần Lan, tương đương với các tiểu từ cuối câu tiếng Việt như "đấy thôi, nhỉ, mà, chứ còn gì, thật là, đi nào!".
            • -han / -hän: nhắc điều cả hai đã biết ("chẳng phải ... sao / đấy thôi"), làm mềm câu hỏi/mệnh lệnh cho lịch sự hơn, hoặc tự hỏi bâng quơ ("không biết ... nhỉ?").
            • -pa / -pä: bày tỏ sự ngạc nhiên, cảm thán ("thật là ... quá!"), hoặc thúc giục thân mật ("nào / đi nhé!").
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Chọn đúng hòa âm nguyên âm",
                "• Có a, o, u → -han / -pa (Onhan, Onpa, Olipa, Tulehan, Tulepa, Huomennahan).\n• Có ä, ö, y hoặc chỉ có i, e → -hän / -pä (Tämähän, Menepä, Eihän, Missähän, Sitäpä)."
            ),
            GrammarFormationStep(
                "Bước 2: Gắn vào TỪ ĐẦU TIÊN (hoặc cụm đầu tiên) của mệnh đề",
                "Khác với -kin có thể gắn vào bất kỳ từ nào, -han/-hän và -pa/-pä luôn gắn vào TỪ ĐẦU MỆNH ĐỀ: 'Onhan sinulla avaimet?', 'Tämähän on helppoa!', 'Onpa tänään kylmä!'."
            ),
            GrammarFormationStep(
                "Bước 3: Thứ tự xếp chồng khi gặp -ko/-kö hoặc -kin/-kaan",
                "Luôn gắn -han/-hän và -pa/-pä SAU -ko/-kö và -kin/-kaan: on + ko + han → Onkohan...? (Liệu có ... không nhỉ?); ei + pä + hän → Eipähän; tule + pa + s → Tulepas! (Lại đây nào!)."
            ),
            GrammarFormationStep(
                "Bước 4: Chọn đúng sắc thái theo loại câu",
                "• Câu kể + -han: nhắc nhở/giải thích ('Minähän sanoin!' = Tôi đã bảo rồi mà!).\n• Câu hỏi + -han: hỏi nhẹ nhàng/tự hỏi ('Missähän puhelimeni on?' = Không biết điện thoại tôi ở đâu nhỉ?; 'Voisitkohan auttaa?' = Bạn giúp chút được không nhỉ?).\n• Mệnh lệnh + -han/-pa: lời mời thân thiện ('Istuhan alas!' = Ngồi xuống đi nào!; 'Katsopa tätä!' = Xem cái này này!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Các sắc thái chính của -han/-hän, -pa/-pä và -s",
                headers = listOf("Hậu tố", "Chức năng", "Ví dụ", "Nghĩa tự nhiên"),
                rows = listOf(
                    listOf("-han/-hän", "Nhắc điều đã biết", "Onhan kello jo viisi.", "Đã năm giờ rồi còn gì."),
                    listOf("-han/-hän", "Tự hỏi bâng quơ", "Onkohan kauppa auki?", "Không biết cửa hàng còn mở không nhỉ?"),
                    listOf("-han/-hän", "Nhờ lịch sự, nhẹ nhàng", "Voisithan sinä tulla.", "Bạn cũng có thể đến mà / đến nhé."),
                    listOf("-han/-hän", "Mệnh lệnh êm dịu", "Tulehan sisään!", "Vào trong đi nào!"),
                    listOf("-pa/-pä", "Cảm thán ngạc nhiên", "Onpa täällä lämmin!", "Ở đây ấm thật đấy!"),
                    listOf("-pa/-pä", "Thúc giục thân mật", "Katsopa tätä kuvaa!", "Nhìn tấm ảnh này xem này!"),
                    listOf("-s / -pas", "Thân mật, gần gũi", "Mitäs kuuluu? / Tulepas!", "Có chuyện gì thế? / Lại đây nào!")
                )
            )
        ),
        exceptionsVi = listOf(
            "Không gắn -han/-hän hay -pa/-pä vào giữa hoặc cuối câu nếu từ đó không phải từ đầu mệnh đề (VD: nói 'Onhan tämä hyvää', KHÔNG nói *Tämä on hyväähan).",
            "Cẩn thận khi dùng '-han/-hän' trong lời nhắc với người lạ: nếu nhấn giọng gắt ('Minähän sanoin jo!' = Tôi đã nói rồi mà!), câu có thể mang sắc thái bực mình. Khi muốn lịch sự tối đa với người lạ, kết hợp '-kohan/-köhän' với Konditionaali ('Voisittekohan auttaa?')."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Onpa** tänään ihana aurinkoinen sää!", "Hôm nay trời nắng đẹp thật đấy!", "-pa gắn vào 'on' để cảm thán."),
            GrammarRichExample("Dễ", "**Onhan** sinulla avaimet mukana?", "Bạn có mang theo chìa khóa rồi đúng không?", "-han nhắc lại / xác nhận điều hiển nhiên."),
            GrammarRichExample("Trung bình", "**Missähän** minun silmälasini oikein ovat?", "Không biết kính mắt của tôi ở đâu rồi nhỉ?", "Từ hỏi 'missä' + -hän diễn đạt tự hỏi."),
            GrammarRichExample("Trung bình", "**Olipa** mukava nähdä sinua pitkästä aikaa!", "Gặp lại bạn sau bao lâu thật là vui quá!", "Quá khứ 'oli' + -pa (có o → -pa)."),
            GrammarRichExample("Khó", "**Voisittekohan** lähettää minulle vielä kopion laskusta?", "Không biết quý vị có thể gửi thêm cho tôi bản sao hóa đơn được không ạ?", "Konditionaali + -ko + -han = câu nhờ cực kỳ lịch sự."),
            GrammarRichExample("Khó", "**Eihän** meillä ole vielä mikään kiire, **istuhan** hetki ja juo kahvia.", "Chúng ta đâu có vội gì đâu, cứ ngồi xuống một lát uống cà phê đi nào.", "Eihän (đâu có ... mà) và Istuhan (lời mời thân thiện).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Tämähan on todella helppoa!",
                rightFi = "Tämähän on todella helppoa!",
                reasonVi = "'tämä' chứa nguyên âm trước 'ä' nên BẮT BUỘC dùng '-hän', không dùng '-han'."
            ),
            GrammarMistakeItem(
                wrongFi = "Onkopa kauppa vielä auki?",
                rightFi = "Onkohan kauppa vielä auki?",
                reasonVi = "Để hỏi bâng quơ 'không biết ... có ... không nhỉ', phải dùng '-ko + -han' (Onkohan), không dùng '-pa'."
            ),
            GrammarMistakeItem(
                wrongFi = "Tämä on hyväpä ruoka!",
                rightFi = "Onpa tämä hyvää ruokaa!",
                reasonVi = "Hậu tố cảm thán '-pa/-pä' gắn vào động từ/từ đứng ĐẦU câu ('Onpa...'), không gắn vào tính từ giữa câu."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Onpa kylmä! (-pa) vs. Onhan täällä kylmä (-han)",
                differenceVi = "'Onpa kylmä!' là tiếng thốt ra bất ngờ ('Ôi lạnh thật đấy!'); còn 'Onhan täällä kylmä' là lời thừa nhận/nhắc lại điều ai cũng biết ('Ở đây thì đúng là lạnh thật mà').",
                exampleFi = "Onpa täällä kaunista! ↔ Onhan täällä kaunista, mutta tuulee.",
                exampleVi = "Ở đây đẹp quá đi mất! ↔ Ở đây thì đẹp thật đấy, nhưng có gió."
            )
        ),
        registerComparisonVi = "Các hậu tố -han/-hän và -pa/-pä rất phổ biến trong văn nói, email thân thiện và giao tiếp hàng ngày (Onpa kiva!, Voisitkohan...). Trong báo cáo khoa học hoặc bài luận trang trọng, hạn chế dùng -pa/-pä và -s, nhưng -han/-hän vẫn dùng được tiết chế trong bài bình luận báo chí.",
        registerPairs = listOf(
            "Voisitkohan auttaa minua?" to "Voisiks sä auttaa mua?",
            "Mitä sinulle kuuluu?" to "Mitäs sulle kuuluu?",
            "Minähän kerroin siitä jo." to "Mähän kerroin siit jo."
        ),
        memoryTipDetailedVi = "Nhớ 2 chữ dễ hình dung: '-PA' = 'PÀ ƠI!' (cảm thán bất ngờ: Onpa kylmä!), '-HAN' = 'HẲN LÀ / NHỈ' (nhắc điều đã biết: Onhan... / tự hỏi: Onkohan...). Cả hai luôn đậu trên TỪ ĐẦU CÂU!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển câu 'Tämä kakku on tosi hyvää' thành câu cảm thán bắt đầu bằng 'Onpa...':",
                answerFi = "Onpa tämä kakku hyvää!",
                explanationVi = "Đưa động từ 'on' lên đầu câu và gắn '-pa' (Onpa)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Hoàn thành câu tự hỏi lịch sự với '-ko' + '-han/-hän': '___ (sataa) huomenna?'",
                answerFi = "Sataakohan",
                explanationVi = "sataa + -ko + -han → Sataakohan huomenna? (Không biết ngày mai trời có mưa không nhỉ?)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Gắn đúng '-han' hoặc '-hän' vào đầu câu: '___ (sinä) tiedät tämän jo!'",
                answerFi = "Sinähän",
                explanationVi = "'sinä' có nguyên âm trước 'ä' → Sinähän tiedät tämän jo! (Bạn biết chuyện này rồi mà!)."
            )
        )
    ),

    "eika_kieltokonjunktio" to GrammarFormulaDetail(
        formulaId = "eika_kieltokonjunktio",
        meaningAndUsageVi = """
            Trong tiếng Phần Lan, khi muốn nối vế phủ định thứ hai với nghĩa "và không / cũng không", người bản xứ KHÔNG tách rời "ja en / ja ei" mà gộp chúng thành liên từ phủ định: enkä, etkä, eikä, emmekä, ettekä, eivätkä (và mệnh lệnh cấm: äläkä, älkääkä).
            Cấu trúc này vừa ngắn gọn, vừa giữ đúng âm điệu tự nhiên của tiếng Phần Lan, và chia theo ĐÚNG NGÔI của vế phủ định đứng sau.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Ghép động từ phủ định (6 ngôi) + -kä",
                "en + kä → enkä | et + kä → etkä | ei + kä → eikä | emme + kä → emmekä | ette + kä → ettekä | eivät + kä → eivätkä. Mệnh lệnh: äläkä (đừng... và đừng...), älkääkä (các bạn đừng...)."
            ),
            GrammarFormationStep(
                "Bước 2: Trường hợp 1 — Nối hai danh từ / tân ngữ (lược động từ lặp)",
                "Nếu cùng một động từ, chỉ cần nêu động từ ở vế 1: 'En juo kahvia enkä teetä.' (Tôi không uống cà phê cũng không uống trà). Vế sau vẫn giữ Partitiivi!"
            ),
            GrammarFormationStep(
                "Bước 3: Trường hợp 2 — Nối hai hành động cùng chủ ngữ (KHÔNG cần dấu phẩy)",
                "'Hän ei soittanut eikä lähettänyt viestiä.' (Anh ấy đã không gọi điện cũng không nhắn tin). Chú ý động từ sau 'eikä' chia ở dạng phủ định (không có đuôi ngôi!)."
            ),
            GrammarFormationStep(
                "Bước 4: Trường hợp 3 — Nối hai mệnh đề KHÁC chủ ngữ (CÓ dấu phẩy trước enkä/eikä!)",
                "'Minä en tule, eikä Pekka pääse.' (Tôi không đến, và Pekka cũng không đi được). Hoặc rút gọn: 'Hän ei ehtinyt, enkä minäkään.' (Anh ấy không kịp, và tôi cũng không)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng 6 ngôi liên từ phủ định (ja + kieltoverbi)",
                headers = listOf("Ngôi", "Liên từ phủ định", "Ví dụ (cùng động từ)", "Nghĩa"),
                rows = listOf(
                    listOf("minä", "enkä", "En polta enkä juo.", "Tôi không hút thuốc và không uống rượu."),
                    listOf("sinä", "etkä", "Et soittanut etkä tullut.", "Bạn đã không gọi cũng không đến."),
                    listOf("hän / se", "eikä", "Hän ei näe eikä kuule.", "Ông ấy không thấy cũng không nghe."),
                    listOf("me", "emmekä", "Emme tiedä emmekä arvaa.", "Chúng tôi không biết cũng không đoán."),
                    listOf("te", "ettekä", "Ette kysyneet ettekä sanoneet.", "Các bạn đã không hỏi cũng không nói."),
                    listOf("he", "eivätkä", "He eivät tulleet eivätkä ilmoittaneet.", "Họ không đến cũng không báo."),
                    listOf("Mệnh lệnh", "äläkä / älkääkä", "Älä huoli äläkä kiirehdi!", "Đừng lo và cũng đừng vội!")
                )
            )
        ),
        exceptionsVi = listOf(
            "Liên từ phủ định luôn có đuôi '-kä' (KHÔNG biến thành '-ka' theo hòa âm nguyên âm: luôn viết 'enkä, eikä, eivätkä').",
            "Khi dùng sau câu khẳng định, 'eikä' có thể nối ý tương phản 'và không / mà không': 'Odotin tunnin, eikä bussi silti tullut' (Tôi đã đợi cả tiếng, vậy mà xe buýt vẫn không tới).",
            "Khi dùng với chủ ngữ 'me' văn nói (bị động), người Phần Lan dùng 'eikä': 'Me ei käyty siellä eikä nähty ketään'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "En juo kahvia **enkä** teetä illalla.", "Buổi tối tôi không uống cà phê cũng không uống trà.", "Ngôi 'minä' → enkä; cả hai danh từ đều ở Partitiivi."),
            GrammarRichExample("Dễ", "Hän ei soittanut **eikä** vastannut viestiini.", "Anh ấy đã không gọi điện cũng không trả lời tin nhắn của tôi.", "Cùng chủ ngữ 'hän' → không cần dấu phẩy trước eikä."),
            GrammarRichExample("Trung bình", "Emme löytäneet avaimia **emmekä** muistaneet, mihin jätimme ne.", "Chúng tôi không tìm thấy chìa khóa và cũng không nhớ đã để chúng ở đâu.", "Ngôi 'me' → emmekä + NUT-partisiippi số nhiều muistaneet."),
            GrammarRichExample("Trung bình", "Älä unohda passia **äläkä** jätä lippua kotiin!", "Đừng quên hộ chiếu và đừng để quên vé ở nhà nhé!", "Mệnh lệnh cấm số ít → äläkä."),
            GrammarRichExample("Khó", "Sää oli kylmä, **eikä** kukaan halunnut lähteä ulos kävelylle.", "Trời lạnh, và chẳng ai muốn ra ngoài đi dạo cả.", "Hai mệnh đề khác chủ ngữ → có dấu phẩy trước eikä."),
            GrammarRichExample("Khó", "He eivät ole käyneet Lapissa **eivätkä** suunnittele matkaa sinne tänä vuonna.", "Họ chưa từng tới Lapland và cũng không lên kế hoạch đi tới đó trong năm nay.", "Ngôi 'he' → eivätkä.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "En syö lihaa ja en kalaa.",
                rightFi = "En syö lihaa enkä kalaa.",
                reasonVi = "Không viết rời 'ja en' trong tiếng Phần Lan tự nhiên; gộp thành 'enkä'."
            ),
            GrammarMistakeItem(
                wrongFi = "En juo kahvia eikä teetä.",
                rightFi = "En juo kahvia enkä teetä.",
                reasonVi = "Liên từ phủ định PHẢI chia khớp với chủ ngữ của câu! Chủ ngữ là 'minä' (en juo) nên phải dùng 'enkä', không dùng 'eikä' cho mọi ngôi!"
            ),
            GrammarMistakeItem(
                wrongFi = "Hän ei tullut eikä soitti.",
                rightFi = "Hän ei tullut eikä soittanut.",
                reasonVi = "Vì 'eikä' đã mang trợ từ phủ định 'ei', động từ quá khứ đi sau nó phải ở dạng NUT-partisiippi ('soittanut'), không chia quá khứ khẳng định ('soitti')."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "tai / vai vs. eikä",
                differenceVi = "Trong câu phủ định, nối hai yếu tố bị loại trừ thường dùng 'enkä/eikä' (= neither... nor...) hoặc 'tai' (chấp nhận được nhưng 'eikä' nhấn mạnh rõ hơn là cả hai đều không).",
                exampleFi = "En omista autoa enkä polkupyörää.",
                exampleVi = "Tôi không sở hữu ô tô và cũng không có xe đạp."
            )
        ),
        registerComparisonVi = "Cả văn viết và văn nói đều dùng 'enkä, etkä, eikä'. Riêng trong văn nói, ngôi 'me' dùng 'eikä' ('Me ei syöty eikä juotu') và ngôi 'ne' cũng dùng 'eikä' ('Ne ei tullu eikä soittanu') thay cho 'emmekä / eivätkä'.",
        registerPairs = listOf(
            "Me emme tulleet emmekä soittaneet." to "Me ei tultu eikä soitettu.",
            "He eivät tiedä eivätkä välitä." to "Ne ei tiiä eikä välitä.",
            "Minä en halua enkä jaksa." to "Mä en haluu enkä jaksa."
        ),
        memoryTipDetailedVi = "Mẹo sống còn: Hễ định viết 'ja + en/et/ei/emme/ette/eivät', XÓA chữ 'ja' đi rồi dán '-kä' vào đuôi từ phủ định! Nhớ chia đúng ngôi chủ ngữ ('En ... enkä', 'Emme ... emmekä')!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Điền liên từ phủ định đúng ngôi: 'Emme syö sokeria ___ valkoista jauhoa.'",
                answerFi = "emmekä",
                explanationVi = "Chủ ngữ là 'me' (Emme syö) nên phải chia liên từ phủ định cùng ngôi 'emmekä'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Nối hai câu bằng liên từ phủ định: 'Hän ei lukenut sähköpostia.' + 'Hän ei vastannut puhelimeen.'",
                answerFi = "Hän ei lukenut sähköpostia eikä vastannut puhelimeen.",
                explanationVi = "Gộp 'ja ei' thành 'eikä'; vì cùng chủ ngữ 'hän' nên không cần dấu phẩy."
            ),
            GrammarSelfCheckItem(
                promptVi = "Điền dạng đúng: 'Et kai unohtanut lompakkoa ___ puhelinta?'",
                answerFi = "etkä",
                explanationVi = "Chủ ngữ là 'sinä' (Et unohtanut) → etkä."
            )
        )
    ),

    "parikonjunktiot_seka_etta" to GrammarFormulaDetail(
        formulaId = "parikonjunktiot_seka_etta",
        meaningAndUsageVi = """
            Cặp liên từ song song (parikonjunktiot) giúp liên kết hai yếu tố ngang hàng một cách chặt chẽ, rõ ràng và giàu tính học thuật:
            • sekä ... että (vừa ... vừa / cả ... lẫn)
            • joko ... tai (hoặc ... hoặc)
            • ei ... eikä (không ... cũng không)
            • ei vain / ei ainoastaan ..., vaan myös (không chỉ ... mà còn)
            • niin ... kuin ... -kin (cả ... cũng như ...).
            Đây là "vũ khí ghi điểm" hàng đầu trong bài viết và bài nói YKI B1–B2.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Đảm bảo cấu trúc song song giữa vế A và vế B",
                "Hai thành phần đi sau mỗi nửa của cặp liên từ phải cùng từ loại và cùng cách ngữ pháp: 'sekä äidille että isälle' (cùng Allatiivi), 'joko tänään tai huomenna' (cùng trạng từ thời gian)."
            ),
            GrammarFormationStep(
                "Bước 2: Quy tắc dấu phẩy CHUẨN (Kotus)",
                "• KHÔNG đặt dấu phẩy trước 'että' trong 'sekä A että B' khi nối từ/cụm từ: 'Puhun sekä suomea että englantia.'\n• KHÔNG đặt dấu phẩy trước 'tai' trong 'joko A tai B' khi nối từ/cụm từ.\n• LUÔN đặt dấu phẩy trước 'vaan' trong 'ei vain A, vaan myös B'!"
            ),
            GrammarFormationStep(
                "Bước 3: Chia động từ khi 'sekä A että B' làm chủ ngữ",
                "Khi 'sekä A että B' làm chủ ngữ, động từ chia SỐ NHIỀU: 'Sekä Pekka että Liisa tulevat juhliin.' Còn với 'joko A tai B' (hai chủ ngữ số ít), động từ thường chia SỐ ÍT: 'Joko Pekka tai Liisa tulee hakemaan sinut.'"
            ),
            GrammarFormationStep(
                "Bước 4: Dùng 'ei ... eikä' nhớ chia đúng ngôi chủ ngữ",
                "'En pidä kylmästä enkä pimeästä.' (ngôi minä → en... enkä); 'Hän ei osaa ruotsia eikä saksaa.' (ngôi hän → ei... eikä); 'Ei kissa eikä koira halunnut ulos.' (chủ ngữ → ei... eikä)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "5 cặp liên từ song song quan trọng nhất",
                headers = listOf("Cặp liên từ", "Nghĩa", "Dấu phẩy?", "Ví dụ mẫu"),
                rows = listOf(
                    listOf("sekä ... että", "cả ... lẫn / vừa ... vừa", "KHÔNG phẩy trước että", "Opiskelen sekä kieltä että kulttuuria."),
                    listOf("joko ... tai", "hoặc ... hoặc", "KHÔNG phẩy (nối từ)", "Voimme tavata joko maanantaina tai tiistaina."),
                    listOf("ei ... eikä", "không ... cũng không", "KHÔNG phẩy (nối từ)", "En juo kahvia enkä teetä."),
                    listOf("ei vain ..., vaan myös", "không chỉ ..., mà còn", "CÓ phẩy trước vaan!", "Kurssi on ei vain hyödyllinen, vaan myös hauska."),
                    listOf("niin ... kuin ... -kin", "cả ... cũng như ...", "KHÔNG phẩy", "Tapahtuma sopii niin lapsille kuin aikuisillekin.")
                )
            )
        ),
        exceptionsVi = listOf(
            "Trong câu hỏi lựa chọn, cặp 'joko ... tai' đổi 'tai' thành 'vai' nếu hỏi chọn 1 trong 2: 'Menemmekö tänään vai huomenna?' (tuy nhiên trong câu hỏi ít dùng 'joko').",
            "Với 'ei vain ..., vaan myös ...', nếu có động từ chia ngôi thì đặt 'ei' ở đầu cụm động từ: 'Etätyö ei säästä vain aikaa, vaan vähentää myös stressiä.'"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Puhun **sekä** suomea **että** englantia.", "Tôi nói cả tiếng Phần Lan lẫn tiếng Anh.", "KHÔNG có dấu phẩy trước 'että'."),
            GrammarRichExample("Dễ", "Voimme mennä elokuviin **joko** perjantaina **tai** lauantaina.", "Chúng ta có thể đi xem phim vào thứ Sáu hoặc thứ Bảy.", "joko A tai B cùng Essiivi."),
            GrammarRichExample("Trung bình", "**Sekä** opettajat **että** opiskelijat olivat tyytyväisiä uuteen kirjastoon.", "Cả giáo viên lẫn học viên đều hài lòng với thư viện mới.", "Chủ ngữ kép với 'sekä... että' → động từ số nhiều 'olivat'."),
            GrammarRichExample("Trung bình", "Liikunta **ei** paranna **vain** fyysistä terveyttä, **vaan** se auttaa **myös** jaksamaan paremmin.", "Vận động không chỉ cải thiện sức khỏe thể chất, mà còn giúp duy trì năng lượng tốt hơn.", "Luôn có dấu phẩy trước 'vaan'."),
            GrammarRichExample("Khó", "Kulttuurikeskus tarjoaa toimintaa **niin** lapsille **kuin** ikäihmisille**kin**.", "Trung tâm văn hóa cung cấp hoạt động cho cả trẻ em cũng như người cao tuổi.", "niin A kuin B-kin (cùng Allatiivi -lle)."),
            GrammarRichExample("Khó", "**Ei** sade **eikä** kova tuuli estänyt heitä lähtemästä vaellukselle.", "Cả mưa lẫn gió mạnh đều không ngăn được họ lên đường đi bộ đường dài.", "Chủ ngữ phủ định kép với 'ei ... eikä' + động từ số ít 'estänyt'.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Pidän sekä kesästä ja talvesta.",
                rightFi = "Pidän sekä kesästä että talvesta.",
                reasonVi = "'sekä' LUÔN đi thành cặp với 'että', không đi với 'ja'."
            ),
            GrammarMistakeItem(
                wrongFi = "Opiskelen sekä kielioppia, että sanastoa.",
                rightFi = "Opiskelen sekä kielioppia että sanastoa.",
                reasonVi = "Trong cặp 'sekä ... että' nối hai từ/cụm từ, KHÔNG đặt dấu phẩy trước 'että' (khác với mệnh đề phụ 'Tiedän, että...')."
            ),
            GrammarMistakeItem(
                wrongFi = "Hän on ei vain ystävällinen vaan myös avulias.",
                rightFi = "Hän ei ole vain ystävällinen, vaan myös avulias.",
                reasonVi = "Phải có dấu phẩy trước 'vaan', và trong tiếng Phần Lan tự nhiên nên đưa 'ei' lên phủ định động từ 'ole' ('ei ole vain ..., vaan myös ...')."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "sekä A että B vs. A ja B",
                differenceVi = "'A ja B' trung tính; 'sekä A että B' nhấn mạnh đầy đủ cả hai mặt ngang bằng nhau, giúp bài viết YKI mạch lạc và trang trọng hơn.",
                exampleFi = "Puhun suomea ja ruotsia. ↔ Puhun sekä suomea että ruotsia.",
                exampleVi = "Tôi nói tiếng Phần và tiếng Thụy Điển. ↔ Tôi nói được cả tiếng Phần lẫn tiếng Thụy Điển."
            )
        ),
        registerComparisonVi = "Cặp 'sekä ... että', 'niin ... kuin ... -kin' và 'ei ainoastaan ..., vaan myös' mang màu sắc văn viết trang trọng/bán trang trọng, cực kỳ đắt giá trong bài thi viết YKI và thuyết trình. Trong văn nói thân mật, người ta hay dùng 'ja', 'joko... tai' và 'ei... eikä' hơn.",
        registerPairs = listOf(
            "Sekä lapset että aikuiset pitivät siitä." to "Sekä lapset että aikuiset tykkäs siitä.",
            "Tämä ei ole vain kallista, vaan myös hidasta." to "Tää ei oo pelkästään kallist, vaan myös hidast."
        ),
        memoryTipDetailedVi = "Nhớ bộ 4 cặp cố định: SEKÄ–ETTÄ (không phẩy!), JOKO–TAI, EI–EIKÄ, EI VAIN..., VAAN MYÖS (có phẩy trước vaan!). Hai vế phải cùng cách ngữ pháp như hai cánh cân!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Điền từ còn thiếu và kiểm tra dấu phẩy: 'Asunto on ___ valoisa ___ tilava.'",
                answerFi = "sekä ... että (Asunto on sekä valoisa että tilava.)",
                explanationVi = "Cặp 'sekä ... että' nối hai tính từ, không có dấu phẩy trước 'että'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chia động từ 'olla' đúng: 'Sekä äiti että isä ___ (olla) tänään kotona.'",
                answerFi = "ovat",
                explanationVi = "Hai chủ ngữ nối bằng 'sekä ... että' đi với động từ số nhiều 'ovat'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Sửa lỗi thiếu dấu phẩy và trật tự từ: 'Kurssi ei kehitä vain sanastoa vaan myös puhetaitoa.'",
                answerFi = "Kurssi ei kehitä vain sanastoa, vaan myös puhetaitoa.",
                explanationVi = "Bắt buộc đặt dấu phẩy trước liên từ tương phản 'vaan'."
            )
        )
    ),

    "epasuora_kysymys" to GrammarFormulaDetail(
        formulaId = "epasuora_kysymys",
        meaningAndUsageVi = """
            Câu hỏi gián tiếp (epäsuora kysymys) là câu hỏi được lồng vào trong một câu khác sau các động từ như tietää (biết), kysyä (hỏi), ihmetellä (tự hỏi), kertoa (kể/cho biết), selvittää (tìm hiểu), olla varma (chắc chắn):
            • Loại 1 (Có từ để hỏi: mikä, missä, milloin, miksi...): giữ nguyên từ để hỏi.
            • Loại 2 (Câu hỏi Có/Không — "liệu ... có ... không"): BẮT BUỘC dùng hậu tố -ko / -kö, TUYỆT ĐỐI KHÔNG dùng 'jos'! Đây là lỗi kinh điển nhất của người học dịch từ "if/whether" trong tiếng Anh.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Luôn đặt DẤU PHẨY giữa mệnh đề chính và câu hỏi gián tiếp",
                "En tiedä, missä hän asuu. | Kysyin, tuleeko hän. | Voitko kertoa, paljonko kello on?"
            ),
            GrammarFormationStep(
                "Bước 2: Loại 1 — Câu hỏi có từ để hỏi (mikä, kuka, missä, mihin, milloin, miten, miksi...)",
                "Giữ nguyên từ để hỏi ở đầu mệnh đề phụ, phía sau giữ trật tự Chủ ngữ – Động từ (S–V): 'Missä lähin apteekki on?' → 'Voitko kertoa, missä lähin apteekki on?'"
            ),
            GrammarFormationStep(
                "Bước 3: Loại 2 — Câu hỏi Có/Không → dùng -ko / -kö (CẤM dùng 'jos'!)",
                "Lấy động từ (hoặc từ muốn hỏi) đặt ngay sau dấu phẩy và gắn -ko/-kö: 'Tuleeko hän?' → 'En tiedä, tuleeko hän.' | 'Onko kauppa auki?' → 'Tarkistan, onko kauppa auki.'"
            ),
            GrammarFormationStep(
                "Bước 4: Chọn dấu câu cuối câu theo MỆNH ĐỀ CHÍNH",
                "Nếu mệnh đề chính là câu kể ('En tiedä, ...', 'Haluan tietää, ...') → kết thúc bằng DẤU CHẤM (.). Nếu mệnh đề chính là câu hỏi ('Tiedätkö, ...', 'Voitko kertoa, ...') → kết thúc bằng DẤU CHẤM HỎI (?)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Chuyển câu hỏi trực tiếp → Câu hỏi gián tiếp",
                headers = listOf("Câu hỏi trực tiếp", "Câu hỏi gián tiếp", "Chú ý"),
                rows = listOf(
                    listOf("Missä hän asuu?", "En tiedä, missä hän asuu.", "Có phẩy + dấu chấm cuối câu"),
                    listOf("Milloin juna lähtee?", "Tiedätkö, milloin juna lähtee?", "Mệnh đề chính hỏi → dấu ?"),
                    listOf("Tuleeko hän huomenna?", "En ole varma, tuleeko hän huomenna.", "Dùng -ko, KHÔNG dùng 'jos'!"),
                    listOf("Onko sinulla aikaa?", "Kysyin, onko sinulla aikaa.", "Giữ nguyên 'onko'"),
                    listOf("Eikö bussi tule?", "Ihmettelen, eikö bussi tule.", "Phủ định dùng 'eikö'"),
                    listOf("Miksi hän lähti?", "Kukaan ei tiedä, miksi hän lähti.", "Không đổi ngôi hay lùi thì!")
                ),
                footnoteVi = "Tiếng Phần Lan KHÔNG bắt buộc lùi thì như tiếng Anh! 'Kysyin, onko hän kotona' (Tôi đã hỏi xem anh ấy có ở nhà không) giữ nguyên 'onko' nếu việc đó vẫn đang xảy ra."
            )
        ),
        exceptionsVi = listOf(
            "Một số người bản xứ trong văn nói rất thân mật đôi khi nói nhầm theo tiếng Anh/Thụy Điển, nhưng trong ngữ pháp chuẩn và bài thi YKI, dùng 'jos' thay cho '-ko/-kö' trong câu hỏi gián tiếp luôn bị tính là SAI.",
            "Nếu câu hỏi gián tiếp có 2 lựa chọn ('liệu A hay B'), dùng '-ko/-kö ... vai': 'En tiedä, menemmekö bussilla vai junalla.' (Tôi không biết chúng ta đi bằng xe buýt hay tàu hỏa — dùng 'vai', không dùng 'tai'!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Voitko kertoa, **missä** lähin apteekki on?", "Bạn có thể cho biết hiệu thuốc gần nhất ở đâu không?", "Mệnh đề chính hỏi → kết thúc bằng '?'."),
            GrammarRichExample("Dễ", "En tiedä, **sataako** huomenna.", "Tôi không biết ngày mai trời có mưa không.", "Dùng 'sataako' (không dùng 'jos sataa')."),
            GrammarRichExample("Trung bình", "Kysyin opettajalta, **milloin** kurssin tulokset julkaistaan.", "Tôi đã hỏi giáo viên khi nào kết quả khóa học được công bố.", "Mệnh đề chính là câu kể → kết thúc bằng dấu chấm."),
            GrammarRichExample("Trung bình", "En ole vielä päättänyt, **ostanko** uuden vai käytetyn puhelimen.", "Tôi vẫn chưa quyết định xem nên mua điện thoại mới hay điện thoại cũ.", "Lựa chọn hai vế dùng '-ko ... vai'."),
            GrammarRichExample("Khó", "Haluaisin tiedustella, **olisiko** mahdollista siirtää haastatteluaikaa.", "Tôi muốn hỏi thăm liệu có thể dời lịch phỏng vấn được không.", "Mẫu email lịch sự YKI dùng Konditionaali + -ko (olisiko)."),
            GrammarRichExample("Khó", "Minua kiinnostaa tietää, **kuinka kauan** hakemuksen käsittely kestää.", "Tôi muốn biết quá trình xét duyệt hồ sơ kéo dài bao lâu.", "Cụm từ để hỏi 'kuinka kauan' + dấu chấm cuối câu.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "En tiedä, jos hän tulee tänään.",
                rightFi = "En tiedä, tuleeko hän tänään.",
                reasonVi = "Lỗi dịch từng chữ từ tiếng Anh ('if')! 'jos' chỉ dùng cho điều kiện ('nếu'). Câu hỏi gián tiếp Có/Không BẮT BUỘC dùng '-ko/-kö'."
            ),
            GrammarMistakeItem(
                wrongFi = "En tiedä, missä hän asuu?",
                rightFi = "En tiedä, missä hän asuu.",
                reasonVi = "Mệnh đề chính 'En tiedä' là câu trần thuật (không phải câu hỏi) nên phải kết thúc bằng DẤU CHẤM (.), không đặt dấu chấm hỏi."
            ),
            GrammarMistakeItem(
                wrongFi = "Kerro minulle onko tämä paikka vapaa.",
                rightFi = "Kerro minulle, onko tämä paikka vapaa.",
                reasonVi = "Trong tiếng Phần Lan, LUÔN có dấu phẩy ngăn cách trước mệnh đề phụ câu hỏi gián tiếp."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "En tiedä, tuleeko hän (câu hỏi gián tiếp) vs. Olen iloinen, jos hän tulee (điều kiện)",
                differenceVi = "'tuleeko' = liệu anh ấy có đến không (người nói chưa biết); 'jos hän tulee' = nếu anh ấy đến (đặt giả thiết điều kiện).",
                exampleFi = "Kysy häneltä, tuleeko hän. / Soita minulle, jos hän tulee.",
                exampleVi = "Hỏi anh ấy xem anh ấy có đến không. / Gọi cho tôi nếu anh ấy đến."
            )
        ),
        registerComparisonVi = "Trong văn viết và YKI, dùng đúng dấu phẩy, dấu chấm cuối câu và '-ko/-kö' (nhất là 'olisiko mahdollista...') là tiêu chí chấm điểm rất rõ. Trong văn nói, '-ko/-kö' thường đọc gọn lại nhưng cấu trúc không đổi ('En tiiä tuleeks se').",
        registerPairs = listOf(
            "En tiedä, tuleeko hän." to "En tiiä, tuleeks se.",
            "Tiedätkö, onko kauppa auki?" to "Tiiäksä, onks kauppa auki?",
            "Kysyin, milloin bussi lähtee." to "Mä kysyin, monelta bussi lähtee."
        ),
        memoryTipDetailedVi = "Cấm tuyệt đối chữ 'JOS' sau 'En tiedä / Kysyin / En ole varma'! Hễ trong đầu muốn dịch 'xem ... có ... không' → đặt DẤU PHẨY + ĐỘNG TỪ + '-ko/-kö' ngay lập tức!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Sửa lỗi trong câu sau: 'En ole varma, jos tämä bussi menee keskustaan?'",
                answerFi = "En ole varma, meneekö tämä bussi keskustaan.",
                explanationVi = "Hai lỗi: đổi 'jos ... menee' thành 'meneekö', và đổi dấu '?' thành dấu '.' vì mệnh đề chính là câu kể."
            ),
            GrammarSelfCheckItem(
                promptVi = "Ghép thành câu hỏi gián tiếp lịch sự bắt đầu bằng 'Haluaisin tietää, ...' cho câu 'Onko kurssilla vielä vapaita paikkoja?'",
                answerFi = "Haluaisin tietää, onko kurssilla vielä vapaita paikkoja.",
                explanationVi = "Đặt dấu phẩy, giữ 'onko', kết thúc bằng dấu chấm."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn 'tai' hay 'vai': 'En tiedä, sataako huomenna lunta ___ vettä.'",
                answerFi = "vai",
                explanationVi = "Trong câu hỏi lựa chọn (cả trực tiếp lẫn gián tiếp), luôn dùng 'vai'."
            )
        )
    ),

    "nollapersoona" to GrammarFormulaDetail(
        formulaId = "nollapersoona",
        meaningAndUsageVi = """
            Ngôi 0 / Chủ ngữ ẩn (nollapersoona) là cách diễn đạt rất đặc trưng của tiếng Phần Lan để nói chung chung về trải nghiệm, khả năng, nghĩa vụ hay tình huống của BẤT KỲ AI ("ở đây người ta / ai cũng có thể...", "nếu bạn luyện tập thì sẽ tiến bộ").
            Cách tạo cực kỳ đơn giản: KHÔNG nêu chủ ngữ (không dùng minä, sinä, hän, ihminen) và chia động từ ở NGÔI 3 SỐ ÍT CHỦ ĐỘNG (voi, saa, pitää, täytyy, oppii, huomaa, pääsee, tuntee...).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Bỏ trống hoàn toàn vị trí chủ ngữ",
                "Không dịch 'you' từ tiếng Anh sang 'sinä'! Thay vì *Täällä sinä voit uida, chỉ nói: 'Täällä voi uida.' (Ở đây có thể bơi)."
            ),
            GrammarFormationStep(
                "Bước 2: Chia động từ ở NGÔI 3 SỐ ÍT CHỦ ĐỘNG (thì nào cũng được)",
                "Hiện tại: Täällä saa kuvata. / Siellä ei saa polttaa. | Quá khứ: Ennen pystyi matkustamaan helpommin. | Konditionaali: Jos harjoittelisi enemmän, oppisi nopeammin."
            ),
            GrammarFormationStep(
                "Bước 3: Áp dụng quy tắc Tân ngữ của động từ CHỦ ĐỘNG (có đuôi -n!)",
                "Rất quan trọng: Vì động từ ngôi 0 là động từ CHỦ ĐỘNG (không phải bị động!), tân ngữ đếm được số ít ở câu khẳng định VẪN CÓ ĐUÔI -n (Genetiivi-Akkusatiivi): 'Täältä löytää hyvän ravintolan' (Từ đây có thể tìm thấy một nhà hàng ngon)."
            ),
            GrammarFormationStep(
                "Bước 4: Dùng với mệnh đề điều kiện/thời gian 'jos / kun'",
                "'Jos nukkuu hyvin, jaksaa paremmin.' (Nếu ngủ ngon thì sẽ có nhiều sức hơn.) | 'Kun muuttaa uuteen maahan, oppii paljon itsestään.' (Khi chuyển sang một đất nước mới, người ta học được nhiều về bản thân mình.)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Các động từ hay dùng nhất ở Ngôi 0 (Nollapersoona)",
                headers = listOf("Động từ (ngôi 3 sg.)", "Cấu trúc mẫu", "Nghĩa chung chung"),
                rows = listOf(
                    listOf("voi / ei voi", "Täällä voi opiskella rauhassa.", "Ở đây có thể học yên tĩnh."),
                    listOf("saa / ei saa", "Kirjastossa ei saa puhua kovaa.", "Trong thư viện không được nói to."),
                    listOf("pääsee", "Miten täältä pääsee asemalle?", "Từ đây làm sao đi ra nhà ga được?"),
                    listOf("löytää / näkee", "Tornista näkee koko kaupungin.", "Từ tháp có thể nhìn thấy cả thành phố."),
                    listOf("oppii / jaksaa", "Jos harjoittelee, oppii nopeasti.", "Nếu luyện tập thì sẽ học nhanh."),
                    listOf("tuntuu / väsyy", "Pimeällä väsyy helposti.", "Trời tối thì dễ cảm thấy mệt.")
                )
            )
        ),
        exceptionsVi = listOf(
            "Đại từ phản thân ứng với chủ ngữ ẩn (ngôi 0) là dạng ngôi 3 'itse + -nsa/-nsä' và tính từ 'oma': 'Lomalla voi rentoutua ja pitää huolta itsestään' (Vào kỳ nghỉ, ai cũng có thể thư giãn và chăm sóc bản thân).",
            "Không dùng ngôi 0 khi bạn thực sự đang nói riêng về ĐỐI PHƯƠNG cụ thể — khi đó hãy dùng 'sinä' bình thường ('Sinä voit istua tähän' = Mời bạn ngồi chỗ này)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Täällä **voi** maksaa sekä kortilla että käteisellä.", "Ở đây có thể thanh toán cả bằng thẻ lẫn tiền mặt.", "Ngôi 0 với 'voi' — không có chủ ngữ."),
            GrammarRichExample("Dễ", "Museossa **ei saa** koskea taideteoksiin.", "Trong bảo tàng không được chạm vào các tác phẩm nghệ thuật.", "Cấm chung cho mọi người: ei saa."),
            GrammarRichExample("Trung bình", "Anteeksi, miten täältä **pääsee** rautatieasemalle?", "Xin lỗi, từ đây đi ra ga tàu hỏa bằng cách nào ạ?", "Cách hỏi đường chuẩn bản xứ nhất!"),
            GrammarRichExample("Trung bình", "Jos **lukee** joka päivä uutisia, **oppii** nopeasti uutta sanastoa.", "Nếu đọc tin tức mỗi ngày thì sẽ học từ vựng mới rất nhanh.", "Cả hai mệnh đề đều dùng ngôi 0."),
            GrammarRichExample("Khó", "Näköalatornista **näkee** kirkkaalla säällä koko **kaupungin**.", "Từ tháp quan sát vào ngày trời quang có thể thấy toàn bộ thành phố.", "Chú ý tân ngữ 'koko kaupungin' có đuôi -n!"),
            GrammarRichExample("Khó", "Jos **yrittää** tehdä liikaa kerralla, **väsyy** helposti ja **menettää** motivaationsa.", "Nếu cố làm quá nhiều việc cùng lúc thì rất dễ mệt mỏi và mất động lực.", "Đại từ sở hữu tương ứng với ngôi 0 là ngôi 3 (-nsa).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Suomessa sinä voit juoda hanavettä.",
                rightFi = "Suomessa voi juoda hanavettä.",
                reasonVi = "Khi nói chân lý/thông tin chung cho mọi người, tiếng Phần Lan bỏ trống chủ ngữ và dùng ngôi 0 ('voi'), không dịch chữ 'you' từ tiếng Anh thành 'sinä'."
            ),
            GrammarMistakeItem(
                wrongFi = "Täältä löytää hyvä kahvila.",
                rightFi = "Täältä löytää hyvän kahvilan.",
                reasonVi = "Ngôi 0 dùng động từ CHỦ ĐỘNG (löytää), nên tân ngữ đếm được số ít vẫn PHẢI có đuôi -n ('hyvän kahvilan'). Chỉ thể bị động ('löydetään') mới bỏ -n."
            ),
            GrammarMistakeItem(
                wrongFi = "Jos harjoittelet säännöllisesti, oppii nopeasti.",
                rightFi = "Jos harjoittelee säännöllisesti, oppii nopeasti.",
                reasonVi = "Giữ nhất quán ngôi 0 ở cả hai vế ('harjoittelee... oppii'), tránh vế trước chia ngôi 2 'sinä' vế sau lại nhảy sang ngôi 3."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Ngôi 0 (Nollapersoona) vs. Bị động (Passiivi)",
                differenceVi = "Bị động nhấn mạnh tập thể/xã hội làm hành động gì ('Suomessa puhutaan suomea' = Ở Phần Lan người ta nói tiếng Phần Lan). Ngôi 0 nhấn mạnh trải nghiệm/khả năng của từng cá nhân bất kỳ khi rơi vào hoàn cảnh đó ('Suomessa voi opiskella suomea' = Ở Phần Lan ai cũng có thể học tiếng Phần Lan).",
                exampleFi = "Kirjastossa lainataan kirjoja. ↔ Kirjastossa saa lainata kirjoja.",
                exampleVi = "Ở thư viện sách được mượn (hoạt động chung). ↔ Ở thư viện bạn/ai cũng có thể mượn sách."
            )
        ),
        registerComparisonVi = "Ngôi 0 cực kỳ phổ biến trong cả văn viết (bài luận YKI, biển chỉ dẫn, bài báo) lẫn văn nói hàng ngày. Dùng ngôi 0 đúng chỗ giúp câu văn tiếng Phần Lan tự nhiên chuẩn bản xứ ngay lập tức.",
        registerPairs = listOf(
            "Miten täältä pääsee keskustaan?" to "Miten täst pääsee keskustaan?",
            "Jos nukkuu liian vähän, väsyy." to "Jos nukkuu liian vähän, väsyy.",
            "Täällä ei saa pysäköidä." to "Tääl ei saa parkkeerata."
        ),
        memoryTipDetailedVi = "Hễ trong tiếng Việt bạn muốn nói 'Ở đây có thể... / Nếu mà ... thì sẽ...' cho BẤT KỲ AI: XÓA sạch đại từ chủ ngữ, chia động từ ngôi 3 số ít (voi, saa, pääsee, oppii) và nhớ giữ đuôi -n cho tân ngữ!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Dịch tự nhiên sang tiếng Phần Lan bằng ngôi 0: 'Ở Phần Lan có thể uống nước từ vòi (hanavesi).'",
                answerFi = "Suomessa voi juoda hanavettä.",
                explanationVi = "Không dùng chủ ngữ; chia 'voi' ngôi 3 số ít + 'juoda hanavettä'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn tân ngữ đúng trong câu ngôi 0: 'Keskustasta löytää helposti ___ (hyvä kirjakauppa).'",
                answerFi = "hyvän kirjakaupan",
                explanationVi = "Động từ ngôi 0 là dạng chủ động nên tân ngữ tổng thể số ít có đuôi -n."
            ),
            GrammarSelfCheckItem(
                promptVi = "Điền 2 động từ ngôi 0: 'Kun ___ (asua) ulkomailla, ___ (oppia) uusia asioita.'",
                answerFi = "asuu, oppii",
                explanationVi = "Cả hai động từ đều chia ngôi 3 số ít không chủ ngữ."
            )
        )
    ),

    "korostus_se_joka" to GrammarFormulaDetail(
        formulaId = "korostus_se_joka",
        meaningAndUsageVi = """
            Nhóm cấu trúc đánh giá & nhấn mạnh giúp bạn bày tỏ quan điểm sắc nét, tinh tế ở trình độ B1–B2:
            1. Đánh giá hành động: On + Tính từ PARTITIIVI + A-infinitiivi / että... ('On tärkeää oppia suomea' — Việc học tiếng Phần Lan rất quan trọng).
            2. Khung nêu ý kiến: Minusta / Minun mielestäni / Mielestäni / Olen sitä mieltä, että...
            3. Cấu trúc nhấn mạnh (chẻ câu / chỉ đích danh): Juuri tämä..., Nimenomaan..., Se on juuri X, joka...
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Cấu trúc đánh giá 'On + Tính từ Partitiivi + A-infinitiivi'",
                "Khi chủ ngữ là một hành động (A-infinitiivi) hoặc mệnh đề 'että...', tính từ đi sau 'on / oli / olisi' HẦU NHƯ LUÔN ở dạng PARTITIIVI: On tärkeää (quan trọng), On hyödyllistä (hữu ích), On vaikeaa (khó), On helppoa (dễ), On mukavaa (vui/thú vị), On järkevää (hợp lý)."
            ),
            GrammarFormationStep(
                "Bước 2: Chọn đúng khung bày tỏ ý kiến",
                "• Minusta + câu (gọn, tự nhiên cả nói & viết): 'Minusta ehdotus on hyvä.'\n• Mielestäni / Minun mielestäni + câu (chuẩn mực, hay dùng ở YKI): 'Mielestäni julkinen liikenne toimii hyvin.'\n• Olen sitä mieltä, että... (trang trọng, nhấn mạnh lập trường — lưu ý dấu phẩy trước että!)."
            ),
            GrammarFormationStep(
                "Bước 3: Dùng từ nhấn mạnh 'juuri' và 'nimenomaan'",
                "'juuri' (chính là / đúng là) và 'nimenomaan' (đích thị là / cụ thể là) đặt ngay trước thành phần cần làm nổi bật: 'Juuri tämä asia on ratkaiseva.' | 'Haluan korostaa nimenomaan laadun merkitystä.'"
            ),
            GrammarFormationStep(
                "Bước 4: Cấu trúc chẻ nhấn mạnh 'Se on (juuri) X, joka / mikä...'",
                "Dùng khi muốn khẳng định dứt khoát nguyên nhân hay đối tượng duy nhất: 'Se on juuri harjoittelu, joka tekee mestarin.' (Chính việc luyện tập mới tạo nên bậc thầy)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Tính từ đánh giá phổ biến ở Partitiivi (On + ... + A-infinitiivi)",
                headers = listOf("Gốc (Nom.)", "Dạng Partitiivi", "Ví dụ câu hoàn chỉnh"),
                rows = listOf(
                    listOf("tärkeä", "tärkeää", "On tärkeää nukkua riittävästi."),
                    listOf("hyödyllinen", "hyödyllistä", "On hyödyllistä lukea päivittäin."),
                    listOf("vaikea", "vaikeaa", "On vaikeaa muistaa kaikkia päätteitä."),
                    listOf("helppo", "helppoa", "On helppoa varata aika verkossa."),
                    listOf("mukava", "mukavaa", "Olisi mukavaa tavata pian!"),
                    listOf("välttämätön", "välttämätöntä", "On välttämätöntä suojella luontoa."),
                    listOf("mahdollinen*", "mahdollista", "Onko mahdollista siirtää tapaamista?")
                ),
                footnoteVi = "Ngoại lệ nhỏ hay gặp: 'On hyvä, että...' (Nominatiivi 'hyvä' hoặc Partitiivi 'hyvää' — với 'On hyvä muistaa' người bản xứ rất hay dùng 'On hyvä + A-inf.')."
            )
        ),
        exceptionsVi = listOf(
            "Một vài tính từ cực ngắn như 'hyvä, paha, hauska, kiva, ikävä, sääli' thường dùng được ở Nominatiivi trước A-infinitiivi ('On hyvä muistaa', 'On hauska tavata', 'On ikävä kuulla'), nhưng với mọi tính từ khác (tärkeä, vaikea, helppo, hyödyllinen, mahdollinen, tarpeellinen...) thì Partitiivi là chuẩn mực bắt buộc!",
            "Phân biệt chủ ngữ CỤ THỂ vs. HÀNH ĐỘNG: 'Tämä kirja on tärkeä' (Cuốn sách này quan trọng → Nominatiivi 'tärkeä') vs. 'On tärkeää lukea tämä kirja' (Việc đọc cuốn sách này rất quan trọng → Partitiivi 'tärkeää')."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**On tärkeää** kuunnella aitoa puhekieltä joka päivä.", "Việc nghe tiếng nói giao tiếp thực tế mỗi ngày rất quan trọng.", "tärkeä → tärkeää (Partitiivi) trước A-infinitiivi."),
            GrammarRichExample("Dễ", "**Minusta** tämä uusi aikataulu on paljon parempi.", "Theo tôi lịch trình mới này tốt hơn nhiều.", "Khung ý kiến ngắn gọn 'Minusta...'."),
            GrammarRichExample("Trung bình", "**Olisi todella hyödyllistä**, jos kurssilla harjoiteltaisiin enemmän puhumista.", "Sẽ thực sự hữu ích nếu trong khóa học luyện nói nhiều hơn.", "Konditionaali 'olisi' + Partitiivi 'hyödyllistä'."),
            GrammarRichExample("Trung bình", "**Mielestäni** etätyö sopii parhaiten itsenäisiin tehtäviin.", "Theo ý kiến của tôi, làm việc từ xa phù hợp nhất với các công việc độc lập.", "Không cần 'minun' khi đã có '-ni' trong 'Mielestäni'."),
            GrammarRichExample("Khó", "**Olen sitä mieltä, että** julkiseen liikenteeseen tulisi panostaa enemmän.", "Tôi cho rằng nên đầu tư nhiều hơn vào giao thông công cộng.", "Cấu trúc chuẩn cho đoạn mở bài YKI B2."),
            GrammarRichExample("Khó", "**Juuri** arjen pienet valinnat **ovat niitä**, jotka vaikuttavat eniten ilmastoon.", "Chính những lựa chọn nhỏ hàng ngày mới là điều tác động lớn nhất tới khí hậu.", "Nhấn mạnh bằng 'juuri' + mệnh đề quan hệ 'jotka'.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "On tärkeä harjoitella suomea päivittäin.",
                rightFi = "On tärkeää harjoitella suomea päivittäin.",
                reasonVi = "Khi đánh giá một hành động (A-infinitiivi 'harjoitella'), tính từ sau 'On' phải ở Partitiivi ('tärkeää', không phải 'tärkeä')."
            ),
            GrammarMistakeItem(
                wrongFi = "Minun mielestä tämä päätös on väärä.",
                rightFi = "Minun mielestäni tämä päätös on väärä.",
                reasonVi = "Trong văn viết chuẩn, phải có hậu tố sở hữu '-ni' ('Minun mielestäni' hoặc ngắn gọn 'Mielestäni' / 'Minusta')."
            ),
            GrammarMistakeItem(
                wrongFi = "Onko mahdollinen vaihtaa aikaa?",
                rightFi = "Onko mahdollista vaihtaa aikaa?",
                reasonVi = "Tính từ đuôi '-nen' (mahdollinen) đổi sang Partitiivi là 'mahdollista' khi đứng trước động từ nguyên mẫu 'vaihtaa'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Tämä tehtävä on helppo (Nom.) vs. On helppoa oppia tämä (Part.)",
                differenceVi = "Chủ ngữ là 1 danh từ đếm được cụ thể ('tämä tehtävä') → tính từ ở Nominatiivi ('helppo'). Chủ ngữ là hành động/mệnh đề ('oppia tämä') → tính từ ở Partitiivi ('helppoa').",
                exampleFi = "Kirja on mielenkiintoinen. ↔ On mielenkiintoista lukea historiaa.",
                exampleVi = "Cuốn sách thú vị. ↔ Đọc lịch sử thật thú vị."
            )
        ),
        registerComparisonVi = "Trong bài luận YKI B1–B2, kết hợp 'On tärkeää / välttämätöntä + A-infinitiivi', 'Mielestäni' và 'Olen sitä mieltä, että...' tạo văn phong chuẩn mực, sắc bén. Trong văn nói, 'Mun mielestä' và 'Musta' thay cho 'Minun mielestäni' và 'Minusta'.",
        registerPairs = listOf(
            "Minun mielestäni se on tärkeää." to "Mun mielestä se on tärkee(tä).",
            "Minusta tämä on helppoa." to "Musta tää on helppoo.",
            "Onko mahdollista tavata huomenna?" to "Onks mahollist nähä huomenna?"
        ),
        memoryTipDetailedVi = "Cứ thấy công thức 'On + [tính từ] + [động từ nguyên mẫu]', mặc định kéo tính từ sang PARTITIIVI: On tärkeää, On helppoa, On vaikeaa, On hyödyllistä, On mahdollista!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chia đúng tính từ trong ngoặc: 'On ___ (tarpeellinen) tarkistaa tiedot ennen lähettämistä.'",
                answerFi = "tarpeellista",
                explanationVi = "Trước A-infinitiivi 'tarkistaa', tính từ 'tarpeellinen' đổi sang Partitiivi 'tarpeellista'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn 'vaikea' hay 'vaikeaa' cho hai câu: (a) 'Tämä kysymys on ___.' (b) 'On ___ vastata tähän kysymykseen.'",
                answerFi = "(a) vaikea | (b) vaikeaa",
                explanationVi = "(a) chủ ngữ cụ thể 'tämä kysymys' → Nominatiivi; (b) chủ ngữ hành động 'vastata' → Partitiivi."
            ),
            GrammarSelfCheckItem(
                promptVi = "Viết câu mở đầu nêu ý kiến chuẩn YKI: 'Tôi cho rằng việc học ngoại ngữ rất hữu ích.'",
                answerFi = "Olen sitä mieltä, että vieraiden kielten oppiminen on erittäin hyödyllistä.",
                explanationVi = "Dùng khung 'Olen sitä mieltä, että...' kèm dấu phẩy trước 'että'."
            )
        )
    ),

    "ajanilmaisut_kellonaika" to GrammarFormulaDetail(
        formulaId = "ajanilmaisut_kellonaika",
        meaningAndUsageVi = """
            Cách nói giờ và các buổi trong ngày là kỹ năng giao tiếp nền tảng hằng ngày ở Phần Lan.
            CẢNH BÁO QUAN TRỌNG NHẤT CHO NGƯỜI VIỆT: Trong tiếng Phần Lan, giờ rưỡi 'puoli + SỐ' tính hướng về GIỜ TIẾP THEO! Ví dụ: 'puoli kolme' (nửa sang 3 giờ) = 2:30, KHÔNG phải 3:30! Hiểu nhầm quy tắc này rất dễ làm bạn đi trễ hẹn đúng 1 tiếng!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Hỏi và nói giờ hiện tại ('Paljonko kello on? / Mitä kello on?')",
                "• Giờ chẵn: Kello on kaksi (2:00), Kello on kahdeksan (8:00).\n• Hơn (1–29 phút) dùng 'yli': viisi yli kaksi (2:05), kymmenen yli kaksi (2:10), varttia yli kaksi (2:15), kaksikymmentä yli kaksi (2:20).\n• Rưỡi (30 phút) dùng 'puoli + GIỜ KẾ TIẾP': puoli kolme (2:30), puoli yksi (12:30)!\n• Kém (31–59 phút) dùng 'vaille + GIỜ KẾ TIẾP': kaksikymmentä vaille kolme (2:40), varttia vaille kolme (2:45), viisi vaille kolme (2:55)."
            ),
            GrammarFormationStep(
                "Bước 2: Nói 'vào lúc mấy giờ' (Mihin aikaan? / Moneltako?) — 2 cách đều chuẩn!",
                "• Cách 1 (trang trọng / lịch trình): 'kello' + số giữ nguyên Nominatiivi: 'Tapaaminen alkaa kello yhdeksän / kello 9.30.' (Lưu ý: văn viết Phần Lan dùng dấu CHẤM '9.30', không dùng dấu hai chấm '9:30'!).\n• Cách 2 (tự nhiên, phổ biến): số chia ABLATIIVI (-lta/-ltä): yhdeltä (1h), kahdelta (2h), kolmelta (3h), neljältä (4h), viideltä (5h), kuudelta (6h), seitsemältä (7h), kahdeksalta (8h), yhdeksältä (9h), kymmeneltä (10h), yhdeltätoista (11h), kahdeltatoista (12h), puoli kolmelta (2:30)."
            ),
            GrammarFormationStep(
                "Bước 3: Các buổi trong ngày — luôn dùng ADESSIIVI (-lla/-llä)",
                "aamulla (buổi sáng), aamupäivällä (gần trưa), päivällä (ban ngày), iltapäivällä (buổi chiều), illalla (buổi tối), yöllä (ban đêm). Định kỳ mỗi sáng/tối thêm '-sin': aamuisin, iltaisin, öisin."
            ),
            GrammarFormationStep(
                "Bước 4: Khi đi với 'tämä / viime / ensi' → buổi đổi sang ESSIIVI (-na/-nä)!",
                "tänä aamuna (sáng nay), tänä iltana (tối nay), viime yönä (đêm qua), ensi yönä (đêm tới). (Không nói *tällä aamulla!)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng đọc giờ đầy đủ (mốc 2:00 → 3:00)",
                headers = listOf("Đồng hồ", "Kello on... (Mấy giờ rồi)", "Moneltako? (Lúc mấy giờ)"),
                rows = listOf(
                    listOf("2.00", "kaksi", "kahdelta / kello kaksi"),
                    listOf("2.05", "viisi yli kaksi", "viisi yli kaksi"),
                    listOf("2.15", "varttia yli kaksi", "varttia yli kaksi"),
                    listOf("2.25", "viisi vaille puoli kolme", "viisi vaille puoli kolme"),
                    listOf("2.30", "puoli kolme (NHỚ: 2:30!)", "puoli kolmelta / kello puoli kolme"),
                    listOf("2.35", "viisi yli puoli kolme", "viisi yli puoli kolme"),
                    listOf("2.45", "varttia vaille kolme", "varttia vaille kolme"),
                    listOf("2.50", "kymmentä vaille kolme", "kymmentä vaille kolme")
                ),
                footnoteVi = "Phút đứng trước 'yli' / 'vaille': với 'vartti' (15 phút) luôn dùng Partitiivi 'varttia yli / varttia vaille'; với 'viisi / kymmenen' thường dùng 'viisi yli' nhưng 'viittä / kymmentä vaille' rất phổ biến."
            ),
            GrammarInflectionTable(
                titleVi = "Các buổi trong ngày (Chung vs. Cụ thể vs. Định kỳ)",
                headers = listOf("Buổi", "Vào buổi... (Adess.)", "Hôm nay/qua (Ess.)", "Hàng ngày (-sin)"),
                rows = listOf(
                    listOf("aamu (sáng)", "aamulla", "tänä aamuna", "aamuisin"),
                    listOf("päivä (ngày)", "päivällä", "tänä päivänä (ngày nay)", "päivisin"),
                    listOf("iltapäivä (chiều)", "iltapäivällä", "tänä iltapäivänä", "iltapäivisin"),
                    listOf("ilta (tối)", "illalla", "tänä iltana", "iltaisin"),
                    listOf("yö (đêm)", "yöllä", "viime yönä", "öisin")
                )
            )
        ),
        exceptionsVi = listOf(
            "Khi dùng chữ 'kello' kết hợp với Ablatiivi, KHÔNG viết thừa cả hai nếu dùng số chữ trang trọng — chuẩn nhất là: 'kello kahdeksan' HOẶC 'kahdeksalta' (dù 'kello kahdeksalta' vẫn nghe được trong văn nói).",
            "Hệ 24 giờ rất phổ biến trên lịch tàu xe, giờ mở cửa và giấy hẹn bác sĩ ở Phần Lan: 'kello 14.30' đọc là 'neljätoista kolmekymmentä' hoặc theo hệ 12 giờ là 'puoli kolme iltapäivällä'.",
            "Khoảng thời gian từ giờ A đến giờ B: 'kahdeksasta neljään' (từ 8h đến 4h — Elatiivi → Illatiivi) hoặc 'kello 8–16'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Tapaaminen alkaa **puoli kymmeneltä**.", "Cuộc hẹn bắt đầu lúc 9 giờ 30 phút.", "puoli kymmeneltä = 9:30 (không phải 10:30!)."),
            GrammarRichExample("Dễ", "Herään arkisin aina **seitsemältä** **aamulla**.", "Ngày thường tôi luôn thức dậy lúc 7 giờ sáng.", "Ablatiivi giờ 'seitsemältä' + buổi 'aamulla'."),
            GrammarRichExample("Trung bình", "Juna lähtee **varttia vaille neljä** raiteelta kolme.", "Tàu khởi hành lúc 3 giờ 45 từ sân ga số ba.", "varttia vaille neljä = 3:45."),
            GrammarRichExample("Trung bình", "**Tänä iltana** meillä on saunavuoro **kello kahdeksan**.", "Tối nay nhà chúng tôi có lượt xông hơi sauna lúc 8 giờ.", "'tänä iltana' dùng Essiivi vì có 'tämä'."),
            GrammarRichExample("Khó", "Työaikani on **kahdeksasta neljään**, mutta **iltaisin** opiskelen vielä suomea.", "Giờ làm của tôi là từ 8 giờ đến 4 giờ, nhưng mỗi tối tôi vẫn học thêm tiếng Phần Lan.", "Elatiivi → Illatiivi ('kahdeksasta neljään') và định kỳ 'iltaisin'."),
            GrammarRichExample("Khó", "Lääkärin vastaanottoaika on varattu **kello 13.45**, joten lähden kotoa **yhdeltä**.", "Lịch khám bác sĩ được đặt lúc 13 giờ 45, nên tôi rời nhà lúc 1 giờ.", "Giờ chuẩn văn viết dùng dấu chấm '13.45'.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Nähdään puoli neljältä kello 16.30.",
                rightFi = "Nähdään puoli viideltä kello 16.30.",
                reasonVi = "16:30 là nửa sang 5 giờ → 'puoli viideltä'! Còn 'puoli neljältä' là 15:30!"
            ),
            GrammarMistakeItem(
                wrongFi = "Tällä aamulla satoi paljon lunta.",
                rightFi = "Tänä aamuna satoi paljon lunta.",
                reasonVi = "Khi đi với 'tämä / viime / ensi', buổi trong ngày đổi từ Adessiivi (-lla) sang Essiivi (-na): 'tänä aamuna', 'viime yönä'."
            ),
            GrammarMistakeItem(
                wrongFi = "Kurssi alkaa kello 17:00.",
                rightFi = "Kurssi alkaa kello 17.00.",
                reasonVi = "Chuẩn chính tả văn viết tiếng Phần Lan (Kotus) dùng dấu CHẤM (17.00) để ngăn giờ và phút, không dùng dấu hai chấm (:)."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "illalla (vào buổi tối) vs. tänä iltana (tối nay) vs. iltaisin (mỗi tối)",
                differenceVi = "'illalla' nói chung buổi tối; 'tänä iltana' chỉ đích danh tối hôm nay; 'iltaisin' chỉ thói quen lặp lại nhiều tối.",
                exampleFi = "Katson uutiset illalla. / Tänä iltana olen kotona. / Luen aina iltaisin.",
                exampleVi = "Tôi xem tin tức buổi tối. / Tối nay tôi ở nhà. / Tôi luôn đọc sách vào các buổi tối."
            )
        ),
        registerComparisonVi = "Trong văn nói, giờ Ablatiivi hay rụng -ä/-a cuối ('seittemält, kaheksalt, puoli kolmelt') và nói 'vartti yli / vartti vaille' thay vì 'varttia'. Trong văn viết YKI và email hẹn lịch, luôn dùng dấu chấm (kello 14.30) hoặc ghi đủ đuôi Ablatiivi.",
        registerPairs = listOf(
            "Nähdään puoli seitsemältä." to "Nähdään puoli seittemält.",
            "Tulen kello kahdeksalta." to "Mä tuun kaheksalt.",
            "Paljonko kello on?" to "Paljo kello on?"
        ),
        memoryTipDetailedVi = "Quy tắc vàng chống trễ hẹn: 'puoli + X' = (X - 1):30! Cứ trừ 1 trong đầu: puoli kolme = 2:30, puoli kymmenen = 9:30, puoli yksi = 12:30! Còn hỏi lúc mấy giờ → Ablatiivi '-lta/-ltä'!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Bạn hẹn gặp lúc 'puoli kahdeksalta'. Bạn phải có mặt lúc mấy giờ?",
                answerFi = "7:30 (hoặc 19:30)",
                explanationVi = "'puoli kahdeksan' = nửa tiến về 8 giờ = 7 giờ 30 phút."
            ),
            GrammarSelfCheckItem(
                promptVi = "Viết cách nói 'lúc 10:45 sáng' bằng chữ tiếng Phần Lan:",
                answerFi = "varttia vaille yksitoista aamupäivällä (hoặc kello 10.45)",
                explanationVi = "10:45 = kém 15 phút tới 11 giờ → 'varttia vaille yksitoista'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn đúng: 'Söin aamiaista ___ (tällä aamulla / tänä aamuna) ___ (seitsemältä / seitsemässä).'",
                answerFi = "tänä aamuna, seitsemältä",
                explanationVi = "'tämä + aamu' dùng Essiivi 'tänä aamuna'; 'lúc 7 giờ' dùng Ablatiivi 'seitsemältä'."
            )
        )
    ),

    "ajanilmaisut_viikonpaivat_kuukaudet" to GrammarFormulaDetail(
        formulaId = "ajanilmaisut_viikonpaivat_kuukaudet",
        meaningAndUsageVi = """
            Tiếng Phần Lan phân chia cách ngữ pháp cho Thứ, Tháng và Mùa rất ngăn nắp theo 3 đuôi cố định:
            • Thứ trong tuần → Essiivi (-na): maanantaina, perjantaina.
            • Tháng trong năm → Inessiivi (-ssa): tammikuussa, joulukuussa.
            • Mùa trong năm → Adessiivi (-lla/-llä): keväällä, kesällä, syksyllä, talvella.
            Lưu ý chính tả quan trọng: Tên thứ, tháng và mùa trong tiếng Phần Lan LUÔN VIẾT THƯỜNG (chỉ viết hoa nếu đứng đầu câu)!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Thứ trong tuần — Essiivi (-na) & Định kỳ (-sin)",
                "maanantai → maanantaina (vào thứ Hai), tiistaina, keskiviikkona, torstaina, perjantaina, lauantaina, sunnuntaina. Định kỳ mỗi thứ...: gắn '-sin' vào thân (maanantaisin, tiistaisin, keskiviikkoisin, viikonloppuisin)."
            ),
            GrammarFormationStep(
                "Bước 2: Tháng trong năm — Inessiivi (-ssa)",
                "Cả 12 tháng đều kết thúc bằng '-kuu' (nguyên âm sau 'u') nên 100% gắn '-ssa': tammikuussa (Th1), helmikuussa (Th2), maaliskuussa (Th3), huhtikuussa (Th4), toukokuussa (Th5), kesäkuussa (Th6), heinäkuussa (Th7), elokuussa (Th8), syyskuussa (Th9), lokakuussa (Th10), marraskuussa (Th11), joulukuussa (Th12)."
            ),
            GrammarFormationStep(
                "Bước 3: Mùa trong năm — Adessiivi (-lla/-llä) khi nói chung",
                "kevät → keväällä (lưu ý thân 'kevää-' có 2 chữ ä!), kesä → kesällä, syksy → syksyllä, talvi → talvella (nhóm -i cũ: talvi → talve- + -lla!)."
            ),
            GrammarFormationStep(
                "Bước 4: Chuyển sang Essiivi (-na/-nä) cho mùa cụ thể có 'tämä / viime / ensi'",
                "viime kesänä (mùa hè vừa rồi), tänä talvena (mùa đông này), ensi keväänä (mùa xuân tới), ensi syksynä (mùa thu tới). Tương tự cho năm: viime vuonna, tänä vuonna, ensi vuonna."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "7 ngày trong tuần (viikonpäivät)",
                headers = listOf("Thứ", "Vào thứ... (Ess.)", "Mỗi thứ... (-sin)", "Nghĩa"),
                rows = listOf(
                    listOf("maanantai", "maanantaina", "maanantaisin", "Thứ Hai"),
                    listOf("tiistai", "tiistaina", "tiistaisin", "Thứ Ba"),
                    listOf("keskiviikko", "keskiviikkona", "keskiviikkoisin", "Thứ Tư"),
                    listOf("torstai", "torstaina", "torstaisin", "Thứ Năm"),
                    listOf("perjantai", "perjantaina", "perjantaisin", "Thứ Sáu"),
                    listOf("lauantai", "lauantaina", "lauantaisin", "Thứ Bảy"),
                    listOf("sunnuntai", "sunnuntaina", "sunnuntaisin", "Chủ Nhật")
                )
            ),
            GrammarInflectionTable(
                titleVi = "4 mùa (vuodenajat) và 12 tháng (kuukaudet)",
                headers = listOf("Mùa / Tháng", "Vào... (chung)", "Cụ thể (tämä/viime/ensi)"),
                rows = listOf(
                    listOf("kevät (xuân)", "keväällä", "tänä / viime / ensi keväänä"),
                    listOf("kesä (hè)", "kesällä", "tänä / viime / ensi kesänä"),
                    listOf("syksy (thu)", "syksyllä", "tänä / viime / ensi syksynä"),
                    listOf("talvi (đông)", "talvella", "tänä / viime / ensi talvena"),
                    listOf("tammikuu – kesäkuu", "tammikuussa – kesäkuussa", "viime / ensi kuussa (tháng trước/sau)"),
                    listOf("heinäkuu – joulukuu", "heinäkuussa – joulukuussa", "tässä kuussa (tháng này)")
                ),
                footnoteVi = "Chú ý: tháng đi với 'tämä/viime/ensi' VẪN dùng Inessiivi ('tässä kuussa, viime kuussa, ensi kuussa'), còn mùa và năm chuyển sang Essiivi ('tänä kesänä, ensi vuonna')."
            )
        ),
        exceptionsVi = listOf(
            "Cuối tuần 'viikonloppu' dùng Essiivi 'viikonloppuna' (vào cuối tuần) và định kỳ 'viikonloppuisin' (vào mỗi cuối tuần). Ngày lễ cũng dùng Essiivi: jouluna (vào Giáng sinh), juhannuksena (vào lễ Hạ chí), pääsiäisenä (vào lễ Phục sinh), vappuna (vào 1/5).",
            "Khi nói khoảng thời gian từ thứ A đến thứ B hoặc từ tháng A đến tháng B, dùng Elatiivi → Illatiivi: 'maanantaista perjantaihin', 'syyskuusta toukokuuhun'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Kurssi pidetään **tiistaisin** ja **torstaisin**.", "Khóa học được tổ chức vào mỗi thứ Ba và thứ Năm.", "Định kỳ hàng tuần → đuôi '-sin'."),
            GrammarRichExample("Dễ", "**Kesällä** päivät ovat Suomessa todella valoisia.", "Vào mùa hè, ban ngày ở Phần Lan rất sáng.", "Mùa nói chung → Adessiivi 'kesällä'."),
            GrammarRichExample("Trung bình", "Syntymäpäiväni on **lokakuussa**, mutta juhlin sitä vasta **lauantaina**.", "Sinh nhật tôi vào tháng Mười, nhưng tới thứ Bảy tôi mới tổ chức tiệc.", "Tháng → -ssa (lokakuussa), Thứ → -na (lauantaina)."),
            GrammarRichExample("Trung bình", "**Viime talvena** oli poikkeuksellisen paljon lunta.", "Mùa đông vừa rồi có lượng tuyết nhiều khác thường.", "Mùa cụ thể đi với 'viime' → Essiivi 'viime talvena'."),
            GrammarRichExample("Khó", "Toimistomme on auki **maanantaista perjantaihin**, ja **viikonloppuisin** olemme suljettuina.", "Văn phòng chúng tôi mở cửa từ thứ Hai đến thứ Sáu, và đóng cửa vào mỗi cuối tuần.", "Khoảng ngày dùng Elatiivi → Illatiivi."),
            GrammarRichExample("Khó", "**Ensi keväänä** aloitan uuden työn, ja **elokuussa** muutamme isompaan asuntoon.", "Mùa xuân tới tôi bắt đầu công việc mới, và vào tháng Tám chúng tôi chuyển sang căn hộ lớn hơn.", "kevät → keväänä (2 chữ ä!), elokuu → elokuussa.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Lähden lomalle Maanantaina Elokuussa.",
                rightFi = "Lähden lomalle maanantaina elokuussa.",
                reasonVi = "Tiếng Phần Lan KHÔNG viết hoa tên thứ và tháng giữa câu (khác tiếng Anh!)."
            ),
            GrammarMistakeItem(
                wrongFi = "Talvilla Suomessa on kylmää.",
                rightFi = "Talvella Suomessa on kylmää.",
                reasonVi = "'talvi' thuộc nhóm danh từ -i cũ nên thân biến cách đổi thành 'talve-' → 'talvella' (và 'viime talvena'), không phải 'talvilla'."
            ),
            GrammarMistakeItem(
                wrongFi = "Kevällä puut alkavat vihertää.",
                rightFi = "Keväällä puut alkavat vihertää.",
                reasonVi = "Thân của 'kevät' kéo dài nguyên âm thành 'kevää-' → 'keväällä', 'ensi keväänä' (hai chữ ä!)."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "kesällä (mùa hè nói chung) vs. viime kesänä (mùa hè vừa rồi)",
                differenceVi = "Không có từ chỉ định → Adessiivi ('kesällä, talvella'); có 'tämä / viime / ensi' → Essiivi ('tänä kesänä, ensi talvena').",
                exampleFi = "Uin järvessä kesällä. / Viime kesänä uin joka päivä.",
                exampleVi = "Tôi bơi ở hồ vào mùa hè. / Mùa hè vừa rồi tôi bơi mỗi ngày."
            )
        ),
        registerComparisonVi = "Trong văn nói, các từ này hầu như giữ nguyên cách (chỉ rụng nhẹ đuôi ở vài nơi: 'kesäl, talvel, toukokuus'). Thứ tự và cách dùng trong văn viết YKI bắt buộc viết thường và chia đúng đuôi.",
        registerPairs = listOf(
            "Kesällä matkustamme maalle." to "Kesäl me matkustetaan maalle.",
            "Tapaamme perjantaina." to "Nähdään perjantaina.",
            "Muutin tänne syyskuussa." to "Mä muutin tänne syyskuus."
        ),
        memoryTipDetailedVi = "Bộ 3 siêu dễ nhớ: THỨ = -na (maanantaina), THÁNG = -ssa (joulukuussa), MÙA = -lla (kesällä, talvella, keväällä). Thêm 'tämä/viime/ensi' trước mùa → nhảy sang -na (viime kesänä)! Và nhớ: VIẾT THƯỜNG hết!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Điền dạng đúng: 'Olen lomalla ___ (heinäkuu), ja kurssi alkaa ___ (maanantai).'",
                answerFi = "heinäkuussa, maanantaina",
                explanationVi = "Tháng dùng Inessiivi (-ssa), thứ dùng Essiivi (-na)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chia đúng hai cụm mùa: (a) 'Vào mùa xuân (nói chung)' và (b) 'Mùa đông tới (ensi talvi)'.",
                answerFi = "(a) keväällä | (b) ensi talvena",
                explanationVi = "'kevät' → thân 'kevää-' + '-llä'; 'ensi + talvi' dùng Essiivi 'ensi talvena'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Viết từ chỉ 'vào mỗi thứ Tư':",
                answerFi = "keskiviikkoisin",
                explanationVi = "keskiviikko + -isin → keskiviikkoisin."
            )
        )
    )
)
