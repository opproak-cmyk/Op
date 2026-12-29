package com.example.data

import com.example.model.AreaUnit
import com.example.model.BestPracticeTip
import com.example.model.ChecklistPhase
import com.example.model.ChecklistTask
import com.example.model.CostEstimate
import com.example.model.DocumentItem
import com.example.model.EbpsStep
import com.example.model.FinishTier
import com.example.model.MaterialItem
import com.example.model.MistakePair
import com.example.model.OnlineServiceItem
import com.example.model.TipCategory
import kotlin.math.roundToInt
import kotlin.math.roundToLong

object NepaliConstructionRepository {

    const val SQ_FT_PER_ANNA = 342.25

    val materials: List<MaterialItem> = listOf(
        MaterialItem(
            id = "cement",
            name = "सिमेन्ट (OPC र PPC)",
            englishTag = "Cement · Grade 43 / 53",
            category = "मुख्य संरचना",
            usageSummary = "जग, पिलर, बिम र छत ढलानको लागि OPC र प्लास्टर/गारोको लागि PPC उपयुक्त हुन्छ।",
            qualityCheck = "बोरामा मिति हेर्नुहोस् (३ महिनाभन्दा पुरानो नलिनुहोस्)। हातले छाम्दा गाँठो परेको हुनु हुँदैन।",
            bestChoiceTip = "ढलानमा OPC सिमेन्टले छिटो मजबुती दिन्छ भने PPC ले प्लास्टरमा चर्कन कम गर्छ र पानी रोक्छ।",
            approxUnit = "बोरा (५० केजी)",
            searchKeywords = "cement opc ppc dhalan plaster siment"
        ),
        MaterialItem(
            id = "rebar",
            name = "डण्डी / सरिया (TMT Fe-500D)",
            englishTag = "TMT Steel Bar · NS Certified",
            category = "मुख्य संरचना",
            usageSummary = "भूकम्प प्रतिरोधी बलियो संरचनाको मेरुदण्ड। पिलरमा १६mm/१२mm र रिङ (Stirrup) मा ८mm प्रयोग हुन्छ।",
            qualityCheck = "नेपाल गुणस्तर (NS) चिन्ह, खिया नलागेको र सजिलै मोड्दा नचर्किने लचकता जाँच्नुहोस्।",
            bestChoiceTip = "Fe-500D ग्रेडको डण्डीमा लचकता (Ductility) बढी हुने भएकाले भूकम्पको झट्का राम्रोसँग थेग्छ।",
            approxUnit = "केजी / टन",
            searchKeywords = "steel rod dandi sariya tmt fe500d pillar beam"
        ),
        MaterialItem(
            id = "bricks",
            name = "इँटा वा AAC ब्लक",
            englishTag = "Bricks / AAC Blocks",
            category = "गारो र पर्खाल",
            usageSummary = "बाहिरी पर्खालको लागि ९ इन्च र भित्री पार्टेसनको लागि ४ इन्च गारो लगाइन्छ।",
            qualityCheck = "राम्रो पाकेको रातो इँटा आपसमा ठोक्दा टङ्ङ घण्टी जस्तो आवाज आउनु पर्छ र १ मिटरबाट खसाल्दा नभाँचिनु पर्छ।",
            bestChoiceTip = "माथिल्लो तल्लाको तौल घटाउन र गर्मी/चिसो रोक्न AAC ब्लक प्रयोग गर्दा घर हल्का र शान्त हुन्छ।",
            approxUnit = "थान / घनमिटर",
            searchKeywords = "brick ita aac block wall garo"
        ),
        MaterialItem(
            id = "sand",
            name = "बालुवा (खोला वा क्रसर)",
            englishTag = "River / Washed Sand",
            category = "मुख्य संरचना",
            usageSummary = "ढलानमा खस्रो (Coarse) बालुवा र प्लास्टरमा मसिना सफा बालुवा चाहिन्छ।",
            qualityCheck = "पानी राखेको गिलासमा बालुवा हाल्दा माटो/हिले तह ५% भन्दा बढी जमेको हुनु हुँदैन।",
            bestChoiceTip = "वाश गरिएको क्रसर बालुवा (M-Sand) वा चालेको खोलाको बालुवाले बलियो र चिल्लो फिनिश दिन्छ।",
            approxUnit = "घनफिट / टिप्पर",
            searchKeywords = "sand baluwa silt test plaster"
        ),
        MaterialItem(
            id = "aggregate",
            name = "गिट्टी (Aggregate)",
            englishTag = "20mm & 10mm Crushed Stone",
            category = "मुख्य संरचना",
            usageSummary = "RCC ढलान, पिलर र जगमा २०mm र १०mm गिट्टी मिसाएर कङ्क्रिट बनाइन्छ।",
            qualityCheck = "गिट्टी कडा, कोणात्मक (Angular) र धुलो/माटो मिसिएको नहुनु पर्छ।",
            bestChoiceTip = "समान आकारको सफा गिट्टी प्रयोग गर्दा कङ्क्रिटभित्र हावाको खाली ठाउँ कम रहन्छ।",
            approxUnit = "घनफिट / टिप्पर",
            searchKeywords = "aggregate gitti concrete gravel"
        ),
        MaterialItem(
            id = "waterproofing",
            name = "वाटरप्रुफिङ र DPC केमिकल",
            englishTag = "Waterproofing · Damp Proofing",
            category = "सुरक्षा र दिगोपन",
            usageSummary = "जगको प्लिन्थ तह (DPC), छत, बाथरुम र पानी ट्याङ्कीमा सेपेज रोक्न अनिवार्य छ।",
            qualityCheck = "बाथरुमको ढलानमा कम्तीमा २४–४८ घण्टा पानी जमाएर चुहावट परीक्षण (Ponding Test) गर्नुहोस्।",
            bestChoiceTip = "भित्ता पप्री पर्ने (Efflorescence) समस्याबाट बच्न सुरुमै राम्रो वाटरप्रुफ कोटिङ गर्नु सस्तो पर्छ।",
            approxUnit = "लिटर / किट",
            searchKeywords = "waterproofing dpc seepage damp chhat bathroom"
        ),
        MaterialItem(
            id = "plumbing",
            name = "पाइपिङ (CPVC / uPVC)",
            englishTag = "Plumbing & Drainage Pipes",
            category = "बिजुली र पानी",
            usageSummary = "तातो-चिसो खानेपानीको लागि CPVC/PPR र ढल निकासको लागि मोटो uPVC/SWR पाइप चाहिन्छ।",
            qualityCheck = "वाल भित्र छोप्नु (Conceal) अघि पानीको प्रेशर टेस्ट अनिवार्य गराउनुहोस्।",
            bestChoiceTip = "बाथरुमको पाइप बाहिरी शाफ्टबाट राख्दा भविष्यमा मर्मत गर्दा टायल फुटाउनु पर्दैन।",
            approxUnit = "थान (फिट अनुसार)",
            searchKeywords = "plumbing pipe cpvc upvc water bathroom drainage"
        ),
        MaterialItem(
            id = "electrical",
            name = "बिजुली तार र सुरक्षा उपकरण",
            englishTag = "FRLS Copper Wire · MCB · RCCB",
            category = "बिजुली र पानी",
            usageSummary = "आगो नफैलिने FRLS तामाको तार, छुट्टाछुट्टै MCB र झट्का रोक्ने RCCB/ELCB राख्नुहोस्।",
            qualityCheck = "१.०/१.५mm लाइटको लागि, २.५mm सकेट र ४.०mm AC/गिजरको लागि उचित गेज प्रयोग गर्नुहोस्।",
            bestChoiceTip = "अर्थिङ (Earthing) सही तरिकाले जडान गर्दा बिजुलीको उपकरण र परिवार सुरक्षित रहन्छन्।",
            approxUnit = "रोल (९० मि.) / सेट",
            searchKeywords = "electrical wire bijuli mcb rccb earthing frls"
        ),
        MaterialItem(
            id = "windows",
            name = "झ्याल र ढोका (काठ / UPVC)",
            englishTag = "Sal Wood / UPVC / Aluminum",
            category = "फिनिशिङ",
            usageSummary = "मुख्य ढोकामा बलियो साल/सिसौको काठ र बाहिरी झ्यालमा UPVC वा डबल-ग्लेज्ड एल्युमिनियम।",
            qualityCheck = "काठ राम्ररी सुकाइएको (Seasoned) र UPVC मा स्टिल रिइन्फोर्समेन्ट भएको यकिन गर्नुहोस्।",
            bestChoiceTip = "डबल-ग्लेज्ड UPVC झ्यालले धुलो, वर्षा र सडकको हल्ला कम गर्छ र रङ लगाउनु पर्दैन।",
            approxUnit = "वर्गफिट / थान",
            searchKeywords = "window door jhyal dhoka upvc wood aluminum"
        )
    )

    val documents: List<DocumentItem> = listOf(
        DocumentItem(
            id = "lalpurja",
            title = "लालपुर्जा (जग्गाधनी प्रमाण पुर्जा)",
            whereToGet = "जग्गाधनीसँग रहेको / मालपोत कार्यालय",
            whyNeeded = "जग्गा तपाईंको नाममा वैध रूपमा रहेको प्रमाणित गर्न अनिवार्य हुन्छ।",
            isMandatory = true,
            tip = "लालपुर्जाको रङ्गीन स्क्यान (स्पष्ट PDF) सधैं Google Drive मा सुरक्षित राख्नुहोस्।",
            searchKeywords = "lalpurja ownership certificate malpot"
        ),
        DocumentItem(
            id = "citizenship",
            title = "जग्गाधनीको नागरिकता प्रमाणपत्र",
            whereToGet = "आफ्नै सक्कल नागरिकता (दुवै पक्ष)",
            whyNeeded = "नक्सा पास र नगरपालिका अनलाइन खाता प्रमाणीकरणका लागि।",
            isMandatory = true,
            tip = "पासपोर्ट साइजको हालैको फोटो र नागरिकताको नाम लालपुर्जासँग मिल्नुपर्छ।",
            searchKeywords = "citizenship nagarikta photo id"
        ),
        DocumentItem(
            id = "trace_map",
            title = "नापी नक्सा (Blue Print) र ट्रेस नक्सा",
            whereToGet = "नापी कार्यालय वा अनलाइन 'मेरो कित्ता'",
            whyNeeded = "कित्ताको सही क्षेत्रफल, आकार र बाटोको चौडाइ जाँच्न।",
            isMandatory = true,
            tip = "अहिले मेरो कित्ता पोर्टलबाट अनलाइन आवेदन दिएर सहजै प्रिन्ट लिन सकिन्छ।",
            searchKeywords = "trace blueprint napi map mero kitta"
        ),
        DocumentItem(
            id = "charkilla",
            title = "चारकिल्ला प्रमाणित सिफारिस",
            whereToGet = "सम्बन्धित वडा कार्यालय",
            whyNeeded = "जग्गाको पूर्व, पश्चिम, उत्तर, दक्षिणमा को-कसको जग्गा वा बाटो छ भन्ने प्रमाणित गर्न।",
            isMandatory = true,
            tip = "चारकिल्लामा बाटोको चौडाइ र ढल/बिजुलीको विवरण स्पष्ट लेखिएको हुनुपर्छ।",
            searchKeywords = "charkilla ward recommendation sifaris"
        ),
        DocumentItem(
            id = "malpot_receipt",
            title = "चालु आवको मालपोत / सम्पत्ति कर रसिद",
            whereToGet = "वडा कार्यालय वा अनलाइन राजस्व पोर्टल",
            whyNeeded = "जग्गाको कर चुक्ता भएको प्रमाणित गर्न अनिवार्य हुन्छ।",
            isMandatory = true,
            tip = "बक्यौता कर पहिले नै तिरेर रसिद अपलोड गर्दा नक्सा पास रोकिँदैन।",
            searchKeywords = "malpot tax sampatti kar receipt"
        ),
        DocumentItem(
            id = "drawings",
            title = "आर्किटेक्चरल र स्ट्रक्चरल नक्सा",
            whereToGet = "नगरपालिकामा सूचीकृत दर्तावाला इन्जिनियर",
            whyNeeded = "भूकम्प प्रतिरोधी मापदण्ड (NBC) र सेटब्याक नियम अनुसार घर बन्ने प्रमाण।",
            isMandatory = true,
            tip = "३ तल्लाभन्दा ठूला घरमा विस्तृत स्ट्रक्चरल एनालिसिस रिपोर्ट र CAD फाइल अनिवार्य हुन्छ।",
            searchKeywords = "architectural structural drawing engineer nbc cad"
        ),
        DocumentItem(
            id = "soil_test",
            title = "माटो परीक्षण रिपोर्ट (Soil Test)",
            whereToGet = "मान्यता प्राप्त जियोटेक्निकल ल्याब",
            whyNeeded = "जमिनको भारवहन क्षमता थाहा पाउन र जगको गहिराइ/डिजाइन तय गर्न।",
            isMandatory = false,
            tip = "काठमाडौँ उपत्यका वा ३ तल्लाभन्दा माथिको घरमा माटो परीक्षण गर्दा जगको खर्च र जोखिम दुवै घट्छ।",
            searchKeywords = "soil test mato parikshan foundation report"
        ),
        DocumentItem(
            id = "sandhiyar",
            title = "साँधियारको मञ्जुरीनामा र दर्तावाला सम्झौता",
            whereToGet = "सँधियार (छिमेकी) र इन्जिनियर",
            whyNeeded = "सेटब्याक कम भएमा वा झ्याल राख्ने विषयमा भविष्यमा विवाद नआओस् भनेर।",
            isMandatory = false,
            tip = "सँधियारसँगको लिखित सहमति पहिले नै लिँदा काम सुरु भएपछि अवरोध आउँदैन।",
            searchKeywords = "sandhiyar agreement neighbor consent engineer"
        )
    )

    val ebpsSteps: List<EbpsStep> = listOf(
        EbpsStep(
            id = "ebps_1",
            stepNumber = 1,
            title = "खाता दर्ता र डिजाइनर छनोट",
            shortSummary = "नगरपालिकाको e-BPS प्रणालीमा सूचीकृत इन्जिनियरमार्फत नक्साको फाइल खोलिन्छ।",
            portalRole = "जग्गाधनी र दर्तावाला इन्जिनियर",
            requiredDocs = listOf("लालपुर्जा", "नागरिकता", "फोटो", "मोबाइल नम्बर"),
            estimatedDays = "१–२ दिन",
            proTip = "सूचीकृत (Registered) र अनुभव भएको इन्जिनियर छान्नुहोस्; नक्सा त्रुटिरहित भए पास छिटो हुन्छ।"
        ),
        EbpsStep(
            id = "ebps_2",
            stepNumber = 2,
            title = "आर्किटेक्चरल र CAD नक्सा अपलोड",
            shortSummary = "इन्जिनियरले नगरपालिकाको नियमअनुसार लेयर मिलाएर PDF र DWG/CAD नक्सा अपलोड गर्छन्।",
            portalRole = "डिजाइनर / आर्किटेक्ट",
            requiredDocs = listOf("Floor Plan", "Elevation", "Section", "Setback details", "नापी नक्सा"),
            estimatedDays = "३–७ दिन",
            proTip = "नक्सा अपलोड गर्नुअघि नै परिवारका सबैसँग कोठा, भान्सा र भर्याङको डिजाइन फाइनल गर्नुहोस्।"
        ),
        EbpsStep(
            id = "ebps_3",
            stepNumber = 3,
            title = "अनलाइन दस्तुर भुक्तानी र दर्ता",
            shortSummary = "आवेदन दर्ता शुल्क ConnectIPS, eSewa, Khalti वा बैंक भाउचरमार्फत बुझाइन्छ।",
            portalRole = "जग्गाधनी",
            requiredDocs = listOf("दर्ता शुल्क रसिद", "सम्पत्ति कर चुक्ता रसिद"),
            estimatedDays = "१ दिन",
            proTip = "भुक्तानीको डिजिटल रसिद र दर्ता नम्बर (Tracking ID) स्क्रिनशट राख्न नबिर्सनुहोस्।"
        ),
        EbpsStep(
            id = "ebps_4",
            stepNumber = 4,
            title = "१५ दिने सूचना र वडा सर्जमिन",
            shortSummary = "वडा कार्यालयले सँधियारको नाममा १५ दिने सूचना टाँस्छ र बाटो/सँधियारको स्थलगत मुचुल्का गर्छ।",
            portalRole = "वडा कार्यालय / अमिन",
            requiredDocs = listOf("चारकिल्ला सिफारिस", "सँधियारको जानकारी"),
            estimatedDays = "१५–२० दिन",
            proTip = "वडामा सूचना टाँसिएपछि मिति टिपेर राख्नुहोस् र सँधियारलाई अग्रिम जानकारी दिनुहोस्।"
        ),
        EbpsStep(
            id = "ebps_5",
            stepNumber = 5,
            title = "प्राविधिक जाँच (Technical Scrutiny)",
            shortSummary = "नगरपालिकाका इन्जिनियरले बाटो मापदण्ड, Ground Coverage, FAR र NBC भूकम्प कोड जाँच गर्छन्।",
            portalRole = "नगरपालिका प्राविधिक शाखा",
            requiredDocs = listOf("Structural Drawing", "Soil Test (आवश्यकताअनुसार)"),
            estimatedDays = "५–१० दिन",
            proTip = "e-BPS ड्यासबोर्डमा प्राविधिकले पठाएको टिप्पणी (Remarks) समयमै सुधार्दा फाइल चाँडो अघि बढ्छ।"
        ),
        EbpsStep(
            id = "ebps_6",
            stepNumber = 6,
            title = "प्लिन्थ/DPC सम्मको अस्थायी अनुमति",
            shortSummary = "राजस्व भुक्तानीपछि जग खनेर DPC तहसम्म निर्माण सुरु गर्ने अस्थायी इजाजतपत्र जारी हुन्छ।",
            portalRole = "नगरपालिका",
            requiredDocs = listOf("स्वीकृत नक्सा सेट", "सुपरभिजन सम्झौता पत्र"),
            estimatedDays = "२–४ दिन",
            proTip = "अस्थायी पास नभई जग नखन्नुहोस्; DPC तयार भएपछि प्राविधिकले फेरि स्थलगत नापजाँच गर्छन्।"
        ),
        EbpsStep(
            id = "ebps_7",
            stepNumber = 7,
            title = "स्थायी पास र निर्माण सम्पन्न प्रमाणपत्र",
            shortSummary = "DPC जाँचपछि स्थायी स्वीकृति मिल्छ। घर बनिसकेपछि 'निर्माण सम्पन्न प्रमाणपत्र' अनलाइनबाटै लिइन्छ।",
            portalRole = "जग्गाधनी र नगरपालिका",
            requiredDocs = listOf("बनिसकेको घरको फोटो", "अस्थायी पास पत्र"),
            estimatedDays = "७–१४ दिन",
            proTip = "निर्माण सम्पन्न प्रमाणपत्र बिना पछि घर बिक्री, बैंक ऋण वा ठूला बिजुली/पानी सुविधामा समस्या आउन सक्छ।"
        )
    )

    val onlineServices: List<OnlineServiceItem> = listOf(
        OnlineServiceItem(
            id = "merokitta",
            title = "मेरो कित्ता (नापी र ट्रेस नक्सा)",
            englishTag = "Mero Kitta · Dept. of Survey",
            category = "जग्गा र नक्सा",
            portalUrl = "https://merokitta.dos.gov.np",
            portalDisplay = "merokitta.dos.gov.np",
            summary = "घरमै बसी नापी नक्सा (Blue Print), प्लट रजिस्टर र फिल्डबुकको लागि अनलाइन आवेदन।",
            uploadsNeeded = listOf("जग्गाधनीको नागरिकता", "लालपुर्जाको फोटो", "पछिल्लो मालपोत रसिद"),
            estimatedTime = "१–३ कार्यदिन",
            feeNote = "सामान्य सरकारी राजस्व (ConnectIPS/eSewa बाट तिर्न मिल्ने)",
            cautionNote = "कित्ता नम्बर र वडा नम्बर लालपुर्जाअनुसार हुबहु भर्नुहोस्, नत्र आवेदन अस्वीकृत हुन सक्छ।",
            searchKeywords = "mero kitta napi trace blueprint map survey"
        ),
        OnlineServiceItem(
            id = "ebps",
            title = "नगरपालिका e-BPS नक्सा पास",
            englishTag = "Electronic Building Permit System",
            category = "नक्सा पास",
            portalUrl = "https://kathmandu.gov.np",
            portalDisplay = "स्थानीय नगरपालिकाको e-BPS पोर्टल",
            summary = "घरको नक्सा दर्ता, प्राविधिक जाँच, स्थिति ट्र्याकिङ र निर्माण सम्पन्न प्रमाणपत्र अनलाइन प्रक्रिया।",
            uploadsNeeded = listOf("AutoCAD/PDF नक्सा", "लालपुर्जा", "ट्रेस नक्सा", "चारकिल्ला", "कर रसिद"),
            estimatedTime = "३०–४५ दिन (सामान्यतया)",
            feeNote = "घरको वर्गफिट र तल्ला अनुसार नगरपालिकाले तोकेको राजस्व",
            cautionNote = "आफ्नो नगरपालिका/महानगरको आधिकारिक वेबसाइट (जस्तै .gov.np) बाट मात्र फाइल ट्र्याक गर्नुहोस्।",
            searchKeywords = "ebps naksa pass municipality building permit online"
        ),
        OnlineServiceItem(
            id = "nea",
            title = "नयाँ बिजुली मिटर / ३-फेज आवेदन",
            englishTag = "Nepal Electricity Authority (NEA)",
            category = "बिजुली र पानी",
            portalUrl = "https://www.nea.org.np",
            portalDisplay = "nea.org.np",
            summary = "निर्माणको लागि अस्थायी मिटर र घर बनेपछि स्थायी मिटर वा लोड थप्ने जानकारी र सेवा।",
            uploadsNeeded = listOf("नक्सा पास प्रमाणपत्र वा सिफारिस", "लालपुर्जा", "नागरिकता", "हाउस वायरिङ प्रमाणपत्र"),
            estimatedTime = "७–१५ दिन",
            feeNote = "एमपियर/फेज र पोलको दूरीअनुसार धरौटी शुल्क",
            cautionNote = "घर बनाउँदा कङ्क्रिट मिक्सर वा वेल्डिङ चलाउन अस्थायी कमर्शियल/३-फेज लाइन पहिले नै मिलाउनु राम्रो।",
            searchKeywords = "nea electricity bijuli meter online 3 phase"
        ),
        OnlineServiceItem(
            id = "nagarik_app",
            title = "नागरिक एप र प्यान/कर जाँच",
            englishTag = "Nagarik App · Digital Identity",
            category = "सरकारी कागजात",
            portalUrl = "https://nagarikapp.gov.np",
            portalDisplay = "nagarikapp.gov.np",
            summary = "नागरिकता, मालपोत विवरण, प्यान कार्ड, जग्गाको डिजिटल विवरण र सरकारी सूचनाहरू एकै ठाउँमा हेर्न।",
            uploadsNeeded = listOf("आफ्नै नामको SIM कार्ड", "नागरिकता विवरण"),
            estimatedTime = "तुरुन्तै",
            feeNote = "निःशुल्क सरकारी सेवा",
            cautionNote = "ठेकेदार वा इन्जिनियरलाई ठूलो भुक्तानी गर्दा PAN/VAT बिल र बैंक ट्रान्सफर प्रयोग गर्नुहोस्।",
            searchKeywords = "nagarik app pan malpot digital id"
        ),
        OnlineServiceItem(
            id = "connectips",
            title = "अनलाइन राजस्व भुक्तानी (ConnectIPS)",
            englishTag = "Online Revenue & Tax Payment",
            category = "भुक्तानी",
            portalUrl = "https://www.connectips.com",
            portalDisplay = "connectips.com / eSewa / Khalti",
            summary = "नक्सा पास दस्तुर, सम्पत्ति कर, नापी राजस्व र निर्माण सामग्रीको बैंक भुक्तानी सुरक्षित रूपमा गर्न।",
            uploadsNeeded = listOf("बैंक खाता लिंक", "करदाता / भौचर नम्बर"),
            estimatedTime = "तुरुन्तै",
            feeNote = "सरकारी राजस्वमा न्यूनतम सेवा शुल्क",
            cautionNote = "भुक्तानी गरेपछि E-Receipt PDF डाउनलोड गरेर 'Ghar Kharcha' फोल्डरमा सेभ गर्नुहोस्।",
            searchKeywords = "connectips esewa khalti tax revenue payment online"
        ),
        OnlineServiceItem(
            id = "digital_tracking",
            title = "Google Drive र साइट ट्र्याकिङ",
            englishTag = "Cloud Backup & Cost Sheet",
            category = "स्मार्ट व्यवस्थापन",
            portalUrl = "https://drive.google.com",
            portalDisplay = "drive.google.com / Sheets",
            summary = "हरेक दिनको बिलको फोटो, डण्डी बाँधेको फोटो, पाइपलाइन लोकेसन र खर्च हिसाब क्लाउडमा सुरक्षित राख्ने।",
            uploadsNeeded = listOf("सबै बिल फोटो", "Concealed पाइप/तारको नक्सा र फोटो"),
            estimatedTime = "दैनिक ५ मिनेट",
            feeNote = "निःशुल्क (१५ GB सम्म)",
            cautionNote = "प्लास्टर गर्नुअघि भित्ताभित्र लुक्ने पाइप र तारको फोटो खिच्दा भविष्यमा ड्रिल गर्दा पाइप फुट्दैन।",
            searchKeywords = "google drive sheet backup bill tracking cctv photos"
        )
    )

    val bestPractices: List<BestPracticeTip> = listOf(
        BestPracticeTip(
            id = "soil_test_tip",
            title = "जग खन्नुअघि माटो परीक्षण गराउनुहोस्",
            category = TipCategory.SAFETY,
            whatToDo = "कम से कम १–२ ठाउँमा बोर होल गरी माटोको भारवहन क्षमता र पानीको सतह जाँच गराउनुहोस्।",
            benefitHighlight = "भूकम्पमा घर धस्ने डर हुँदैन र अनावश्यक जगको खर्च १५% सम्म बच्न सक्छ।",
            detailedSteps = listOf(
                "कम्तीमा २.५ वा ३ तल्लाको योजना भए अनिवार्य माटो परीक्षण गर्नुहोस्।",
                "रिपोर्ट इन्जिनियरलाई दिएर Raft, Combined वा Isolated कुन जग ठीक हुन्छ तय गर्नुहोस्।",
                "जमीनमुनि पानी धेरै भए ड्रेनेज र वाटरप्रुफिङ पहिल्यै डिजाइनमा राख्नुहोस्।"
            ),
            searchKeywords = "soil test foundation seismic safety jag"
        ),
        BestPracticeTip(
            id = "curing_tip",
            title = "ढलान र गारोमा १४–२१ दिन पानी (क्युरिङ)",
            category = TipCategory.QUALITY,
            whatToDo = "छत, पिलर र बिम ढलान भएको २४ घण्टापछि कम्तीमा १४ दिन (PPC भए २१ दिन) लगातार भिजाइराख्नुहोस्।",
            benefitHighlight = "कङ्क्रिटको मजबुती ३०–४०% ले बढ्छ र छत चर्कने वा चुहिने समस्या हुँदैन।",
            detailedSteps = listOf(
                "छतमा इँटा/माटोले सानो ड्याम (Ponding) बनाएर पानी जमाइराख्नुहोस्।",
                "ठाडो पिलरमा जुटको बोरा बेरेर दिनमा ३–४ पटक पानी छर्कनुहोस्।",
                "घाम चर्को भएको बेला पानी सुक्न नदिन विशेष ध्यान दिनुहोस्।"
            ),
            searchKeywords = "curing water dhalan concrete strength cracking"
        ),
        BestPracticeTip(
            id = "earthquake_detailing",
            title = "भूकम्प प्रतिरोधी डण्डी र हुक (135° Hook)",
            category = TipCategory.SAFETY,
            whatToDo = "पिलरको रिङ (Stirrup) को हुक १३५ डिग्री भित्रपट्टि मोडिएको र जक्सन नजिक ४ इन्च दूरीमा बाँधिएको हुनुपर्छ।",
            benefitHighlight = "ठूलो भूकम्प आउँदा पनि पिलर फुस्कँदैन र भवनले सुरक्षित रूपमा झट्का थाम्छ।",
            detailedSteps = listOf(
                "कभर ब्लक (Cover Block) प्रयोग गरेर डण्डी र फर्माबीच २५–४०mm दूरी कायम राख्नुहोस्।",
                "सबै डण्डी एकै ठाउँमा जोड्नुको सट्टा फरक-फरक उचाइमा (Staggered Lapping) जोड्नुहोस्।",
                "ढलान गर्दा भाइब्रेटर अनिवार्य चलाएर 'हनीकोम्ब' (खाली प्वाल) पर्न नदिनुहोस्।"
            ),
            searchKeywords = "earthquake seismic stirrup hook 135 cover block vibrator"
        ),
        BestPracticeTip(
            id = "sunlight_ventilation",
            title = "दक्षिण-पूर्व घाम र क्रस-भेन्टिलेसन",
            category = TipCategory.LIGHT_AIR,
            whatToDo = "बैठक र सुत्ने कोठामा दक्षिण वा पूर्वतिर ठूला झ्याल र विपरीत दिशामा हावा पास हुने व्यवस्था गर्नुहोस्।",
            benefitHighlight = "जाडोमा घर न्यानो, गर्मीमा शीतल हुन्छ र बिजुली/हिटरको बिल वर्षैभरि घट्छ।",
            detailedSteps = listOf(
                "भान्साको चिम्नी/भेन्टिलेसन बाहिरी खुला भागमा निकाल्नुहोस्।",
                "पश्चिमपट्टि अत्यधिक घाम लाग्ने भित्तामा सानो झ्याल वा सनसेड/छज्जा राख्नुहोस्।",
                "बाथरुममा अनिवार्य Exhaust र प्राकृतिक उज्यालो आउने भेन्टिलेटर राख्नुहोस्।"
            ),
            searchKeywords = "sunlight vaastu ventilation ghama hawa energy saving"
        ),
        BestPracticeTip(
            id = "written_contract",
            title = "लिखित सम्झौता र १०–१५% अतिरिक्त बजेट",
            category = TipCategory.BUDGET,
            whatToDo = "ठेकेदारसँग दर, सामग्रीको ब्रान्ड, समयसीमा र चरणबद्ध भुक्तानी स्पष्ट लेखेर मात्र काम सुरु गर्नुहोस्।",
            benefitHighlight = "अन्तिममा बजेट नाघ्ने, काम बीचमै रोकिने र गुणस्तर घट्ने तनावबाट बच्न सकिन्छ।",
            detailedSteps = listOf(
                "सुरुको अनुमानित बजेटमा सधैं १०–१५% आकस्मिक कोष (Contingency) छुट्याउनुहोस्।",
                "एकैचोटि ठूलो पेस्की नदिई कामको प्रगति (जग, पिलर, ढलान, गारो, प्लास्टर) अनुसार पैसा दिनुहोस्।",
                "बदलने डिजाइन (Change Order) ले खर्च बढाउने हुँदा सुरुमै फाइनल गर्नुहोस्।"
            ),
            searchKeywords = "budget contract thekedar money saving agreement"
        ),
        BestPracticeTip(
            id = "dpc_waterproof",
            title = "सेपेज रोक्न DPC र छतको सही ढाल",
            category = TipCategory.QUALITY,
            whatToDo = "प्लिन्थ तहमा वाटरप्रुफ कङ्क्रिट र बाथरुम/छतमा पानी जम्न नदिने सही स्लोप (Slope) बनाउनुहोस्।",
            benefitHighlight = "भित्तामा ओसिलोपन, नुन आउने समस्या र महँगो रङ उक्किने खर्च रोकिन्छ।",
            detailedSteps = listOf(
                "बाथरुमको ढलान बाहिरको कोठाभन्दा २–३ इन्च तल (Sunken Slab) बनाउनुहोस्।",
                "छतको पानी बग्ने निकास पाइप ठूलो (३–४ इन्च) र सफा गर्न मिल्ने राख्नुहोस्।",
                "वर्षा पानी सङ्कलन (Rainwater Harvesting) को पाइप र ट्याङ्की राख्दा पानीको बचत हुन्छ।"
            ),
            searchKeywords = "dpc seepage waterproofing slope rainwater chhat"
        ),
        BestPracticeTip(
            id = "future_utility",
            title = "पाइप, सोलार र EV चार्जिङको पूर्व-योजना",
            category = TipCategory.UTILITY,
            whatToDo = "पार्किङमा EV चार्जिङ पोइन्ट, छतमा सोलार गिजरको पाइप र सबै कोठामा इन्टरनेट डक्ट पहिले नै राख्नुहोस्।",
            benefitHighlight = "पछि भित्ता फोर्नु पर्दैन र घर आधुनिक प्रविधि-मैत्री रहन्छ।",
            detailedSteps = listOf(
                "भित्ता प्लास्टर गर्नुअघि सबै बिजुली पाइप र प्लम्बिङ लाइनको स्पष्ट फोटो खिचेर सेभ गर्नुहोस्।",
                "वाइफाइ राउटर प्रत्येक तल्लामा राख्न बीच भागमा LAN/Ethernet केबल डक्ट तान्नुहोस्।",
                "पार्किङ र मूल ढोकामा सुरक्षा लाइट र CCTV तारको व्यवस्था पहिल्यै गर्नुहोस्।"
            ),
            searchKeywords = "solar ev charger internet lan cctv future proofing utility"
        ),
        BestPracticeTip(
            id = "boq_purchase",
            title = "BoQ अनुसार सामग्री खरिद र भण्डारण",
            category = TipCategory.BUDGET,
            whatToDo = "इन्जिनियरले बनाएको परिमाण तालिका (BoQ) हेरेर सिजनअनुसार र थोकमा सामग्री मगाउनुहोस्।",
            benefitHighlight = "सामान खेर जाने (Wastage) १०% सम्म घट्छ र अनावश्यक ढुवानी खर्च बच्दछ।",
            detailedSteps = listOf(
                "सिमेन्टलाई जमीनबाट कम्तीमा ६ इन्च माथि काठको फल्याकमा ओभानो ठाउँमा राख्नुहोस्।",
                "डण्डीलाई वर्षा र माटोबाट जोगाएर तिरपालले ढाक्नुहोस्।",
                "दैनिक कति बोरा सिमेन्ट र सामग्री खर्च भयो भनेर रजिस्टर वा एपमा टिप्नुहोस्।"
            ),
            searchKeywords = "boq material storage cement wastage budget saving"
        )
    )

    val mistakePairs: List<MistakePair> = listOf(
        MistakePair(
            id = "m1",
            topic = "नक्सा बिना काम सुरु गर्नु",
            wrongWay = "हचुवामा जग खनेर पछि मात्र नक्सा पास गर्न खोज्नु।",
            rightWay = "पहिले e-BPS बाट नक्सा स्वीकृति र DPC अनुमति लिएर मात्र जग खन्नु।",
            impactNote = "पछि जरिवाना लाग्न सक्छ वा घरको भाग भत्काउनु पर्ने जोखिम हुन्छ।"
        ),
        MistakePair(
            id = "m2",
            topic = "सस्तो सिमेन्ट/डण्डी र गुणस्तरहीन पानी",
            wrongWay = "खर्च बचाउने नाममा ब्रान्ड बिनाको डण्डी वा धमिलो फोहोर पानीले ढलान गर्नु।",
            rightWay = "NS चिन्ह प्राप्त Fe-500D डण्डी र सफा पिउन योग्य पानी मात्र प्रयोग गर्नु।",
            impactNote = "संरचनाको आयु आधा घट्छ र डण्डीभित्रै खिया लाग्न थाल्छ।"
        ),
        MistakePair(
            id = "m3",
            topic = "क्युरिङ (पानी हाल्ने) मा लापरवाही",
            wrongWay = "छत ढलानपछि ५–६ दिन मात्र पानी हालेर छोड्नु।",
            rightWay = "कम्तीमा १४–२१ दिन लगातार पानी जमाएर वा बोरा भिजाएर क्युरिङ गर्नु।",
            impactNote = "छतमा मसिनो चिरा परेर बर्खामा पानी चुहिने मुख्य कारण यही हो।"
        ),
        MistakePair(
            id = "m4",
            topic = "छतमा अत्यधिक पानी मिसाएको कङ्क्रिट",
            wrongWay = "मिलाउन सजिलो होस् भनेर मिक्समा धेरै पानी हाल्नु।",
            rightWay = "सही सिमेन्ट-पानी अनुपात (W/C ~0.45) राखी भाइब्रेटर प्रयोग गर्नु।",
            impactNote = "धेरै पानीले कङ्क्रिट कमजोर बनाउँछ र पछि खाल्डा/हनीकोम्ब बन्छ।"
        ),
        MistakePair(
            id = "m5",
            topic = "मौखिक सम्झौता र एकमुष्ट भुक्तानी",
            wrongWay = "चिनजानको भरमा लिखित कागज बिना काम दिनु र धेरै पेस्की बुझाउनु।",
            rightWay = "दररेट, गुणस्तर र भुक्तानी चरण स्पष्ट लेखेको सम्झौता गरेर बिलअनुसार तिर्नु।",
            impactNote = "बीचमै काम रोकिने वा गुणस्तरमा विवाद हुने सम्भावना ९०% ले घट्छ।"
        ),
        MistakePair(
            id = "m6",
            topic = "बाथरुम/छतमा प्रेशर टेस्ट नगरी टायल टाँस्नु",
            wrongWay = "पाइप हाल्नासाथ सिधै प्लास्टर र टायल लगाएर ढोका थुन्नु।",
            rightWay = "टायलअघि २४ घण्टा पाइप प्रेशर र वाटरप्रुफिङ पोन्डिङ टेस्ट गर्नु।",
            impactNote = "एक सानो लिकले पछि लाखौँको टायल र पेन्ट बिगार्न सक्छ।"
        )
    )

    val defaultChecklist: List<ChecklistTask> = listOf(
        ChecklistTask("c1", "जग्गाको लालपुर्जा, नागरिकता र नापी नक्सा तयार", "सबैको स्पष्ट PDF र फोटोकपी राख्ने", ChecklistPhase.PLANNING),
        ChecklistTask("c2", "वडाबाट चारकिल्ला र चालु मालपोत रसिद लिने", "कर बक्यौता चुक्ता गरी रसिद सुरक्षित राख्ने", ChecklistPhase.PLANNING),
        ChecklistTask("c3", "बजेट र १०–१५% आकस्मिक कोष छुट्याउने", "तल्ला र फिनिशिङ स्तर तय गर्ने", ChecklistPhase.PLANNING),
        ChecklistTask("c4", "माटो परीक्षण (Soil Test) गराउने", "जगको सुरक्षित डिजाइनको लागि रिपोर्ट लिने", ChecklistPhase.PLANNING),
        ChecklistTask("c5", "अनुभवी र दर्तावाला इन्जिनियर छान्ने", "कोठा, घाम र भेन्टिलेसन सहित नक्सा बनाउने", ChecklistPhase.PLANNING),
        ChecklistTask("c6", "मेरो कित्ताबाट डिजिटल ट्रेस/फिल्डबुक लिने", "आवश्यक परे अनलाइन आवेदन दिने", ChecklistPhase.ONLINE_PERMIT),
        ChecklistTask("c7", "e-BPS मा खाता खोली नक्सा अपलोड गर्ने", "Tracking नम्बर टिपेर राख्ने", ChecklistPhase.ONLINE_PERMIT),
        ChecklistTask("c8", "अनलाइन दस्तुर भुक्तानी (ConnectIPS/eSewa)", "E-Receipt Google Drive मा सेभ गर्ने", ChecklistPhase.ONLINE_PERMIT),
        ChecklistTask("c9", "१५ दिने सूचना र वडा सर्जमिन पूरा गर्ने", "सँधियारसँग मञ्जुरी र समन्वय राख्ने", ChecklistPhase.ONLINE_PERMIT),
        ChecklistTask("c10", "अस्थायी नक्सा पास (DPC अनुमति) लिने", "स्वीकृत नक्सा साइटमा राख्ने", ChecklistPhase.ONLINE_PERMIT),
        ChecklistTask("c11", "अस्थायी बिजुली (NEA) र पानी व्यवस्था गर्ने", "निर्माण कार्यको लागि मिटर र ट्याङ्की राख्ने", ChecklistPhase.ONLINE_PERMIT),
        ChecklistTask("c12", "ठेकेदारसँग लिखित सम्झौता गर्ने", "भुक्तानी चरण, दर र समयसीमा स्पष्ट लेख्ने", ChecklistPhase.STRUCTURE),
        ChecklistTask("c13", "जग खनाई र पिलर लेआउट (Layout) जाँच", "इन्जिनियरबाटै लेआउट भेरिफाइ गराउने", ChecklistPhase.STRUCTURE),
        ChecklistTask("c14", "डण्डीको हुक, रिङ र कभर ब्लक जाँच्ने", "ढलानअघि १३५° हुक र Lapping हेर्ने", ChecklistPhase.STRUCTURE),
        ChecklistTask("c15", "DPC तह पूरा गरी वाटरप्रुफिङ र नगरपालिका जाँच", "स्थायी नक्सा पासको लागि प्राविधिकलाई देखाउने", ChecklistPhase.STRUCTURE),
        ChecklistTask("c16", "छत ढलानमा भाइब्रेटर प्रयोग र १४–२१ दिन क्युरिङ", "पानी जमाएर क्युरिङ सुनिश्चित गर्ने", ChecklistPhase.STRUCTURE),
        ChecklistTask("c17", "गारो लगाउनुअघि र पछि झ्यालढोका साइज जाँच", "लिन्टेल र सिल ब्यान्ड नछुटाउने", ChecklistPhase.STRUCTURE),
        ChecklistTask("c18", "पाइपलाइन र बिजुली तारको प्रेशर टेस्ट र फोटो", "प्लास्टरअघि भित्ताभित्रका लाइनको फोटो खिच्ने", ChecklistPhase.FINISHING),
        ChecklistTask("c19", "बाथरुम/छत वाटरप्रुफिङ र ४८ घण्टा चुहावट जाँच", "टायलअघि पानी जमाएर जाँच गर्ने", ChecklistPhase.FINISHING),
        ChecklistTask("c20", "टायल, मार्बल, झ्याल र ढोका जडान", "स्लोप (पानी बग्ने ढाल) जाँच गर्ने", ChecklistPhase.FINISHING),
        ChecklistTask("c21", "प्राइमर, पुट्टी र बाहिरी वेदर-कोट पेन्ट", "बाहिरी पर्खालमा वाटरप्रुफ पेन्ट प्रयोग गर्ने", ChecklistPhase.FINISHING),
        ChecklistTask("c22", "MCB, RCCB र अर्थिङ सुरक्षा जाँच", "इलेक्ट्रिसियनबाट लोड टेस्ट गराउने", ChecklistPhase.FINISHING),
        ChecklistTask("c23", "निर्माण सम्पन्न प्रमाणपत्र लिने", "अनलाइन आवेदन र अन्तिम स्थलगत जाँच पूरा गर्ने", ChecklistPhase.FINISHING)
    )

    fun estimateCostAndMaterials(
        areaValue: Float,
        areaUnit: AreaUnit,
        floors: Float,
        finishTier: FinishTier
    ): CostEstimate {
        val groundSqFt = when (areaUnit) {
            AreaUnit.SQ_FT -> areaValue.toDouble()
            AreaUnit.ANNA -> areaValue.toDouble() * SQ_FT_PER_ANNA * 0.65 // approx 65% ground coverage
        }
        val builtUpSqFt = (groundSqFt * floors).coerceAtLeast(300.0)
        val baseCost = builtUpSqFt * finishTier.ratePerSqFtNpr
        val totalCost = baseCost.roundToLong()

        val structureCost = (baseCost * 0.38).roundToLong()
        val masonryCost = (baseCost * 0.20).roundToLong()
        val finishingCost = (baseCost * 0.26).roundToLong()
        val electricalPlumbingCost = totalCost - structureCost - masonryCost - finishingCost
        val contingency = (baseCost * 0.12).roundToLong()

        // Nepal residential RCC rule-of-thumb thumb estimates per sq.ft of built-up area
        val cementBags = (builtUpSqFt * 0.42).roundToInt()
        val steelTons = ((builtUpSqFt * 3.8) / 1000.0 * 10.0).roundToInt() / 10.0
        val bricksCount = (builtUpSqFt * 16.0).roundToInt()
        val sandTippers = ((builtUpSqFt * 1.65) / 100.0 * 10.0).roundToInt() / 10.0 // 100 cft tipper equiv
        val aggregateTippers = ((builtUpSqFt * 1.25) / 100.0 * 10.0).roundToInt() / 10.0

        return CostEstimate(
            totalBuiltUpSqFt = builtUpSqFt,
            totalCostNpr = totalCost,
            structureCostNpr = structureCost,
            masonryPlasterCostNpr = masonryCost,
            finishingCostNpr = finishingCost,
            electricalPlumbingCostNpr = electricalPlumbingCost,
            contingencyCostNpr = contingency,
            cementBags = cementBags,
            steelTons = steelTons,
            bricksCount = bricksCount,
            sandTippers = sandTippers,
            aggregateTippers = aggregateTippers
        )
    }

    fun formatNprLakhs(amountNpr: Long): String {
        val lakhs = amountNpr / 100_000.0
        return if (lakhs >= 100.0) {
            val crore = lakhs / 100.0
            String.format("%.2f करोड", crore)
        } else {
            String.format("%.1f लाख", lakhs)
        }
    }
}
