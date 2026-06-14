/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.vet;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for the {@link VetDto} record.
 */
class VetDtoTests {

	@Test
	void fromVetWithNoSpecialties() {
		Vet vet = new Vet();
		vet.setId(1);
		vet.setFirstName("James");
		vet.setLastName("Carter");

		VetDto dto = VetDto.from(vet);

		assertThat(dto.id()).isEqualTo(1);
		assertThat(dto.firstName()).isEqualTo("James");
		assertThat(dto.lastName()).isEqualTo("Carter");
		assertThat(dto.specialties()).isEmpty();
	}

	@Test
	void fromVetWithSpecialties() {
		Vet vet = new Vet();
		vet.setId(2);
		vet.setFirstName("Helen");
		vet.setLastName("Leary");

		Specialty radiology = new Specialty();
		radiology.setId(1);
		radiology.setName("radiology");
		vet.addSpecialty(radiology);

		Specialty surgery = new Specialty();
		surgery.setId(2);
		surgery.setName("surgery");
		vet.addSpecialty(surgery);

		VetDto dto = VetDto.from(vet);

		assertThat(dto.id()).isEqualTo(2);
		assertThat(dto.firstName()).isEqualTo("Helen");
		assertThat(dto.lastName()).isEqualTo("Leary");
		assertThat(dto.specialties()).containsExactly("radiology", "surgery");
	}

	@Test
	void recordEquality() {
		VetDto dto1 = new VetDto(1, "James", "Carter", List.of());
		VetDto dto2 = new VetDto(1, "James", "Carter", List.of());

		assertThat(dto1).isEqualTo(dto2);
		assertThat(dto1.hashCode()).isEqualTo(dto2.hashCode());
	}

	@Test
	void recordImmutability() {
		List<String> specialties = List.of("radiology", "surgery");
		VetDto dto = new VetDto(1, "James", "Carter", specialties);

		assertThat(dto.specialties()).isUnmodifiable();
	}

}
