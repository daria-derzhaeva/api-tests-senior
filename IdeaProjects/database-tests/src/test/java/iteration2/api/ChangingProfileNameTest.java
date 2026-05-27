package iteration2.api;

import generators.RandomData;
import models.UpdateProfileNameResponse;
import models.comparison.ModelAssertions;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import requests.steps.AdminSteps;
import requests.steps.UserSteps;
import specs.ResponseSpecs;

public class ChangingProfileNameTest extends BaseTest {

    private final AdminSteps adminSteps = new AdminSteps();

    @Test
    public void userCanChangeProfileNameToValidName() {
        String userToken = adminSteps.createUserAndGetToken();
        UserSteps userSteps = new UserSteps(userToken);

        String expectedName = RandomData.getValidName();

        UpdateProfileNameResponse response = userSteps.updateProfileName(expectedName);

        String actualName = userSteps.getProfileName();

        ModelAssertions.assertFieldEquals(
                softly,
                response.getMessage(),
                ResponseSpecs.PROFILE_UPDATED_API_MESSAGE
        );
        ModelAssertions.assertFieldEquals(softly, response.getCustomer().getName(), expectedName);
        ModelAssertions.assertFieldEquals(softly, actualName, expectedName);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",
            "Darya",
            "Darya Darya Darya",
            "Darya D1",
            "Darya $arya",
            "DaryaDarya"
    })
    public void userCannotChangeProfileNameToInvalidName(String invalidName) {
        String userToken = adminSteps.createUserAndGetToken();
        UserSteps userSteps = new UserSteps(userToken);

        String nameBeforeUpdate = userSteps.getProfileName();

        userSteps.updateProfileNameWithBadRequest(invalidName)
                .body(Matchers.equalTo(ResponseSpecs.INVALID_PROFILE_NAME_API_MESSAGE));

        String nameAfterUpdate = userSteps.getProfileName();

        ModelAssertions.assertFieldEquals(softly, nameAfterUpdate, nameBeforeUpdate);
    }
}