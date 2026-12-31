package com.example.data.curriculum

/**
 * AR.7.0.7 Expanded real-life conversation library with natural English and accurate Bangla.
 * Covers Petrol Station (fuel, litres, payment, change, receipt, complaints, safety),
 * Shop (greetings, prices, discounts, sizes, stock, change, receipts, complaints),
 * Airport, Hotel, Restaurant, Taxi, Hospital, Work, Directions, Phone & Everyday life.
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
        // --- Petrol Station Simulator (8 realistic turns) ---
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
                "Sure. Please turn off the engine and open the fuel cap." to "ঠিক আছে। দয়া করে ইঞ্জিন বন্ধ করুন এবং তেলের ঢাকনা খুলুন।",
                "Go to the airport." to "এয়ারপোর্টে যান।",
                "Buy a new shirt." to "নতুন শার্ট কিনুন।",
                "I eat rice." to "আমি ভাত খাই।"
            ),
            correctIndex = 0,
            explanationBn = "নিরাপত্তার জন্য তেল ভরার আগে ইঞ্জিন বন্ধ ও ঢাকনা খুলতে বলবে।"
        ),
        ConversationPrompt(
            id = "p3", topicBn = "পেট্রল পাম্প", promptSpeaker = "Customer",
            promptEn = "Do you take card payments?",
            promptBn = "আপনারা কি কার্ডে পেমেন্ট নেন?",
            options = listOf(
                "Yes, cash or card. Please tap your card here." to "হ্যাঁ, নগদ বা কার্ড। দয়া করে এখানে কার্ড স্পর্শ করুন।",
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
        ConversationPrompt(
            id = "p5", topicBn = "পেট্রল পাম্প", promptSpeaker = "Customer",
            promptEn = "Please fill the tank completely.",
            promptBn = "দয়া করে ট্যাংক সম্পূর্ণ ভরে দিন।",
            options = listOf(
                "Sure, full tank. Would you like ninety-one or ninety-five?" to "ঠিক আছে, ফুল ট্যাংক। ৯১ নাকি ৯৫ দেবো?",
                "I live near the market." to "আমি বাজারের কাছে থাকি।",
                "No receipt available." to "রসিদ নেই।",
                "My phone is broken." to "আমার ফোন ভেঙে গেছে।"
            ),
            correctIndex = 0,
            explanationBn = "মধ্যপ্রাচ্যের পাম্পে ফুল ট্যাংক বললে ফুয়েল গ্রেড (৯১ বা ৯৫) জিজ্ঞাসা করা হয়।"
        ),
        ConversationPrompt(
            id = "p6", topicBn = "পেট্রল পাম্প", promptSpeaker = "Customer",
            promptEn = "Here is one hundred riyals. The total is seventy-five.",
            promptBn = "এই নিন একশো রিয়াল। মোট বিল পঁচাত্তর।",
            options = listOf(
                "Thank you. Here is twenty-five riyals change and your receipt." to "ধন্যবাদ। এই নিন পঁচিশ রিয়াল ভাংতি ও আপনার রসিদ।",
                "Please keep driving fast." to "দয়া করে জোরে গাড়ি চালান।",
                "Check the expiry date." to "মেয়াদ শেষের তারিখ দেখুন।",
                "I am going to sleep." to "আমি ঘুমাতে যাচ্ছি।"
            ),
            correctIndex = 0,
            explanationBn = "১০০ - ৭৫ = ২৫। ভাংতি এবং রসিদ একসাথে ভদ্রভাবে দাও।"
        ),
        ConversationPrompt(
            id = "p7", topicBn = "পেট্রল পাম্প", promptSpeaker = "Customer",
            promptEn = "Can I smoke near the pump?",
            promptBn = "আমি কি পাম্পের কাছে ধূমপান করতে পারি?",
            options = listOf(
                "No sir, smoking is strictly forbidden near the fuel pumps." to "না স্যার, পাম্পের কাছে ধূমপান সম্পূর্ণ নিষেধ।",
                "Yes, please smoke here." to "হ্যাঁ, এখানেই ধূমপান করুন।",
                "That costs ten riyals." to "এটার দাম দশ রিয়াল।",
                "Go straight and turn left." to "সোজা গিয়ে বামে ঘুরুন।"
            ),
            correctIndex = 0,
            explanationBn = "জ্বালানি নিরাপত্তা সবচেয়ে জরুরি—ধূমপান নিষেধ স্পষ্টভাবে জানাতে হয়।"
        ),
        ConversationPrompt(
            id = "p8", topicBn = "পেট্রল পাম্প", promptSpeaker = "Customer",
            promptEn = "Wait, you put the wrong amount of fuel!",
            promptBn = "দাঁড়ান, আপনি ভুল পরিমাণে তেল দিয়েছেন!",
            options = listOf(
                "I apologize sir. Let me check the meter and call my supervisor." to "দুঃখিত স্যার। আমি মিটার চেক করে সুপারভাইজারকে ডাকছি।",
                "That is your fault." to "এটা আপনার দোষ।",
                "Please pay more money." to "আরও টাকা দিন।",
                "The shop is closed." to "দোকান বন্ধ।"
            ),
            correctIndex = 0,
            explanationBn = "কাস্টমার অভিযোগ করলে তর্ক না করে ক্ষমা চেয়ে মিটার চেক করবে।"
        ),

        // --- Shop & Customer Service Simulator (6 realistic turns) ---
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
                "Let me check the stock for you. Yes, it is available!" to "আমি স্টক দেখে নিচ্ছি। হ্যাঁ, এটি পাওয়া যাচ্ছে!",
                "No smoking here." to "এখানে ধূমপান নিষেধ।",
                "Please call a doctor." to "দয়া করে ডাক্তার ডাকুন।",
                "My flight is delayed." to "আমার ফ্লাইট দেরি হয়েছে।"
            ),
            correctIndex = 0,
            explanationBn = "দোকানে সাইজ বা পণ্য খুঁজতে হলে 'Let me check the stock for you.' বলবে।"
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
        ConversationPrompt(
            id = "s5", topicBn = "দোকান", promptSpeaker = "Customer",
            promptEn = "Would you mind giving me a plastic bag?",
            promptBn = "আমাকে একটি প্লাস্টিক ব্যাগ দেবেন?",
            options = listOf(
                "Of course! Here is your bag and receipt." to "অবশ্যই! এই নিন আপনার ব্যাগ ও রসিদ।",
                "Turn off the pump." to "পাম্প বন্ধ করুন।",
                "I work in a factory." to "আমি ফ্যাক্টরিতে কাজ করি।",
                "Good night yesterday." to "গতকাল শুভ রাত্রি।"
            ),
            correctIndex = 0,
            explanationBn = "ক্রেতাকে ব্যাগ ও রসিদ দেওয়ার সময় 'Of course! Here is...' বলো।"
        ),
        ConversationPrompt(
            id = "s6", topicBn = "দোকান", promptSpeaker = "Customer",
            promptEn = "Is the bread fresh today?",
            promptBn = "আজকের রুটি কি তাজা?",
            options = listOf(
                "Yes, it arrived fresh this morning." to "হ্যাঁ, এটি আজ সকালে তাজা এসেছে।",
                "No diesel today." to "আজ ডিজেল নেই।",
                "Turn right at the gate." to "গেটে ডানে ঘুরুন।",
                "I have a passport." to "আমার পাসপোর্ট আছে।"
            ),
            correctIndex = 0,
            explanationBn = "তাজা পণ্যের ব্যাপারে নিশ্চিত উত্তর দিতে 'arrived fresh this morning' ব্যবহার করো।"
        ),

        // --- Airport, Hotel, Restaurant, Taxi, Hospital & Everyday ---
        ConversationPrompt(
            id = "a1", topicBn = "এয়ারপোর্ট", promptSpeaker = "Officer",
            promptEn = "May I see your passport and ticket, please?",
            promptBn = "আমি কি আপনার পাসপোর্ট এবং টিকিট দেখতে পারি?",
            options = listOf(
                "Yes sir, here is my passport and boarding pass." to "জি স্যার, এই নিন আমার পাসপোর্ট ও বোর্ডিং পাস।",
                "Two litres of petrol." to "দুই লিটার পেট্রল।",
                "It costs twenty riyals." to "এটার দাম বিশ রিয়াল।",
                "I need a doctor." to "আমার ডাক্তার দরকার।"
            ),
            correctIndex = 0,
            explanationBn = "ইমিগ্রেশন বা এয়ারপোর্টে ভদ্রভাবে 'Yes sir, here is...' বলবে।"
        ),
        ConversationPrompt(
            id = "h1", topicBn = "হোটেল", promptSpeaker = "Receptionist",
            promptEn = "Good evening! Do you have a reservation?",
            promptBn = "শুভ সন্ধ্যা! আপনার কি বুকিং আছে?",
            options = listOf(
                "Yes, under the name Robin for two nights." to "হ্যাঁ, রবিন নামে দুই রাতের বুকিং আছে।",
                "Please fill the tank." to "দয়া করে ট্যাংক ভরে দিন।",
                "The milk is expired." to "দুধের মেয়াদ শেষ।",
                "Turn off your phone." to "ফোন বন্ধ করুন।"
            ),
            correctIndex = 0,
            explanationBn = "হোটেলে নিজের নাম ও কত রাত থাকবে তা স্পষ্টভাবে জানাও।"
        ),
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
