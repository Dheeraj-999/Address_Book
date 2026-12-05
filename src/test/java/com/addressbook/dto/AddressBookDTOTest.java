/*
 * Project Name: Address Book Application
 * Use Case: Section 2 - UC1
 * Description:
 * Tests the AddressBookDTO transfer object, including both constructors
 * and every getter/setter used by the API layer.
 *
 * Name: Dheeraj Buchha
 * Date: 05/12/2026
 */

package com.addressbook.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddressBookDTOTest {

    @Test
    void testDefaultConstructorAndSetters() {

        AddressBookDTO dto = new AddressBookDTO();

        dto.setFirstName("Dheeraj");
        dto.setLastName("Buchha");
        dto.setPhoneNumber("9876543210");

        assertEquals("Dheeraj", dto.getFirstName());
        assertEquals("Buchha", dto.getLastName());
        assertEquals("9876543210", dto.getPhoneNumber());
    }

    @Test
    void testParameterizedConstructor() {

        AddressBookDTO dto = new AddressBookDTO(
                "Dheeraj",
                "Buchha",
                "9876543210"
        );

        assertEquals("Dheeraj", dto.getFirstName());
        assertEquals("Buchha", dto.getLastName());
        assertEquals("9876543210", dto.getPhoneNumber());
    }
}