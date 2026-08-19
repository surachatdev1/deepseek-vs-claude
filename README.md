# DeepSeek vs Claude — Coding Benchmark

Repository สำหรับทดสอบ Software Engineering Performance ของ Claude และ DeepSeek จาก baseline เดียวกัน

## Benchmark #1: Concurrent PI Submit

โจทย์วัด root-cause analysis, idempotency, concurrency control, code quality, test quality และ minimal-change discipline

อ่านรายละเอียดใน `TASK.md` แล้วแก้จาก baseline เดียวกัน

### Branch policy
- `main` — baseline ห้ามแก้
- `claude-solution` — ให้ Claude ทำโจทย์
- `deepseek-solution` — ให้ DeepSeek ทำโจทย์

หลังทั้งสองทำเสร็จ จะเปรียบเทียบ diff, public tests และ hidden evaluator แยกต่างหาก
