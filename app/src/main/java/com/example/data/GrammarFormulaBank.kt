package com.example.data

data class GrammarFormula(
    val id: String,
    val level: String,
    val category: String,
    val titleVi: String,
    val rulePattern: String,
    val memoryTipVi: String,
    val examples: List<Pair<String, String>>
)

object GrammarFormulaBank {
    val formulas: List<GrammarFormula> = listOf(
        GrammarFormula(
            id = "perfekti",
            level = "A2",
            category = "Động từ & Thì",
            titleVi = "Thì Hoàn thành (Perfekti: olla + NUT-partisiippi)",
            rulePattern = "on / ovat + gốc động từ + -nut/-nyt (số ít) hoặc -neet (số nhiều)",
            memoryTipVi = "Dùng khi hành động đã xảy ra trong quá khứ nhưng kết quả vẫn còn ảnh hưởng đến hiện tại (rất hay gặp trong tin tức Yle mở đầu bản tin!). Trợ động từ 'olla' chia theo chủ ngữ, còn động từ chính chia ở dạng NUT-partisiippi.",
            examples = listOf(
                "Ilmavoimat on ampunut alas ilma-aluksen." to "Không quân đã bắn hạ một phương tiện bay.",
                "Olen työskennellyt hoiva-avustajana kaksi vuotta." to "Tôi đã làm trợ lý chăm sóc được hai năm."
            )
        ),
        GrammarFormula(
            id = "nut_partisiippi_attribuutti",
            level = "B1",
            category = "Phân từ (-nut/-va/-tava/-maton)",
            titleVi = "Phân từ quá khứ chủ động làm định ngữ (NUT-partisiippi: -nut → -nee- + cách)",
            rulePattern = "Động từ + -nut/-nyt → khi biến cách đổi thành thân -nee- + đuôi cách (đồng dạng với danh từ đứng sau)",
            memoryTipVi = "Thay cho mệnh đề quan hệ 'joka on tehnyt...' (đã làm gì đó). Vì đứng trước danh từ làm tính từ bổ nghĩa, nó BẮT BUỘC chia cùng cách & số với danh từ chính! VD: saapunut → saapuneen (khi danh từ sau là genetiivi/akkusatiivi -n).",
            examples = listOf(
                "Suomen ilmatilaan saapuneen ilma-aluksen" to "phương tiện bay đã xâm nhập vào không phận Phần Lan",
                "Suomeen muuttaneet opiskelijat" to "những sinh viên đã chuyển đến Phần Lan"
            )
        ),
        GrammarFormula(
            id = "maton_partisiippi",
            level = "B1",
            category = "Phân từ (-nut/-va/-tava/-maton)",
            titleVi = "Phân từ phủ định -maton/-mätön (không có / chưa được...)",
            rulePattern = "Thân mạnh của động từ + -maton/-mätön → khi biến cách đổi thành -mattoma-/-mättömä- + đuôi cách (K-P-T ngược: t → tt!)",
            memoryTipVi = "Dịch là 'không...' hoặc 'chưa được...'. Rất hay gặp ở B1–B2: miehittämätön (không người lái) → biến cách sang -n thành miehittämättömän (chú ý t → tt theo K-P-T ngược!).",
            examples = listOf(
                "miehittämätön → miehittämättömän ilma-aluksen" to "không người lái → của/tân ngữ phương tiện bay không người lái",
                "maksamaton lasku → maksamattoman laskun" to "hóa đơn chưa thanh toán"
            )
        ),
        GrammarFormula(
            id = "kpt_kaanteinen",
            level = "B1",
            category = "Biến âm K-P-T",
            titleVi = "Biến âm K-P-T ngược (Yếu → Mạnh)",
            rulePattern = "k → kk | p → pp | t → tt | d → t | v → p | nn → nt | ng → nk | Ø → k",
            memoryTipVi = "Xảy ra ở động từ nhóm 3, 4, 6 và danh từ/tính từ đuôi -e, -as/-äs, -is, -in, -ton/-tön. Dạng từ điển đang ở bậc YẾU, hễ chia sang ngôi/cách thì PHÌNH MẠNH LÊN! (VD: miehittämätön → miehittämättömän, tavata → tapaan).",
            examples = listOf(
                "miehittämätön → miehittämättömän" to "không người lái (t → tt)",
                "tavata → tapaan | levätä → lepään" to "gặp gỡ | nghỉ ngơi"
            )
        ),
        GrammarFormula(
            id = "kpt_suora",
            level = "A2",
            category = "Biến âm K-P-T",
            titleVi = "Biến âm K-P-T thuận (Mạnh → Yếu)",
            rulePattern = "kk → k | pp → p | tt → t | k → Ø | p → v | t → d | nt → nn | nk → ng | lt → ll | rt → rr | mp → mm",
            memoryTipVi = "Xảy ra khi âm tiết cuối bị ĐÓNG lại bởi phụ âm như -n, -t, -ssa, -sta, -lla... (VD: katto → katon, pankki → pankissa, apu → avun).",
            examples = listOf(
                "pankki → pankissa" to "ngân hàng → ở trong ngân hàng",
                "antaa → annan" to "đưa/cho → tôi cho"
            )
        ),
        GrammarFormula(
            id = "objekti_totaali",
            level = "B1",
            category = "Tân ngữ (Objekti)",
            titleVi = "Tân ngữ toàn phần (Totaaliobjekti: đuôi -n / nominatiivi)",
            rulePattern = "Câu khẳng định + hành động HOÀN TẤT toàn bộ + danh từ số ít đếm được → đuôi -n (genetiivi-akkusatiivi)",
            memoryTipVi = "Nếu câu phủ định (ei...) hoặc hành động đang dở dang/không đếm được thì dùng Partitiivi; ngược lại, hành động đã hoàn tất trọn vẹn 1 vật thể xác định (như 'đã bắn hạ xong một chiếc máy bay') thì dùng -n!",
            examples = listOf(
                "Ilmavoimat on ampunut alas ilma-aluksen." to "Không quân đã bắn hạ (xong) chiếc máy bay.",
                "Luin kirjan loppuun." to "Tôi đã đọc hết cuốn sách."
            )
        ),
        GrammarFormula(
            id = "objekti_partitiivi",
            level = "A2",
            category = "Tân ngữ (Objekti)",
            titleVi = "Tân ngữ bộ phận (Partitiiviobjekti: -a/-ä, -ta/-tä)",
            rulePattern = "Dùng khi: (1) Câu phủ định, (2) Hành động đang diễn ra/chưa xong, (3) Chất liệu/số lượng không xác định, (4) Động từ cảm xúc (rakastaa, auttaa, odottaa...)",
            memoryTipVi = "Gặp 'ei' là 99% tân ngữ phải chuyển sang Partitiivi! Ngoài ra các động từ Hoiva như auttaa (giúp đỡ), hoitaa (chăm sóc), pestä (rửa) rất hay đi với Partitiivi.",
            examples = listOf(
                "Autan asukasta pukeutumaan." to "Tôi giúp cư dân mặc quần áo.",
                "En ymmärrä tätä sanaa." to "Tôi không hiểu từ này."
            )
        ),
        GrammarFormula(
            id = "illatiivi_mihin",
            level = "A2",
            category = "15 Cách · Địa điểm",
            titleVi = "Cách Illatiivi (Vào bên trong / hướng tới: -Vn, -hVn, -seen)",
            rulePattern = "Nguyên âm cuối kéo dài + n (ilmatila → ilmatilaan, talo → taloon), hoặc -seen cho từ đuôi -ee (huone → huoneeseen)",
            memoryTipVi = "Trả lời cho câu hỏi 'Mihin?' (vào đâu?). Đi kèm các động từ chuyển động như mennä, tulla, saapua (tiến vào / đến nơi).",
            examples = listOf(
                "saapua Suomen ilmatilaan" to "đi vào không phận Phần Lan",
                "Menen töihin palvelutaloon." to "Tôi đi làm ở nhà dưỡng lão."
            )
        ),
        GrammarFormula(
            id = "rektio_verbit",
            level = "B1",
            category = "Rektio",
            titleVi = "Rektio — Quy tắc cách bắt buộc sau động từ",
            rulePattern = "Động từ quyết định CÁCH của danh từ đi theo (saapua + mihin, pitää + mistä, tutustua + mihin, auttaa + ketä + mihin)",
            memoryTipVi = "Trong tiếng Phần Lan, không dịch từng giới từ như tiếng Anh mà phải nhớ động từ đó 'đòi' cách nào. VD: saapua (đến/xâm nhập) luôn đòi Illatiivi/Allatiivi (mihin/mille).",
            examples = listOf(
                "saapua ilmatilaan (Illatiivi)" to "tiến vào không phận",
                "Pidän suomen kielestä (Elatiivi)" to "Tôi thích tiếng Phần Lan"
            )
        ),
        GrammarFormula(
            id = "genetiivi_omistus",
            level = "A1",
            category = "15 Cách · Địa điểm",
            titleVi = "Sở hữu cách (Genetiivi: -n)",
            rulePattern = "Thân yếu + -n (Suomi → Suomen, talo → talon, asukas → asukkaan)",
            memoryTipVi = "Đứng TRƯỚC danh từ bị sở hữu: 'Suomen ilmatila' = không phận CỦA Phần Lan. Ngoài ra còn dùng trước hậu giới từ (kanssa, jälkeen, ennen...).",
            examples = listOf(
                "Suomen ilmatila" to "không phận của Phần Lan",
                "asukkaan huone" to "phòng của cư dân"
            )
        ),
        GrammarFormula(
            id = "partikkeliverbi",
            level = "B1",
            category = "Động từ & Cụm động từ",
            titleVi = "Cụm động từ với tiểu từ (Partikkeliverbi: ampua alas, ottaa pois...)",
            rulePattern = "Động từ chính + trạng từ chỉ hướng/trạng thái (alas, ylös, pois, mukaan, kiinni...)",
            memoryTipVi = "Hai từ kết hợp tạo thành một nghĩa hành động thống nhất, giống phrasal verb tiếng Anh: ampua alas = shoot down (bắn hạ), tulla toimeen = hòa thuận/xoay xở.",
            examples = listOf(
                "ampua alas" to "bắn hạ (rơi xuống)",
                "tulla hyvin toimeen" to "hòa hợp tốt với ai"
            )
        ),
        GrammarFormula(
            id = "yhdyssana",
            level = "A2",
            category = "Từ vựng & Cấu tạo từ",
            titleVi = "Từ ghép (Yhdyssana) & gạch nối khi lặp nguyên âm",
            rulePattern = "Từ bổ nghĩa + Từ chính (ilma + voimat = ilmavoimat; ilma + alus = ilma-alus)",
            memoryTipVi = "Quy tắc vàng gạch nối: Khi phần trước KẾT THÚC và phần sau BẮT ĐẦU bằng CÙNG MỘT NGUYÊN ÂM (a + a trong ilma-alus), BẮT BUỘC đặt dấu gạch nối '-' ở giữa!",
            examples = listOf(
                "ilma-alus (a + a → có dấu gạch nối)" to "phương tiện bay / phi cơ",
                "ilmatila (a + t → viết liền)" to "không phận"
            )
        ),
        GrammarFormula(
            id = "kongruenssi",
            level = "B1",
            category = "Cấu trúc câu",
            titleVi = "Sự đồng dạng tính từ/phân từ – danh từ (Kongruenssi)",
            rulePattern = "Mọi tính từ và phân từ bổ nghĩa đứng trước danh từ PHẢI chia cùng CÁCH và cùng SỐ với danh từ đó",
            memoryTipVi = "Đây là chìa khóa đọc báo Phần Lan: thấy chuỗi từ cùng đuôi -n như 'saapuneen ... miehittämättömän ilma-aluksen' là biết ngay cả 3 từ bám chặt thành MỘT cụm danh từ!",
            examples = listOf(
                "saapuneen miehittämättömän ilma-aluksen" to "chiếc máy bay không người lái đã bay vào (cùng đuôi -n)",
                "isossa valkoisessa talossa" to "trong ngôi nhà lớn màu trắng (cùng đuôi -ssa)"
            )
        ),
        GrammarFormula(
            id = "passiivi",
            level = "B1",
            category = "Bị động",
            titleVi = "Thể bị động (Passiivi hiện tại & quá khứ)",
            rulePattern = "Hiện tại: -taan/-tään, -daan/-dään | Quá khứ: -ttiin/-tiin (tehdään → tehtiin, autetaan → autettiin)",
            memoryTipVi = "Trong tiếng Phần Lan, bị động diễn tả 'người ta làm gì' (không nêu chủ thể), và trong văn nói (puhekieli) còn dùng cho ngôi 'me' (me mennään = chúng ta đi).",
            examples = listOf(
                "Pudotus tehtiin kello 11.55." to "Vụ bắn hạ được thực hiện lúc 11:55.",
                "Asukasta autetaan nousemaan." to "Cư dân được giúp đứng dậy."
            )
        ),
        GrammarFormula(
            id = "sti_adverbi",
            level = "A2",
            category = "Trạng từ & So sánh",
            titleVi = "Trạng từ cách thức đuôi -sti (từ tính từ)",
            rulePattern = "Thân genetiivi của tính từ + -sti (todennäköinen → todennäköisesti, rauhallinen → rauhallisesti)",
            memoryTipVi = "Giống đuôi '-ly' trong tiếng Anh! Tính từ đuôi -nen luôn đổi thành -se- trước khi gắn -sti: todennäköinen → todennäköisesti (có khả năng là / nhiều khả năng).",
            examples = listOf(
                "todennäköisesti miehittämätön" to "nhiều khả năng là không người lái",
                "Hän puhuu rauhallisesti." to "Cô ấy nói chuyện một cách bình tĩnh."
            )
        ),
        GrammarFormula(
            id = "ma_infinitiivi",
            level = "B1",
            category = "Động từ & Infinitiivi",
            titleVi = "Động từ nguyên mẫu dạng 3 (MA-infinitiivi: -maan/-mään, -massa/-mässä)",
            rulePattern = "Thân mạnh (ngôi he bỏ -vat) + -ma/-mä + cách (-an/-än, -ssa/-ssä, -sta/-stä)",
            memoryTipVi = "Đi sau động từ chuyển động (mennä, tulla, lähteä) hoặc auttaa (giúp ai làm gì → auttaa pukeutumaan), oppia (học làm gì).",
            examples = listOf(
                "auttaa asukkaita pukeutumaan" to "giúp cư dân mặc quần áo",
                "lähdimme kävelemään" to "chúng tôi ra ngoài đi dạo"
            )
        )
    )

    fun findByIdOrKeyword(query: String): GrammarFormula? {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return null
        return formulas.firstOrNull { it.id.equals(q, ignoreCase = true) }
            ?: formulas.firstOrNull {
                it.titleVi.lowercase().contains(q) ||
                    it.category.lowercase().contains(q) ||
                    it.id.contains(q)
            }
    }
}
