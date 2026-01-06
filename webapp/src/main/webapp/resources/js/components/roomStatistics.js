class ReservationStatsModal {
    constructor() {
        this.reservationData = [];
        this.mostReservedRooms = [];
        this.dayLabels = [];
        this.isDataLoaded = false;

        // Inicializar etiquetas de días desde el HTML
        this.initDayLabels();
    }

    // Inicializar etiquetas de días desde el HTML
    initDayLabels() {
        const dayLabelsElement = document.getElementById('dayLabels');
        if (dayLabelsElement && dayLabelsElement.dataset.labels) {
            this.dayLabels = dayLabelsElement.dataset.labels.split(',').map(day => day.trim());
        } else {
            // Usar valores por defecto si no se encuentran en el HTML
            const defaultLabelsElement = document.getElementById('defaultDayLabels');
            if (defaultLabelsElement) {
                this.dayLabels = Array.from(defaultLabelsElement.children).map(el => el.textContent.trim());
            } else {
                // Último recurso: array vacío que se llenará después
                this.dayLabels = Array(7).fill('');
            }
        }
    }

    setData(reservationCounts, roomsData) {
        try {
            this.validateAndSetReservationData(reservationCounts);
            this.validateAndSetRoomsData(roomsData);
            this.isDataLoaded = true;
            console.log('Data loaded successfully:', { reservationCounts, roomsData });
        } catch (error) {
            console.error('Error setting data:', error);
            this.showError();
        }
    }

    // Validar y establecer datos de reservas
    validateAndSetReservationData(data) {
        if (!Array.isArray(data)) {
            throw new Error('Invalid reservation data format');
        }

        if (data.length !== 7) {
            throw new Error('Reservation data must have exactly 7 elements');
        }

        // Convertir a números y validar
        this.reservationData = data.map((value, index) => {
            const numValue = Number(value);
            if (isNaN(numValue) || numValue < 0) {
                throw new Error(`Invalid value at position ${index}`);
            }
            return numValue;
        });
    }

    // Validar y establecer datos de habitaciones
    validateAndSetRoomsData(data) {
        if (!Array.isArray(data)) {
            throw new Error('Invalid rooms data format');
        }

        if (data.length !== 7) {
            throw new Error('Rooms data must have exactly 7 elements');
        }

        // Validar estructura de cada habitación (permitiendo nulls)
        this.mostReservedRooms = data.map((room, index) => {
            // Handle null rooms
            if (!room || room.id === null) {
                return {
                    id: null,
                    name: 'No reservations',
                    building: '',
                    floor: null,
                    capacity: null
                };
            }

            if (typeof room !== 'object') {
                throw new Error(`Invalid room object at position ${index}`);
            }

            if (!room.name || typeof room.name !== 'string') {
                throw new Error(`Invalid room name at position ${index}`);
            }

            return {
                id: room.id || null,
                name: room.name.trim(),
                building: room.building || '',
                floor: room.floor || null,
                capacity: room.capacity || null
            };
        });
    }

    // Abrir modal y generar gráficos
    openModal() {
        const modal = document.getElementById('modalOverlay');
        modal.classList.add('active');
        document.body.style.overflow = 'hidden';

        if (this.isDataLoaded) {
            this.generateCharts();
        } else {
            this.showEmptyState();
        }
    }

    // Cerrar modal
    closeModal(event) {
        if (event && event.target !== event.currentTarget) return;
        const modal = document.getElementById('modalOverlay');
        modal.classList.remove('active');
        document.body.style.overflow = 'auto';
    }

    // Generar ambos gráficos
    generateCharts() {
        this.generateBarChart();
        this.generateRoomsGrid();
    }

    // Generar gráfico de barras
    generateBarChart() {
        const barChart = document.getElementById('barChart');
        barChart.innerHTML = '';

        if (this.reservationData.length === 0) {
            this.showEmptyState('barChart');
            return;
        }

        const maxValue = Math.max(...this.reservationData);

        // Si todos los valores son 0, mostrar estado vacío
        if (maxValue === 0) {
            this.showEmptyState('barChart');
            return;
        }

        this.reservationData.forEach((value, index) => {
            const barItem = document.createElement('div');
            barItem.className = 'bar-item';

            const bar = document.createElement('div');
            bar.className = 'bar';
            const height = maxValue > 0 ? (value / maxValue) * 160 : 4; // Max height of 160px
            bar.style.height = `${height}px`;

            const barValue = document.createElement('div');
            barValue.className = 'bar-value';
            barValue.textContent = value;

            const barLabel = document.createElement('div');
            barLabel.className = 'bar-label';
            barLabel.textContent = this.dayLabels[index] || '';

            bar.appendChild(barValue);
            barItem.appendChild(bar);
            barItem.appendChild(barLabel);
            barChart.appendChild(barItem);
        });
    }

    // Generar grid de habitaciones
    generateRoomsGrid() {
        const roomsGrid = document.getElementById('roomsGrid');
        roomsGrid.innerHTML = '';

        if (this.mostReservedRooms.length === 0) {
            this.showEmptyState('roomsGrid');
            return;
        }

        this.mostReservedRooms.forEach((room, index) => {
            const roomDay = document.createElement('div');
            roomDay.className = 'room-day';

            const dayLabel = document.createElement('div');
            dayLabel.className = 'room-day-label';
            dayLabel.textContent = this.dayLabels[index] || '';

            const roomName = document.createElement('div');
            roomName.className = 'room-name';
            roomName.textContent = room.name;

            const roomBuilding = document.createElement('div');
            roomBuilding.className = 'room-building';
            roomBuilding.textContent = room.building;

            // Add visual indication for days with no reservations
            if (room.id === null) {
                roomDay.classList.add('no-reservations');
            }

            roomDay.appendChild(dayLabel);
            roomDay.appendChild(roomName);
            roomDay.appendChild(roomBuilding);
            roomsGrid.appendChild(roomDay);
        });
    }

    // Mostrar estado de error
    showError() {
        const barChart = document.getElementById('barChart');
        const roomsGrid = document.getElementById('roomsGrid');

        const errorTemplate = document.getElementById('errorTemplate');
        if (errorTemplate) {
            barChart.innerHTML = errorTemplate.innerHTML;
            roomsGrid.innerHTML = errorTemplate.innerHTML;
        } else {
            barChart.innerHTML = '<div class="error-state">Error loading data</div>';
            roomsGrid.innerHTML = '<div class="error-state">Error loading data</div>';
        }
    }

    // Mostrar estado vacío
    showEmptyState(containerId = null) {
        const emptyTemplate = document.getElementById('emptyTemplate');
        const emptyContent = emptyTemplate ? emptyTemplate.innerHTML : '<div class="empty-state">No data available</div>';

        if (containerId) {
            document.getElementById(containerId).innerHTML = emptyContent;
        } else {
            document.getElementById('barChart').innerHTML = emptyContent;
            document.getElementById('roomsGrid').innerHTML = emptyContent;
        }
    }

    updateData(newReservationData, newRoomsData) {
        this.setData(newReservationData, newRoomsData);

        // Si el modal está abierto, regenerar gráficos
        const modal = document.getElementById('modalOverlay');
        if (modal.classList.contains('active')) {
            this.generateCharts();
        }
    }

    // Obtener resumen de datos
    getDataSummary() {
        if (!this.isDataLoaded) {
            return { loaded: false };
        }

        const totalReservations = this.reservationData.reduce((sum, val) => sum + val, 0);
        const avgReservations = totalReservations / 7;
        const maxDayIndex = this.reservationData.indexOf(Math.max(...this.reservationData));

        return {
            loaded: true,
            totalReservations,
            avgReservations: Math.round(avgReservations * 100) / 100,
            maxDayIndex,
            maxDay: this.dayLabels[maxDayIndex] || '',
            roomsCount: this.mostReservedRooms.filter(room => room.id !== null).length
        };
    }
}

// Instancia global del modal
const statsModal = new ReservationStatsModal();

// Funciones globales para compatibilidad
function openModal() {
    statsModal.openModal();
}

function closeModal(event) {
    statsModal.closeModal(event);
}

// Función principal para establecer datos desde fuentes externas
function setReservationStats(reservationCounts, roomsData) {
    console.log('Setting reservation stats:', { reservationCounts, roomsData });
    statsModal.setData(reservationCounts, roomsData);
}

// Función para actualizar datos dinámicamente
function updateReservationStats(reservationCounts, roomsData) {
    statsModal.updateData(reservationCounts, roomsData);
}

// Función para obtener resumen de datos
function getStatsSummary() {
    return statsModal.getDataSummary();
}

// Función para cambiar el idioma
function setLanguage(dayLabels) {
    if (Array.isArray(dayLabels) && dayLabels.length === 7) {
        statsModal.dayLabels = dayLabels;

        // Si el modal está abierto, regenerar gráficos
        const modal = document.getElementById('modalOverlay');
        if (modal.classList.contains('active')) {
            statsModal.generateCharts();
        }
    }
}

// Event listeners
document.addEventListener('keydown', function(event) {
    if (event.key === 'Escape') {
        closeModal();
    }
});

// Inicializar cuando el DOM esté listo
document.addEventListener('DOMContentLoaded', function() {
    // Inicializar etiquetas de días
    statsModal.initDayLabels();
});