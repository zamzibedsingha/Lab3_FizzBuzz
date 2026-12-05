# Team Workflow

## สมาชิกในทีม

| ลำดับ | ชื่อ-นามสกุล | รหัสนักศึกษา | GitHub | Branch | ส่วนที่รับผิดชอบ |
|---|---|---|---|---|---|
| 1 | กันตวิชญ์ นาคนวล | 673380027-4 | kantavitn-cmyk | Kantavit_0274 | ประกอบ `convert` เงื่อนไข **FizzBuzz** (ผลคูณของ 3 และ 5) |
| 2 | รติมา สวัสดิ์นที | 673380055-9 | zamzibedsingha | Ratima_0559 | โครงโปรเจกต์เริ่มต้น และเงื่อนไข **Fizz** (ผลคูณของ 3) |
| 3 | นาเดีย คิดอ่าน | 673380513-5 | nnadiaju | Nadia_5135 | เงื่อนไข **Buzz** (ผลคูณของ 5) และการแสดงผล 1–100 |

## เครื่องมือที่ใช้

- Java และ JUnit 5 (`junit-platform-console-standalone`) เก็บไว้ในโฟลเดอร์ `lib/` ของแต่ละเครื่อง
- Visual Studio Code + Extension Pack for Java
- Git และ GitHub

## เครื่องมือที่ใช้

- Java และ JUnit 5 (`junit-platform-console-standalone`) เก็บไว้ในโฟลเดอร์ `lib/` ของแต่ละเครื่อง
- Visual Studio Code + Extension Pack for Java
- Git และ GitHub

## การแบ่งงาน

แบ่งงานตามเงื่อนไขของโปรแกรม FizzBuzz โดยแยกแต่ละเงื่อนไขเป็น method ของตนเอง
เพื่อให้สมาชิกแต่ละคนแก้ไขโค้ดคนละส่วน และลดโอกาสเกิด Conflict

| สมาชิก | Method ที่รับผิดชอบ | ไฟล์ Test | ตัวอย่าง Test case |
|---|---|---|---|
| คนที่ 1 | `convert(number)` คืนข้อความที่ต้องแสดง | `FizzBuzzComboTest.java` | 3 → "Fizz", 5 → "Buzz", 15 → "FizzBuzz", 7 → "7" |
| คนที่ 2 | `isFizz(number)` คืน `true` เมื่อหาร 3 ลงตัว | `FizzTest.java` | 3, 6, 9 → true / 4, 5 → false |
| คนที่ 3 | `isBuzz(number)` คืน `true` เมื่อหาร 5 ลงตัว | `BuzzTest.java` | 5, 10, 20 → true / 3, 7 → false |

`convert` เรียกใช้ `isFizz` และ `isBuzz` เพื่อตัดสินว่าจะแสดง Fizz, Buzz, FizzBuzz หรือตัวเลข
การแสดงผล 1–100 แยกไว้ในไฟล์ `FizzBuzzApp.java`

## กระบวนการทำงานร่วมกัน

1. **เตรียมโครงโปรเจกต์** – สมาชิกคนที่ 2 สร้าง `FizzBuzz.java` ในโฟลเดอร์ `Project` บน Main branch
   โดยมี `convert` ที่คืนตัวเลขธรรมดา และมี `isFizz`, `isBuzz` ที่คืน `false` เตรียมไว้
2. **สร้าง Branch** – สมาชิกทุกคน `git pull` โค้ดล่าสุดจาก Main
   แล้วสร้าง Branch ของตนเองตั้งชื่อด้วยชื่อจริงตามด้วยรหัส 4 ตัวท้าย
3. **พัฒนาด้วย TDD** – ทำงานบน Branch ของตนเองเท่านั้น วนรอบ Red → Green → Refactor
   แก้ไขเฉพาะ method และไฟล์ Test ของตนเอง และ Commit เมื่อจบแต่ละรอบ
4. **ก่อน Merge** – ดึง Main ล่าสุดมารวมใน Branch ของตนเองก่อน (`git pull origin main`)
   และรัน Test **ทั้งหมด** ให้ผ่านทุกข้อ
5. **Merge เข้า Main ผ่าน Pull Request** – คนที่ 2 (Fizz) และคนที่ 3 (Buzz) Merge ก่อน ทีละคน
   จากนั้นคนที่ 1 ดึง Main ที่มี `isFizz` และ `isBuzz` ครบแล้วมาประกอบ `convert` และ Merge เป็นคนสุดท้าย
6. **แจ้งทีม** – เมื่อ Merge เสร็จ แจ้งในกลุ่มแชทของทีม
7. **ตรวจสอบรอบสุดท้าย** – หลัง Merge ครบ ทุกคนดึง Main มารัน Test ทั้งหมด
   และรัน `FizzBuzzApp` เทียบผลลัพธ์ 1–100 กับโจทย์

## การแก้ไข Conflict

- เนื่องจากแต่ละคนแก้ไขคนละ method จึงคาดว่าจะเกิด Conflict น้อย
- หากเกิด Conflict ผู้ที่ Merge ทีหลังเป็นผู้แก้บน Branch ของตนเองก่อน Merge เข้า Main
- `convert` แก้ไขโดยคนที่ 1 เพียงคนเดียว ต้องตรวจเงื่อนไข FizzBuzz ก่อน Fizz และ Buzz
  (`FizzBuzzComboTest.java` ต้องผ่านเสมอ)
- หากไม่แน่ใจว่าจะเก็บโค้ดส่วนใด ให้ปรึกษากันในทีมก่อนตัดสินใจ
- หลังแก้ Conflict ต้องรัน Test ทั้งหมดให้ผ่านทุกข้อก่อน Commit

## ข้อตกลงของทีม

- ห้าม Commit โค้ดลง Main โดยตรง ยกเว้นโครงโปรเจกต์เริ่มต้น ให้ Merge ผ่าน Pull Request
- ห้ามแก้ไข method หรือไฟล์ Test ของสมาชิกคนอื่น
- ห้ามใช้ `git push --force` ใน Team repository
- `git pull` ทุกครั้งก่อนเริ่มทำงาน
- Commit message ต้องบอกว่าทำอะไร เช่น `Implement isFizz for multiples of 3 with tests`
- ไม่ Commit ไฟล์ที่ IDE หรือ Compiler สร้างขึ้นเอง และไฟล์ไลบรารี
  (`*.class`, `lib/`, `.vscode/`, `bin/`) โดยกำหนดใน `.gitignore`
- `About_Author.md` ของแต่ละคนเก็บไว้บน Branch ของตนเองเท่านั้น ไม่ Merge เข้า Main
