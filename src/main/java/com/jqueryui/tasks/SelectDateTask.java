package com.jqueryui.tasks;

import com.jqueryui.userInterface.DatepickerUI;
import com.jqueryui.utils.DatepickerException;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SelectDateTask implements Task {
    private final String day;
    private final String month;
    private final String year;

    public SelectDateTask(String day, String month, String year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public static SelectDateTask withData(String day, String month, String year) {
        return instrumented(SelectDateTask.class, day, month, year);
    }

    @Override
    @Step("{0} selects the date: #month #day, #year")
    public <T extends Actor> void performAs(T actor) {
        if (!DatepickerUI.TXT_DATE_INPUT.resolveFor(actor).isCurrentlyVisible()) {
            throw new DatepickerException(DatepickerException.DATE_INPUT_NOT_FOUND, null);
        }

        int targetYear = Integer.parseInt(this.year);
        String yearTextUI = DatepickerUI.LBL_CURRENT_YEAR.resolveFor(actor).getText().trim();
        int currentYearUI = Integer.parseInt(yearTextUI);

        Target navButton = (targetYear < currentYearUI) ?
                DatepickerUI.BTN_PREV_MONTH : DatepickerUI.BTN_NEXT_MONTH;

        while (!isTargetReached(actor)) {
            actor.attemptsTo(
                    Click.on(navButton)
            );
        }

        actor.attemptsTo(
                Click.on(DatepickerUI.BTN_DAY_CALENDAR.of(day))
        );
    }

    private boolean isTargetReached(Actor actor) {
        String uiMonth = DatepickerUI.LBL_CURRENT_MONTH.resolveFor(actor).getText().trim();
        String uiYear = DatepickerUI.LBL_CURRENT_YEAR.resolveFor(actor).getText().trim();
        return uiMonth.equalsIgnoreCase(this.month) && uiYear.equals(this.year);
    }
}