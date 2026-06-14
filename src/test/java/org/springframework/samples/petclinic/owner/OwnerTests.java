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
package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for the stream-based pet lookup methods in {@link Owner}.
 */
class OwnerTests {

	private Owner owner;

	@BeforeEach
	void setup() {
		owner = new Owner();
		owner.setFirstName("George");
		owner.setLastName("Franklin");

		Pet leo = new Pet();
		leo.setName("Leo");
		owner.addPet(leo);
		leo.setId(1);

		Pet sly = new Pet();
		sly.setName("Sly");
		owner.addPet(sly);
		sly.setId(2);
	}

	@Test
	void getPetByIdReturnsMatchingPet() {
		Pet found = owner.getPet(1);
		assertThat(found).isNotNull();
		assertThat(found.getName()).isEqualTo("Leo");
	}

	@Test
	void getPetByIdReturnsNullForUnknownId() {
		Pet found = owner.getPet(99);
		assertThat(found).isNull();
	}

	@Test
	void getPetByIdIgnoresNewPets() {
		Pet newPet = new Pet();
		newPet.setName("NewPet");
		owner.addPet(newPet);

		Pet found = owner.getPet((Integer) null);
		assertThat(found).isNull();
	}

	@Test
	void getPetByNameReturnsMatchingPet() {
		Pet found = owner.getPet("Leo");
		assertThat(found).isNotNull();
		assertThat(found.getId()).isEqualTo(1);
	}

	@Test
	void getPetByNameIsCaseInsensitive() {
		Pet found = owner.getPet("LEO");
		assertThat(found).isNotNull();
		assertThat(found.getId()).isEqualTo(1);
	}

	@Test
	void getPetByNameReturnsNullForUnknownName() {
		Pet found = owner.getPet("Unknown");
		assertThat(found).isNull();
	}

	@Test
	void getPetByNameIgnoresNewWhenRequested() {
		Pet newPet = new Pet();
		newPet.setName("NewPet");
		owner.addPet(newPet);

		Pet found = owner.getPet("NewPet", true);
		assertThat(found).isNull();
	}

	@Test
	void getPetByNameIncludesNewWhenNotIgnored() {
		Pet newPet = new Pet();
		newPet.setName("NewPet");
		owner.addPet(newPet);

		Pet found = owner.getPet("NewPet", false);
		assertThat(found).isNotNull();
		assertThat(found.getName()).isEqualTo("NewPet");
	}

}
