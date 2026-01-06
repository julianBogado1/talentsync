// Make the function globally accessible (following your pattern)
window.closeAnnouncementModal = function() {
    const modal = document.getElementById('announcement-modal');
    modal.classList.remove('show');
    document.body.style.overflow = ''; // Restore scrolling
};

function openAnnouncementModal(announcementElement) {
    const modal = document.getElementById('announcement-modal');

    // Get data from the clicked element
    const title = announcementElement.getAttribute('data-title');
    const date = announcementElement.getAttribute('data-date');
    const description = announcementElement.getAttribute('data-description');
    const imageUrl = announcementElement.getAttribute('data-image');

    // Populate modal content
    document.getElementById('announcement-modal-title').textContent = title;
    document.getElementById('announcement-modal-date').textContent = date;
    document.getElementById('announcement-modal-description').textContent = description;

    // Handle image
    const imageContainer = document.getElementById('announcement-modal-image-container');
    const image = document.getElementById('announcement-modal-image');

    if (imageUrl && imageUrl.trim() !== '') {
        image.src = imageUrl;
        imageContainer.style.display = 'block';
    } else {
        imageContainer.style.display = 'none';
    }

    // Show modal
    modal.classList.add('show');
    document.body.style.overflow = 'hidden'; // Prevent scrolling behind modal
}

document.addEventListener('DOMContentLoaded', function() {
    // Get modal elements
    const modal = document.getElementById('announcement-modal');
    const closeModalBtn = document.querySelector('.close-announcement-modal');

    // Add click listeners to all announcement items
    const announcementItems = document.querySelectorAll('.announcement-item');
    announcementItems.forEach(function(item) {
        item.addEventListener('click', function() {
            openAnnouncementModal(this);
        });
    });

    // Close modal button
    if (closeModalBtn) {
        closeModalBtn.addEventListener('click', window.closeAnnouncementModal);
    }

    // Close modal when clicking outside of it
    window.addEventListener('click', function(event) {
        if (event.target === modal) {
            window.closeAnnouncementModal();
        }
    });

    // Close modal with Escape key
    document.addEventListener('keydown', function(event) {
        if (event.key === 'Escape' && modal.classList.contains('show')) {
            window.closeAnnouncementModal();
        }
    });
});