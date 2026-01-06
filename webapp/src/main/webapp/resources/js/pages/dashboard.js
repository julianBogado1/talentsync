document.addEventListener('DOMContentLoaded', function() {
    function updateDateTime() {
        const dateTimeElement = document.getElementById('current-date-time');

        if (dateTimeElement) {
            const now = new Date();
            const options = {
                weekday: 'long',
                year: 'numeric',
                month: 'long',
                day: 'numeric',
                hour: '2-digit',
                minute: '2-digit'
            };
            const userLocale = navigator.language || 'en-US';
            dateTimeElement.textContent = now.toLocaleDateString(userLocale, options);
        }
    }

    const dateTimeElement = document.getElementById('current-date-time');
    if (dateTimeElement) {
        updateDateTime();
        setInterval(updateDateTime, 60000);
    }
});