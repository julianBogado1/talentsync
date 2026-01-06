// Enterprise Dashboard JavaScript
document.addEventListener("DOMContentLoaded", () => {
    // Update date and time
    function updateDateTime() {
        const now = new Date()
        const options = {
            weekday: "long",
            year: "numeric",
            month: "long",
            day: "numeric",
        }
        const dateTimeElement = document.querySelector(".date-time")
        if (dateTimeElement) {
            dateTimeElement.textContent = now.toLocaleDateString("en-US", options)
        }
    }

    // Initialize date/time
    updateDateTime()

    // Teams create button functionality
    const teamsCreateBtn = document.querySelector(".teams-create-btn")
    if (teamsCreateBtn) {
        teamsCreateBtn.addEventListener("click", (e) => {
            e.preventDefault()
            // Add your teams creation logic here
            console.log("Create team clicked")
            // You can redirect to a teams creation page or open a modal
            // window.location.href = '/enterprise/teams/create';
        })
    }

    // Card hover effects
    const cards = document.querySelectorAll(".card")
    cards.forEach((card) => {
        card.addEventListener("mouseenter", function () {
            this.style.transform = "translateY(-2px)"
            this.style.boxShadow = "var(--box-shadow)"
        })

        card.addEventListener("mouseleave", function () {
            this.style.transform = "translateY(0)"
            this.style.boxShadow = "none"
        })
    })

    // Smooth scrolling for card actions
    const cardActions = document.querySelectorAll(".card-action")
    cardActions.forEach((action) => {
        action.addEventListener("click", function (e) {
            // Add smooth transition effect
            this.style.transform = "scale(0.95)"
            setTimeout(() => {
                this.style.transform = "scale(1)"
            }, 150)
        })
    })
})
