package Z;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public abstract class hs {
    public static Map a(String... strArr) {
        HashMap hashMap = new HashMap(strArr.length);
        for (int i = 0; i < strArr.length; i += 2) {
            hashMap.put(strArr[i], strArr[i + 1]);
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public static void b(te[] teVarArr) {
        teVarArr[120] = new te(128, "region_palau", "Palau", "pw", "55201", "PNCC", a("en", "Palau", "ru", "Палау"));
        teVarArr[121] = new te(129, "region_panama", "Panama", "pa", "71401", "Cable & Wireless", a("en", "Panama", "ru", "Панама"));
        teVarArr[122] = new te(130, "region_png", "Papua New Guinea", "pg", "53701", "Digicel", a("en", "Papua New Guinea", "ru", "Папуа-Новая Гвинея"));
        teVarArr[123] = new te(131, "region_paraguay", "Paraguay", "py", "74404", "Tigo", a("en", "Paraguay", "ru", "Парагвай"));
        teVarArr[124] = new te(132, "region_peru", "Peru", "pe", "71610", "Movistar", a("en", "Peru", "ru", "Перу"));
        teVarArr[125] = new te(133, "region_poland", "Poland", "pl", "26003", "Orange", a("en", "Poland", "ru", "Польша"));
        teVarArr[126] = new te(134, "region_portugal", "Portugal", "pt", "26801", "MEO", a("en", "Portugal", "ru", "Португалия"));
        teVarArr[127] = new te(135, "region_puerto_rico", "Puerto Rico", "pr", "330110", "Claro", a("en", "Puerto Rico", "ru", "Пуэрто-Рико"));
        teVarArr[128] = new te(136, "region_congo_rep", "Republic of the Congo", "cg", "62910", "MTN", a("en", "Republic of the Congo", "ru", "Республика Конго"));
        teVarArr[129] = new te(137, "region_reunion", "Reunion", "re", "64700", "Orange", a("en", "Reunion", "ru", "Реюньон"));
        teVarArr[130] = new te(139, "region_rwanda", "Rwanda", "rw", "63510", "MTN", a("en", "Rwanda", "ru", "Руанда"));
        teVarArr[131] = new te(140, "region_romania", "Romania", "ro", "22610", "Orange", a("en", "Romania", "ru", "Румыния"));
        teVarArr[132] = new te(141, "region_el_salvador", "El Salvador", "sv", "70603", "Tigo", a("en", "El Salvador", "ru", "Эль-Сальвадор"));
        teVarArr[133] = new te(142, "region_samoa", "Samoa", "ws", "54901", "Digicel", a("en", "Samoa", "ru", "Самоа"));
        teVarArr[134] = new te(143, "region_san_marino", "San Marino", "sm", "29201", "TMS", a("en", "San Marino", "ru", "Сан-Марино"));
        teVarArr[135] = new te(144, "region_sao_tome", "Sao Tome and Principe", "st", "62601", "CST", a("en", "Sao Tome and Principe", "ru", "Сан-Томе и Принсипи"));
        teVarArr[136] = new te(145, "region_saudi_arabia", "Saudi Arabia", "sa", "42001", "STC", a("en", "Saudi Arabia", "ru", "Саудовская Аравия"));
        teVarArr[137] = new te(146, "region_n_macedonia", "North Macedonia", "mk", "29401", "Makedonski Telekom", a("en", "North Macedonia", "ru", "Северная Македония"));
        teVarArr[138] = new te(147, "region_seychelles", "Seychelles", "sc", "63301", "Cable & Wireless", a("en", "Seychelles", "ru", "Сейшелы"));
        teVarArr[139] = new te(148, "region_senegal", "Senegal", "sn", "60801", "Orange", a("en", "Senegal", "ru", "Сенегал"));
        teVarArr[140] = new te(149, "region_st_vincent", "St. Vincent and the Grenadines", "vc", "360110", "Flow", a("en", "St. Vincent and the Grenadines", "ru", "Сент-Винсент и Гренадины"));
        teVarArr[141] = new te(150, "region_st_kitts", "Saint Kitts and Nevis", "kn", "356110", "Flow", a("en", "Saint Kitts and Nevis", "ru", "Сент-Китс и Невис"));
        teVarArr[142] = new te(151, "region_st_lucia", "Saint Lucia", "lc", "358110", "Flow", a("en", "Saint Lucia", "ru", "Сент-Люсия"));
        teVarArr[143] = new te(152, "region_serbia", "Serbia", "rs", "22003", "mts", a("en", "Serbia", "ru", "Сербия"));
        teVarArr[144] = new te(153, "region_singapore", "Singapore", "sg", "52501", "Singtel", a("en", "Singapore", "ru", "Сингапур"));
        teVarArr[145] = new te(154, "region_slovakia", "Slovakia", "sk", "23101", "Orange", a("en", "Slovakia", "ru", "Словакия"));
        teVarArr[146] = new te(155, "region_slovenia", "Slovenia", "si", "29341", "Telekom Slovenije", a("en", "Slovenia", "ru", "Словения"));
        teVarArr[147] = new te(156, "region_solomon", "Solomon Islands", "sb", "54001", "Our Telekom", a("en", "Solomon Islands", "ru", "Соломоновы Острова"));
        teVarArr[148] = new te(158, "region_sudan", "Sudan", "sd", "63401", "Zain", a("en", "Sudan", "ru", "Судан"));
        teVarArr[149] = new te(159, "region_suriname", "Suriname", "sr", "74602", "Telesur", a("en", "Suriname", "ru", "Суринам"));
        teVarArr[150] = new te(160, "region_usa", "United States", "us", "310260", "T-Mobile", a("en", "USA", "ru", "США", "uk", "США"));
        teVarArr[151] = new te(161, "region_sierra_leone", "Sierra Leone", "sl", "61901", "Orange", a("en", "Sierra Leone", "ru", "Сьерра-Леоне"));
        teVarArr[152] = new te(162, "region_tajikistan", "Tajikistan", "tj", "43601", "Tcell", a("en", "Tajikistan", "ru", "Таджикистан"));
        teVarArr[153] = new te(163, "region_thailand", "Thailand", "th", "52001", "AIS", a("en", "Thailand", "ru", "Таиланд"));
        teVarArr[154] = new te(165, "region_tanzania", "Tanzania", "tz", "64004", "Vodacom", a("en", "Tanzania", "ru", "Танзания"));
        teVarArr[155] = new te(166, "region_togo", "Togo", "tg", "61501", "Togocel", a("en", "Togo", "ru", "Того"));
        teVarArr[156] = new te(167, "region_tonga", "Tonga", "to", "53943", "Digicel", a("en", "Tonga", "ru", "Тонга"));
        teVarArr[157] = new te(168, "region_trinidad", "Trinidad and Tobago", "tt", "374130", "Digicel", a("en", "Trinidad and Tobago", "ru", "Тринидад и Тобаго"));
        teVarArr[158] = new te(169, "region_tuvalu", "Tuvalu", "tv", "55301", "TTC", a("en", "Tuvalu", "ru", "Тувалу"));
        teVarArr[159] = new te(170, "region_tunisia", "Tunisia", "tn", "60502", "Tunisie Telecom", a("en", "Tunisia", "ru", "Тунис"));
    }

    public static void c(te[] teVarArr) {
        teVarArr[160] = new te(172, "region_turkey", "Turkey", "tr", "28601", "Turkcell", a("en", "Turkey", "ru", "Турция"));
        teVarArr[161] = new te(173, "region_uganda", "Uganda", "ug", "64110", "MTN", a("en", "Uganda", "ru", "Уганда"));
        teVarArr[162] = new te(174, "region_uzbekistan", "Uzbekistan", "uz", "43404", "Beeline", a("en", "Uzbekistan", "ru", "Узбекистан"));
        teVarArr[163] = new te(175, "region_ukraine", "Ukraine", "ua", "25503", "Kyivstar", a("en", "Ukraine", "ru", "Украина"));
        teVarArr[164] = new te(176, "region_uruguay", "Uruguay", "uy", "74801", "Antel", a("en", "Uruguay", "ru", "Уругвай"));
        teVarArr[165] = new te(177, "region_fiji", "Fiji", "fj", "54201", "Vodafone", a("en", "Fiji", "ru", "Фиджи"));
        teVarArr[166] = new te(178, "region_philippines", "Philippines", "ph", "51502", "Globe", a("en", "Philippines", "ru", "Филиппины"));
        teVarArr[167] = new te(179, "region_finland", "Finland", "fi", "24405", "Elisa", a("en", "Finland", "ru", "Финляндия"));
        teVarArr[168] = new te(180, "region_france", "France", "fr", "20801", "Orange", a("en", "France", "ru", "Франция"));
        teVarArr[169] = new te(181, "region_f_guiana", "French Guiana", "gf", "34001", "Orange", a("en", "French Guiana", "ru", "Французская Гвиана"));
        teVarArr[170] = new te(182, "region_f_polynesia", "French Polynesia", "pf", "54720", "Vini", a("en", "French Polynesia", "ru", "Французская Полинезия"));
        teVarArr[171] = new te(183, "region_croatia", "Croatia", "hr", "21901", "Hrvatski Telekom", a("en", "Croatia", "ru", "Хорватия"));
        teVarArr[172] = new te(184, "region_car", "Central African Republic", "cf", "62301", "Telecel", a("en", "Central African Republic", "ru", "Центральноафриканская Республика"));
        teVarArr[173] = new te(185, "region_chad", "Chad", "td", "62201", "Airtel", a("en", "Chad", "ru", "Чад"));
        teVarArr[174] = new te(186, "region_montenegro", "Montenegro", "me", "29703", "m:tel", a("en", "Montenegro", "ru", "Черногория"));
        teVarArr[175] = new te(187, "region_czech", "Czechia", "cz", "23001", "T-Mobile", a("en", "Czechia", "ru", "Чехия"));
        teVarArr[176] = new te(188, "region_chile", "Chile", "cl", "73001", "Entel", a("en", "Chile", "ru", "Чили"));
        teVarArr[177] = new te(189, "region_switzerland", "Switzerland", "ch", "22801", "Swisscom", a("en", "Switzerland", "ru", "Швейцария"));
        teVarArr[178] = new te(190, "region_sweden", "Sweden", "se", "24001", "Telia", a("en", "Sweden", "ru", "Швеция"));
        teVarArr[179] = new te(191, "region_sri_lanka", "Sri Lanka", "lk", "41301", "Mobitel", a("en", "Sri Lanka", "ru", "Шри-Ланка"));
        teVarArr[180] = new te(192, "region_ecuador", "Ecuador", "ec", "74001", "Claro", a("en", "Ecuador", "ru", "Эквадор"));
        teVarArr[181] = new te(193, "region_eq_guinea", "Equatorial Guinea", "gq", "62701", "Getesa", a("en", "Equatorial Guinea", "ru", "Экваториальная Гвинея"));
        teVarArr[182] = new te(194, "region_eritrea", "Eritrea", "er", "65701", "EriTel", a("en", "Eritrea", "ru", "Эритрея"));
        teVarArr[183] = new te(195, "region_eswatini", "Eswatini", "sz", "65310", "MTN", a("en", "Eswatini", "ru", "Эсватини"));
        teVarArr[184] = new te(196, "region_estonia", "Estonia", "ee", "24801", "Telia", a("en", "Estonia", "ru", "Эстония"));
        teVarArr[185] = new te(197, "region_ethiopia", "Ethiopia", "et", "63601", "Ethio Telecom", a("en", "Ethiopia", "ru", "Эфиопия"));
        teVarArr[186] = new te(198, "region_south_africa", "South Africa", "za", "65501", "Vodacom", a("en", "South Africa", "ru", "Южная Африка"));
        teVarArr[187] = new te(199, "region_skorea", "South Korea", "kr", "45005", "SK Telecom", a("en", "South Korea", "ru", "Южная Корея"));
        teVarArr[188] = new te(200, "region_s_sudan", "South Sudan", "ss", "65902", "MTN", a("en", "South Sudan", "ru", "Южный Судан"));
        teVarArr[189] = new te(201, "region_jamaica", "Jamaica", "jm", "338050", "Digicel", a("en", "Jamaica", "ru", "Ямайка"));
        teVarArr[190] = new te(202, "region_japan", "Japan", "jp", "44010", "NTT docomo", a("en", "Japan", "ru", "Япония"));
    }

    public static void a(te[] teVarArr) {
        teVarArr[80] = new te(88, "region_latvia", "Latvia", "lv", "24701", "LMT", a("en", "Latvia", "ru", "Латвия"));
        teVarArr[81] = new te(89, "region_lesotho", "Lesotho", "ls", "65101", "Vodacom", a("en", "Lesotho", "ru", "Лесото"));
        teVarArr[82] = new te(90, "region_liberia", "Liberia", "lr", "61801", "Lonestar", a("en", "Liberia", "ru", "Либерия"));
        teVarArr[83] = new te(91, "region_lebanon", "Lebanon", "lb", "41501", "Alfa", a("en", "Lebanon", "ru", "Ливан"));
        teVarArr[84] = new te(92, "region_lithuania", "Lithuania", "lt", "24601", "Telia", a("en", "Lithuania", "ru", "Литва"));
        teVarArr[85] = new te(93, "region_liechtenstein", "Liechtenstein", "li", "29501", "Swisscom", a("en", "Liechtenstein", "ru", "Лихтенштейн"));
        teVarArr[86] = new te(94, "region_luxembourg", "Luxembourg", "lu", "27001", "POST", a("en", "Luxembourg", "ru", "Люксембург"));
        teVarArr[87] = new te(95, "region_mauritius", "Mauritius", "mu", "61701", "my.t", a("en", "Mauritius", "ru", "Маврикий"));
        teVarArr[88] = new te(96, "region_mauritania", "Mauritania", "mr", "60901", "Mauritel", a("en", "Mauritania", "ru", "Мавритания"));
        teVarArr[89] = new te(97, "region_madagascar", "Madagascar", "mg", "64604", "Telma", a("en", "Madagascar", "ru", "Мадагаскар"));
        teVarArr[90] = new te(98, "region_mayotte", "Mayotte", "yt", "64710", "SFR", a("en", "Mayotte", "ru", "Майотта"));
        teVarArr[91] = new te(99, "region_macau", "Macau", "mo", "45501", "CTM", a("en", "Macau", "ru", "Макао"));
        teVarArr[92] = new te(100, "region_malawi", "Malawi", "mw", "65001", "TNM", a("en", "Malawi", "ru", "Малави"));
        teVarArr[93] = new te(101, "region_malaysia", "Malaysia", "my", "50212", "Maxis", a("en", "Malaysia", "ru", "Малайзия"));
        teVarArr[94] = new te(102, "region_mali", "Mali", "ml", "61001", "Malitel", a("en", "Mali", "ru", "Мали"));
        teVarArr[95] = new te(103, "region_maldives", "Maldives", "mv", "47201", "Dhiraagu", a("en", "Maldives", "ru", "Мальдивы"));
        teVarArr[96] = new te(104, "region_malta", "Malta", "mt", "27801", "Epic", a("en", "Malta", "ru", "Мальта"));
        teVarArr[97] = new te(105, "region_morocco", "Morocco", "ma", "60401", "Maroc Telecom", a("en", "Morocco", "ru", "Марокко"));
        teVarArr[98] = new te(106, "region_martinique", "Martinique", "mq", "34001", "Orange", a("en", "Martinique", "ru", "Мартиника"));
        teVarArr[99] = new te(107, "region_marshall", "Marshall Islands", "mh", "55101", "NTA", a("en", "Marshall Islands", "ru", "Маршалловы Острова"));
        teVarArr[100] = new te(108, "region_mexico", "Mexico", "mx", "334020", "Telcel", a("en", "Mexico", "ru", "Мексика"));
        teVarArr[101] = new te(109, "region_micronesia", "Micronesia", "fm", "55001", "FSMTC", a("en", "Micronesia", "ru", "Микронезия"));
        teVarArr[102] = new te(110, "region_mozambique", "Mozambique", "mz", "64301", "mcel", a("en", "Mozambique", "ru", "Мозамбик"));
        teVarArr[103] = new te(111, "region_moldova", "Moldova", "md", "25901", "Orange", a("en", "Moldova", "ru", "Молдова"));
        teVarArr[104] = new te(112, "region_monaco", "Monaco", "mc", "21201", "Monaco Telecom", a("en", "Monaco", "ru", "Монако"));
        teVarArr[105] = new te(113, "region_mongolia", "Mongolia", "mn", "42899", "Mobicom", a("en", "Mongolia", "ru", "Монголия"));
        teVarArr[106] = new te(114, "region_myanmar", "Myanmar", "mm", "41401", "MPT", a("en", "Myanmar", "ru", "Мьянма"));
        teVarArr[107] = new te(115, "region_namibia", "Namibia", "na", "64901", "MTC", a("en", "Namibia", "ru", "Намибия"));
        teVarArr[108] = new te(116, "region_nauru", "Nauru", "nr", "53602", "Digicel", a("en", "Nauru", "ru", "Науру"));
        teVarArr[109] = new te(117, "region_nepal", "Nepal", "np", "42901", "NTC", a("en", "Nepal", "ru", "Непал"));
        teVarArr[110] = new te(118, "region_niger", "Niger", "ne", "61402", "Airtel", a("en", "Niger", "ru", "Нигер"));
        teVarArr[111] = new te(119, "region_nigeria", "Nigeria", "ng", "62130", "MTN", a("en", "Nigeria", "ru", "Нигерия"));
        teVarArr[112] = new te(120, "region_netherlands", "Netherlands", "nl", "20404", "Vodafone", a("en", "Netherlands", "ru", "Нидерланды"));
        teVarArr[113] = new te(121, "region_nicaragua", "Nicaragua", "ni", "71021", "Claro", a("en", "Nicaragua", "ru", "Никарагуа"));
        teVarArr[114] = new te(122, "region_nz", "New Zealand", "nz", "53001", "One NZ", a("en", "New Zealand", "ru", "Новая Зеландия"));
        teVarArr[115] = new te(123, "region_n_caledonia", "New Caledonia", "nc", "54601", "Mobilis", a("en", "New Caledonia", "ru", "Новая Каледония"));
        teVarArr[116] = new te(124, "region_norway", "Norway", "no", "24201", "Telenor", a("en", "Norway", "ru", "Норвегия"));
        teVarArr[117] = new te(125, "region_uae", "United Arab Emirates", "ae", "42402", "Etisalat", a("en", "United Arab Emirates", "ru", "Объединенные Арабские Эмираты"));
        teVarArr[118] = new te(126, "region_oman", "Oman", "om", "42202", "Omantel", a("en", "Oman", "ru", "Оман"));
        teVarArr[119] = new te(127, "region_pakistan", "Pakistan", "pk", "41001", "Jazz", a("en", "Pakistan", "ru", "Пакистан"));
    }
}
