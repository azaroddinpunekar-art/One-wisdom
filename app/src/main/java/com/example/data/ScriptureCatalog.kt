package com.example.data

import com.example.model.LifeTopic
import com.example.model.ScriptureSimilarity
import com.example.model.ScriptureSource
import com.example.model.ScriptureVerse

object ScriptureCatalog {

  val quranVerses: List<ScriptureVerse> =
    listOf(
      ScriptureVerse(
        id = "q_94_5_6",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah Ash-Sharh 94:5–6",
        referenceHi = "सूरह अश-शरह 94:5–6",
        topic = LifeTopic.PATIENCE,
        originalText = "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا ۝ إِنَّ مَعَ الْعُسْرِ يُسْرًا",
        transcript = "Fa-inna ma'al-'usri yusra. Inna ma'al-'usri yusra.",
        englishTranslation =
          "For indeed, with hardship comes ease. Indeed, with every hardship comes ease.",
        hindiTranslation =
          "निश्चय ही कठिनाई के साथ आसानी है। निश्चय ही हर कठिनाई के साथ आसानी है।",
        dailyApplicationEn =
          "Ease is not merely waiting after trouble ends; hidden openings for growth and relief exist right alongside difficult days.",
        dailyApplicationHi =
          "राहत केवल संकट समाप्त होने के बाद नहीं आती; कठिनाइयों के बीच भी समाधान और आशा के द्वार मौजूद रहते हैं।",
      ),
      ScriptureVerse(
        id = "q_13_28",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah Ar-Ra'd 13:28",
        referenceHi = "सूरह अर-रअद 13:28",
        topic = LifeTopic.PEACE,
        originalText = "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
        transcript = "Alaa bi-dhikrillahi tatma'innul-quloob.",
        englishTranslation =
          "Unquestionably, in the remembrance of the Divine do hearts find lasting peace.",
        hindiTranslation =
          "सुन लो! ईश्वर के स्मरण से ही हृदयों को सच्ची शांति और सुकून प्राप्त होता है।",
        dailyApplicationEn =
          "When news, deadlines, or uncertainty overwhelm your thoughts, pause for mindful remembrance and quiet breath to anchor the heart.",
        dailyApplicationHi =
          "जब चिंताओं या काम के दबाव से मन अशांत हो, तो कुछ पल रुककर ईश्वरीय स्मरण और शांत चिंतन से हृदय को स्थिर करें।",
      ),
      ScriptureVerse(
        id = "q_2_286",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah Al-Baqarah 2:286",
        referenceHi = "सूरह अल-बक़रह 2:286",
        topic = LifeTopic.GRIEF,
        originalText = "لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا",
        transcript = "Laa yukallifullahu nafsan illaa wus'ahaa.",
        englishTranslation = "God does not burden any soul beyond what it has the strength to bear.",
        hindiTranslation = "ईश्वर किसी भी आत्मा पर उसकी सहनशक्ति से अधिक बोझ नहीं डालता।",
        dailyApplicationEn =
          "Even when life feels unbearably heavy, trust that inner resilience is already built into your spirit, step by step.",
        dailyApplicationHi =
          "जब जीवन की परिस्थितियाँ भारी लगें, तब भी यह विश्वास रखें कि आपके भीतर उस स्थिति का सामना करने की क्षमता निहित है।",
      ),
      ScriptureVerse(
        id = "q_3_134",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah Aal-Imran 3:134",
        referenceHi = "सूरह आल-इमरान 3:134",
        topic = LifeTopic.FORGIVENESS,
        originalText =
          "وَالْكَاظِمِينَ الْغَيْظَ وَالْعَافِينَ عَنِ النَّاسِ ۗ وَاللَّهُ يُحِبُّ الْمُحْسِنِينَ",
        transcript =
          "Wal-kaazimeenal-ghayza wal-'aafeena 'anin-naas; wallahu yuhibbul-muhsineen.",
        englishTranslation =
          "Those who restrain their anger and pardon people—and God loves those who do good.",
        hindiTranslation =
          "जो क्रोध को पी जाते हैं और लोगों को क्षमा कर देते हैं—निश्चय ही ईश्वर ऐसे भलाई करने वालों से प्रेम करता है।",
        dailyApplicationEn =
          "Strength is not winning an argument in heat; true strength is cooling anger, choosing dignity, and releasing resentment.",
        dailyApplicationHi =
          "सच्ची शक्ति क्रोध में उत्तर देने में नहीं, बल्कि आवेश को रोककर क्षमा और सद्भाव चुनने में है।",
      ),
      ScriptureVerse(
        id = "q_41_34",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah Fussilat 41:34",
        referenceHi = "सूरह फ़ुस्सिलत 41:34",
        topic = LifeTopic.FORGIVENESS,
        originalText =
          "ادْفَعْ بِالَّتِي هِيَ أَحْسَنُ فَإِذَا الَّذِي بَيْنَكَ وَبَيْنَهُ عَدَاوَةٌ كَأَنَّهُ وَلِيٌّ حَمِيمٌ",
        transcript =
          "Idfa' billatee hiya ahsanu fa-idhal-ladhee baynaka wa baynahu 'adaawatun ka-annahu waliyyun hameem.",
        englishTranslation =
          "Repel harshness with what is better; then the one between whom and you there was enmity may become like a close friend.",
        hindiTranslation =
          "बुराई को सर्वोत्तम भलाई से दूर करो; तब जिसके और तुम्हारे बीच शत्रुता थी, वह घनिष्ठ मित्र जैसा हो जाएगा।",
        dailyApplicationEn =
          "Breaking cycles of hostility in families or workplaces begins when one person responds with calm integrity instead of retaliation.",
        dailyApplicationHi =
          "परिवार या कार्यस्थल में कटुता की श्रृंखला तभी टूटती है जब कोई व्यक्ति प्रतिशोध के बजाय शांत और उत्तम व्यवहार अपनाता है।",
      ),
      ScriptureVerse(
        id = "q_49_13",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah Al-Hujurat 49:13",
        referenceHi = "सूरह अल-हुजुरात 49:13",
        topic = LifeTopic.COMPASSION,
        originalText =
          "يَا أَيُّهَا النَّاسُ إِنَّا خَلَقْنَاكُم مِّن ذَكَرٍ وَأُنثَىٰ وَجَعَلْنَاكُمْ شُعُوبًا وَقَبَائِلَ لِتَعَارَفُوا ۚ إِنَّ أَكْرَمَكُمْ عِندَ اللَّهِ أَتْقَاكُمْ",
        transcript =
          "Yaa ayyuhan-naasu innaa khalaqnaakum min dhakarin wa unthaa wa ja'alnaakum shu'ooban wa qabaa'ila li-ta'aarafoo; inna akramakum 'indallahi atqaakum.",
        englishTranslation =
          "O humankind, We created you from a male and female and made you into nations and tribes so you may know one another. The noblest among you is the most righteous.",
        hindiTranslation =
          "हे मनुष्यों! हमने तुम्हें एक पुरुष और एक स्त्री से बनाया और तुम्हें राष्ट्रों व समुदायों में रखा ताकि तुम एक-दूसरे को पहचानो। ईश्वर की दृष्टि में सबसे श्रेष्ठ वही है जो सबसे अधिक सदाचारी है।",
        dailyApplicationEn =
          "Diversity across cultures and faiths is meant for mutual understanding and respect, never prejudice or division.",
        dailyApplicationHi =
          "विभिन्न संस्कृतियों और परंपराओं की विविधता आपसी परिचय और सम्मान के लिए है, भेदभाव के लिए नहीं।",
      ),
      ScriptureVerse(
        id = "q_4_135",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah An-Nisa 4:135",
        referenceHi = "सूरह अन-निसा 4:135",
        topic = LifeTopic.TRUTH,
        originalText =
          "يَا أَيُّهَا الَّذِينَ آمَنُوا كُونُوا قَوَّامِينَ بِالْقِسْطِ شُهَدَاءَ لِلَّهِ وَلَوْ عَلَىٰ أَنفُسِكُمْ",
        transcript =
          "Yaa ayyuhal-ladheena aamanoo koonoo qawwaameena bil-qisti shuhadaa'a lillahi wa law 'alaa anfusikum.",
        englishTranslation =
          "Stand out firmly for justice as witnesses to truth, even if it goes against your own self-interest.",
        hindiTranslation =
          "न्याय और सत्य के पक्ष में दृढ़ता से खड़े रहो, भले ही वह तुम्हारे अपने स्वार्थ के विरुद्ध ही क्यों न हो।",
        dailyApplicationEn =
          "Ethical courage at work and home means doing what is fair even when cutting corners feels easier.",
        dailyApplicationHi =
          "दैनिक जीवन में नैतिक साहस का अर्थ है लाभ-हानि से ऊपर उठकर सदैव न्याय और ईमानदारी का पक्ष लेना।",
      ),
      ScriptureVerse(
        id = "q_76_8_9",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah Al-Insan 76:8–9",
        referenceHi = "सूरह अल-इंसान 76:8–9",
        topic = LifeTopic.DUTY,
        originalText =
          "وَيُطْعِمُونَ الطَّعَامَ عَلَىٰ حُبِّهِ مِسْكِينًا وَيَتِيمًا وَأَسِيرًا ۝ إِنَّمَا نُطْعِمُكُمْ لِوَجْهِ اللَّهِ لَا نُرِيدُ مِنكُمْ جَزَاءً وَلَا شُكُورًا",
        transcript =
          "Wa yut'imoonat-ta'aama 'alaa hubbihi miskeenan wa yateeman wa aseeraa. Innamaa nut'imukum li-wajhillahi laa nureedu minkum jazaa'an wa laa shukooraa.",
        englishTranslation =
          "They feed the needy, the orphan, and the captive out of love, saying: We serve you solely for God's sake, seeking neither reward nor thanks.",
        hindiTranslation =
          "वे निर्धन, अनाथ और असहाय को प्रेमपूर्वक भोजन कराते हैं और कहते हैं: हम यह सेवा केवल ईश्वर की प्रसन्नता के लिए करते हैं, बदले में न पुरस्कार चाहते हैं न धन्यवाद।",
        dailyApplicationEn =
          "Selfless service uplifts society most when performed silently without chasing praise or social credit.",
        dailyApplicationHi =
          "निःस्वार्थ सेवा समाज को तब सबसे अधिक सशक्त बनाती है जब वह प्रशंसा या प्रतिफल की अपेक्षा के बिना की जाए।",
      ),
      ScriptureVerse(
        id = "q_14_7",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah Ibrahim 14:7",
        referenceHi = "सूरह इब्राहीम 14:7",
        topic = LifeTopic.GRATITUDE,
        originalText = "لَئِن شَكَرْتُمْ لَأَزِيدَنَّكُمْ",
        transcript = "La-in shakartum la-azeedannakum.",
        englishTranslation = "If you are truly grateful, I will surely increase your blessings.",
        hindiTranslation = "यदि तुम कृतज्ञ रहोगे, तो मैं तुम्हारे जीवन में अनुग्रह को अवश्य बढ़ाऊँगा।",
        dailyApplicationEn =
          "Noticing what is already abundant today shifts the mind out of scarcity and invites greater inner contentment.",
        dailyApplicationHi =
          "आज जो प्राप्त है उसके प्रति आभार व्यक्त करने से मन अभाव की चिंता से निकलकर संतोष की ओर बढ़ता है।",
      ),
      ScriptureVerse(
        id = "q_31_18",
        source = ScriptureSource.QURAN,
        referenceEn = "Surah Luqman 31:18",
        referenceHi = "सूरह लुक़मान 31:18",
        topic = LifeTopic.HUMILITY,
        originalText =
          "وَلَا تُصَعِّرْ خَدَّكَ لِلنَّاسِ وَلَا تَمْشِ فِي الْأَرْضِ مَرَحًا ۖ إِنَّ اللَّهَ لَا يُحِبُّ كُلَّ مُخْتَالٍ فَخُورٍ",
        transcript =
          "Wa laa tusa''ir khaddaka lin-naasi wa laa tamshi fil-ardi marahaa; innallaha laa yuhibbu kulla mukhtaalin fakhoor.",
        englishTranslation =
          "Do not turn your face away from people in arrogance, nor walk boastfully on earth; God does not love the proud and boastful.",
        hindiTranslation =
          "अहंकार से लोगों से मुँह मत फेरो और धरती पर इतरा कर मत चलो; ईश्वर किसी भी घमंडी व्यक्ति को पसंद नहीं करता।",
        dailyApplicationEn =
          "Listen attentively to everyone regardless of status; humility keeps relationships warm and minds open to learning.",
        dailyApplicationHi =
          "पद या स्थिति की परवाह किए बिना हर व्यक्ति से विनम्रता से मिलें; विनम्रता संबंधों को जोड़ती है।",
      ),
    )

  val gitaVerses: List<ScriptureVerse> =
    listOf(
      ScriptureVerse(
        id = "g_2_47",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 2.47",
        referenceHi = "श्रीमद्भगवद्गीता 2.47",
        topic = LifeTopic.DUTY,
        originalText =
          "कर्मण्येवाधिकारस्ते मा फलेषु कदाचन ।\nमा कर्मफलहेतुर्भूर्मा ते सङ्गोऽस्त्वकर्मणि ॥",
        transcript =
          "Karmanye vadhikaraste ma phaleshu kadachana |\nMa karma-phala-hetur bhur ma te sango'stv akarmani ||",
        englishTranslation =
          "You have a right to your dedicated action alone, never to its fruits. Never let outcomes be your sole motive, nor fall into inaction.",
        hindiTranslation =
          "तुम्हारा अधिकार केवल अपने कर्तव्य कर्म करने में है, फल में नहीं। न तो कर्मफल के लोभी बनो और न ही कर्म से विमुख हो।",
        dailyApplicationEn =
          "Give 100% effort to your work, studies, or family care while letting go of anxious obsession over results outside your control.",
        dailyApplicationHi =
          "अपने कार्य और कर्तव्य में पूरा प्रयास लगाएं, पर जो परिणाम आपके नियंत्रण में नहीं हैं उनकी व्यर्थ चिंता छोड़ दें।",
      ),
      ScriptureVerse(
        id = "g_2_48",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 2.48",
        referenceHi = "श्रीमद्भगवद्गीता 2.48",
        topic = LifeTopic.PEACE,
        originalText =
          "योगस्थः कुरु कर्माणि सङ्गं त्यक्त्वा धनञ्जय ।\nसिद्ध्यसिद्ध्योः समो भूत्वा समत्वं योग उच्यते ॥",
        transcript =
          "Yogasthah kuru karmani sangam tyaktva dhananjaya |\nSiddhy-asiddhyoh samo bhutva samatvam yoga uchyate ||",
        englishTranslation =
          "Perform your duties steadfastly, letting go of selfish attachment, remaining balanced in both success and failure. Evenness of mind is Yoga.",
        hindiTranslation =
          "आसक्ति त्यागकर, सफलता और असफलता में समभाव रखते हुए कर्म करो। मन का यह संतुलन ही सच्चा योग कहलाता है।",
        dailyApplicationEn =
          "Do not let praise inflate your ego or setbacks crush your spirit; steady composure keeps your clarity intact.",
        dailyApplicationHi =
          "सफलता में अहंकार और असफलता में निराशा से बचें; संतुलित मन ही सही निर्णय लेने की शक्ति देता है।",
      ),
      ScriptureVerse(
        id = "g_2_14",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 2.14",
        referenceHi = "श्रीमद्भगवद्गीता 2.14",
        topic = LifeTopic.PATIENCE,
        originalText =
          "मात्रास्पर्शास्तु कौन्तेय शीतोष्णसुखदुःखदाः ।\nआगमापायिनोऽनित्यास्तांस्तितिक्षस्व भारत ॥",
        transcript =
          "Matra-sparsas tu kaunteya sitoshna-sukha-duhkha-dah |\nAgamapayino 'nityas tams titikshasva bharata ||",
        englishTranslation =
          "Sensory experiences bring heat and cold, pleasure and pain; they come and go and are temporary. Endure them with calm patience.",
        hindiTranslation =
          "इंद्रियों के संपर्क से सर्दी-गर्मी और सुख-दुःख आते हैं; ये अस्थायी और परिवर्तनशील हैं, अतः इन्हें धैर्य से सहन करो।",
        dailyApplicationEn =
          "Every hard season is temporary like passing weather. Ground yourself in patience instead of panicking.",
        dailyApplicationHi =
          "कठिन समय भी मौसम की तरह बदलता है; घबराने के बजाय धैर्य और स्थिरता के साथ समय को पार करें।",
      ),
      ScriptureVerse(
        id = "g_2_63",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 2.63",
        referenceHi = "श्रीमद्भगवद्गीता 2.63",
        topic = LifeTopic.FORGIVENESS,
        originalText =
          "क्रोधाद्भवति संमोहः संमोहात्स्मृतिविभ्रमः ।\nस्मृतिभ्रंशाद् बुद्धिनाशो बुद्धिनाशात्प्रणश्यति ॥",
        transcript =
          "Krodhad bhavati sammohah sammohat smriti-vibhramah |\nSmriti-bhramsad buddhi-naso buddhi-nasat pranasyati ||",
        englishTranslation =
          "From anger comes clouding of judgment; from that comes confusion of memory and loss of wisdom, leading to self-ruin.",
        hindiTranslation =
          "क्रोध से विवेक अंधकारमय होता है, जिससे स्मृति भ्रमित होती है, बुद्धि नष्ट होती है और व्यक्ति अपना अहित कर बैठता है।",
        dailyApplicationEn =
          "Recognize anger early before speaking or texting; a few seconds of pause protects relationships and clarity.",
        dailyApplicationHi =
          "क्रोध आते ही बोलने या प्रतिक्रिया देने से पहले रुकें; कुछ सेकंड का संयम बड़े नुकसान से बचाता है।",
      ),
      ScriptureVerse(
        id = "g_6_29",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 6.29",
        referenceHi = "श्रीमद्भगवद्गीता 6.29",
        topic = LifeTopic.COMPASSION,
        originalText =
          "सर्वभूतस्थमात्मानं सर्वभूतानि चात्मनि ।\nईक्षते योगयुक्तात्मा सर्वत्र समदर्शनः ॥",
        transcript =
          "Sarva-bhuta-stham atmanam sarva-bhutani chatmani |\nIkshate yoga-yuktatma sarvatra sama-darsanah ||",
        englishTranslation =
          "A harmonized soul sees the same Divine essence in all beings and all beings within the Self, looking upon everyone with an equal eye.",
        hindiTranslation =
          "योगयुक्त समदर्शी मनुष्य सभी प्राणियों में एक ही परमात्म-तत्व को देखता है और सबके प्रति समान करुणा का भाव रखता है।",
        dailyApplicationEn =
          "Treat every neighbor, colleague, and stranger with dignity—seeing shared humanity dissolves bias and unkindness.",
        dailyApplicationHi =
          "हर व्यक्ति में समान मानवीय गरिमा को देखें; समभाव रखने से भेदभाव और कटुता स्वतः समाप्त हो जाते हैं।",
      ),
      ScriptureVerse(
        id = "g_12_13",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 12.13",
        referenceHi = "श्रीमद्भगवद्गीता 12.13",
        topic = LifeTopic.FORGIVENESS,
        originalText =
          "अद्वेष्टा सर्वभूतानां मैत्रः करुण एव च ।\nनिर्ममो निरहङ्कारः समदुःखसुखः क्षमी ॥",
        transcript =
          "Adveshta sarva-bhutanam maitrah karuna eva cha |\nNirmamo nirahankarah sama-duhkha-sukhah kshami ||",
        englishTranslation =
          "One who hates no living being, who is friendly and compassionate, free from ego, balanced in sorrow and joy, and ever forgiving is dear to the Divine.",
        hindiTranslation =
          "जो किसी प्राणी से द्वेष नहीं करता, सबका मित्र और करुणामय है, अहंकार से मुक्त, सुख-दुःख में समान और क्षमाशील है—वह ईश्वर को अत्यंत प्रिय है।",
        dailyApplicationEn =
          "Practice active friendliness and forgiveness each day; letting go of ego brings immediate lightness to the mind.",
        dailyApplicationHi =
          "प्रतिदिन मित्रता, करुणा और क्षमा का अभ्यास करें; अहंकार छोड़ने से मन तुरंत हल्का और शांत होता है।",
      ),
      ScriptureVerse(
        id = "g_17_15",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 17.15",
        referenceHi = "श्रीमद्भगवद्गीता 17.15",
        topic = LifeTopic.TRUTH,
        originalText =
          "अनुद्वेगकरं वाक्यं सत्यं प्रियहितं च यत् ।\nस्वाध्यायाभ्यसनं चैव वाङ्मयं तप उच्यते ॥",
        transcript =
          "Anudvega-karam vakyam satyam priya-hitam cha yat |\nSvadhyayabhyasanam chaiva van-mayam tapa uchyate ||",
        englishTranslation =
          "Speech that does not agitate others, that is truthful, gentle, and beneficial—together with regular study—is true discipline of speech.",
        hindiTranslation =
          "जो वाणी दूसरों को पीड़ा न पहुँचाए, सत्य, प्रिय और कल्याणकारी हो, तथा स्वाध्याय का अभ्यास हो—वही वाणी का तप है।",
        dailyApplicationEn =
          "Before sharing an opinion or criticism, ask: Is it true, kind, and genuinely helpful to the person hearing it?",
        dailyApplicationHi =
          "कुछ भी बोलने से पहले स्वयं से पूछें: क्या यह बात सत्य, विनम्र और सामने वाले के लिए हितकारी है?",
      ),
      ScriptureVerse(
        id = "g_17_20",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 17.20",
        referenceHi = "श्रीमद्भगवद्गीता 17.20",
        topic = LifeTopic.GRATITUDE,
        originalText =
          "दातव्यमिति यद्दानं दीयतेऽनुपकारिणे ।\nदेशे काले च पात्रे च तद्दानं सात्त्विकं स्मृतम् ॥",
        transcript =
          "Datavyam iti yad danam diyate 'nupakarine |\nDese kale cha patre cha tad danam sattvikam smritam ||",
        englishTranslation =
          "Giving solely out of duty, expecting nothing in return, at the right time and place to someone truly in need, is the purest charity.",
        hindiTranslation =
          "किसी प्रतिफल की इच्छा के बिना, केवल कर्तव्य मानकर उचित समय, स्थान और सुपात्र को दिया गया दान सात्त्विक दान है।",
        dailyApplicationEn =
          "Share your resources, knowledge, or time quietly as an expression of gratitude rather than a transaction.",
        dailyApplicationHi =
          "कृतज्ञता के रूप में अपने समय, ज्ञान या संसाधनों का दान बिना किसी स्वार्थ या प्रदर्शन के करें।",
      ),
      ScriptureVerse(
        id = "g_13_8",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 13.8",
        referenceHi = "श्रीमद्भगवद्गीता 13.8",
        topic = LifeTopic.HUMILITY,
        originalText =
          "अमानित्वमदम्भित्वमहिंसा क्षान्तिरार्जवम् ।\nआचार्योपासनं शौचं स्थैर्यमात्मविनिग्रहः ॥",
        transcript =
          "Amanitvam adambhitvam ahimsa kshantir arjavam |\nAcharyopasanam saucham sthairyam atma-vinigrahah ||",
        englishTranslation =
          "Humility, absence of pride, non-harming, patience, sincerity, purity, steadiness, and self-mastery are the pillars of true knowledge.",
        hindiTranslation =
          "विनम्रता, दिखावे से मुक्ति, अहिंसा, सहनशीलता, सरलता, पवित्रता, स्थिरता और आत्म-संयम ही सच्चे ज्ञान के गुण हैं।",
        dailyApplicationEn =
          "True wisdom is measured not by how much we boast, but by our gentleness, honesty, and self-restraint.",
        dailyApplicationHi =
          "सच्ची विद्वत्ता दिखावे में नहीं, बल्कि सरलता, अहिंसा और आत्म-संयम में प्रकट होती है।",
      ),
      ScriptureVerse(
        id = "g_2_27",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = "Bhagavad Gita 2.27",
        referenceHi = "श्रीमद्भगवद्गीता 2.27",
        topic = LifeTopic.GRIEF,
        originalText =
          "जातस्य हि ध्रुवो मृत्युर्ध्रुवं जन्म मृतस्य च ।\nतस्मादपरिहार्येऽर्थे न त्वं शोचितुमर्हसि ॥",
        transcript =
          "Jatasya hi dhruvo mrityur dhruvam janma mritasya cha |\nTasmad apariharye 'rthe na tvam sochitum arhasi ||",
        englishTranslation =
          "For all that is born, change and passing are certain; therefore do not be paralyzed by sorrow over the inevitable, but live with purpose.",
        hindiTranslation =
          "जो जन्मा है उसका परिवर्तन निश्चित है; अतः जो अपरिहार्य है उसके शोक में टूटने के बजाय धैर्य और कर्तव्य से जीवन को संभालो।",
        dailyApplicationEn =
          "Honor your loved ones and grieve sincerely, while gently remembering life's natural rhythm so grief does not steal your peace forever.",
        dailyApplicationHi =
          "प्रियजनों की स्मृति का सम्मान करते हुए धैर्य धारण करें और जीवन के स्वाभाविक चक्र को स्वीकार कर आगे बढ़ें।",
      ),
    )

  val allVerses: List<ScriptureVerse> = quranVerses + gitaVerses

  fun findQuranVerse(id: String): ScriptureVerse = quranVerses.first { it.id == id }

  fun findGitaVerse(id: String): ScriptureVerse = gitaVerses.first { it.id == id }

  val similarities: List<ScriptureSimilarity> =
    listOf(
      ScriptureSimilarity(
        id = "sim_selfless_service",
        titleEn = "Selfless Service & Pure Charity",
        titleHi = "निःस्वार्थ सेवा और सात्त्विक दान",
        humanityImpactEn =
          "Both scriptures teach that society flourishes when people help the vulnerable purely out of compassion—without seeking applause, favors, or ego gratification.",
        humanityImpactHi =
          "दोनों ग्रंथ सिखाते हैं कि समाज तभी समृद्ध होता है जब लोग बिना किसी यश, प्रतिफल या अहंकार के ज़रूरतमंदों की सहायता करें।",
        quranVerse = findQuranVerse("q_76_8_9"),
        gitaVerse = findGitaVerse("g_17_20"),
        sharedTakeawayEn =
          "Serve quietly: give food, time, or kindness to someone who cannot repay you today.",
        sharedTakeawayHi =
          "चुपचाप सेवा करें: किसी ऐसे व्यक्ति की मदद करें जो बदले में कुछ लौटा न सके।",
      ),
      ScriptureSimilarity(
        id = "sim_anger_forgiveness",
        titleEn = "Mastering Anger & Choosing Forgiveness",
        titleHi = "क्रोध पर विजय और क्षमा का मार्ग",
        humanityImpactEn =
          "Unchecked anger clouds reason and fractures families and communities. Both texts elevate self-restraint and forgiveness as the highest form of inner strength.",
        humanityImpactHi =
          "अनियंत्रित क्रोध विवेक को नष्ट कर परिवारों व समाज को तोड़ता है। दोनों ग्रंथ संयम और क्षमा को सबसे बड़ा बल बताते हैं।",
        quranVerse = findQuranVerse("q_3_134"),
        gitaVerse = findGitaVerse("g_2_63"),
        sharedTakeawayEn =
          "Pause before reacting in anger; protecting peace and dignity is stronger than winning an argument.",
        sharedTakeawayHi =
          "गुस्से में प्रतिक्रिया देने से पहले रुकें; शांति और गरिमा की रक्षा करना बहस जीतने से बड़ा है।",
      ),
      ScriptureSimilarity(
        id = "sim_universal_brotherhood",
        titleEn = "Universal Brotherhood & Equal Dignity",
        titleHi = "विश्व बंधुत्व और समान मानवीय गरिमा",
        humanityImpactEn =
          "Across borders, languages, and backgrounds, both scriptures remind humanity that we share one sacred origin and should meet each other with empathy rather than prejudice.",
        humanityImpactHi =
          "सीमाओं, भाषाओं और पृष्ठभूमियों से परे, दोनों ग्रंथ याद दिलाते हैं कि पूरी मानवता एक ही सूत्र में बंधी है और भेदभाव से ऊपर उठना ही धर्म है।",
        quranVerse = findQuranVerse("q_49_13"),
        gitaVerse = findGitaVerse("g_6_29"),
        sharedTakeawayEn =
          "Look past labels and treat every person you meet as part of one shared human family.",
        sharedTakeawayHi =
          "ऊपरी भेदों से ऊपर उठकर हर मनुष्य को एक ही मानव परिवार का हिस्सा मानें।",
      ),
      ScriptureSimilarity(
        id = "sim_steadfast_hope",
        titleEn = "Endurance, Equanimity & Hope in Hardship",
        titleHi = "कठिनाई में धैर्य, समभाव और आशा",
        humanityImpactEn =
          "Life brings unpredictable storms. Both scriptures anchor the human mind in resilience: difficulties are temporary, and steady patience keeps despair from taking over.",
        humanityImpactHi =
          "जीवन में सुख-दुःख आते रहते हैं। दोनों ग्रंथ सिखाते हैं कि कठिनाइयाँ अस्थायी हैं और समभाव तथा धैर्य से हर संकट पार किया जा सकता है।",
        quranVerse = findQuranVerse("q_94_5_6"),
        gitaVerse = findGitaVerse("g_2_14"),
        sharedTakeawayEn =
          "Breathe through temporary storms with faith that relief and clarity accompany perseverance.",
        sharedTakeawayHi =
          "अस्थायी संकटों में धैर्य रखें; निरंतर प्रयास और विश्वास के साथ सहजता अवश्य आती है।",
      ),
      ScriptureSimilarity(
        id = "sim_truth_justice",
        titleEn = "Truthfulness, Integrity & Gentle Speech",
        titleHi = "सत्यनिष्ठा, न्याय और मधुर वाणी",
        humanityImpactEn =
          "Trustworthy communities depend on honest words and fair actions, even when truth is inconvenient. Both teachings join moral courage with kindness in speech.",
        humanityImpactHi =
          "एक स्वस्थ समाज की नींव सत्य, न्याय और विनम्र संवाद पर टिकी होती है। दोनों ग्रंथ कठिन परिस्थितियों में भी सत्य और करुणा साथ निभाने की शिक्षा देते हैं।",
        quranVerse = findQuranVerse("q_4_135"),
        gitaVerse = findGitaVerse("g_17_15"),
        sharedTakeawayEn =
          "Stand for fairness without cruelty—let your words and choices be both truthful and healing.",
        sharedTakeawayHi =
          "निष्पक्षता के साथ खड़े रहें—आपकी वाणी और कर्म सत्य होने के साथ-साथ हितकारी भी हों।",
      ),
      ScriptureSimilarity(
        id = "sim_humility",
        titleEn = "Humility Over Ego & Arrogance",
        titleHi = "अहंकार पर विनम्रता की विजय",
        humanityImpactEn =
          "Arrogance isolates people and fuels conflict. Both the Quran and the Bhagavad Gita praise humility, simplicity, and gentle respect toward others.",
        humanityImpactHi =
          "अहंकार मनुष्य को अकेला कर देता है और संघर्ष बढ़ाता है। क़ुरआन और गीता दोनों विनम्रता, सरलता और सभी के प्रति आदर को श्रेष्ठ गुण मानते हैं।",
        quranVerse = findQuranVerse("q_31_18"),
        gitaVerse = findGitaVerse("g_13_8"),
        sharedTakeawayEn =
          "Walk gently, listen deeply, and measure success by kindness rather than pride.",
        sharedTakeawayHi =
          "विनम्रता से चलें, दूसरों की बात ध्यान से सुनें और सफलता को करुणा से मापें, घमंड से नहीं।",
      ),
      ScriptureSimilarity(
        id = "sim_goodness_over_evil",
        titleEn = "Meeting Hostility with Compassion",
        titleHi = "कटुता का उत्तर सद्भाव से देना",
        humanityImpactEn =
          "Returning harm for harm multiplies human suffering. Both scriptures inspire humanity to break cycles of hatred through goodness, friendliness, and mercy.",
        humanityImpactHi =
          "बुराई के बदले बुराई केवल पीड़ा बढ़ाती है। दोनों ग्रंथ घृणा को करुणा, मैत्री और उदारता से शांत करने का मार्ग दिखाते हैं।",
        quranVerse = findQuranVerse("q_41_34"),
        gitaVerse = findGitaVerse("g_12_13"),
        sharedTakeawayEn =
          "Choose to be the person who ends a grudge with grace rather than passing pain forward.",
        sharedTakeawayHi =
          "कटुता को आगे बढ़ाने के बजाय सद्भाव और करुणा से विवाद को समाप्त करने वाले बनें।",
      ),
    )
}
