document.addEventListener('DOMContentLoaded', function() {
    // Elements
    const dropdownTrigger = document.getElementById('amenities-dropdown');
    const dropdownMenu = document.getElementById('dropdown-menu');
    const checkboxes = document.querySelectorAll('.amenity-checkbox');
    const selectedAmenitiesInputs = document.getElementById('selected-amenities-inputs');

    // Toggle dropdown
    dropdownTrigger.addEventListener('click', function() {
        const isExpanded = dropdownTrigger.getAttribute('aria-expanded') === 'true';
        dropdownTrigger.setAttribute('aria-expanded', !isExpanded);
        dropdownMenu.classList.toggle('open');
    });

    // Close dropdown when clicking outside
    document.addEventListener('click', function(event) {
        if (!dropdownTrigger.contains(event.target) && !dropdownMenu.contains(event.target)) {
            dropdownTrigger.setAttribute('aria-expanded', 'false');
            dropdownMenu.classList.remove('open');
        }
    });

    // Handle checkbox changes
    checkboxes.forEach(checkbox => {
        checkbox.addEventListener('change', function() {
            updateSelectedItems();
            updateHiddenInputs();
        });
    });

    // Update selected items display
    function updateSelectedItems() {
        checkboxes.forEach(checkbox => {
            if (checkbox.checked) {
                const label = document.querySelector(`label[for="${checkbox.id}"]`).textContent;
                const tag = document.createElement('div');
                tag.className = 'selected-tag';
                tag.innerHTML = `
            <span>${label}</span>
            <button type="button" class="remove-tag" data-id="${checkbox.id}">
              <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" d="M6 18L18 6M6 6l12 12" />
              </svg>
            </button>
          `;
                selectedItemsContainer.appendChild(tag);
            }
        });

        // Add event listeners to remove tags
        document.querySelectorAll('.remove-tag').forEach(button => {
            button.addEventListener('click', function() {
                const id = this.getAttribute('data-id');
                document.getElementById(id).checked = false;
                updateSelectedItems();
                updateHiddenInputs();
            });
        });
    }

    // Update hidden inputs for form submission
    function updateHiddenInputs() {
        selectedAmenitiesInputs.innerHTML = '';

        checkboxes.forEach(checkbox => {
            if (checkbox.checked) {
                const input = document.createElement('input');
                input.type = 'hidden';
                input.name = 'selectedAmenities';
                input.value = checkbox.value;
                selectedAmenitiesInputs.appendChild(input);
            }
        });
    }

    // Initialize selected items on page load
    updateHiddenInputs();
});