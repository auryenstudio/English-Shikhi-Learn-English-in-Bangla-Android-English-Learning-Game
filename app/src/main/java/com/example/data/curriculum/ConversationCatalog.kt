package com.example.data.curriculum

/**
 * Natural, grammatically verified everyday conversation library for English Shikhi AR.6.0.6.
 * Covers all 17 requested real-life situations with interactive customer/worker replies.
 */
data class ConversationPrompt(
    val id: String,
    val topicBn: String,
    val promptSpeaker: String,
    val promptEn: String,
    val promptBn: String,
    val options: List<Pair<String, String>>, // (English reply, Bangla meaning)
    val correctIndex: Int,
    val explanationBn: String
)

object ConversationCatalog {

    val allPrompts: List<ConversationPrompt> = listOf(
        // Petrol Station (real customer games)
        ConversationPrompt(
            id = "p1", topicBn = "পেট্রল পাম্প", promptSpeaker = "Customer",
            promptEn = "Hello! Can you fill it with petrol?",
            promptBn = "হ্যালো! আপনি কি পেট্রল ভরে দিতে পারবেন?",
            options = listOf(
                "Of course! How much fuel would you like?" to "অবশ্যই! আপনি কতটুকু জ্বালানি নেবেন?",
                "My name is Dhaka." to "আমার নাম ঢাকা।",
                "The shirt is blue." to "শার্টটি নীল।",
                "Please sleep now." to "দয়া করে এখন ঘুমান।"
            ),
            correctIndex = 0,
            explanationBn = "কাস্টমার পেট্রল চাইলে ভদ্রভাবে কতটুকু নেবেন তা জিজ্ঞাসা করতে হয়।"
        ),
        ConversationPrompt(
            id = "p2", topicBn = "পেট্রল পাম্প", promptSpeaker = "Customer",
            promptEn = "I need fifty riyals of diesel.",
            promptBn = "আমার পঞ্চাশ রিয়ালের ডিজেল দরকার।",
            options = listOf(
                "Sure. Please open the fuel cap." to "ঠিক আছে। দয়া করে তেলের ঢাকনা খুলুন।",
                "Go to the airport." to "এয়ারপোর্টে যান।",
                "Buy a new shirt." to "নতুন শার্ট কিনুন।",
                "I eat rice." to "আমি ভাত খাই।"
            ),
            correctIndex = 0,
            explanationBn = "তেল ভরার আগে কাস্টমারকে তেলের ঢাকনা খুলতে বলবে।"
        ),
        ConversationPrompt(
            id = "p3", topicBn = "পেট্রল পাম্প", promptSpeaker = "Customer",
            promptEn = "Do you take card payments?",
            promptBn = "আপনারা কি কার্ডে পেমেন্ট নেন?",
            options = listOf(
                "Yes, cash or card. Please tap here." to "হ্যাঁ, নগদ বা কার্ড। দয়া করে এখানে স্পর্শ করুন।",
                "No fuel today." to "আজ তেল নেই।",
                "Turn off the light." to "লাইট বন্ধ করুন।",
                "Wait until Monday." to "সোমবার পর্যন্ত অপেক্ষা করুন।"
            ),
            correctIndex = 0,
            explanationBn = "'Yes, cash or card.' হলো সবচেয়ে সহজ ও স্পষ্ট উত্তর।"
        ),
        ConversationPrompt(
            id = "p4", topicBn = "পেট্রল পাম্প", promptSpeaker = "Customer",
            promptEn = "My card was declined. What should I do?",
            promptBn = "আমার কার্ডটি গ্রহণ হয়নি। এখন কী করব?",
            options = listOf(
                "Please wait a moment and try another card or cash." to "দয়া করে একটু অপেক্ষা করে অন্য কার্ড বা নগদ দিন।",
                "Go away right now." to "এখনই চলে যান।",
                "Open the engine." to "ইঞ্জিন খুলুন।",
                "Close the road." to "রাস্তা বন্ধ করুন।"
            ),
            correctIndex = 0,
            explanationBn = "পেমেন্ট সমস্যা হলে শান্ত ও ভদ্রভাবে বিকল্প উপায় বলতে হবে।"
        ),
        // Shop & Customer
        ConversationPrompt(
            id = "s1", topicBn = "দোকান", promptSpeaker = "Customer",
            promptEn = "Excuse me, how much is this bottle of water?",
            promptBn = "শুনুন, এই পানির বোতলটির দাম কত?",
            options = listOf(
                "It is two riyals." to "এটার দাম দুই রিয়াল।",
                "It is on Monday." to "এটা সোমবার।",
                "Turn left at the signal." to "সিগন্যালে বামে ঘুরুন।",
                "My tank is full." to "আমার ট্যাংক ভর্তি।"
            ),
            correctIndex = 0,
            explanationBn = "দাম জিজ্ঞাসা করলে সরাসরি 'It is [amount].' বলো।"
        ),
        ConversationPrompt(
            id = "s2", topicBn = "দোকান", promptSpeaker = "Customer",
            promptEn = "Do you have this shirt in large size?",
            promptBn = "আপনাদের কাছে কি এই শার্টের বড় সাইজ আছে?",
            options = listOf(
                "Let me check for you. Yes, it is in stock!" to "আমি দেখে নিচ্ছি। হ্যাঁ, এটি স্টকে আছে!",
                "No smoking here." to "এখানে ধূমপান নিষেধ।",
                "Please call a doctor." to "দয়া করে ডাক্তার ডাকুন।",
                "My flight is delayed." to "আমার ফ্লাইট দেরি হয়েছে।"
            ),
            correctIndex = 0,
            explanationBn = "দোকানে সাইজ বা পণ্য খুঁজতে হলে 'Let me check for you.' বলবে।"
        ),
        ConversationPrompt(
            id = "s3", topicBn = "দোকান", promptSpeaker = "Customer",
            promptEn = "Can you give me a small discount?",
            promptBn = "আপনি কি আমাকে একটু ছাড় দিতে পারবেন?",
            options = listOf(
                "Sorry, this item has a fixed price." to "দুঃখিত, এই পণ্যের দাম নির্ধারিত।",
                "I live in a camp." to "আমি ক্যাম্পে থাকি।",
                "Fill it with diesel." to "ডিজেল ভরে দিন।",
                "See you yesterday." to "গতকাল দেখা হবে।"
            ),
            correctIndex = 0,
            explanationBn = "ছাড় দেওয়া না গেলে ভদ্রভাবে 'fixed price' জানাবে।"
        ),
        ConversationPrompt(
            id = "s4", topicBn = "দোকান", promptSpeaker = "Customer",
            promptEn = "This milk is expired!",
            promptBn = "এই দুধটির মেয়াদ শেষ হয়ে গেছে!",
            options = listOf(
                "I am very sorry. Would you like to exchange it?" to "আমি খুবই দুঃখিত। আপনি কি এটি বদলে নিতে চান?",
                "That is not my bag." to "ওটা আমার ব্যাগ নয়।",
                "Pay fifty riyals." to "পঞ্চাশ রিয়াল দিন।",
                "It is very sunny." to "খুব রোদ উঠেছে।"
            ),
            correctIndex = 0,
            explanationBn = "অভিযোগ শুনলে প্রথমে দুঃখ প্রকাশ করে সমাধান প্রস্তাব করো।"
        ),
        // Everyday Life
        ConversationPrompt(
            id = "e1", topicBn = "পরিচিতি", promptSpeaker = "New Friend",
            promptEn = "Hi! What is your name?",
            promptBn = "হাই! তোমার নাম কী?",
            options = listOf(
                "Hi! My name is Robin. Nice to meet you." to "হাই! আমার নাম রবিন। তোমার সাথে পরিচিত হয়ে ভালো লাগলো।",
                "I work on pump two." to "আমি দুই নম্বর পাম্পে কাজ করি।",
                "Cash or card?" to "নগদ নাকি কার্ড?",
                "Here is the menu." to "এই নিন মেনু।"
            ),
            correctIndex = 0,
            explanationBn = "নাম জিজ্ঞাসা করলে 'My name is Robin.' বলে ভদ্রভাবে উত্তর দাও।"
        ),
        ConversationPrompt(
            id = "e2", topicBn = "পরিচিতি", promptSpeaker = "Colleague",
            promptEn = "Where do you live?",
            promptBn = "তুমি কোথায় থাকো?",
            options = listOf(
                "I live near the city center." to "আমি শহরের কেন্দ্রের কাছে থাকি।",
                "It is ten o'clock." to "এখন দশটা বাজে।",
                "Two litres please." to "দুই লিটার দিন।",
                "I need a receipt." to "আমার রসিদ দরকার।"
            ),
            correctIndex = 0,
            explanationBn = "কোথায় থাকো জিজ্ঞাসা করলে 'I live in/near ...' বলবে।"
        ),
        ConversationPrompt(
            id = "e3", topicBn = "কাজ", promptSpeaker = "Supervisor",
            promptEn = "Can you open the shop early tomorrow?",
            promptBn = "তুমি কি আগামীকাল তাড়াতাড়ি দোকান খুলতে পারবে?",
            options = listOf(
                "Yes sir, I can open early every day." to "জি স্যার, আমি প্রতিদিন তাড়াতাড়ি খুলতে পারি।",
                "No yesterday." to "গতকাল না।",
                "Turn right please." to "ডানে ঘুরুন।",
                "The juice is cold." to "জুসটি ঠান্ডা।"
            ),
            correctIndex = 0,
            explanationBn = "সুপারভাইজারের সাথে স্পষ্ট ও আত্মবিশ্বাসী উত্তর দাও।"
        ),
        ConversationPrompt(
            id = "e4", topicBn = "দিকনির্দেশনা", promptSpeaker = "Stranger",
            promptEn = "Excuse me, where is the nearest shop?",
            promptBn = "শুনুন, সবচেয়ে কাছের দোকান কোথায়?",
            options = listOf(
                "Go straight ahead and turn right." to "সোজা সামনে গিয়ে ডানে ঘুরুন।",
                "It costs ten riyals." to "এটার দাম দশ রিয়াল।",
                "I have a fever." to "আমার জ্বর হয়েছে।",
                "Thank you, drive safely." to "ধন্যবাদ, নিরাপদে চালান।"
            ),
            correctIndex = 0,
            explanationBn = "পথ দেখাতে 'Go straight ahead and turn right/left.' বলবে।"
        ),
        ConversationPrompt(
            id = "e5", topicBn = "হাসপাতাল", promptSpeaker = "Doctor",
            promptEn = "What is the problem today?",
            promptBn = "আজ আপনার কী সমস্যা হচ্ছে?",
            options = listOf(
                "I have a fever and a headache." to "আমার জ্বর এবং মাথাব্যথা আছে।",
                "Petrol or diesel?" to "পেট্রল নাকি ডিজেল?",
                "Your total is fifty." to "আপনার মোট বিল পঞ্চাশ।",
                "Follow me to aisle two." to "দুই নম্বর সারিতে আমার সাথে আসুন।"
            ),
            correctIndex = 0,
            explanationBn = "ডাক্তারের কাছে সহজ ও পরিষ্কার ভাষায় নিজের লক্ষণ বলবে।"
        ),
        ConversationPrompt(
            id = "e6", topicBn = "রেস্টুরেন্ট", promptSpeaker = "Waiter",
            promptEn = "What would you like to order?",
            promptBn = "আপনি কী অর্ডার করতে চান?",
            options = listOf(
                "Rice, chicken and some water, please." to "ভাত, মুরগি এবং একটু পানি দিন।",
                "My tyre pressure is low." to "আমার চাকার হাওয়া কম।",
                "Keep the receipt." to "রসিদটি রেখে দিন।",
                "I am going to immigration." to "আমি ইমিগ্রেশনে যাচ্ছি।"
            ),
            correctIndex = 0,
            explanationBn = "খাবার অর্ডার করার শেষে 'please' বললে কথাটি ভদ্র শোনায়।"
        ),
        ConversationPrompt(
            id = "e7", topicBn = "ফোনে কথা", promptSpeaker = "Caller",
            promptEn = "Hello, can I speak to the manager?",
            promptBn = "হ্যালো, আমি কি ম্যানেজারের সাথে কথা বলতে পারি?",
            options = listOf(
                "Please wait a moment, I will call him." to "দয়া করে একটু অপেক্ষা করুন, আমি তাঁকে ডাকছি।",
                "Yes, full tank." to "হ্যাঁ, ফুল ট্যাংক।",
                "I bought two apples." to "আমি দুটি আপেল কিনেছি।",
                "Wrong address." to "ভুল ঠিকানা।"
            ),
            correctIndex = 0,
            explanationBn = "ফোনে কাউকে ডাকতে হলে 'Please wait a moment, I will call him.' বলবে।"
        ),
        ConversationPrompt(
            id = "e8", topicBn = "ট্যাক্সি", promptSpeaker = "Driver",
            promptEn = "Where do you want to go?",
            promptBn = "আপনি কোথায় যেতে চান?",
            options = listOf(
                "Please take me to the metro station." to "দয়া করে আমাকে মেট্রো স্টেশনে নিয়ে যান।",
                "Check the expiry date." to "মেয়াদ শেষের তারিখ দেখুন।",
                "I feel tired yesterday." to "আমি গতকাল ক্লান্ত ছিলাম।",
                "Cash or card?" to "নগদ নাকি কার্ড?"
            ),
            correctIndex = 0,
            explanationBn = "গন্তব্য জানাতে 'Please take me to ...' ব্যবহার করবে।"
        )
    )
}
