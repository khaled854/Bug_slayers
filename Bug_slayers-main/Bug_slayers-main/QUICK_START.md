# ⚡ Quick Start Guide - Bug Slayers

## 🎯 للمبتدئين (أسهل طريقة)

### خطوات التشغيل السريع:

```
1. افتح مجلد: Bug_slayers-main\Selenium_Automation

2. اضغط double-click على: install-dependencies.bat
   ⏱️ انتظر 2-5 دقائق (حسب سرعة الإنترنت)

3. اضغط double-click على: run-tests.bat
   🌐 متصفح Chrome سيفتح تلقائياً

4. 🎉 شاهد الـ tests وهي بتشتغل!
```

---

## 📋 المتطلبات

تأكد من وجود:
- ✅ Java 17+ مثبت
- ✅ Maven مثبت
- ✅ Chrome browser مثبت
- ✅ إنترنت متصل

### التحقق:
```bash
java -version    # يجب أن يظهر Java 17 أو أعلى
mvn --version    # يجب أن يظهر Maven 3.x
```

---

## 🚀 طرق التشغيل

### Method 1: Batch Scripts (أسهل) ⭐
```
double-click: run-tests.bat          # وضع عادي
double-click: run-tests-headless.bat # وضع سريع (بدون browser)
```

### Method 2: Command Line
```bash
cd Selenium_Automation
mvn clean test
```

### Method 3: IntelliJ IDEA
```
1. File → Open → Selenium_Automation
2. Wait for Maven sync
3. Right-click testng.xml → Run
```

---

## 📂 الملفات المهمة

| الملف | الغرض | الموقع |
|-------|-------|--------|
| **testng.xml** | إعدادات الـ tests | Selenium_Automation/ |
| **config.properties** | الإعدادات | src/test/resources/ |
| **pom.xml** | المكتبات | Selenium_Automation/ |
| **baseTest.java** | قاعدة الـ tests | src/test/java/Base/ |
| **README.md** | الشرح الكامل | Selenium_Automation/ |

---

## ⚙️ الإعدادات السريعة

### تغيير وضع التشغيل:
افتح: `src/test/resources/config.properties`

```properties
# Browser visible (للتعلم والتطوير)
headless=false

# Browser hidden (للتشغيل السريع)
headless=true
```

### تغيير الـ Timeout:
```properties
explicit.wait=30        # زود الرقم لو النت بطيء
page.load.timeout=45    # وقت تحميل الصفحات
```

---

## 🎓 بيانات الدخول

```
Email: user@phptravels.com
Password: demouser
Website: https://phptravels.com
```

---

## 🧪 الـ Test Cases الموجودة

### ✅ Flight Tests
- **TC03**: تحقق من عرض نتائج البحث عن الرحلات
  - Login → Services → Flights
  - بحث Cairo → Dubai
  - التحقق من النتائج

### ✅ Passenger Tests
- **Passenger Booking Flow**: تعبئة بيانات الراكب
  - تسجيل الدخول
  - اختيار رحلة
  - إدخال البيانات الشخصية

---

## 🐛 حل المشاكل السريع

### المشكلة: Maven is not recognized
```
الحل:
1. حمل Maven من: https://maven.apache.org/download.cgi
2. Extract to: C:\Program Files\Apache\Maven
3. أضف للـ PATH: C:\Program Files\Apache\Maven\bin
4. أعد تشغيل CMD
```

### المشكلة: Tests fail with timeout
```
الحل:
1. افتح: config.properties
2. زود explicit.wait=60
3. زود page.load.timeout=90
```

### المشكلة: ChromeDriver not found
```
الحل:
✅ تلقائي! WebDriverManager يحمله أوتوماتيك
تأكد من الإنترنت في أول مرة
```

---

## 📚 للمزيد من التفاصيل

| التفاصيل | اقرأ |
|----------|------|
| 🔧 الإعداد الكامل | SETUP_GUIDE.md |
| 📖 التوثيق الشامل | README.md |
| 👥 المساهمة | CONTRIBUTING.md |
| ❓ المشاكل | SETUP_GUIDE.md → Troubleshooting |

---

## 💡 نصائح سريعة

✅ **DO:**
- شغل run-tests.bat أول مرة عشان تشوف الـ browser
- استخدم IntelliJ IDEA للتطوير
- اقرأ الـ console output عشان تفهم الأخطاء

❌ **DON'T:**
- تغير pom.xml إلا لو عارف
- تشغل tests في وقت واحد من أماكن مختلفة
- تستخدم Thread.sleep في الكود

---

## 🎯 الخطوات التالية

بعد ما تشغل الـ tests بنجاح:

1. ✅ افهم الـ Page Object Model
2. ✅ اقرأ FlightTests.java
3. ✅ جرب تضيف test case جديد
4. ✅ اتبع CONTRIBUTING.md

---

## 📞 المساعدة

محتاج مساعدة؟
1. شيك SETUP_GUIDE.md
2. شيك README.md
3. اسأل الـ team lead
4. ابحث في Google

---

## 🎉 جاهز!

```
الآن عندك:
✅ Setup كامل
✅ Documentation شاملة
✅ Tests شغالة
✅ كل حاجة في مكانها

🚀 Happy Testing!
```

---

<div align="center">

**Made with ❤️ by Bug Slayers Team**

**كل حاجة شغالة - ابدأ الآن! 🎊**

</div>
