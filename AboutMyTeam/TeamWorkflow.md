# Team Workflow

## สมาชิกในทีม

| ลำดับ | ชื่อ-นามสกุล | รหัสนักศึกษา | GitHub | Branch | ส่วนที่รับผิดชอบ |
|---|---|---|---|---|---|
| 1 | กันตวิชญ์ นาคนวล | 673380027-4 | kantavitn-cmyk | Kantavit_0274 | เงื่อนไข **FizzBuzz** (ผลคูณของ 3 และ 5) และการแสดงผล 1–100) |
| 2 | รติมา สวัสดิ์นที | 673380055-9 | zamzibedsingha | Ratima_0559 | โครงโปรเจกต์เริ่มต้น และเงื่อนไข **Fizz** (ผลคูณของ 3 |
| 3 | นาเดีย คิดอ่าน | 673380513-5 | nnadiaju | Nadia_5135 | เงื่อนไข **Buzz** (ผลคูณของ 5) |

## การแบ่งงาน

แบ่งงานตามเงื่อนไขของโปรแกรม FizzBuzz คนละ 1 เงื่อนไข
สมาชิกแต่ละคนพัฒนาส่วนของตนเองด้วยกระบวนการ TDD บน Branch ของตนเอง
และเขียน Unit test แยกไฟล์ของตนเอง เพื่อลดโอกาสเกิด Conflict

| สมาชิก | ไฟล์ Test | ตัวอย่าง Test case |
|---|---|---|
| คนที่ 1 | `FizzBuzzComboTest.java` | 15 → FizzBuzz, 30 → FizzBuzz, 45 → FizzBuzz |
| คนที่ 2 | `FizzTest.java` | 3 → Fizz, 6 → Fizz, 9 → Fizz |
| คนที่ 3 | `BuzzTest.java` | 5 → Buzz, 10 → Buzz, 20 → Buzz |

ทุกคนแก้ไขโค้ดใน `FizzBuzz.java` (method `convert`) ร่วมกัน

## กระบวนการทำงานร่วมกัน

1. **เตรียมโครงโปรเจกต์** – สมาชิกคนที่ 1 สร้าง `FizzBuzz.java` และ Test ของตัวเลขธรรมดา
   (1 → "1", 2 → "2") ไว้ในโฟลเดอร์ `Project` บน Main branch ก่อน
2. **สร้าง Branch** – สมาชิกทุกคน `git pull` โค้ดล่าสุดจาก Main
   แล้วสร้าง Branch ของตนเองตั้งชื่อด้วยชื่อจริงตามด้วยรหัส 4 ตัวท้าย
3. **พัฒนาด้วย TDD** – ทำงานบน Branch ของตนเองเท่านั้น วนรอบ Red → Green → Refactor
   และ Commit ทุกครั้งที่จบแต่ละขั้น
4. **ก่อน Merge** – ดึง Main ล่าสุดมารวมใน Branch ของตนเองก่อน (`git pull origin main`)
   แก้ Conflict (ถ้ามี) และรัน Test **ทั้งหมด** ให้ผ่านทุกข้อ
5. **Merge เข้า Main** – Merge ตามลำดับ **คนที่ 1 (FizzBuzz) → คนที่ 2 (Fizz) → คนที่ 3 (Buzz)**
   คนถัดไปจะเริ่ม Merge ได้เมื่อคนก่อนหน้า Push ขึ้น Main เรียบร้อยแล้ว
6. **แจ้งทีม** – เมื่อ Merge และ Push เสร็จ แจ้งในกลุ่มแชทของทีม

## การแก้ไข Conflict

- Conflict ที่คาดว่าจะเกิดคือใน method `convert` เพราะทุกคนแก้ไข method เดียวกัน
- ผู้ที่ Merge ทีหลังเป็นผู้แก้ Conflict บน Branch ของตนเองก่อน Merge เข้า Main
- ระวังลำดับการตรวจเงื่อนไข: เงื่อนไข FizzBuzz ต้องยังทำงานถูกต้องหลังเพิ่ม Fizz และ Buzz
  (`FizzBuzzComboTest.java` ต้องผ่านเสมอ)
- หากไม่แน่ใจว่าจะเก็บโค้ดส่วนใด ให้ปรึกษากันในทีมก่อนตัดสินใจ
- หลังแก้ Conflict ต้องรัน Test ทั้งหมดให้ผ่านทุกข้อก่อน Commit

## ข้อตกลงของทีม

- ห้าม Commit โค้ดลง Main โดยตรง ยกเว้นโครงโปรเจกต์เริ่มต้น
- ห้ามใช้ `git push --force` ใน Team repository
- `git pull` ทุกครั้งก่อนเริ่มทำงาน
- Commit message ต้องบอกว่าทำอะไร เช่น `Add failing test for FizzBuzz (RED)`, `Implement FizzBuzz to pass test (GREEN)`
- ไม่ Commit ไฟล์ที่ IDE หรือ Compiler สร้างขึ้นเอง (เช่น `*.class`, `.idea/`, `bin/`) โดยกำหนดใน `.gitignore`

## ภาพประกอบ: ลำดับการทำงานและการ Merge

```mermaid
gitGraph
   commit id: "Initial commit"
   commit id: "Add README"
   commit id: "Created TeamWorkflow.md"
   commit id: "Add FizzBuzz skeleton"
   branch Member1_1234
   checkout main
   branch Member2_5678
   checkout main
   branch Member3_9012
   checkout Member1_1234
   commit id: "FizzBuzz RED"
   commit id: "FizzBuzz GREEN"
   checkout main
   merge Member1_1234
   checkout Member2_5678
   commit id: "Fizz RED"
   commit id: "Fizz GREEN"
   merge main
   checkout main
   merge Member2_5678
   checkout Member3_9012
   commit id: "Buzz RED"
   commit id: "Buzz GREEN"
   merge main
   checkout main
   merge Member3_9012
```
