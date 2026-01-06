// Hacer la función closeInfoModal accesible globalmente
window.closeInfoModal = function() {
    const modal = document.getElementById('info-modal');
    modal.classList.remove('show');
    document.body.style.overflow = ''; // Restore scrolling
};

document.addEventListener('DOMContentLoaded', function() {
    // Get modal elements
    const modal = document.getElementById('info-modal');
    const openModalBtn = document.getElementById('open-info-modal');
    const closeModalBtn = document.querySelector('.close-info-modal');
    const closeButton = document.querySelector('.close-info-button');

    // Function to open modal
    function openModal() {
        modal.classList.add('show');
        document.body.style.overflow = 'hidden'; // Prevent scrolling behind modal
    }

    // Event listeners
    openModalBtn.addEventListener('click', openModal);

    if (closeModalBtn) {
        closeModalBtn.addEventListener('click', window.closeInfoModal);
    }

    if (closeButton) {
        closeButton.addEventListener('click', window.closeInfoModal);
    }

    // Close modal when clicking outside of it
    window.addEventListener('click', function(event) {
        if (event.target === modal) {
            window.closeInfoModal();
        }
    });

    // Close modal with Escape key
    document.addEventListener('keydown', function(event) {
        if (event.key === 'Escape' && modal.classList.contains('show')) {
            window.closeInfoModal();
        }
    });
});