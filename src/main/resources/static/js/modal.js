/**
 * Custom Modal Dialog System for VetCare Plus
 * Replaces browser's default confirm/alert dialogs with beautiful custom modals
 */

class CustomModal {
    constructor() {
        this.createModalHTML();
        this.setupEventListeners();
    }

    createModalHTML() {
        // Remove existing modal if any
        const existing = document.getElementById('custom-modal');
        if (existing) {
            existing.remove();
        }

        // Create modal HTML
        const modalHTML = `
            <div id="custom-modal" class="modal-overlay">
                <div class="modal-container">
                    <div class="modal-header">
                        <div class="modal-icon" id="modal-icon">⚠️</div>
                        <div class="modal-title-group">
                            <h3 class="modal-title" id="modal-title">Confirm Action</h3>
                            <p class="modal-subtitle" id="modal-subtitle"></p>
                        </div>
                    </div>
                    <div class="modal-body" id="modal-body">
                        <p>Are you sure you want to proceed?</p>
                    </div>
                    <div class="modal-footer">
                        <button class="modal-btn modal-btn-cancel" id="modal-cancel">
                            <span>✕</span>
                            <span>Cancel</span>
                        </button>
                        <button class="modal-btn modal-btn-confirm" id="modal-confirm">
                            <span>✓</span>
                            <span>Confirm</span>
                        </button>
                    </div>
                </div>
            </div>
        `;

        document.body.insertAdjacentHTML('beforeend', modalHTML);
        
        this.modal = document.getElementById('custom-modal');
        this.modalIcon = document.getElementById('modal-icon');
        this.modalTitle = document.getElementById('modal-title');
        this.modalSubtitle = document.getElementById('modal-subtitle');
        this.modalBody = document.getElementById('modal-body');
        this.cancelBtn = document.getElementById('modal-cancel');
        this.confirmBtn = document.getElementById('modal-confirm');
    }

    setupEventListeners() {
        // Close on overlay click
        this.modal.addEventListener('click', (e) => {
            if (e.target === this.modal) {
                this.close(false);
            }
        });

        // Close on Escape key
        document.addEventListener('keydown', (e) => {
            if (e.key === 'Escape' && this.modal.classList.contains('active')) {
                this.close(false);
            }
        });
    }

    show(options = {}) {
        return new Promise((resolve) => {
            // Set content
            this.modalTitle.textContent = options.title || 'Confirm Action';
            this.modalSubtitle.textContent = options.subtitle || '';
            this.modalBody.innerHTML = options.message || 'Are you sure you want to proceed?';
            
            // Set icon and type
            const type = options.type || 'warning';
            this.modalIcon.className = `modal-icon ${type}`;
            this.modalIcon.textContent = this.getIcon(type);
            
            // Set button text
            this.confirmBtn.querySelector('span:last-child').textContent = options.confirmText || 'Confirm';
            this.cancelBtn.querySelector('span:last-child').textContent = options.cancelText || 'Cancel';
            
            // Set button style
            this.confirmBtn.className = `modal-btn modal-btn-confirm ${type}`;
            
            // Show modal
            this.modal.classList.add('active');
            
            // Handle button clicks
            const handleConfirm = () => {
                this.close(true);
                resolve(true);
                cleanup();
            };
            
            const handleCancel = () => {
                this.close(false);
                resolve(false);
                cleanup();
            };
            
            const cleanup = () => {
                this.confirmBtn.removeEventListener('click', handleConfirm);
                this.cancelBtn.removeEventListener('click', handleCancel);
            };
            
            this.confirmBtn.addEventListener('click', handleConfirm);
            this.cancelBtn.addEventListener('click', handleCancel);
        });
    }

    close(result) {
        this.modal.classList.remove('active');
        return result;
    }

    getIcon(type) {
        const icons = {
            warning: '⚠️',
            danger: '🗑️',
            success: '✓',
            info: 'ℹ️',
            question: '❓'
        };
        return icons[type] || icons.warning;
    }
}

// Initialize modal system
let customModal;
document.addEventListener('DOMContentLoaded', () => {
    customModal = new CustomModal();
});

// Helper functions for common dialogs
window.confirmDelete = async function(itemName = 'this item') {
    return await customModal.show({
        type: 'danger',
        title: 'Delete Confirmation',
        subtitle: 'This action cannot be undone',
        message: `<p>Are you sure you want to delete <strong>${itemName}</strong>?</p>
                  <div class="modal-highlight">
                      <strong>Warning:</strong> This action is permanent and cannot be reversed.
                  </div>`,
        confirmText: 'Delete',
        cancelText: 'Cancel'
    });
};

window.confirmAction = async function(title, message, confirmText = 'Confirm') {
    return await customModal.show({
        type: 'warning',
        title: title,
        message: message,
        confirmText: confirmText,
        cancelText: 'Cancel'
    });
};

window.confirmPasswordReset = async function(username) {
    return await customModal.show({
        type: 'warning',
        title: 'Reset Password',
        subtitle: 'User will be able to login with new password immediately',
        message: `<p>Are you sure you want to reset the password for user <strong>${username}</strong>?</p>
                  <div class="modal-highlight">
                      <strong>Note:</strong> The user will be able to login with the new password immediately after reset.
                  </div>`,
        confirmText: 'Reset Password',
        cancelText: 'Cancel'
    });
};

window.confirmStatusToggle = async function(action, itemName) {
    return await customModal.show({
        type: 'info',
        title: `${action} Confirmation`,
        message: `<p>Are you sure you want to ${action.toLowerCase()} <strong>${itemName}</strong>?</p>`,
        confirmText: action,
        cancelText: 'Cancel'
    });
};

// Generic delete handler for forms
window.handleDelete = async function(event, itemType = 'item') {
    event.preventDefault();
    const form = event.target;
    
    const confirmed = await confirmDelete(itemType);
    if (confirmed) {
        form.submit();
    }
    return false;
};

window.confirmStatusToggle = async function(action, itemName) {
    return await customModal.show({
        type: 'info',
        title: `${action} Confirmation`,
        message: `<p>Are you sure you want to ${action.toLowerCase()} <strong>${itemName}</strong>?</p>`,
        confirmText: action,
        cancelText: 'Cancel'
    });
};