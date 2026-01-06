<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><spring:message code="header.brand" htmlEscape="true" javaScriptEscape="true"/></title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/base/base.css'/>">
    <link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/pages/landing.css'/>">
    <link rel="icon" href="<c:url value='/resources/images/favicon.ico'/>" type="image/x-icon">
</head>
<body class="page-body">
<div class="cursor-follower"></div>
<header class="page-header animate-slide-in">
    <a class="logo-text" href="<c:url value="/"/>"><spring:message code="header.brand" htmlEscape="true" javaScriptEscape="true"/></a>
    <nav class="main-nav">
        <a href="#about" class="nav-link animate-fade-in delay-100"><spring:message code="landing.about.title"/></a>
        <a href="#faq" class="nav-link animate-fade-in delay-200">FAQ</a>
        <a href="<c:url value='/login' />"  class="btn-primary animate-fade-in delay-300"><spring:message code="landing.cta.startNow"/></a>
    </nav>
</header>
<main class="hero-section">
    <div class="hero-background">
        <div class="hero-shape shape-1"></div>
        <div class="hero-shape shape-2"></div>
        <div class="hero-shape shape-3"></div>
        <div class="hero-shape shape-4"></div>
        <div class="hero-glow"></div>
    </div>

    <h1 class="hero-title animate-text-reveal">
        <div class="text-line"><spring:message code="landing.hero.title"/></div>
        <div class="text-line"><spring:message code="landing.hero.subtitle1"/></div>
        <div class="text-line highlight"><spring:message code="landing.hero.subtitle2"/></div>
    </h1>

    <p class="hero-subtitle animate-fade-in delay-300">
        <spring:message code="landing.hero.description"/>
    </p>

    <a href="<c:url value='/login' />" class="btn-primary btn-hero animate-pulse delay-400">
        <span class="btn-text"><spring:message code="landing.cta.startNow"/></span>
        <span class="btn-icon">→</span>
    </a>
</main>

    <section class="partners-section animate-slide-up delay-500">
        <h2 class="partners-title animate-text-reveal"><spring:message code="landing.trustedBy"/></h2>

        <div class="partner-grid">
            <div class="partner-card animate-fade-in delay-300">
                <div class="partner-logo">
                    <div class="logo-container">
                        <img src="<c:url value='/resources/images/MedidosYa.png' />" alt="Logo" />
                    </div>
                </div>
                <h3 class="partner-name">Medidos Ya</h3>
                <p class="partner-description"><spring:message code="landing.partners.medya.desc" htmlEscape="true"/></p>
            </div>

            <div class="partner-card animate-fade-in delay-400">
                <div class="partner-logo">
                    <div class="logo-container">
                        <img src="<c:url value='/resources/images/Mappi.png' />" alt="Logo" />
                    </div>
                </div>
                <h3 class="partner-name">Mappi</h3>
                <p class="partner-description"><spring:message code="landing.partners.mappi.desc" htmlEscape="true"/></p>
            </div>

            <div class="partner-card animate-fade-in delay-500">
                <div class="partner-logo">
                    <div class="logo-container">
                        <img src="<c:url value='/resources/images/Motion.png' />" alt="Logo" />
                    </div>
                </div>
                <h3 class="partner-name">Motion</h3>
                <p class="partner-description"><spring:message code="landing.partners.motion.desc" htmlEscape="true"/></p>
            </div>

            <div class="partner-card animate-fade-in delay-600">
                <div class="partner-logo">
                    <div class="logo-container">
                        <img src="<c:url value='/resources/images/Moogle.png' />" alt="Logo" />
                    </div>
                </div>
                <h3 class="partner-name">Moogle</h3>
                <p class="partner-description"><spring:message code="landing.partners.moogle.desc" htmlEscape="true"/></p>
            </div>
        </div>
    </section>

    <section id="about" class="about-section">
        <h2 class="about-title animate-text-reveal"><spring:message code="landing.about.title"/></h2>

        <div class="about-content">
            <div class="about-text animate-slide-right">
                <p class="animate-fade-in delay-100">
                    <spring:message code="landing.about.description1"/>
                </p>
                <p class="animate-fade-in delay-200">
                    <spring:message code="landing.about.description2"/>
                </p>
                <p class="animate-fade-in delay-300">
                    <spring:message code="landing.about.description3"/>
                </p>
            </div>
            <div class="about-image animate-float delay-300">
                <img src="<c:url value='/resources/images/meet_the_team.png' />" alt="Logo" />
            </div>
        </div>

        <div class="features-grid">
            <div class="feature-card animate-slide-up delay-100">
                <div class="feature-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="size-6">
                        <path stroke-linecap="round" stroke-linejoin="round" d="M15.042 21.672 13.684 16.6m0 0-2.51 2.225.569-9.47 5.227 7.917-3.286-.672Zm-7.518-.267A8.25 8.25 0 1 1 20.25 10.5M8.288 14.212A5.25 5.25 0 1 1 17.25 10.5" />
                    </svg>
                </div>
                <h3 class="feature-title"><spring:message code="landing.features.management.title"/></h3>
                <p class="feature-description"><spring:message code="landing.features.management.desc"/></p>
            </div>
            <div class="feature-card animate-slide-up delay-200">
                <div class="feature-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="size-6">
                        <path stroke-linecap="round" stroke-linejoin="round" d="M3.75 3v11.25A2.25 2.25 0 0 0 6 16.5h2.25M3.75 3h-1.5m1.5 0h16.5m0 0h1.5m-1.5 0v11.25A2.25 2.25 0 0 1 18 16.5h-2.25m-7.5 0h7.5m-7.5 0-1 3m8.5-3 1 3m0 0 .5 1.5m-.5-1.5h-9.5m0 0-.5 1.5m.75-9 3-3 2.148 2.148A12.061 12.061 0 0 1 16.5 7.605" />
                    </svg>
                </div>
                <h3 class="feature-title"><spring:message code="landing.features.analytics.title"/></h3>
                <p class="feature-description"><spring:message code="landing.features.analytics.desc"/></p>
            </div>
            <div class="feature-card animate-slide-up delay-300">
                <div class="feature-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="size-6">
                        <path stroke-linecap="round" stroke-linejoin="round" d="M15 19.128a9.38 9.38 0 0 0 2.625.372 9.337 9.337 0 0 0 4.121-.952 4.125 4.125 0 0 0-7.533-2.493M15 19.128v-.003c0-1.113-.285-2.16-.786-3.07M15 19.128v.106A12.318 12.318 0 0 1 8.624 21c-2.331 0-4.512-.645-6.374-1.766l-.001-.109a6.375 6.375 0 0 1 11.964-3.07M12 6.375a3.375 3.375 0 1 1-6.75 0 3.375 3.375 0 0 1 6.75 0Zm8.25 2.25a2.625 2.625 0 1 1-5.25 0 2.625 2.625 0 0 1 5.25 0Z" />
                    </svg>
                </div>
                <h3 class="feature-title"><spring:message code="landing.features.collaboration.title"/></h3>
                <p class="feature-description"><spring:message code="landing.features.collaboration.desc"/></p>
            </div>
        </div>
    </section>

    <section id="faq" class="faq-section">
        <h2 class="faq-title animate-text-reveal"><spring:message code="landing.faq.title"/></h2>

        <div class="faq-grid">
            <div class="faq-item animate-fade-in delay-100">
                <div class="faq-question">
                    <span><spring:message code="landing.faq.howToStart.q"/></span>
                    <span class="faq-icon">+</span>
                </div>
                <div class="faq-answer">
                    <spring:message code="landing.faq.howToStart.a"/>
                </div>
            </div>

            <div class="faq-item animate-fade-in delay-200">
                <div class="faq-question">
                    <span><spring:message code="landing.faq.smallBusiness.q"/></span>
                    <span class="faq-icon">+</span>
                </div>
                <div class="faq-answer">
                    <spring:message code="landing.faq.smallBusiness.a"/>
                </div>
            </div>

            <div class="faq-item animate-fade-in delay-300">
                <div class="faq-question">
                    <span><spring:message code="landing.faq.support.q"/></span>
                    <span class="faq-icon">+</span>
                </div>
                <div class="faq-answer">
                    <spring:message code="landing.faq.support.a"/>
                </div>
            </div>

            <div class="faq-item animate-fade-in delay-400">
                <div class="faq-question">
                    <span><spring:message code="landing.faq.integrations.q"/></span>
                    <span class="faq-icon">+</span>
                </div>
                <div class="faq-answer">
                    <spring:message code="landing.faq.integrations.a"/>
                </div>
            </div>

            <div class="faq-item animate-fade-in delay-500">
                <div class="faq-question">
                    <span><spring:message code="landing.faq.security.q"/></span>
                    <span class="faq-icon">+</span>
                </div>
                <div class="faq-answer">
                    <spring:message code="landing.faq.security.a"/>
                </div>
            </div>
        </div>
    </section>

    <footer class="page-footer animate-slide-up">
        <div class="footer-bottom">
            <p class="copyright animate-fade-in delay-300"><spring:message code="landing.footer.tagline" htmlEscape="true"/></p>
        </div>
    </footer>

    <script>
        document.addEventListener('DOMContentLoaded', function() {
            // FAQ Accordion
            const faqQuestions = document.querySelectorAll('.faq-question');

            faqQuestions.forEach(question => {
                question.addEventListener('click', () => {
                    const answer = question.nextElementSibling;
                    const isOpen = answer.style.display === 'block';
                    const icon = question.querySelector('.faq-icon');

                    // Close all other answers
                    document.querySelectorAll('.faq-answer').forEach(item => {
                        if (item !== answer) {
                            item.style.display = 'none';
                            item.previousElementSibling.querySelector('.faq-icon').textContent = '+';
                        }
                    });

                    // Toggle current answer
                    answer.style.display = isOpen ? 'none' : 'block';
                    icon.textContent = isOpen ? '+' : '−';

                    if (!isOpen) {
                        answer.style.animation = 'fadeIn 0.5s ease forwards';
                    }
                });

                // Initialize all answers as hidden
                question.nextElementSibling.style.display = 'none';
            });

            // Cursor follower effect
            const cursor = document.querySelector('.cursor-follower');

            document.addEventListener('mousemove', (e) => {
                cursor.style.left = e.clientX + 'px';
                cursor.style.top = e.clientY + 'px';
            });

            // Parallax effect for hero shapes
            document.addEventListener('mousemove', (e) => {
                const shapes = document.querySelectorAll('.hero-shape');
                const x = e.clientX / window.innerWidth;
                const y = e.clientY / window.innerHeight;

                shapes.forEach((shape, index) => {
                    const speed = (index + 1) * 20;
                    const xOffset = (x - 0.5) * speed;
                    const yOffset = (y - 0.5) * speed;

                    shape.style.transform = `translate(${xOffset}px, ${yOffset}px)`;
                });
            });

            // Intersection Observer for scroll animations
            const observerOptions = {
                threshold: 0.1,
                rootMargin: '0px 0px -100px 0px'
            };

            const observer = new IntersectionObserver((entries) => {
                entries.forEach(entry => {
                    if (entry.isIntersecting) {
                        entry.target.classList.add('in-view');
                        observer.unobserve(entry.target);
                    }
                });
            }, observerOptions);

            document.querySelectorAll('.animate-slide-up, .animate-slide-right, .animate-fade-in, .feature-card, .partner-card').forEach(el => {
                observer.observe(el);
            });

            // Text reveal animation for section titles
            document.querySelectorAll('.animate-text-reveal').forEach(title => {
                observer.observe(title);
            });
        });
    </script>
</body>
</html>