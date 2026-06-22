# StreamsCollectorsOptionalMastery

A Java 17 practice project for mastering Streams, Collectors, Comparator, Optional, Functional Interfaces, Method References, and Stream Pipelines at OCP and interview level.

## Learning Objectives

- Build fluency with stream creation, intermediate operations, and terminal operations.
- Practice primitive streams with mapToInt, mapToDouble, boxed, sum, average, min, max, and reduce.
- Learn Comparator composition, custom comparators, thenComparing, and reverse ordering pitfalls.
- Master Collectors including toList, toSet, toMap, groupingBy, partitioningBy, counting, averaging, summing, summarizingInt, mapping, filtering, flatMapping, collectingAndThen, joining, and teeing.
- Handle Optional with map, flatMap, filter, orElse, orElseGet, orElseThrow, and nested Optional chains.
- Prepare for interview tasks such as frequency maps, duplicate detection, top N salaries, highest paid employee per department, grouping reports, and flattening nested data.
- Prepare for OCP-style questions involving output prediction, compilation behavior, stream reuse, infinite streams, Optional pitfalls, and Comparator pitfalls.

## Project Structure

- src/main/java/com/streamscollectorsoptional/mastery/domain: immutable Java records and enums for realistic domain models.
- src/main/java/com/streamscollectorsoptional/mastery/data/DataFactory.java: rich reusable test data for all exercises.
- src/main/java/com/streamscollectorsoptional/mastery/tasks/Task01.java through Task50.java: independent unsolved exercises.

## Rules

- Do not use loops unless a task explicitly asks for loop-vs-stream comparison.
- Solve each task using Java Streams, Collectors, Comparator, Optional, functional interfaces, and method references.
- Keep task methods small and focused.
- Prefer immutable result collections where the task asks for final reports or read-only data.
- The task files intentionally contain no solutions. Each method throws UnsupportedOperationException until you solve it.

## Difficulty Progression

- BEGINNER, Tasks 01-10: filter, map, distinct, sorted, limit, skip, count, anyMatch, allMatch, noneMatch, findFirst, findAny.
- INTERMEDIATE, Tasks 11-25: flatMap, primitive streams, sum, average, min, max, reduce, boxed, method references, Comparator.comparing, thenComparing, reverseOrder.
- ADVANCED, Tasks 26-40: Collectors.toList, toSet, toMap, groupingBy, partitioningBy, counting, averaging, summing, summarizingInt, mapping, filtering, flatMapping, collectingAndThen, joining, teeing.
- EXPERT, Tasks 41-50: Optional chains, nested Optional handling, complex pipelines, multi-level grouping, aggregation reports, and OCP-style tricky questions.

## Task Order

| Task | Difficulty | Title | Main Topics |
| --- | --- | --- | --- |
| Task01 | BEGINNER | Filter high salary employees | filter |
| Task02 | BEGINNER | Map employees to display names | map, method reference practice |
| Task03 | BEGINNER / INTERVIEW | Remove duplicate cities while preserving order | map, distinct, remove duplicates preserving order |
| Task04 | BEGINNER / COMPARATOR | Sort employees by salary | sorted, Comparator.comparingDouble, sort by salary |
| Task05 | BEGINNER | Skip and limit a product catalog page | skip, limit |
| Task06 | BEGINNER | Count expensive orders | filter, count |
| Task07 | BEGINNER | Check whether any product is out of stock | anyMatch |
| Task08 | BEGINNER | Check whether all accounts are active | allMatch |
| Task09 | BEGINNER | Check that no employee is under a salary floor | noneMatch |
| Task10 | BEGINNER | Find first and find any employee | findFirst, findAny |
| Task11 | INTERMEDIATE / INTERVIEW / FLATMAP | Flatten nested word lists | flatMap, List<List<String>>, flatten nested collections |
| Task12 | INTERMEDIATE / FLATMAP | Flatten departments to employees | flatMap, Department -> Employees |
| Task13 | INTERMEDIATE / FLATMAP | Flatten customers to orders | flatMap, Customer -> Orders |
| Task14 | INTERMEDIATE / INTERVIEW / FLATMAP | Flatten authors to books | flatMap, Author -> Books |
| Task15 | INTERMEDIATE | Compute total employee age | mapToInt, sum, primitive streams |
| Task16 | INTERMEDIATE | Average product price | mapToDouble, average, primitive streams |
| Task17 | INTERMEDIATE | Reduce transaction amounts | reduce, primitive streams |
| Task18 | INTERMEDIATE / INTERVIEW | Top N salaries | boxed, primitive streams, top N salaries |
| Task19 | INTERMEDIATE | Book titles with method references | method references, sorted |
| Task20 | INTERMEDIATE / COMPARATOR | Sort employees by age | Comparator.comparingInt, sort by age |
| Task21 | INTERMEDIATE / COMPARATOR | Sort employees by multiple fields | Comparator.comparing, thenComparing, sort by multiple fields |
| Task22 | INTERMEDIATE / COMPARATOR | Custom product comparator | custom comparator |
| Task23 | INTERMEDIATE / COMPARATOR | Reverse sort accounts by balance | reverseOrder, reverse sorting |
| Task24 | INTERMEDIATE | Find youngest and oldest employee | min, max, Comparator |
| Task25 | INTERMEDIATE / INTERVIEW | Find the longest string | reduce, Comparator, longest string |
| Task26 | ADVANCED | Collect active products to a list | Collectors.toList |
| Task27 | ADVANCED / INTERVIEW | Detect duplicate product categories | Collectors.toSet, duplicate detection |
| Task28 | ADVANCED / INTERVIEW | Convert product list to map | Collectors.toMap, Convert List to Map |
| Task29 | ADVANCED / INTERVIEW | Employees grouped by city | groupingBy, Employees grouped by city |
| Task30 | ADVANCED / INTERVIEW | Highest paid employee per department | groupingBy, maxBy, Highest paid employee per department |
| Task31 | ADVANCED | Partition high value orders | partitioningBy |
| Task32 | ADVANCED / INTERVIEW | Most common word frequency map | groupingBy, counting, Frequency map, Most common word |
| Task33 | ADVANCED / INTERVIEW | Average salary by department | averagingDouble, Average salary by department |
| Task34 | ADVANCED / INTERVIEW | Sum transaction amounts by type | summingDouble, aggregation |
| Task35 | ADVANCED | Summarize employee ages by department | summarizingInt |
| Task36 | ADVANCED | Map departments to employee names | mapping collector |
| Task37 | ADVANCED | Filter senior employees inside groups | filtering collector |
| Task38 | ADVANCED / INTERVIEW | Collect skills by department | flatMapping collector, skills aggregation |
| Task39 | ADVANCED | Join book titles per author | joining, collectingAndThen |
| Task40 | ADVANCED / INTERVIEW | Build a salary aggregation report with teeing | teeing, aggregation reports |
| Task41 | EXPERT / OCP / OPTIONAL | Optional map from user to address city | Optional, Optional.map, User -> Address |
| Task42 | EXPERT / OCP / OPTIONAL | Nested Optional order customer account | Optional.flatMap, Order -> Customer, Customer -> Account, nested Optional handling |
| Task43 | EXPERT / OCP / OPTIONAL | Filter Optional account and throw when inactive | Optional.filter, Optional.orElseThrow, Optional pitfalls |
| Task44 | EXPERT / OCP / OPTIONAL | Predict orElse versus orElseGet behavior | Optional.orElse, Optional.orElseGet, output prediction |
| Task45 | EXPERT / OCP / OPTIONAL | Compilation behavior of nested Optional map | Optional.map, Optional.flatMap, compilation behavior tested |
| Task46 | EXPERT / OCP | Stream reuse output prediction | Stream reuse issues, output prediction |
| Task47 | EXPERT / OCP | Infinite stream termination prediction | Infinite streams, limit, sorted, output prediction |
| Task48 | EXPERT / OCP / COMPARATOR | Comparator reversed pitfall | Comparator pitfalls, thenComparing, reverse sorting |
| Task49 | EXPERT / INTERVIEW | Multi-level customer order report | Complex stream pipelines, Multi-level grouping, Aggregation reports |
| Task50 | EXPERT / OCP | toMap duplicate key behavior prediction | OCP-style tricky questions, Collectors.toMap, output prediction, duplicate detection |

## Suggested Workflow

1. Open DataFactory first and understand the dataset.
2. Solve tasks in order without looking ahead for shortcuts.
3. For each task, write a small main method or unit test only after implementing solve or answer.
4. For OCP-style tasks, write your prediction before running any code.
5. After solving, refactor toward readable stream pipelines instead of clever one-liners.

## Build

From this project directory:

    mvn compile

If Maven is not installed, compile with any Java 17 compatible IDE by opening the pom.xml project.
