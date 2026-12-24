package nl.realworks.hellojdk17.util;

import nl.realworks.hellojdk17.dto.request.CreateCustomerAddressRequest;
import nl.realworks.hellojdk17.model.CityRegion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddressUtilTest {

    @ParameterizedTest
    @CsvSource({
            "Amsterdam,NOORD_HOLLAND", "DEN HELDER,NOORD_HOLLAND", "Rotterdam,ZUID_HOLLAND", "roterdam,ZUID_HOLLAND",
            "Leiden,ZUID_HOLLAND", "utrecht,UTRECHT", "Nijmegen,GELDERLAND", "Groningen,OTHER"
    })
    void mapsCitiesToRegionsIgnoringCase(String city, CityRegion region) {
        assertEquals(region, AddressUtil.yieldCityRegion(city));
    }

    @Test
    void treatsMissingCityAsOther() {
        assertEquals(CityRegion.OTHER, AddressUtil.yieldCityRegion(null));
        assertEquals(CityRegion.OTHER, AddressUtil.yieldCityRegion(""));
    }

    @Test
    void addressTextContainsTheRegion() {
        String text = AddressUtil.generateAddressText(
                new CreateCustomerAddressRequest("Rotterdam", "3000 AA", "Coolsingel", 1, "A", "Netherlands"));
        assertEquals("Customer address\nCoolsingel 1-A\n3000 AA\nRotterdam, ZUID_HOLLAND\nNetherlands\n", text);
    }
}
