# AI review: PR #1 (multiply, divide)

Хэрэгсэл: Claude. Оролт: PR #1-ийн diff (`Calculator.java`, `CalculatorTest.java`) ба `review-checklist.md`.
Энэ файлд зөвхөн AI-ийн гаралт байгаа. Олдвор бүрийг хүлээн зөвшөөрсөн эсвэл няцаасан шийдвэр PR-ын сэтгэгдэлд бий.

| № | Байршил | Чиглэл | Олдвор | Ноцтой байдал |
|---|---|---|---|---|
| 1 | `Calculator.java`, `divide`: `return a / b;` | 1. Зөв байдал | `divide(Integer.MIN_VALUE, -1)` нь `int`-д багтахгүй тул exception шидэлгүй `Integer.MIN_VALUE` буцаана. Үүнийг Javadoc-д дурдаагүй, тест ч алга. | Дунд |
| 2 | `Calculator.java`, `multiply`: `return a * b;` | 1. Зөв байдал | Том тоонуудад, ж: `multiply(50000, 50000)`, чимээгүй халилт (overflow) гарч сөрөг тоо буцаана. `Math.multiplyExact` ашиглах уу, эсвэл энэ зан төлөвийг баримтжуулах уу? `add`, `subtract` мөн адил. | Дунд |
| 3 | `CalculatorTest.java`, `divideByZeroThrows` | 2. Тестүүд | Зөвхөн exception-ий төрлийг шалгаж байна. Мессежийг өөрчилсөн ч тест ногоон үлдэнэ. | Бага |
| 4 | `CalculatorTest.java`, `divideTruncatesTowardZero` | 2. Тестүүд | Таслалтыг зөвхөн `-7 / 2` дээр шалгасан. `7 / -2` ба `-7 / -2` тохиолдол алга. | Бага |
| 5 | `CalculatorTest.java`, `divideByOneAndMinusOne` | 3. Уншигдах байдал | Нэг тестэд хоёр assert байгаа тул эхнийх нь унавал хоёр дахь нь ажиллахгүй. Хоёр тест болгож салгаж болно. | Бага |

4\. Аюулгүй байдал, 5. Дизайн, 6. Процесс чиглэлээр олдвор гараагүй.
