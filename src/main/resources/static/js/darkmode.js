document.addEventListener('DOMContentLoaded', (event) => {
    const darkModeToggle = document.getElementById('darkModeToggle');
    const html = document.documentElement;

    // Checking for saved theme preference
    if (localStorage.getItem('theme') === 'dark') {
        html.setAttribute('data-bs-theme', 'dark');
        darkModeToggle.checked = true;
    }

    darkModeToggle.addEventListener('change', () => {
        if (darkModeToggle.checked) {
            html.setAttribute('data-bs-theme', 'dark');
            localStorage.setItem('theme', 'dark');
        } else {
            html.setAttribute('data-bs-theme', 'light');
            localStorage.setItem('theme', 'light');
        }
    });

    darkModeToggle.addEventListener('click', () => {
        const tableHeader = document.querySelector('thead tr'); // Select the table header row INSIDE the event listener

        if (tableHeader.classList.contains('table-light')) {
            tableHeader.classList.replace('table-light', 'table-dark');
        } else {
            tableHeader.classList.replace('table-dark', 'table-light');
        }
    });
    const heroImage = document.querySelector('.hero-section img');
    darkModeToggle.addEventListener('change', () => {
        if (darkModeToggle.checked) {
            // Dark mode: Set a darker image or adjust brightness/contrast
            heroImage.src = "https://bit.ly/3Tdt4Wn"; // Replace with the actual path
            // Or, you could manipulate the image using CSS filters:
            heroImage.style.filter = "brightness(0.7) contrast(1.2)";
        } else {
            // Light mode: Set the original image or reset filters
            heroImage.src = "https://bit.ly/3Tdt4Wn";
            // heroImage.style.filter = "none";
        }
    });
});