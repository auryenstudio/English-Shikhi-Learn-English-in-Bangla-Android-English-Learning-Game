package com.example.data.curriculum

import com.example.data.model.GrammarRule
import com.example.data.model.PlacementQuestion
import com.example.data.model.VocabItem

object ReferenceCatalog {

    val motivationMessagesBn: List<String> = listOf(
        "রবিন ভাই, প্রতিদিন মাত্র ১০ মিনিট সময় দাও—এই ছোট অভ্যাসটাই তোমাকে অনেক দূর নিয়ে যাবে!",
        "ভুল করলে লজ্জা নেই! যারা ভুল করতে ভয় পায় না, তারাই সবার আগে ইংরেজি শেখে।",
        "বিদেশে ভালো কাজ ও সম্মানের জন্য ইংরেজি একটা বড় শক্তি। তুমি পারবে, আমি সাথে আছি!",
        "আজ ৫টা নতুন শব্দ শিখো এবং জোরে উচ্চারণ করো। মুখের জড়তা ধীরে ধীরে কেটে যাবে।",
        "ছোট ছোট বাক্য দিয়ে শুরু করো—'I need water', 'I am ready'—এটাই আত্মবিশ্বাসের প্রথম ধাপ!"
    )

    val dictionaryWords: List<VocabItem> = listOf(
        VocabItem("d1", "Water", "পানি", "ওয়াটার", "I need water.", "আমার পানি দরকার।", "Everyday"),
        VocabItem("d2", "Food", "খাবার", "ফুড", "The food is good.", "খাবারটি ভালো।", "Everyday"),
        VocabItem("d3", "House", "বাড়ি", "হাউস", "This is my house.", "এটি আমার বাড়ি।", "Everyday"),
        VocabItem("d4", "Room", "কক্ষ / রুম", "রুম", "My room is clean.", "আমার রুম পরিষ্কার।", "Accommodation"),
        VocabItem("d5", "Sleep", "ঘুমানো", "স্লিপ", "I want to sleep.", "আমি ঘুমাতে চাই।", "Everyday"),
        VocabItem("d6", "Work", "কাজ", "ওয়ার্ক", "I go to work at eight.", "আমি আটটায় কাজে যাই।", "Workplace"),
        VocabItem("d7", "Money", "টাকা", "মানি", "I send money home.", "আমি বাড়িতে টাকা পাঠাই।", "Everyday"),
        VocabItem("d8", "Salary", "বেতন", "স্যালারি", "When will I get my salary?", "আমি আমার বেতন কবে পাবো?", "Workplace"),
        VocabItem("d9", "Help", "সাহায্য", "হেল্প", "Please help me.", "দয়া করে আমাকে সাহায্য করুন।", "Everyday"),
        VocabItem("d10", "Time", "সময়", "টাইম", "What time is it?", "এখন কয়টা বাজে?", "Numbers & Time"),
        VocabItem("d11", "Today", "আজ", "টুডে", "Today I am free.", "আজ আমি অবসর আছি।", "Numbers & Time"),
        VocabItem("d12", "Tomorrow", "আগামীকাল", "টুমরো", "See you tomorrow.", "আগামীকাল দেখা হবে।", "Numbers & Time"),
        VocabItem("d13", "Yesterday", "গতকাল", "ইয়েস্টারডে", "I arrived yesterday.", "আমি গতকাল পৌঁছেছি।", "Numbers & Time"),
        VocabItem("d14", "Morning", "সকাল", "মর্নিং", "Good morning, sir.", "সুপ্রভাত, স্যার।", "Greetings"),
        VocabItem("d15", "Night", "রাত", "নাইট", "Good night, brother.", "শুভ রাত্রি, ভাই।", "Greetings"),
        VocabItem("d16", "Thank you", "ধন্যবাদ", "থ্যাংক ইউ", "Thank you very much.", "আপনাকে অনেক ধন্যবাদ।", "Greetings"),
        VocabItem("d17", "Sorry", "দুঃখিত", "সরি", "Sorry, I am late.", "দুঃখিত, আমার দেরি হয়েছে।", "Greetings"),
        VocabItem("d18", "Excuse me", "শুনুন / মাফ করবেন", "এক্সকিউজ মি", "Excuse me, where is the bus?", "শুনুন, বাসটা কোথায়?", "Greetings"),
        VocabItem("d19", "Please", "দয়া করে", "প্লিজ", "Speak slowly, please.", "দয়া করে ধীরে বলুন।", "Greetings"),
        VocabItem("d20", "Understand", "বুঝতে পারা", "আন্ডারস্ট্যান্ড", "I do not understand.", "আমি বুঝতে পারছি না।", "Communication"),
        VocabItem("d21", "Repeat", "আবার বলা", "রিপিট", "Can you repeat that?", "আপনি কি ওটা আবার বলবেন?", "Communication"),
        VocabItem("d22", "Slowly", "ধীরে", "স্লোলি", "Please walk slowly.", "দয়া করে ধীরে হাঁটুন।", "Communication"),
        VocabItem("d23", "Supervisor", "তত্ত্বাবধায়ক / সুপারভাইজার", "সুপারভাইজার", "Call the supervisor, please.", "দয়া করে সুপারভাইজারকে ডাকুন।", "Workplace"),
        VocabItem("d24", "Manager", "ব্যবস্থাপক / ম্যানেজার", "ম্যানেজার", "I need to talk to the manager.", "আমার ম্যানেজারের সাথে কথা বলা দরকার।", "Workplace"),
        VocabItem("d25", "Safety", "নিরাপত্তা", "সেফটি", "Safety comes first.", "নিরাপত্তা সবার আগে।", "Safety"),
        VocabItem("d26", "Helmet", "নিরাপত্তা টুপি / হেলমেট", "হেলমেট", "Always wear your helmet.", "সবসময় তোমার হেলমেট পরবে।", "Safety"),
        VocabItem("d27", "Gloves", "হাতমোজা / গ্লাভস", "গ্লাভস", "Put on your gloves.", "তোমার গ্লাভস পরে নাও।", "Safety"),
        VocabItem("d28", "Danger", "বিপদ", "ডেঞ্জার", "Danger! Stay back.", "বিপদ! দূরে থাকুন।", "Safety"),
        VocabItem("d29", "Break", "বিরতি", "ব্রেক", "Lunch break is at one.", "দুপুরের খাবারের বিরতি একটায়।", "Workplace"),
        VocabItem("d30", "Overtime", "অতিরিক্ত কাজ / ওভারটাইম", "ওভারটাইম", "Do we have overtime today?", "আজ কি আমাদের ওভারটাইম আছে?", "Workplace"),
        VocabItem("d31", "Shift", "কাজের পালা / শিফট", "শিফট", "My shift starts at six.", "আমার শিফট ছয়টায় শুরু।", "Workplace"),
        VocabItem("d32", "Clean", "পরিষ্কার করা", "ক্লিন", "Please clean this floor.", "দয়া করে এই মেঝে পরিষ্কার করুন।", "Housekeeping"),
        VocabItem("d33", "Dirty", "নোংরা", "ডার্টি", "The towel is dirty.", "তোয়ালেটি নোংরা।", "Housekeeping"),
        VocabItem("d34", "Carry", "বহন করা", "ক্যারি", "Help me carry this box.", "এই বাক্সটা তুলতে আমাকে সাহায্য করুন।", "Warehouse"),
        VocabItem("d35", "Heavy", "ভারী", "হেভি", "This bag is very heavy.", "এই ব্যাগটি খুব ভারী।", "Warehouse"),
        VocabItem("d36", "Box", "বাক্স", "বক্স", "Put the box here.", "বাক্সটি এখানে রাখুন।", "Warehouse"),
        VocabItem("d37", "Passport", "পাসপোর্ট", "পাসপোর্ট", "Here is my passport.", "এই যে আমার পাসপোর্ট।", "Travel"),
        VocabItem("d38", "Visa", "ভিসা", "ভিসা", "I have a work visa.", "আমার কাজের ভিসা আছে।", "Travel"),
        VocabItem("d39", "Ticket", "টিকিট", "টিকিট", "Show me your ticket.", "আমাকে তোমার টিকিট দেখাও।", "Travel"),
        VocabItem("d40", "Airport", "বিমানবন্দর", "এয়ারপোর্ট", "The airport is far.", "বিমানবন্দরটি দূরে।", "Travel"),
        VocabItem("d41", "Hospital", "হাসপাতাল", "হসপিটাল", "Take me to the hospital.", "আমাকে হাসপাতালে নিয়ে চলুন।", "Emergency"),
        VocabItem("d42", "Doctor", "ডাক্তার", "ডক্টর", "I need a doctor.", "আমার একজন ডাক্তার দরকার।", "Emergency"),
        VocabItem("d43", "Medicine", "ওষুধ", "মেডিসিন", "Take this medicine twice daily.", "এই ওষুধটি দিনে দুবার খান।", "Emergency"),
        VocabItem("d44", "Fever", "জ্বর", "ফিভার", "I have a fever.", "আমার জ্বর হয়েছে।", "Emergency"),
        VocabItem("d45", "Pain", "ব্যথা", "পেইন", "I have pain in my back.", "আমার পিঠে ব্যথা।", "Emergency"),
        VocabItem("d46", "Left", "বাম", "লেফট", "Turn left here.", "এখানে বামে ঘুরুন।", "Directions"),
        VocabItem("d47", "Right", "ডান", "রাইট", "Turn right after the bank.", "ব্যাংকের পর ডানে ঘুরুন।", "Directions"),
        VocabItem("d48", "Straight", "সোজা", "স্ট্রেইট", "Go straight ahead.", "সোজা সামনে যান।", "Directions"),
        VocabItem("d49", "Near", "কাছে", "নিয়ার", "The shop is near.", "দোকানটি কাছেই।", "Directions"),
        VocabItem("d50", "Far", "দূরে", "ফার", "The camp is far from here.", "ক্যাম্প এখান থেকে দূরে।", "Directions"),
        VocabItem("d51", "Price", "দাম", "প্রাইস", "What is the price?", "এটার দাম কত?", "Shopping"),
        VocabItem("d52", "Cheap", "সস্তা", "চিপ", "This shirt is cheap.", "এই শার্টটি সস্তা।", "Shopping"),
        VocabItem("d53", "Expensive", "দামি", "এক্সপেনসিভ", "It is too expensive.", "এটা অনেক বেশি দামি।", "Shopping"),
        VocabItem("d54", "Buy", "কেনা", "বাই", "I want to buy rice.", "আমি চাল কিনতে চাই।", "Shopping"),
        VocabItem("d55", "Change", "ভাংতি টাকা / পরিবর্তন", "চেঞ্জ", "Here is your change.", "এই নিন আপনার ভাংতি টাকা।", "Shopping"),
        VocabItem("d56", "Deliver", "পৌঁছে দেওয়া", "ডেলিভার", "I will deliver the order.", "আমি অর্ডারটি পৌঁছে দেবো।", "Delivery"),
        VocabItem("d57", "Address", "ঠিকানা", "অ্যাড্রেস", "Please send the address.", "দয়া করে ঠিকানাটি পাঠান।", "Delivery"),
        VocabItem("d58", "Location", "অবস্থান", "লোকেশন", "Share your location.", "আপনার লোকেশন শেয়ার করুন।", "Delivery"),
        VocabItem("d59", "Guest", "অতিথি", "গেস্ট", "Welcome, guest.", "স্বাগতম, অতিথি।", "Hospitality"),
        VocabItem("d60", "Wait", "অপেক্ষা করা", "ওয়েট", "Please wait five minutes.", "দয়া করে পাঁচ মিনিট অপেক্ষা করুন।", "Everyday"),
        VocabItem("d61", "Ready", "প্রস্তুত", "রেডি", "I am ready to work.", "আমি কাজের জন্য প্রস্তুত।", "Workplace"),
        VocabItem("d62", "Finished", "শেষ হয়েছে", "ফিনিশড", "I finished my job.", "আমি আমার কাজ শেষ করেছি।", "Workplace"),
        VocabItem("d63", "Machine", "যন্ত্র / মেশিন", "মেশিন", "The machine stopped.", "মেশিনটি বন্ধ হয়ে গেছে।", "Factory"),
        VocabItem("d64", "Careful", "সাবধান", "কেয়ারফুল", "Be careful with the glass.", "কাঁচের ব্যাপারে সাবধান থাকো।", "Safety")
    )

    val grammarRules: List<GrammarRule> = listOf(
        GrammarRule(
            id = "g1",
            titleEn = "I am / You are / He is",
            titleBn = "আমি / তুমি / সে বোঝাতে (Be Verb)",
            formulaEn = "Subject + am / is / are + Info",
            explanationBn = "নিজের অবস্থা, নাম বা কাজ বলতে ইংরেজিতে 'am', 'is', 'are' লাগে।\n• I এর সাথে → am\n• You / We / They এর সাথে → are\n• He / She / It এর সাথে → is",
            examples = listOf(
                "I am Robin." to "আমি রবিন।",
                "You are my friend." to "তুমি আমার বন্ধু।",
                "He is a driver." to "সে একজন ড্রাইভার।"
            ),
            commonMistake = "✗ I is ready." to "✓ I am ready."
        ),
        GrammarRule(
            id = "g2",
            titleEn = "Simple Present (Daily Habits)",
            titleBn = "প্রতিদিনের কাজ বলতে (Present Tense)",
            formulaEn = "Subject + Verb (+ s/es for he/she)",
            explanationBn = "যে কাজগুলো প্রতিদিন হয় তা বলতে মূল Verb ব্যবহার করো। শুধু He, She, বা একজনের নাম হলে Verb এর শেষে 's' বা 'es' যোগ হয়।",
            examples = listOf(
                "I work in Dubai." to "আমি দুবাইতে কাজ করি।",
                "We eat rice." to "আমরা ভাত খাই।",
                "He works every day." to "সে প্রতিদিন কাজ করে।"
            ),
            commonMistake = "✗ He work here." to "✓ He works here."
        ),
        GrammarRule(
            id = "g3",
            titleEn = "Asking Questions with Do / Does",
            titleBn = "প্রশ্ন করতে Do এবং Does",
            formulaEn = "Do/Does + Subject + Verb?",
            explanationBn = "সহজ প্রশ্ন করতে বাক্যের শুরুতে Do বা Does বসাও।\n• I / You / We / They → Do\n• He / She / It → Does",
            examples = listOf(
                "Do you need water?" to "তোমার কি পানি দরকার?",
                "Do you speak English?" to "তুমি কি ইংরেজি বলো?",
                "Does he work here?" to "সে কি এখানে কাজ করে?"
            ),
            commonMistake = "✗ You work here?" to "✓ Do you work here?"
        ),
        GrammarRule(
            id = "g4",
            titleEn = "Polite Requests (Can / Please)",
            titleBn = "ভদ্রভাবে সাহায্য বা কিছু চাইতে",
            formulaEn = "Can you + Verb + please?",
            explanationBn = "বস, সুপারভাইজার বা অপরিচিত মানুষের সাথে ভদ্রভাবে কথা বলতে 'Please' বা 'Can you...?' ব্যবহার করলে শুনতে অনেক ভালো লাগে।",
            examples = listOf(
                "Can you help me, please?" to "আপনি কি আমাকে সাহায্য করতে পারেন?",
                "Can you repeat that slowly?" to "আপনি কি ওটা ধীরে আবার বলতে পারেন?",
                "May I go to the washroom?" to "আমি কি ওয়াশরুমে যেতে পারি?"
            ),
            commonMistake = "✗ Give me water!" to "✓ Please give me water."
        ),
        GrammarRule(
            id = "g5",
            titleEn = "Past Tense (Yesterday / Completed)",
            titleBn = "অতীতের কাজ বলতে (Past Tense)",
            formulaEn = "Subject + Verb-ed (or Past form)",
            explanationBn = "যে কাজ শেষ হয়ে গেছে (যেমন গতকাল করেছি), তার জন্য Verb এর শেষে সাধারণত '-ed' বসে। কিছু শব্দের রূপ বদলায় (go → went, eat → ate)।",
            examples = listOf(
                "I finished my work." to "আমি আমার কাজ শেষ করেছি।",
                "I cleaned the room." to "আমি রুম পরিষ্কার করেছি।",
                "I went to the hospital yesterday." to "আমি গতকাল হাসপাতালে গিয়েছিলাম।"
            ),
            commonMistake = "✗ Yesterday I go to work." to "✓ Yesterday I went to work."
        ),
        GrammarRule(
            id = "g6",
            titleEn = "Talking About Future (Will)",
            titleBn = "ভবিষ্যতের কাজ বলতে (Will)",
            formulaEn = "Subject + will + Verb",
            explanationBn = "আমি করবো, আমি যাবো—এসব ভবিষ্যতের কাজ বলতে শুধু 'will' বসিয়ে মূল Verb লিখে দাও। এটা সবচেয়ে সহজ নিয়ম!",
            examples = listOf(
                "I will come tomorrow." to "আমি আগামীকাল আসবো।",
                "I will finish it soon." to "আমি এটা শীঘ্রই শেষ করবো।",
                "We will start at eight." to "আমরা আটটায় শুরু করবো।"
            ),
            commonMistake = "✗ I will working tomorrow." to "✓ I will work tomorrow."
        ),
        GrammarRule(
            id = "g7",
            titleEn = "Prepositions: In, On, At",
            titleBn = "স্থান ও সময় বোঝাতে In, On, At",
            formulaEn = "at + time | on + day | in + month/city",
            explanationBn = "• সময় (ঘড়ি) → at (at 8 o'clock)\n• বার / দিন → on (on Friday)\n• শহর / দেশ / মাস → in (in Riyadh, in May)",
            examples = listOf(
                "Shift starts at 7 AM." to "শিফট সকাল ৭টায় শুরু।",
                "My holiday is on Friday." to "আমার ছুটির দিন শুক্রবার।",
                "I live in Dubai." to "আমি দুবাইতে থাকি।"
            ),
            commonMistake = "✗ I come in 8 AM." to "✓ I come at 8 AM."
        ),
        GrammarRule(
            id = "g8",
            titleEn = "Making Negatives (Don't / Cannot)",
            titleBn = "'না' সূচক বাক্য তৈরি",
            formulaEn = "Subject + do not (don't) + Verb",
            explanationBn = "কোনো কাজ করি না বা বুঝি না বলতে 'don't' ব্যবহার করো। আর পারি না বলতে 'cannot' বা 'can't'।",
            examples = listOf(
                "I don't understand." to "আমি বুঝতে পারছি না।",
                "I don't know." to "আমি জানি না।",
                "I can't lift this box." to "আমি এই বাক্সটা তুলতে পারছি না।"
            ),
            commonMistake = "✗ I no understand." to "✓ I don't understand."
        )
    )

    val placementQuestions: List<PlacementQuestion> = listOf(
        PlacementQuestion("p1", "'Water' শব্দের বাংলা অর্থ কোনটি?", "Water", listOf("আগুন", "পানি", "খাবার", "রাস্তা"), 1, 1),
        PlacementQuestion("p2", "সঠিক ইংরেজি বর্ণমালা ক্রম কোনটি?", "A, B, ?, D", listOf("E", "C", "F", "G"), 1, 1),
        PlacementQuestion("p3", "শূন্যস্থান পূরণ করো:", "I ___ Robin.", listOf("is", "are", "am", "be"), 2, 1),
        PlacementQuestion("p4", "বাংলা বাক্যটির সঠিক ইংরেজি কোনটি?\n'আমার সাহায্য দরকার।'", "", listOf("I need help.", "I need water.", "I go help.", "Help I am."), 0, 2),
        PlacementQuestion("p5", "ভুলটি ঠিক করো:", "He work in a factory.", listOf("He works in a factory.", "He working in factory.", "He am work factory.", "He is works factory."), 0, 2),
        PlacementQuestion("p6", "কোন প্রশ্নটি ভদ্রভাবে বলার জন্য সঠিক?", "To your supervisor:", listOf("Repeat now!", "Can you repeat that slowly, please?", "I no hear you.", "Tell me again fast."), 1, 2),
        PlacementQuestion("p7", "অতীতের কাজ বলতে কোনটি সঠিক?", "Yesterday I ___ my room.", listOf("clean", "cleans", "cleaned", "cleaning"), 2, 3),
        PlacementQuestion("p8", "জরুরি অবস্থায় কোন বাক্যটি সবচেয়ে উপযুক্ত?", "Emergency at work:", listOf("I like my helmet.", "Please call the supervisor, there is an emergency!", "The salary is good.", "What is the price?"), 1, 3)
    )
}
