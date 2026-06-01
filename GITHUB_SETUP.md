# GitHub se APK kaise banayein — Step by Step

## Pehle Yeh Karo (1 baar)

### 1. GitHub account banao
- github.com par jaao → Sign up (free)
- Email verify karo

### 2. Gradle wrapper jar download karo
Yeh file zaroori hai — ek baar manually download karni hogi:
- Is link par jaao: https://github.com/gradle/gradle/raw/v8.2.0/gradle/wrapper/gradle-wrapper.jar
- File download hogi: `gradle-wrapper.jar`
- Isko `gradle/wrapper/` folder mein daalo

## Project Upload Karo

### Phone se GitHub par upload karna:

1. github.com par login karo
2. **"New repository"** button dabao
3. Name: `sms-gateway` → **Create repository**
4. **"uploading an existing file"** link par tap karo
5. **Saare files ek saath select karke upload karo** (folder structure maintain karo)

### Folder structure kuch aisi honi chahiye:
```
.github/workflows/build.yml
app/build.gradle
app/src/main/AndroidManifest.xml
app/src/main/java/com/smsgateway/app/MainActivity.java
app/src/main/assets/index.html
app/src/main/res/values/strings.xml
build.gradle
gradle/wrapper/gradle-wrapper.jar      ← manually download karo
gradle/wrapper/gradle-wrapper.properties
gradlew
settings.gradle
```

6. **"Commit changes"** dabao

## APK Build Hogi Automatically!

Upload hote hi GitHub Actions automatically build shuru kar dega.

### APK Download Karna:
1. Repository mein **"Actions"** tab par jaao
2. Latest "Build APK" run par click karo
3. Neeche **"Artifacts"** section mein `SMSGateway-APK` download karo
4. ZIP extract karo → `app-release.apk` milegi

## Phone Mein Install Karna

1. APK phone mein copy karo
2. **Settings → Security → Unknown Sources** ON karo
   (ya "Install unknown apps" allow karo)
3. APK par tap karo → Install
4. App open karo → SMS permission Allow karo ✅
