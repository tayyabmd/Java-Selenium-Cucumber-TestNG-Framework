# Weather Shopper — Java + Selenium + Cucumber + TestNG

End-to-end BDD automation of the [Weather Shopper](https://weathershopper.pythonanywhere.com/) test app using **Java**, **Selenium**, **Cucumber** (Gherkin) and **TestNG**, with the Page Object Model and ExtentReports.

## Flow automated
1. Read temperature; buy moisturizers (<19 °C) or sunscreens (>34 °C).
2. Add cheapest *Aloe* + *Almond* (or *SPF-50* + *SPF-30*).
3. Cart → Stripe iframe checkout → pay with public test card.
4. Assert `PAYMENT SUCCESS`.

> Card `4242 4242 4242 4242` is Stripe's public test card — not a real card.

## Setup & run
```bash
mvn test           # report at target/extent-report/index.html
```

## Stack
Java 17 · Maven · Selenium 4 · Cucumber 7 · TestNG · POM · WebDriverManager · ExtentReports · GitHub Actions CI.
<img width="1157" height="479" alt="image" src="https://github.com/user-attachments/assets/7aacfd2c-b6e8-4ff6-a6c4-607a40869505" />
