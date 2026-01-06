/**
 * Simplified Calendar Component JavaScript
 * Uses Spring messages passed from JSP for month names
 */

// Calendar state variables
let currentDate = new Date();
let selectedStartDate = null;
let selectedEndDate = null;

/**
 * Initialize calendar component
 */
function initCalendar() {
    currentDate = new Date();

    renderCalendar(currentDate);

    document.getElementById('prevMonth').addEventListener('click', () => {
        currentDate.setMonth(currentDate.getMonth() - 1);
        renderCalendar(currentDate);
        updateSelectedRange();
    });

    document.getElementById('nextMonth').addEventListener('click', () => {
        currentDate.setMonth(currentDate.getMonth() + 1);
        renderCalendar(currentDate);
        updateSelectedRange();
    });
}

/**
 * Render the calendar for a given month
 * @param {Date} date - The date to render the calendar for
 */
function renderCalendar(date) {
    const year = date.getFullYear();
    const month = date.getMonth();

    const monthName = window.calendarMessages.months[month];

    document.getElementById('currentMonth').textContent = `${monthName} ${year}`;

    const firstDay = new Date(year, month, 1);
    const lastDay = new Date(year, month + 1, 0);

    const firstDayIndex = firstDay.getDay();

    const prevMonthDays = firstDayIndex;

    const daysInMonth = lastDay.getDate();
    const totalCells = Math.ceil((prevMonthDays + daysInMonth) / 7) * 7;
    const nextMonthDays = totalCells - (prevMonthDays + daysInMonth);

    const prevMonthLastDay = new Date(year, month, 0).getDate();

    const calendarDays = document.getElementById('calendarDays');
    calendarDays.innerHTML = '';

    for (let i = prevMonthDays - 1; i >= 0; i--) {
        const dayElement = document.createElement('div');
        const dayNum = prevMonthLastDay - i;
        dayElement.textContent = dayNum;
        dayElement.classList.add('day', 'other-month');
        dayElement.dataset.date = new Date(year, month - 1, dayNum).toISOString().split('T')[0];
        calendarDays.appendChild(dayElement);
    }

    const today = new Date();
    for (let i = 1; i <= daysInMonth; i++) {
        const dayElement = document.createElement('div');
        dayElement.textContent = i;
        dayElement.classList.add('day');

        // Check if this day is today
        if (year === today.getFullYear() && month === today.getMonth() && i === today.getDate()) {
            dayElement.classList.add('today');

            // Add a title attribute for accessibility
            dayElement.title = window.calendarMessages.today;
        }

        dayElement.dataset.date = new Date(year, month, i).toISOString().split('T')[0];
        calendarDays.appendChild(dayElement);
    }

    // Add days from next month
    for (let i = 1; i <= nextMonthDays; i++) {
        const dayElement = document.createElement('div');
        dayElement.textContent = i;
        dayElement.classList.add('day', 'other-month');
        dayElement.dataset.date = new Date(year, month + 1, i).toISOString().split('T')[0];
        calendarDays.appendChild(dayElement);
    }
}

/**
 * Highlight a range of dates
 * @param {string} startDateStr - Start date in ISO format (YYYY-MM-DD)
 * @param {string} endDateStr - End date in ISO format (YYYY-MM-DD)
 */
function highlightDateRange(startDateStr, endDateStr) {
    // Parse the dates
    selectedStartDate = new Date(startDateStr);
    selectedEndDate = new Date(endDateStr);

    // Make sure the calendar shows a month that includes the selected range
    if (selectedStartDate.getMonth() !== currentDate.getMonth() ||
        selectedStartDate.getFullYear() !== currentDate.getFullYear()) {
        currentDate = new Date(selectedStartDate);
        renderCalendar(currentDate);
    }

    updateSelectedRange();
}

/**
 * Update the visual representation of the selected range
 */
function updateSelectedRange() {
    if (!selectedStartDate || !selectedEndDate) return;

    // Clear previous selections
    document.querySelectorAll('.day').forEach(day => {
        day.classList.remove('selected', 'range');
    });

    // Get all day elements
    const dayElements = document.querySelectorAll('.day');

    // Format dates for comparison
    const startStr = selectedStartDate.toISOString().split('T')[0];
    const endStr = selectedEndDate.toISOString().split('T')[0];

    // Highlight the range
    dayElements.forEach(day => {
        const dateStr = day.dataset.date;

        if (dateStr === startStr) {
            day.classList.add('selected');
        } else if (dateStr === endStr) {
            day.classList.add('selected');
        } else if (dateStr > startStr && dateStr < endStr) {
            day.classList.add('range');
        }
    });
}

document.addEventListener('DOMContentLoaded', initCalendar);

window.highlightDateRange = highlightDateRange;