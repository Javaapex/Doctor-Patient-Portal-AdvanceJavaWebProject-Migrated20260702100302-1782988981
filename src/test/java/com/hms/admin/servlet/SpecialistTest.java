package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInstance;

    @BeforeEach
    public void setup() {
        specialistInstance = new Specialist();
    }

    @Test
    public void testDefaultConstructor() {
        Specialist defaultSpecialist = new Specialist();
        assertThat(defaultSpecialist.getId()).isEqualTo(0);
        assertThat(defaultSpecialist.getSpecialistName()).isNull();
    }

    @Test
    public void testParameterizedConstructor() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertThat(specialist.getId()).isEqualTo(1);
        assertThat(specialist.getSpecialistName()).isEqualTo("John Doe");
    }

    @Test
    public void testGetId() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertThat(specialist.getId()).isEqualTo(1);
    }

    @Test
    public void testSetId() {
        Specialist specialist = new Specialist(1, "John Doe");
        specialist.setId(2);
        assertThat(specialist.getId()).isEqualTo(2);
    }

    @Test
    public void testGetSpecialistName() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertThat(specialist.getSpecialistName()).isEqualTo("John Doe");
    }

    @Test
    public void testSetSpecialistName() {
        Specialist specialist = new Specialist(1, "John Doe");
        specialist.setSpecialistName("Jane Doe");
        assertThat(specialist.getSpecialistName()).isEqualTo("Jane Doe");
    }

    @Test
    public void testSetIdNull() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertThrows(NullPointerException.class, () -> specialist.setId(null));
    }

    @Test
    public void testSetSpecialistNameNull() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertThrows(NullPointerException.class, () -> specialist.setSpecialistName(null));
    }
}