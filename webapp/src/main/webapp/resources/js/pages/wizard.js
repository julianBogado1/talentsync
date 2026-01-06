// Wizard Navigation JavaScript
document.addEventListener('DOMContentLoaded', function() {
    const totalSteps = 6;
    let currentStep = 1;

    // Elements
    const steps = document.querySelectorAll('.wizard-step');
    const prevBtn = document.getElementById('prevBtn');
    const nextBtn = document.getElementById('nextBtn');
    const submitBtn = document.getElementById('submitBtn');
    const progressFill = document.getElementById('progressFill');
    const currentStepSpan = document.getElementById('currentStep');
    const navDots = document.querySelectorAll('.nav-dot');

    // Initialize
    updateUI();

    // Event Listeners
    prevBtn.addEventListener('click', goToPrevStep);
    nextBtn.addEventListener('click', goToNextStep);

    // Navigation dots
    navDots.forEach(dot => {
        dot.addEventListener('click', function() {
            const targetStep = parseInt(this.dataset.step);
            goToStep(targetStep);
        });
    });

    // Auto-advance on selection (optional)
    const radioInputs = document.querySelectorAll('.option-input');
    radioInputs.forEach(input => {
        input.addEventListener('change', function() {
            // Add visual feedback
            const card = this.closest('.option-card');
            card.style.transform = 'scale(1.02)';
            setTimeout(() => {
                card.style.transform = '';
            }, 200);

            // Auto-advance after a short delay (optional)
            setTimeout(() => {
                if (currentStep < totalSteps) {
                    goToNextStep();
                }
            }, 800);
        });
    });

    // Keyboard navigation
    document.addEventListener('keydown', function(e) {
        if (e.key === 'ArrowLeft' && currentStep > 1) {
            goToPrevStep();
        } else if (e.key === 'ArrowRight' && currentStep < totalSteps) {
            goToNextStep();
        } else if (e.key === 'Enter' && currentStep === totalSteps) {
            submitBtn.click();
        }
    });

    // Functions
    function goToPrevStep() {
        if (currentStep > 1) {
            goToStep(currentStep - 1);
        }
    }

    function goToNextStep() {
        if (currentStep < totalSteps) {
            goToStep(currentStep + 1);
        }
    }

    function goToStep(stepNumber) {
        if (stepNumber < 1 || stepNumber > totalSteps) return;

        // Update current step
        const oldStep = currentStep;
        currentStep = stepNumber;

        // Update step visibility with animation
        steps.forEach((step, index) => {
            const stepNum = index + 1;
            step.classList.remove('active', 'prev');

            if (stepNum === currentStep) {
                step.classList.add('active');
            } else if (stepNum < currentStep) {
                step.classList.add('prev');
            }
        });

        // Add slide animation direction
        if (currentStep > oldStep) {
            // Moving forward
            steps[oldStep - 1].style.transform = 'translateX(-100%)';
            steps[currentStep - 1].style.transform = 'translateX(0)';
        } else {
            // Moving backward
            steps[oldStep - 1].style.transform = 'translateX(100%)';
            steps[currentStep - 1].style.transform = 'translateX(0)';
        }

        updateUI();
    }

    function updateUI() {
        // Update progress bar
        const progressPercent = (currentStep / totalSteps) * 100;
        progressFill.style.width = progressPercent + '%';

        // Update step counter
        currentStepSpan.textContent = currentStep;

        // Update navigation buttons
        prevBtn.disabled = currentStep === 1;

        if (currentStep === totalSteps) {
            nextBtn.style.display = 'none';
            submitBtn.style.display = 'inline-flex';
        } else {
            nextBtn.style.display = 'inline-flex';
            submitBtn.style.display = 'none';
        }

        // Update navigation dots
        navDots.forEach((dot, index) => {
            dot.classList.toggle('active', index + 1 === currentStep);
        });

        // Update button states based on selection
        updateButtonStates();
    }

    function updateButtonStates() {
        const currentStepElement = document.querySelector(`.wizard-step[data-step="${currentStep}"]`);
        const hasSelection = currentStepElement.querySelector('.option-input:checked');

        // Enable/disable next button based on selection
        if (currentStep < totalSteps) {
            nextBtn.disabled = !hasSelection;
        }

        // Enable/disable submit button based on all selections
        if (currentStep === totalSteps) {
            const allFieldsSelected = checkAllFieldsSelected();
            submitBtn.disabled = !allFieldsSelected;
        }
    }

    function checkAllFieldsSelected() {
        const requiredFields = [
            'performanceScore',
            'focusScore',
            'communicationScore',
            'initiativeScore',
            'learningScore',
            'climateScore'
        ];

        return requiredFields.every(fieldName => {
            return document.querySelector(`input[name="${fieldName}"]:checked`);
        });
    }

    // Listen for radio button changes to update button states
    radioInputs.forEach(input => {
        input.addEventListener('change', updateButtonStates);
    });

    // Form validation before submit
    const form = document.getElementById('wizardForm');
    if (form) {
        form.addEventListener('submit', function(e) {
            if (!checkAllFieldsSelected()) {
                e.preventDefault();
                alert('Por favor, responde todas las preguntas antes de enviar.');
                return false;
            }

            // Show loading state
            submitBtn.disabled = true;
            submitBtn.innerHTML = '<span class="nav-icon"></span>Enviando...';
        });
    }

    // Touch/swipe support for mobile
    let touchStartX = 0;
    let touchEndX = 0;

    const wizardContent = document.querySelector('.wizard-content');

    wizardContent.addEventListener('touchstart', function(e) {
        touchStartX = e.changedTouches[0].screenX;
    });

    wizardContent.addEventListener('touchend', function(e) {
        touchEndX = e.changedTouches[0].screenX;
        handleSwipe();
    });

    function handleSwipe() {
        const swipeThreshold = 50;
        const diff = touchStartX - touchEndX;

        if (Math.abs(diff) > swipeThreshold) {
            if (diff > 0 && currentStep < totalSteps) {
                // Swipe left - next step
                goToNextStep();
            } else if (diff < 0 && currentStep > 1) {
                // Swipe right - previous step
                goToPrevStep();
            }
        }
    }
});