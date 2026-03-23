package petstore.api.serenity.automation.tasks;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.serenitybdd.screenplay.rest.interactions.Put;
import petstore.api.serenity.automation.models.PetModel;

import static petstore.api.serenity.automation.utils.constants.Urls.URL_CREATE_PET;

public class UpdatePet implements Task {

    private PetModel dataPet;

    public UpdatePet(PetModel dataPet){
        this.dataPet=dataPet;
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        SerenityRest.reset();
        String body = dataPet.toJsonString(dataPet);
        actor.attemptsTo(
                Put.to(String.format(URL_CREATE_PET)).with(
                        resource -> resource
                                .header("Content-Type", "application/json")
                                .body(body)
                                .relaxedHTTPSValidation()
                )
        );
    }
    public static UpdatePet go(PetModel dataPet){
        return Tasks.instrumented(UpdatePet.class, dataPet);
    }

}
