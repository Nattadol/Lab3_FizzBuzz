# FizzBuzz with TDD

โครงการนี้เป็นส่วนหนึ่งของ Lab#3 วิชา CP353004 Software Engineering ปีการศึกษา 2/2569
วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น

## เกี่ยวกับโครงการ

พัฒนาโปรแกรม **FizzBuzz** ด้วยภาษา **Java** ตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit** สำหรับ Unit testing

โปรแกรมแสดงตัวเลขจำนวนเต็มตั้งแต่ 1 ถึง 100 โดยมีเงื่อนไขดังนี้

| เงื่อนไข | ผลลัพธ์ |
|---|---|
| เป็นผลคูณของทั้ง 3 และ 5 | `FizzBuzz` |
| เป็นผลคูณของ 3 | `Fizz` |
| เป็นผลคูณของ 5 | `Buzz` |
| กรณีอื่น ๆ | แสดงตัวเลขนั้น |

ตัวอย่างผลลัพธ์: `1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz, ...`

## สมาชิกในทีม

| ชื่อ-นามสกุล | รหัสนักศึกษา | Branch | ส่วนที่รับผิดชอบ |
|---|---|---|---|
| ณัฏฐดนย์ สาริกา | 673380511-9 | Nattadol_5119 |	เขียน Unit test ด้วย JUnit ที่ยังไม่ผ่าน |
| กิติญาดา กองคำ | 673380509-6 | Kitiyada_5096 |	เขียนโค้ดให้น้อยที่สุดเพื่อให้ Test ผ่าน |
| กิตติธัช คำโท | 673380029-0 | Kittithat_0290 | ปรับปรุงโค้ด ลดความซ้ำซ้อน โดย Test ยังผ่านทั้งหมด |

## โครงสร้าง Repository

```
.
├── README.md
├── AboutMyTeam/
│   └── TeamWorkflow.md     # รายละเอียดสมาชิกและกระบวนการทำงานของทีม
└── Project/                # Source code และ Test ของทีม
```

## กระบวนการทำงาน (TDD)

1. **Red** – เขียน Test ที่ยังไม่ผ่านก่อน
2. **Green** – เขียนโค้ดให้น้อยที่สุดเพื่อให้ Test ผ่าน
3. **Refactor** – ปรับปรุงโค้ดให้ดีขึ้น โดย Test ยังผ่านทั้งหมด

## การทำงานร่วมกันด้วย Git

- สมาชิกแต่ละคนทำงานบน Branch ของตนเอง (ชื่อจริง_รหัส 4 ตัวท้าย)
- เมื่อ Test ผ่านและตรวจสอบแล้ว จึง Merge เข้า `main`
- หากเกิด Conflict ให้แก้ไขร่วมกันภายในทีม

รายละเอียดเพิ่มเติมดูได้ที่ [AboutMyTeam/TeamWorkflow.md](AboutMyTeam/TeamWorkflow.md)

## วิธีรันโปรแกรมและ Test

```bash
# Compile
javac -d out -cp lib/junit-platform-console-standalone.jar Project/*.java

# รันโปรแกรม
java -cp out FizzBuzz

# รัน Unit test
java -jar lib/junit-platform-console-standalone.jar -cp out --scan-classpath
```

> ปรับคำสั่งให้ตรงกับเครื่องมือที่ทีมใช้ เช่น Maven (`mvn test`), Gradle (`gradle test`) หรือกดรันใน IDE
