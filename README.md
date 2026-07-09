# 📱 Android to MySQL Database Connection Using Volley & PHP

এই প্রজেক্টটিতে দেখানো হয়েছে কীভাবে একটি অ্যান্ড্রয়েড অ্যাপ থেকে পিএইচপি (PHP) স্ক্রিপ্ট ব্যবহার করে লোকাল সার্ভারের (XAMPP) MySQL ডাটাবেজের সাথে যোগাযোগ স্থাপন করা যায়। এখানে অ্যাপ থেকে ডাটাবেজে ডাটা পাঠানো (Insert) এবং ডাটাবেজ থেকে ডাটা এনে অ্যাপের লিস্টভিউতে (ListView) দেখানোর (Fetch) সম্পূর্ণ প্রক্রিয়া সহজ ভাষায় তুলে ধরা হয়েছে।

---

## 🛠️ টেকনোলজি স্ট্যাক (Technology Stack)
* **Frontend:** Android Studio (Java)
* **Networking Library:** Volley (HTTP library)
* **Image Loading:** Glide
* **Backend:** PHP
* **Database:** MySQL (XAMPP Local Server)

---

## 📂 ফাইল স্ট্রাকচার (File Structure)

এই প্রজেক্টটি সচল করতে মোট ৩টি PHP ফাইল এবং অ্যান্ড্রয়েডের জাভা ফাইল ব্যবহার করা হয়েছে:

1. `connection.php` -> ডাটাবেজের সাথে কানেকশন তৈরি করার জন্য।
2. `insertion.php` -> অ্যাপ থেকে পাঠানো ডাটা ডাটাবেজে সেভ করার জন্য (POST Request)।
3. `fetch.php` -> ডাটাবেজ থেকে ডাটা তুলে এনে JSON ফরম্যাটে অ্যাপে পাঠানোর জন্য (GET Request)।
4. `MainActivity.java` -> অ্যান্ড্রয়েড অ্যাপের মূল লজিক এবং ভলি (Volley) রিকোয়েস্ট হ্যান্ডেল করার জন্য।

---

## 🚀 প্রজেক্ট সেটআপ নির্দেশিকা

### ১. অ্যান্ড্রয়েড পারমিশন (AndroidManifest.xml)
অ্যাপে ইন্টারনেট ব্যবহারের জন্য নিচের পারমিশনগুলো যুক্ত করা হয়েছে:
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
