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
------------------------------------------------------------------------২য় কমিট-----------------------------------------------------------------------------------






// ==========================================
// ১. ADAPTER-এর ভেতর ডাটা কানেকশন পার্ট
// ==========================================

// arrayList থেকে নির্দিষ্ট পজিশনের (যেমন: ০, ১, ২ নম্বর) হ্যাশম্যাপটি টেনে বের করা হচ্ছে
HashMap<String, String> hashMapTwo = arrayList.get(position);

// ডাটাবেজ থেকে আসা এবং arrayList-এ সেভ থাকা মানগুলো চাবি (Key) দিয়ে আলাদা ভেরিয়েবলে নেওয়া হচ্ছে
String imageStringConnectionOne = hashMapTwo.get("imageDataCenter"); // ইমেজের লিঙ্ক
String nameStringConnectionOne = hashMapTwo.get("nameDataCenter");   // নাম
String phoneStringConnectionOne = hashMapTwo.get("phoneDataCenter"); // ফোন নম্বর
String emailStringConnectionOne = hashMapTwo.get("emailDataCenter"); // ইমেইল

// গ্লাইড (Glide) লাইব্রেরি দিয়ে ইন্টারনেট বা লোকালহোস্ট থেকে ইমেজ ইউআরএল লোড করে ইমেজভিউতে দেখানো
Glide.with(MainActivity.this).load(imageStringConnectionOne).into(imageLayout);

// লেআউটের টেক্সটভিউগুলোতে ডাটা সেট করা
nameLayout.setText(nameStringConnectionOne);
phoneLayout.setText(phoneStringConnectionOne);
emailLayout.setText(emailStringConnectionOne);

// সিরিয়াল নম্বর দেখানোর জন্য (পজিশন ০ হলে ১ দেখাবে, পজিশন ১ হলে ২ দেখাবে)
itemNumberLayout.setText("" + (position + 1));


// ==========================================
// ২. DATACENTER METHOD (INSERT & FETCH LOGIC)
// ==========================================
public void dataCenter(){
    
    // ----------------------------------------
    // [অংশ A] অ্যাপ থেকে ডাটাবেজে ডাটা পাঠানো (INSERT)
    // ----------------------------------------
    btnLoad.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            // EditText থেকে ইউজার যা লিখেছে তা নেওয়া এবং trim() দিয়ে দুই পাশের খালি স্পেস কাটা
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String image = "https://i.pinimg.com/736x/d1/70/43/d1704363a554f380c7630facf50ff78b.jpg"; // আপাদত ডামি ইমেজ

            // ভ্যালিডেশন: কোনো একটি ঘর খালি থাকলে কোড এখানেই থেমে যাবে, সামনে এগোবে না
            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()){
                return;
            }

            // যে পিএইচপি ফাইলটি ডাটাবেজে ইনসার্ট করবে তার লিঙ্ক
            String insertURL = "http://192.168.0.107/professional/insertion.php";
            
            // Volley POST রিকোয়েস্ট তৈরি করা হচ্ছে ডাটা পাঠানোর জন্য
            StringRequest insertRequest = new StringRequest(Request.Method.POST, insertURL, new Response.Listener<String>() {
                @Override
                public void onResponse(String s) {
                    // সার্ভার থেকে সফল রেসপন্স আসলে ইনপুট বক্সগুলো খালি করে দেওয়া
                    etName.setText("");
                    etPhone.setText("");
                    etEmail.setText("");
                    
                    // ডাটা ইনসার্ট শেষ, এবার নতুন ডাটা সহ লিস্ট রিফ্রেশ করতে পুনরায় dataCenter() কল করা হলো
                    dataCenter(); 
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError volleyError) {
                    // কোনো ইন্টারনেট বা সার্ভার এরর হলে তা প্রিন্ট করা
                    volleyError.printStackTrace();
                }
            })
            {
                // এই মেথডটি ভলির "ডাটা প্যাকিং বক্স"। এখান থেকে ডাটা পিএইচপি ফাইলে পৌঁছায়
                @Override
                protected java.util.Map<String, String> getParams() {
                    HashMap<String, String> params = new HashMap<>();
                    // "namePHP" হলো চাবি যা পিএইচপির $_POST['namePHP'] এর সাথে মিলতে হবে
                    params.put("namePHP", name);
                    params.put("phonePHP", phone);
                    params.put("emailPHP", email);
                    params.put("imagePHP", image);
                    return params; // সম্পূর্ণ বক্সটি ভলিকে ফেরত দেওয়া হলো পাঠানোর জন্য
                }
            };
            
            // ইনসার্ট রিকোয়েস্টের জন্য ভলি কিউ (Queue) তৈরি করে রিকোয়েস্টটি ইন্টারনেটে পাঠানো
            RequestQueue insertQueue = Volley.newRequestQueue(MainActivity.this);
            insertQueue.add(insertRequest);
        }
    }); //buttonLoadLast


    // ----------------------------------------
    // [অংশ B] ডাটাবেজ থেকে ডাটা অ্যাপে আনা (FETCH)
    // ----------------------------------------
    RequestQueue queue = Volley.newRequestQueue(this);
    String url = "http://192.168.0.107/professional/fetch.php"; // ডাটা তুলে আনার পিএইচপি লিঙ্ক
    
    // ডাটা শুধু পড়ার জন্য Volley GET রিকোয়েস্ট তৈরি
    StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
            new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {
                    try {
                        // সার্ভার থেকে পুরো ডাটা ব্র্যাকেটের [ ] ভেতর (JSONArray) হয়ে আসে
                        JSONArray jsonArray = new JSONArray(response);
                        
                        // নতুন ডাটা লোড করার আগে arrayList ক্লিয়ার করা, যাতে পুরানো ডাটা ডুপ্লিকেট না হয়
                        arrayList.clear();
                        
                        // লুপ চালিয়ে JSONArray-এর ভেতর থেকে একটা একটা করে অবজেক্ট { } আলাদা করা
                        for (int i=0; i<jsonArray.length(); i++){
                            JSONObject jsonObject = jsonArray.getJSONObject(i);

                            // পিএইচপি ফাইলের কি (Key) অনুযায়ী ডাটাগুলো জাভা ভেরিয়েবলে নেওয়া
                            String imageStringConnectionTwo = jsonObject.getString("imagePHP");
                            String nameStringConnectionTwo = jsonObject.getString("namePHP");
                            String phoneStringConnectionTwo = jsonObject.getString("phonePHP");
                            String emailStringConnectionTwo = jsonObject.getString("emailPHP");

                            // একটি নতুন খালি হ্যাশম্যাপ তৈরি করে ডাটাগুলো সাজানো
                            hashMapOne = new HashMap<>();
                            hashMapOne.put("imageDataCenter", imageStringConnectionTwo);
                            hashMapOne.put("nameDataCenter", nameStringConnectionTwo);
                            hashMapOne.put("phoneDataCenter", phoneStringConnectionTwo);
                            hashMapOne.put("emailDataCenter", emailStringConnectionTwo);
                            
                            // সাজানো হ্যাশম্যাপটি গ্লোবাল arrayList-এ যুক্ত করা
                            arrayList.add(hashMapOne);
                        }
                        
                        // এডাপ্টারকে বলা যে ডাটা পরিবর্তন হয়েছে, এবার স্ক্রিনে লিস্টটি রিফ্রেশ করো
                        myAdapter.notifyDataSetChanged();
                        
                    } catch (JSONException e) {
                        // JSON ফরমেটে কোনো ভুল থাকলে এরর ধরা
                        throw new RuntimeException(e);
                    }
                }
            }, new Response.ErrorListener() {
        @Override
        public void onErrorResponse(VolleyError error) {
            // ডাটা লোড করতে কোনো নেটওয়ার্ক সমস্যা হলে তা প্রিন্ট করা
            error.printStackTrace();
        }
    });
    
    // ফেচ রিকোয়েস্টটি কিউতে অ্যাড করে সচল করা
    queue.add(stringRequest);

} //dataCenterLast
----------------------------------------------------------------------৩য় কমিট-------------------------------------------------------------------------------------



//connection.php
<?php
$host = "localhost:3307";
$user = "root";
$pass = "";
$dbname = "pakistani_actress_database";

$conn = new mysqli($host, $user, $pass, $dbname);

if ($conn->connect_error) {
    die(json_encode(array("error" => "Connection failed: " . $conn->connect_error)));
}
?>



//insertion.php
<?php
header("Content-Type: application/json");
include 'connection.php'; // কানেকশন ফাইল যুক্ত করলাম

// অ্যান্ড্রয়েড থেকে পাঠানো ডাটা রিসিভ করা
$name  = $_POST['namePHP'] ?? '';
$phone = $_POST['phonePHP'] ?? '';
$email = $_POST['emailPHP'] ?? '';
$image = $_POST['imagePHP'] ?? '';

if (!empty($name) && !empty($phone) && !empty($email)) {
    $sql = "INSERT INTO pakistani_actress_table (image, name, phone, email) VALUES ('$image', '$name', '$phone', '$email')";
    
    if ($conn->query($sql) === TRUE) {
        echo json_encode(array("status" => "success", "message" => "Inserted successfully"));
    } else {
        echo json_encode(array("status" => "error", "message" => $conn->error));
    }
} else {
    echo json_encode(array("status" => "error", "message" => "Empty fields"));
}

$conn->close();
?>




//fetch.php
<?php
header("Content-Type: application/json");
include 'connection.php';

$result = $conn->query("SELECT * FROM pakistani_actress_table");
$data = array();

while ($row = $result->fetch_assoc()) {
    $data[] = array(
        "imagePHP" => $row['image'],
        "namePHP"  => $row['name'],
        "phonePHP" => $row['phone'],
        "emailPHP" => $row['email']
    );
}

echo json_encode($data, JSON_PRETTY_PRINT);
$conn->close();
?>









----------------------------------------------------------নিচের গুলা লাগবে না। জাস্ট ডাটার ফাইল টা তে অনেক ডাটা আছে, তাই কমিট করা হইছে-----------------------------
//dataGroup.php
<?php

header("Content-Type: application/json");

$data = array(

    array(
        "imagePHP"=>"https://i.pinimg.com/736x/ea/3a/ba/ea3abab9a3cd7eba7f4178a9805f3f2e.jpg",
        "namePHP"=>"Mahira Khan",
        "phonePHP"=>"03011234567",
        "emailPHP"=>"mahira.khan@gmail.com"
    ),

    array(
        "imagePHP"=>"https://i.pinimg.com/1200x/ee/4d/62/ee4d62eb27c90e06d05279deb44724c0.jpg",
        "namePHP"=>"Sajal Aly",
        "phonePHP"=>"03124567890",
        "emailPHP"=>"sajal.aly@gmail.com"
    ),

    array(
        "imagePHP"=>"https://i.pinimg.com/736x/7e/e1/47/7ee147f712c2c791876eea889f242a68.jpg",
        "namePHP"=>"Ayeza Khan",
        "phonePHP"=>"03219876543",
        "emailPHP"=>"ayeza.khan@gmail.com"
    ),

    array(
        "imagePHP"=>"https://i.pinimg.com/736x/9b/51/0a/9b510a08311b3cdbc8180718b17e60df.jpg",
        "namePHP"=>"Hania Aamir",
        "phonePHP"=>"03336789012",
        "emailPHP"=>"hania.aamir@gmail.com"
    ),

    array(
        "imagePHP"=>"https://i.pinimg.com/736x/3a/2b/c9/3a2bc9cafa8dad3eb85883bc0108034c.jpg",
        "namePHP"=>"Maya Ali",
        "phonePHP"=>"03447890123",
        "emailPHP"=>"maya.ali@gmail.com"
    ),

    array(
        "imagePHP"=>"https://i.pinimg.com/736x/88/ce/b3/88ceb34cd882337b1916e9bc540c4cfa.jpg",
        "namePHP"=>"Iqra Aziz",
        "phonePHP"=>"03558901234",
        "emailPHP"=>"iqra.aziz@gmail.com"
    ),

    array(
        "imagePHP"=>"https://i.pinimg.com/736x/33/2b/28/332b28457d6903191edcc478656bfdd8.jpg",
        "namePHP"=>"Yumna Zaidi",
        "phonePHP"=>"03669012345",
        "emailPHP"=>"yumna.zaidi@gmail.com"
    ),

    array(
        "imagePHP"=>"https://i.pinimg.com/736x/e7/d4/4c/e7d44cba5a7cacefe39b6b7b8d2bc47f.jpg",
        "namePHP"=>"Mehwish Hayat",
        "phonePHP"=>"03770123456",
        "emailPHP"=>"mehwish.hayat@gmail.com"
    ),

    array(
        "imagePHP"=>"https://i.pinimg.com/736x/07/44/10/07441062fbcb120a84ee9cac68ef1a3c.jpg",
        "namePHP"=>"Sarah Khan",
        "phonePHP"=>"03881234567",
        "emailPHP"=>"sarah.khan@gmail.com"
    ),

    array(
        "imagePHP"=>"https://i.pinimg.com/736x/51/b4/fb/51b4fb80894b9db508220161650c4e68.jpg",
        "namePHP"=>"Minal Khan",
        "phonePHP"=>"03992345678",
        "emailPHP"=>"minal.khan@gmail.com"
    )

);

echo json_encode($data, JSON_PRETTY_PRINT);

?>







//Database name: pakistani_actress_database
//Table name: pakistani_actress_database
