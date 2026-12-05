/*
 * Project Name: Address Book Application
 * Use Case: Section 2 - UC1
 * Description:
 * Tests both directions of AddressBookMapper: DTO to Model and
 * Model to DTO.
 *
 * Name: Dheeraj Buchha
 * Date: 05/12/2026
 */

package com.addressbook.mapper;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddressBookMapperTest {

    @Test
    void testToModel() {

        AddressBookDTO dto = new AddressBookDTO(
                "Dheeraj",
                "Buchha",
                "9876543210"
        );

        AddressBook model = AddressBookMapper.toModel(dto, 5);

        assertEquals(5, model.getId());
        assertEquals("Dheeraj", model.getFirstName());
        assertEquals("Buchha", model.getLastName());
        assertEquals("9876543210", model.getPhoneNumber());
    }

    @Test
    void testToDTO() {

        AddressBook model = new AddressBook(
                9,
                "Rahul",
                "Sharma",
                "9876500000"
        );

        AddressBookDTO dto = AddressBookMapper.toDTO(model);

        assertEquals("Rahul", dto.getFirstName());
        assertEquals("Sharma", dto.getLastName());
        assertEquals("9876500000", dto.getPhoneNumber());
    }

    @Test
    void testRoundTripPreservesData() {

        AddressBookDTO original = new AddressBookDTO(
                "Amit",
                "Verma",
                "9000000000"
        );

        AddressBookDTO mapped = AddressBookMapper.toDTO(
                AddressBookMapper.toModel(original, 3)
        );

        assertEquals(original.getFirstName(), mapped.getFirstName());
        assertEquals(original.getLastName(), mapped.getLastName());
        assertEquals(original.getPhoneNumber(), mapped.getPhoneNumber());
    }
}