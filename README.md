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

