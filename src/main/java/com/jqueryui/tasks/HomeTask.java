package com.jqueryui.tasks;

import com.jqueryui.userInterface.DatepickerUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class HomeTask implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DatepickerUI.IFRAME_DEMO, isVisible()).forNoMoreThan(4).seconds(),
                Switch.toFrame(DatepickerUI.IFRAME_DEMO.resolveFor(actor)),
                Click.on(DatepickerUI.TXT_DATE_INPUT)
        );
    }

    public static Performable on() {
        return instrumented(HomeTask.class);
    }
}
