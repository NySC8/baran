<div align="center">

<img src="docs/logo.svg" width="120" alt="لوگوی باران"/>

# باران — طراحی مجدد

رابط کاربری مینیمال، سازمانی و خوانا برای اپ «باران» بانک کشاورزی

![Android](https://img.shields.io/badge/Android-8%2B-1B6B4F) ![Compose](https://img.shields.io/badge/Jetpack%20Compose-Material3-E0A526) ![RTL](https://img.shields.io/badge/RTL-Vazirmatn-14201B)

</div>

## ویژگی‌ها
- ۴ تم: سبز کشاورزی، آبی سازمانی، خاکی گرم، شب
- فونت ثابت **وزیرمتن**، متن بزرگ‌تر به‌صورت پیش‌فرض و سه اندازه قابل انتخاب
- دکمه‌ها و ردیف‌های لمسی بزرگ (حداقل ۵۶dp)، آیکن همراه برچسب متنی، کنتراست بالا
- ناوبری پنج‌بخشی ساده: خانه، حساب‌ها، کارت‌ها، تسهیلات، تنظیمات
- لوگوی جدید: قطره باران + خوشه گندم

## ساخت
با هر push روی `main` فایل APK از طریق GitHub Actions ساخته می‌شود (بخش Actions ← Artifacts).
برای انتشار: تگ `v0.1.0` بزنید تا APK به Releases اضافه شود.

ساخت محلی: `bash scripts/get-fonts.sh` سپس `gradle assembleRelease`

## توجه
این پروژه نسخه نمایشی با داده‌های ساختگی است و عملیات بانکی واقعی انجام نمی‌دهد؛ وابسته به بانک کشاورزی نیست.
