package com.jqueryui.questions;

import com.jqueryui.userInterface.DatepickerUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.annotations.Subject;

@Subject("the date format in the input field")
public class TheDateFormat implements Question<String> {

    public static TheDateFormat value() {
        return new TheDateFormat();
    }

    @Override
    public String answeredBy(Actor actor) {
        //Return value -> JQuery save the date
        return DatepickerUI.TXT_DATE_INPUT.resolveFor(actor).getValue();
    }
}