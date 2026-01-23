package com.jqueryui.userInterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerUI {

    public static final Target IFRAME_DEMO = Target.the("demo frame context")
            .located(By.className("demo-frame"));

    public static final Target TXT_DATE_INPUT = Target.the("date input field")
            .located(By.id("datepicker"));

    public static final Target BTN_PREV_MONTH = Target.the("previous month button")
            .located(By.xpath("//a[@title='Prev']"));

    public static final Target BTN_NEXT_MONTH = Target.the("next month button")
            .located(By.xpath("//a[@title='Next']"));

    public static final Target LBL_CURRENT_MONTH = Target.the("current month display")
            .located(By.className("ui-datepicker-month"));

    public static final Target LBL_CURRENT_YEAR = Target.the("current year display")
            .located(By.className("ui-datepicker-year"));

    public static final Target BTN_DAY_CALENDAR = Target.the("day {0} of the month")
            .locatedBy("//a[@class='ui-state-default' and text()='{0}']");
}