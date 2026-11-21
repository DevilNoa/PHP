# Printing House Project

A Java/Maven application for managing a printing house. The project is based on
the CITB408, Variant 2 assignment.

## Running the Project

JDK 20 and Apache Maven are required.

```powershell
mvn test
mvn exec:java "-Dexec.mainClass=org.example.Main"
```

The application reads its configuration from `import/input.json`, prints the
configured editions, and creates a JSON report in `Reports/`.

## Input Configuration

`import/input.json` contains printing machines, paper definitions, and editions.

- Supported paper sizes are `A1`, `A2`, `A3`, `A4`, and `A5`.
- `basePriceA5` is the price of one A5 paper sheet.
- `sizeIncreasePercentage` is the percentage price increase for each step to a
  larger format: A5 -> A4 -> A3 -> A2 -> A1.
- Every edition has a circulation (`copies`), price per copy (`pricePerCopy`),
  discount threshold, and discount percentage.

Example paper size in JSON:

```json
"size": "A3"
```

## Functional requirements of the application

- [x] Create the different types of editions
  - [x] Books, posters, and newspapers
  - [x] Title, page count, and paper size for every edition
  - [x] Use readable paper sizes: `A1`, `A2`, `A3`, `A4`, and `A5`

- [x] Create paper types and calculate paper prices
  - [x] Support plain, glossy, and newspaper paper
  - [x] Store a base price for an A5 sheet
  - [x] Increase the price for each larger paper size
  - [x] Configure paper prices through `input.json`
  - [ ] Create a dedicated `PrintingHouse` class to keep separate price settings per printing house

- [ ] Create employees, press operators, and managers
  - [x] Create `Employee`, `PressOperator`, and `Manager` classes
  - [x] Calculate base salary for press operators
  - [x] Calculate a manager bonus when revenue exceeds a threshold
  - [ ] Read employees and their settings from `input.json`
  - [ ] Include salary expenses in the final cost and profit calculation

- [x] Create and use printing machines
  - [x] Configure machine capacity, printing speed, and colour/black-and-white mode
  - [x] Load paper with validation for invalid quantities and capacity overflow
  - [x] Print the complete circulation of an edition
  - [x] Reject colour editions on black-and-white machines with `PrintingException`
  - [x] Track printed editions, copies, used sheets, and total printed pages
  - [x] Calculate estimated printing time from pages, copies, and pages per minute

- [x] Calculate edition revenue and paper expenses
  - [x] Calculate paper expenses using paper price, size, pages, double-sided sheets, and circulation
  - [x] Calculate revenue as circulation x price per copy
  - [x] Apply a customer discount only above the configured circulation threshold

- [ ] Create complete cost and revenue reports
  - [x] Generate a JSON report containing edition costs, revenue, and total profit
  - [x] Generate a text file with basic per-machine printing information
  - [ ] Create one complete text report with printed editions, paper expenses, salary expenses, revenue, and profit
  - [ ] Read previously generated report data from a file

- [ ] Serialize and deserialize employee data
  - [ ] Save employee data to a file
  - [ ] Restore employee data from a file

- [ ] Complete exception handling and testing
  - [x] Handle invalid paper loading and invalid machine type with `PrintingException`
  - [x] Validate paper sizes and core configuration values
  - [x] Add JUnit tests for paper prices, costs, discounts, file input, and printing machines
  - [ ] Add tests for employees, reports, serialization, and invalid input files

## Next Tasks

1. Add employees to `input.json` and `PrintingJobConfiguration`.
2. Calculate all salaries and include them in total expenses and profit.
3. Implement employee serialization and deserialization.
4. Create one text report containing printed editions, revenue, and all expenses.
5. Read generated report data from a file.
6. Add tests for employees, reports, serialization, and invalid input.

## Tests

The current test suite contains 9 JUnit tests. Latest result:

```text
Tests run: 9, Failures: 0, Errors: 0
BUILD SUCCESS
```

## Author

- [@DevilNoa](https://github.com/DevilNoa)
