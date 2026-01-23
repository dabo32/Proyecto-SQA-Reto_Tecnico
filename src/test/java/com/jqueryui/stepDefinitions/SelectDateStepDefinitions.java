package com.jqueryui.stepDefinitions;

import com.jqueryui.questions.TheDateFormat;
import com.jqueryui.tasks.HomeTask;
import com.jqueryui.tasks.SelectDateTask;
import com.jqueryui.utils.DatepickerException;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.core.IsEqual.equalTo;

public class SelectDateStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user opens the JQueryUI Datepicker page")
    public void theUserOpensTheJQueryUIDatepickerPage() {
        theActorCalled("User").wasAbleTo(
                Open.url("https://jqueryui.com/datepicker/"),
                HomeTask.on()
        );
    }

    @When("the user selects the date: {string}, {string}, {string}")
    public void theUserSelectsTheDate(String day, String month, String year) {
        theActorInTheSpotlight().attemptsTo(
                SelectDateTask.withData(day, month, year)
        );
    }

    @Then("the input field should display the formatted date for {string}, {string}, {string}")
    public void theInputFieldShouldDisplayTheFormattedDate(String day, String month, String year) {
        //Automatic generation of MM/DD/YYYY
        int monthValue = java.time.Month.valueOf(month.toUpperCase()).getValue();
        String expectedDate = String.format("%02d/%02d/%s", monthValue, Integer.parseInt(day), year);

        theActorInTheSpotlight().should(
                seeThat("The UI date format", TheDateFormat.value(), equalTo(expectedDate))
                        .orComplainWith(DatepickerException.class, DatepickerException.DATE_FORMAT_MISMATCH)
        );
    }
}