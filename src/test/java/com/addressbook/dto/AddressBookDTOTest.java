/*
 * Project Name: Address Book Application
 * Use Case: Section 2 - UC3
 * Description:
 * Tests the AddressBookDTO transfer object, including both constructors
 * and every getter/setter used by the API layer.
 *
 * Name: Dheeraj Buchha
 * Date: 13/11/2026
 */

package com.addressbook.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddressBookDTOTest {

    /*
     * The default constructor must create an object whose fields are
     * populated later through setters.
     */
    @Test
    void testDefaultConstructorAndSetters() {

        AddressBookDTO dto = new AddressBookDTO();

        dto.setId(7);
        dto.setFirstName("Dheeraj");
        dto.setLastName("Buchha");
        dto.setPhoneNumber("9876543210");

        assertEquals(7, dto.getId());
        assertEquals("Dheeraj", dto.getFirstName());
        assertEquals("Buchha", dto.getLastName());
        assertEquals("9876543210", dto.getPhoneNumber());
    }

    /*
     * The parameterized constructor must copy all contact details and
     * leave the id at its default value until the service assigns one.
     */
    @Test
    void testParameterizedConstructor() {

        AddressBookDTO dto = new AddressBookDTO(
                "Dheeraj",
                "Buchha",
                "9876543210"
        );

        assertEquals(0, dto.getId());
        assertEquals("Dheeraj", dto.getFirstName());
        assertEquals("Buchha", dto.getLastName());
        assertEquals("9876543210", dto.getPhoneNumber());
    }
}
