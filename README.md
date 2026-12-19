# Лаб 15: Git workflow, PR review, CI

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

- **Овог нэр:** Эрдэнэбаяр Номинзул
- **Оюутны код:** B242270082
- **GitHub:** Zulaa112201
- **Хэлбэр:** ганцаараа (Хэсэг 3-ын нөөц хувилбар: өөрийн review ба AI review)

Орчин (`results/versions.txt`):

```text
openjdk version "17.0.13" 2024-10-15
OpenJDK Runtime Environment Temurin-17.0.13+11 (build 17.0.13+11)
OpenJDK 64-Bit Server VM Temurin-17.0.13+11 (build 17.0.13+11, mixed mode, sharing)
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: C:\Users\Dell\OneDrive\MyJavaProject\apache-maven-3.9.9
Java version: 17.0.13, vendor: Eclipse Adoptium, runtime: C:\Program Files\Eclipse Adoptium\jdk-17.0.13.11-hotspot
Default locale: en_US, platform encoding: Cp1252
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## Төсөл

Бүхэл тоон тооны машин (`add`, `subtract`, `multiply`, `divide`, `percentOf`) ба гурван хаалгатай CI. Локал дээр `mvn verify` командаар ажиллуулна.

| Хаалга | Maven үе шат | Унах нөхцөл |
|---|---|---|
| 1. Checkstyle | `validate` | `checkstyle.xml`-ийн зөрчил гарвал |
| 2. Surefire | `test` | нэг ч тест унавал |
| 3. JaCoCo | `verify` | мөрийн хамралт 80%-иас доош бол |

## Хэсэг 1: main branch-ийн хамгаалалт

Ruleset-ийн тохиргоо (Target: `main`, Enforcement: Active):

- Require a pull request before merging, Required approvals: 0 (ганцаараа хийсэн, GitHub авторт өөрийн PR-ыг approve хийлгэдэггүй)
- Require status checks to pass: `build`
- Require branches to be up to date before merging
- Block force pushes
- Bypass list: хоосон

`main` руу шууд push хийхэд GitHub татгалзсан (`results/direct-push-rejected.txt`):

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
error: failed to push some refs to 'https://github.com/Zulaa112201/F.CSA313.Lab015'
```

## Хэсэг 2-3: PR #1, multiply ба divide

Линк: https://github.com/Zulaa112201/F.CSA313.Lab015/pull/1

`multiply`-д 4, `divide`-д 5 тест нэмж, review-ийн дараа `divide`-д дахин 3 тест нэмсэн. Хязгаарын утгууд нь 0, сөрөг тоо, `b = 1`, `b = -1`, таслагдах хуваалт `-7 / 2 = -3`, 0-д хуваахад гарах `IllegalArgumentException`. Локал гаралт `results/mvn-verify-pr1.txt` (review-ээс өмнө), `results/mvn-verify-pr1-fix.txt` (дараа) файлуудад бий.

Review-ийн олдворууд:

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| `divideTruncatesTowardZero`: таслалтыг зөвхөн `-7 / 2` дээр шалгасан, хуваагч сөрөг ба хоёул сөрөг тохиолдол алга | 2. Тестүүд | **Зассан:** `divideNegativeDivisor` (`7 / -2 = -3`), `divideBothNegative` (`-7 / -2 = 3`) тест нэмсэн |
| `divideByZeroThrows`: зөвхөн exception-ий төрлийг шалгаж байна, мессеж буруу болсон ч ногоон үлдэнэ | 2. Тестүүд | **Зассан:** `getMessage()`-ийг `assertEquals`-оор шалгадаг болгосон |

AI review-ийн олдворууд (`review-ai.md`) ба миний шийдвэр:

| № | Олдвор | Checklist-ийн чиглэл | Шийдвэр |
|---|---|---|---|
| 1 | `divide(Integer.MIN_VALUE, -1)` халина | 1. Зөв байдал | **Зассан:** Javadoc-д бичиж, `divideMinValueByMinusOne` тест нэмсэн |
| 2 | `multiply` том тоонд халина | 1. Зөв байдал | **Няцаасан:** `add`, `subtract` мөн адил Java-ийн `int`-ийн ердийн зан төлөвтэй, зөвхөн `multiply`-г өөрчилбөл класс жигд бус болно |
| 3 | Exception-ий мессежийг шалгаагүй | 2. Тестүүд | **Зассан:** дээрх 2-р inline олдвортой ижил |
| 4 | `7 / -2`, `-7 / -2` тестгүй | 2. Тестүүд | **Зассан:** дээрх 1-р inline олдвортой ижил |
| 5 | Нэг тестэд хоёр assert байгаа | 3. Уншигдах байдал | **Няцаасан:** хоёулаа хуваагчийн нэг хязгаарыг шалгадаг, JUnit унасан мөрийг заадаг |

## Хэсэг 4: PR #2, зориудын улаан CI

Линк: https://github.com/Zulaa112201/F.CSA313.Lab015/pull/2

**1-р commit, Checkstyle улаан** (`results/pr2-1-checkstyle.txt`), нийт 6 зөрчил:

| Calculator.java-гийн код | Дүрэм | Зөрчил |
|---|---|---|
| `Percent_Of` | MethodName | нэр camelCase биш |
| `if (b == 0) return 0;` | NeedBraces | `{}` хаалтгүй |
| `a*100.0` | WhitespaceAround | `*`-ийн өмнө, ард зайгүй (2 зөрчил) |
| `100.0/b` | WhitespaceAround | `/`-ийн өмнө, ард зайгүй (2 зөрчил) |

```text
You have 6 Checkstyle violations
```

**2-р commit, JaCoCo улаан** (`results/pr2-2-coverage.txt`). Хэв маягийг зассан ч `percentOf`-ийн 3 мөр тестгүй тул 10 мөрийн 7 нь л хамрагдсан:

```text
lines covered ratio is 0.70, but expected minimum is 0.80
```

**3-р commit, ногоон** (`results/pr2-3-green.txt`). `percentOf`-д `b == 0` салааг оролцуулан 3 тест нэмсэн:

```text
All coverage checks have been met
BUILD SUCCESS
```

**Эхний логт JaCoCo яагаад гараагүй вэ?** Maven lifecycle-ийн үе шатууд `validate → compile → test → package → verify` дарааллаар ажиллаж, аль нэг нь унавал дараагийнх нь эхлэхгүй. Checkstyle `validate`-д холбогдсон тул зөрчил илрэхэд build тэр дороо зогссон. Иймээс код хөрвүүлэгдээгүй, тест ажиллаагүй, `verify` үе шатны JaCoCo шалгалтад хүрээгүй.

## Дүгнэлт

CI нь `percentOf`-ийн 6 хэв маягийн зөрчил болон 70% болж буурсан хамралтыг автоматаар илрүүлж, засах хүртэл merge хийлгээгүй. Хүн ийм жижиг зүйлийг уншиж байхдаа амархан алгасдаг. Харин PR #1 гурван хаалгыг бүгдийг давсан байхад review нь хуваагч сөрөг үеийн тест дутуу, exception-ий мессеж шалгагдаагүйг олсон. AI review нэмээд `divide(Integer.MIN_VALUE, -1)` халихыг заасан. Хамралт нь мөр ажилласныг л хэмждэг, ямар утга шалгаагүйг хэлдэггүй тул CI эдгээрийг мэдэх боломжгүй байсан. «Жижиг PR, түргэн эргэлт» зарчим батлагдсан: PR #1-ийн кодын өөрчлөлт 100 орчим мөр байсан тул review-ийн олдворыг нэг commit-оор засаж, CI нэг минут хүрэхгүй хугацаанд дахин ногоон болсон. Гэхдээ курсын төслүүддээ энэ процессыг бүтнээр нь хэрэглэхгүй, учир нь ганцаараа ажиллахад өөрийн PR-аа өөрөө шалгадаг тул review-ийн гол давуу тал болох өөр хүний нүд байхгүй.
