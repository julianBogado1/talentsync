document.addEventListener('DOMContentLoaded', function() {
    // Get current path
    const currentPath = window.location.pathname;

    // Define section mappings - path prefixes to section IDs
    const sectionMappings = {
        '/user/rooms': 'activity-section',
        '/user/request': 'activity-section',
        '/events': 'activity-section',
        '/hr/': 'hr-section',
        '/enterprise/': 'enterprise-section',
        '/manager/team/': 'enterprise-section',
        '/user/profile': 'profile-section',
        '/logout': 'profile-section',
        '/user': 'dashboard-section'
    };

    // Find all nav links
    const navLinks = document.querySelectorAll('.nav-link');

    // Track if we found an active link
    let activeFound = false;
    let activeSection = null;

    // First pass: Look for exact matches
    navLinks.forEach(link => {
        // Get the href attribute and convert to a path
        const href = link.getAttribute('href');
        if (!href) return;

        // Extract the path from the href (remove context path if present)
        const hrefPath = href.includes('url')
            ? new URL(href.substring(href.indexOf("'") + 1, href.lastIndexOf("'"))).pathname
            : href;

        // Check for exact match
        if (currentPath === hrefPath || currentPath.endsWith(hrefPath)) {
            setActiveLink(link);
            activeFound = true;
        }
    });

    // Second pass: If no exact match, look for path prefix matches
    if (!activeFound) {
        // Sort section mappings by specificity (longest path first)
        const sortedMappings = Object.entries(sectionMappings)
            .sort((a, b) => b[0].length - a[0].length);

        // Find the most specific matching section
        for (const [prefix, sectionId] of sortedMappings) {
            if (currentPath.startsWith(prefix)) {
                const section = document.getElementById(sectionId);
                if (section) {
                    section.classList.add('active');
                    activeSection = sectionId;

                    // Find the most specific matching link in this section
                    const links = section.querySelectorAll('.nav-link');
                    let bestMatch = null;
                    let bestMatchLength = 0;

                    links.forEach(link => {
                        const href = link.getAttribute('href');
                        if (!href) return;

                        const hrefPath = href.includes('url')
                            ? new URL(href.substring(href.indexOf("'") + 1, href.lastIndexOf("'"))).pathname
                            : href;

                        if (currentPath.includes(hrefPath) && hrefPath.length > bestMatchLength) {
                            bestMatch = link;
                            bestMatchLength = hrefPath.length;
                        }
                    });

                    if (bestMatch) {
                        setActiveLink(bestMatch);
                        activeFound = true;
                    }

                    break;
                }
            }
        }
    }

    // If still no active link found, default to the dashboard for root path
    if (!activeFound && (currentPath === '/' || currentPath === '')) {
        const dashboardSection = document.getElementById('dashboard-section');
        if (dashboardSection) {
            dashboardSection.classList.add('active');
            const dashboardLink = dashboardSection.querySelector('.nav-link');
            if (dashboardLink) {
                setActiveLink(dashboardLink);
            }
        }
    }

    // Add a data attribute to the body for potential CSS targeting
    if (activeSection) {
        document.body.setAttribute('data-active-section', activeSection);
    }

    // Add click event listeners to all nav links
    navLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            // Don't add animation if it's already active
            if (this.classList.contains('active')) return;

            // Create ripple effect
            createRippleEffect(e, this);

            // Remove active class from all links
            navLinks.forEach(l => l.classList.remove('active'));

            // Remove active class from all sections
            document.querySelectorAll('.sidebar-section').forEach(section => {
                section.classList.remove('active');
            });

            // Set this link as active
            setActiveLink(this);
        });
    });

    // Function to set a link as active and animate its section
    function setActiveLink(link) {
        // Add active class to the link
        link.classList.add('active');

        // Find and activate the parent section
        const section = link.closest('.sidebar-section');
        if (section) {
            section.classList.add('active');
            activeSection = section.id;
        }
    }

    // Function to create ripple effect
    function createRippleEffect(event, element) {
        // Remove any existing ripple
        const existingRipple = element.querySelector('.nav-link-ripple');
        if (existingRipple) {
            existingRipple.remove();
        }

        // Create ripple element
        const ripple = document.createElement('span');
        ripple.classList.add('nav-link-ripple');

        // Calculate position relative to the clicked element
        const rect = element.getBoundingClientRect();
        const x = event.clientX - rect.left;
        const y = event.clientY - rect.top;

        // Position the ripple
        ripple.style.left = x + 'px';
        ripple.style.top = y + 'px';

        // Add ripple to element
        element.appendChild(ripple);

        // Remove ripple after animation completes
        setTimeout(() => {
            ripple.remove();
        }, 600);
    }
});