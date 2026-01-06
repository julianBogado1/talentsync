document.addEventListener('DOMContentLoaded', function() {
    const modal = document.getElementById("birthdayModal");

    if (!modal) {
        return;
    }

    modal.style.display = "none";

    let currentSlide = 0;
    const slides = document.querySelectorAll('.carousel-slide');
    const dots = document.querySelectorAll('.dot');

    window.openBirthdayModal = function() {
        if (modal) {
            modal.style.display = "flex";
            currentSlide = 0;
            showSlide(currentSlide);
        }
    };

    window.closeBirthdayModal = function() {
        if (modal) {
            modal.style.display = "none";
        }
    };

    window.addEventListener('click', function(event) {
        if (event.target === modal) {
            closeBirthdayModal();
        }
    });

    document.addEventListener('keydown', function(event) {
        if (event.key === 'Escape' && modal.style.display === 'flex') {
            closeBirthdayModal();
        }
    });

    function showSlide(n) {
        if (slides.length === 0) return;

        for (let i = 0; i < slides.length; i++) {
            slides[i].style.display = "none";
        }

        for (let i = 0; i < dots.length; i++) {
            dots[i].classList.remove("active");
        }

        if (slides[n]) {
            slides[n].style.display = "flex";
        }

        if (dots[n]) {
            dots[n].classList.add("active");
        }
    }

    window.changeSlide = function(direction) {
        currentSlide += direction;

        if (currentSlide >= slides.length) {
            currentSlide = 0;
        } else if (currentSlide < 0) {
            currentSlide = slides.length - 1;
        }

        showSlide(currentSlide);
    };

    window.goToSlide = function(n) {
        currentSlide = n;
        showSlide(currentSlide);
    };

    if (slides.length > 0) {
        showSlide(0);
    }
});