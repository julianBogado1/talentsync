// Search Page JavaScript
document.addEventListener("DOMContentLoaded", () => {
    const searchForm = document.querySelector(".search-form")
    const searchButton = document.querySelector(".search-button")

    // Add loading state on form submission
    if (searchForm) {
        searchForm.addEventListener("submit", () => {
            searchButton.classList.add("loading")
            searchButton.innerHTML = `
                <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="animate-spin">
                    <path d="M21 12a9 9 0 11-6.219-8.56"/>
                </svg>
                <span>Searching...</span>
            `
        })
    }

    // Add smooth scrolling to results
    const resultsSection = document.querySelector(".search-results")
    if (resultsSection) {
        // Scroll to results after search (if there are results)
        const urlParams = new URLSearchParams(window.location.search)
        if (urlParams.has("tag") || urlParams.has("team")) {
            setTimeout(() => {
                resultsSection.scrollIntoView({
                    behavior: "smooth",
                    block: "start",
                })
            }, 100)
        }
    }

    // Enhanced form interactions
    const formSelects = document.querySelectorAll(".form-select")
    formSelects.forEach((select) => {
        select.addEventListener("focus", function () {
            this.parentElement.classList.add("focused")
        })

        select.addEventListener("blur", function () {
            this.parentElement.classList.remove("focused")
        })
    })

    // Add ripple effect to search button
    searchButton.addEventListener("click", function (e) {
        const ripple = document.createElement("span")
        const rect = this.getBoundingClientRect()
        const size = Math.max(rect.width, rect.height)
        const x = e.clientX - rect.left - size / 2
        const y = e.clientY - rect.top - size / 2

        ripple.style.width = ripple.style.height = size + "px"
        ripple.style.left = x + "px"
        ripple.style.top = y + "px"
        ripple.classList.add("ripple")

        this.appendChild(ripple)

        setTimeout(() => {
            ripple.remove()
        }, 600)
    })
})

// Add CSS for ripple effect
const style = document.createElement("style")
style.textContent = `
    .search-button {
        position: relative;
        overflow: hidden;
    }
    
    .ripple {
        position: absolute;
        border-radius: 50%;
        background: rgba(255, 255, 255, 0.3);
        transform: scale(0);
        animation: ripple-animation 0.6s linear;
        pointer-events: none;
    }
    
    @keyframes ripple-animation {
        to {
            transform: scale(4);
            opacity: 0;
        }
    }
    
    .animate-spin {
        animation: spin 1s linear infinite;
    }
    
    @keyframes spin {
        from {
            transform: rotate(0deg);
        }
        to {
            transform: rotate(360deg);
        }
    }
    
    .form-group.focused .form-label {
        color: var(--color-accent-blue);
    }
`
document.head.appendChild(style)
