package petstore.api.serenity.automation.stepdefinitions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import petstore.api.serenity.automation.models.PetModel;
import petstore.api.serenity.automation.tasks.CreatePet;
import petstore.api.serenity.automation.tasks.GetPetById;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Task;
import petstore.api.serenity.automation.tasks.GetPetByStatus;
import petstore.api.serenity.automation.tasks.UpdatePet;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.core.Is.is;

public class PetStepDefinitions {

    @Given("I have created a pet with status {string}")
    public void iHaveCreatedAPetWithStatus(String petStatus){
        PetModel petModel = new PetModel();
        petModel.setDynamicVariable("petStatus",petStatus);
        theActorInTheSpotlight().attemptsTo(
                CreatePet.go(petModel)
        );
        theActorInTheSpotlight().remember("pet",SerenityRest.lastResponse().asString());
    }

    @Given("I have requested the pet with the id generated")
    public void iHaveRequestedThePetByIdGenerated(){
        PetModel petModel = new PetModel();
        String petString = theActorInTheSpotlight().recall("pet");
        JsonObject petJson = JsonParser.parseString(petString).getAsJsonObject();
        theActorInTheSpotlight().attemptsTo(
                Task.where("Update Pet Id", actor -> petModel.setDynamicVariable("petId",petJson.get("id").getAsString())),
                GetPetById.go(petModel)
        );
    }

    @Given("I have updated the pet name to {string} and the status to {string}")
    public void iHaveUpdatedThePetNameAndStatus(String petName, String petStatus){
        PetModel petModel = new PetModel();
        petModel.setDynamicVariable("petStatus",petStatus);
        petModel.setDynamicVariable("petName",petName);
        String petString = theActorInTheSpotlight().recall("pet");
        JsonObject petJson = JsonParser.parseString(petString).getAsJsonObject();
        theActorInTheSpotlight().attemptsTo(
                Task.where("Update Pet Id", actor -> petModel.setDynamicVariable("petId",petJson.get("id").getAsString())),
                UpdatePet.go(petModel)
        );
        theActorInTheSpotlight().remember("pet",SerenityRest.lastResponse().asString());
    }

    @When("I request the datails of a pets with status {string}")
    public void iRequestTheDetailsOfAPetsWithStatusSold(String petStatus){
        PetModel petModel = new PetModel();
        petModel.setDynamicVariable("petStatus",petStatus);
        theActorInTheSpotlight().attemptsTo(
                GetPetByStatus.go(petModel)
        );
        theActorInTheSpotlight().remember("pets",SerenityRest.lastResponse().asString());
    }

    @Then("I should see the details of the updated pet")
    public void iShouldSeeTheDetailsOfTheUpdatedPet(){

        String petsString = theActorInTheSpotlight().recall("pets");
        JsonArray petsArray = JsonParser.parseString(petsString).getAsJsonArray();
        JsonObject foundPetJson = null;

        String petString = theActorInTheSpotlight().recall("pet");
        JsonObject petJson = JsonParser.parseString(petString).getAsJsonObject();
        long petId = petJson.get("id").getAsLong();
        String petName = petJson.get("name").getAsString();
        String petStatus = petJson.get("status").getAsString();

        for (JsonElement element : petsArray){
            JsonObject currentPet = element.getAsJsonObject();
            if (currentPet.get("id").getAsLong() == petId){
                foundPetJson = currentPet;
                break;
            }
        }
        String id = foundPetJson.get("id").getAsString();
        String name = foundPetJson.get("name").getAsString();
        String status = foundPetJson.get("status").getAsString();
        theActorInTheSpotlight().should(
                seeThat("The pet name "+ name +" ", (actor) -> name, is(equalTo(petName))),
                seeThat("The pet status "+ status +" ", (actor) -> status, is(equalTo(petStatus)))
        );
    }
}
