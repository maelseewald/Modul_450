package ch.tbz.m450.service;

import ch.tbz.m450.repository.Address;
import ch.tbz.m450.repository.AddressRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class AddressServiceTest {

    private AddressRepository repositoryMock;
    private AddressService service;

    @BeforeEach
    void setUp() {
        repositoryMock = mock(AddressRepository.class);
        service = new AddressService(repositoryMock);
    }

    @Test
    void save_gibtGespeicherteAdresseZurueck() {
        Address address = new Address(1, "Max", "Meier", "079", null);
        when(repositoryMock.save(address)).thenReturn(address);

        Address result = service.save(address);

        assertEquals(address, result);
        verify(repositoryMock).save(address);
    }

    @Test
    void getAll_liefertSortierteListe() {
        when(repositoryMock.findAll()).thenReturn(List.of(
                new Address(1, "Max", "Zimmermann", null, null),
                new Address(2, "Anna", "Meier", null, null)));

        List<Address> result = service.getAll();

        assertEquals("Meier", result.get(0).getLastname());
        assertEquals("Zimmermann", result.get(1).getLastname());
    }

    @Test
    void getAddress_gefunden() {
        Address address = new Address(1, "Max", "Meier", null, null);
        when(repositoryMock.findById(1)).thenReturn(Optional.of(address));

        assertEquals(address, service.getAddress(1).get());
    }

    @Test
    void getAddress_nichtGefunden() {
        when(repositoryMock.findById(99)).thenReturn(Optional.empty());

        assertTrue(service.getAddress(99).isEmpty());
    }
}
