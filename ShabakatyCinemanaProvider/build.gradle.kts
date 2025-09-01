// هنا لا نستخدم كتلة plugins {} لأنها معرفة في جذر المشروع

cloudstream {
    // !! مهم جداً: تأكد من أن هذا يطابق اسم الحزمة والفئة الرئيسية
    this.pluginClassName = "com.example.ShabakatyCinemanaProvider"

    // قائمة المصادر في هذه الإضافة
    this.providers = listOf("com.example.ShabakatyCinemanaProvider")

    // اسم الإضافة الذي سيظهر للمستخدم
    this.name = "Shabakaty Cinemana"

    // نسخة الإضافة
    this.version = 1

    // هل تتطلب الإضافة ملفات موارد؟ لا في حالتنا
    this.requiresResources = false

    // يمكنك ترك هذه الخصائص كما هي أو حذفها
    this.status = 1 // 1 for Ok
    this.tvTypes = listOf("Movie", "TvSeries")
}

// التبعيات التي تحتاجها الإضافة
dependencies {
    // مكتبة لتحليل JSON
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")
}