document.addEventListener('DOMContentLoaded', function() {
    const tabButtons = document.querySelectorAll('.tab-btn');
    const tabPanes = document.querySelectorAll('.tab-pane');

    // Function to activate a specific tab
    function activateTab(tabId) {
        // Remove active class from all buttons and panes
        tabButtons.forEach(btn => btn.classList.remove('active'));
        tabPanes.forEach(pane => pane.classList.remove('active'));

        // Add active class to the selected button
        const selectedButton = document.querySelector(`.tab-btn[data-tab="${tabId}"]`);
        if (selectedButton) {
            selectedButton.classList.add('active');
        }

        // Show corresponding tab content
        const selectedPane = document.getElementById(tabId);
        if (selectedPane) {
            selectedPane.classList.add('active');
        }

        // Store the active tab in localStorage
        localStorage.setItem('activeProfileTab', tabId);
    }

    // Add click event listeners to all tab buttons
    tabButtons.forEach(button => {
        button.addEventListener('click', function() {
            const tabId = this.getAttribute('data-tab');
            activateTab(tabId);
        });
    });

    // Check if there's a stored tab preference
    const storedTab = localStorage.getItem('activeProfileTab');
    if (storedTab && document.getElementById(storedTab)) {
        // If there is, activate that tab
        activateTab(storedTab);
    } else {
        // Otherwise, use the default tab (first one or the one marked as active in HTML)
        const defaultTab = document.querySelector('.tab-btn.active')?.getAttribute('data-tab') || 'vacations';
        activateTab(defaultTab);
    }
});