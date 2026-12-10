package ch.tbz.m450.controller;

import ch.tbz.m450.repository.Address;
import ch.tbz.m450.service.AddressService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AddressControllerTest {

    private AddressService serviceMock;
    private AddressController controller;
    private Address address;

    @BeforeEach
    void setUp() {
        serviceMock = mock(AddressService.class);
        controller = new AddressController(serviceMock);
        address = new Address(1, "Max", "Meier", "079", null);
    }

    @Test
    void createAddress_gibt201() {
        when(serviceMock.save(address)).thenReturn(address);

        ResponseEntity<Address> response = controller.createAddress(address);

        assertEquals(201, response.getStatusCode().value());
        assertEquals(address, response.getBody());
    }

    @Test
    void getAddresses_gibt200MitListe() {
        when(serviceMock.getAll()).thenReturn(List.of(address));

        ResponseEntity<List<Address>> response = controller.getAddresses();

        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void getAddress_gefunden_gibt200() {
        when(serviceMock.getAddress(1)).thenReturn(Optional.of(address));

        assertEquals(200, controller.getAddress(1).getStatusCode().value());
    }

    @Test
    void getAddress_nichtGefunden_gibt404() {
        when(serviceMock.getAddress(99)).thenReturn(Optional.empty());

        assertEquals(404, controller.getAddress(99).getStatusCode().value());
    }
}
