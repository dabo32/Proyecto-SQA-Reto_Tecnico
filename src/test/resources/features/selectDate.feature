Feature: Selection of dates in JQueryUI Datepicker
  As a user of the JQueryUI page
  I want to select different dates from the calendar
  To verify that the input field displays the correct format

  Scenario Outline: Successful selection of multiple dates
    Given the user opens the JQueryUI Datepicker page
    When the user selects the date: "<Day>", "<Month>", "<Year>"
    Then the input field should display the formatted date for "<Day>", "<Month>", "<Year>"

    Examples:
      | Cases | Day | Month  | Year |
      | CP01  | 22  | June   | 2025 |
      | CP02  | 15  | August | 2026 |