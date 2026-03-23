/**
 * Theme Switcher for VetCare Plus
 * Supports Light, Dark, and Dragon themes with localStorage persistence
 */

class ThemeSwitcher {
    constructor() {
        this.themes = ['light', 'dark', 'dragon'];
        this.currentTheme = this.getStoredTheme() || 'light';
        this.init();
    }

    init() {
        // Apply stored theme on page load
        this.applyTheme(this.currentTheme);
        
        // Setup event listeners
        this.setupEventListeners();
    }

    setupEventListeners() {
        const themeBtn = document.getElementById('theme-btn');
        const themeDropdown = document.getElementById('theme-dropdown');
        const themeOptions = document.querySelectorAll('.theme-option');

        // Toggle dropdown
        if (themeBtn) {
            themeBtn.addEventListener('click', (e) => {
                e.stopPropagation();
                themeDropdown.classList.toggle('active');
            });
        }

        // Close dropdown when clicking outside
        document.addEventListener('click', (e) => {
            if (themeDropdown && !themeDropdown.contains(e.target) && e.target !== themeBtn) {
                themeDropdown.classList.remove('active');
            }
        });

        // Theme option clicks
        themeOptions.forEach(option => {
            option.addEventListener('click', (e) => {
                const theme = option.dataset.theme;
                this.switchTheme(theme);
                themeDropdown.classList.remove('active');
            });
        });
    }

    switchTheme(theme) {
        if (this.themes.includes(theme)) {
            this.currentTheme = theme;
            this.applyTheme(theme);
            this.storeTheme(theme);
            this.updateUI(theme);
        }
    }

    applyTheme(theme) {
        document.documentElement.setAttribute('data-theme', theme);
    }

    storeTheme(theme) {
        localStorage.setItem('vetcare-theme', theme);
    }

    getStoredTheme() {
        return localStorage.getItem('vetcare-theme');
    }

    updateUI(theme) {
        // Update active state in dropdown
        document.querySelectorAll('.theme-option').forEach(option => {
            if (option.dataset.theme === theme) {
                option.classList.add('active');
            } else {
                option.classList.remove('active');
            }
        });

        // Update button text
        const themeBtn = document.getElementById('theme-btn');
        if (themeBtn) {
            const themeNames = {
                'light': '☀️ Light',
                'dark': '🌙 Dark',
                'dragon': '🐉 Dragon'
            };
            const themeName = themeNames[theme] || '☀️ Light';
            themeBtn.querySelector('.theme-text').textContent = themeName;
        }
    }

    getCurrentTheme() {
        return this.currentTheme;
    }
}

// Initialize theme switcher when DOM is ready
document.addEventListener('DOMContentLoaded', () => {
    window.themeSwitcher = new ThemeSwitcher();
});