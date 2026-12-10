// Initialize Application
document.addEventListener('DOMContentLoaded', () => {
    initializeApp();
    attachEventListeners();
    loadDashboard();
});

function initializeApp() {
    // Check authentication
    const token = localStorage.getItem('authToken');
    if (!token && !window.location.pathname.includes('login')) {
        window.location.href = '/login.html';
        return;
    }

    // Setup navigation
    setupNavigation();
}

function attachEventListeners() {
    // Page Navigation
    document.querySelectorAll('.nav-item').forEach(item => {
        item.addEventListener('click', (e) => {
            e.preventDefault();
            const pageKey = item.dataset.page;
            navigateToPage(pageKey);
        });
    });

    // Menu toggle for mobile
    document.querySelector('.menu-toggle')?.addEventListener('click', () => {
        document.querySelector('.sidebar').classList.toggle('show');
    });

    // Search functionality
    document.getElementById('patient-search')?.addEventListener('input', (e) => {
        searchPatients(e.target.value);
    });
}

function setupNavigation() {
    const navItems = document.querySelectorAll('.nav-item');
    navItems.forEach(item => {
        item.addEventListener('click', (e) => {
            e.preventDefault();
            navItems.forEach(i => i.classList.remove('active'));
            item.classList.add('active');
        });
    });
}

function navigateToPage(pageKey) {
    // Hide all pages
    document.querySelectorAll('.page').forEach(page => {
        page.classList.remove('active');
    });

    // Show selected page
    const pageElement = document.getElementById(`${pageKey}-page`);
    if (pageElement) {
        pageElement.classList.add('active');
        document.getElementById('page-title').textContent = 
            pageKey.charAt(0).toUpperCase() + pageKey.slice(1);

        // Load page data
        switch(pageKey) {
            case 'patients':
                loadPatients();
                break;
            case 'admissions':
                loadAdmissions();
                break;
            case 'staff':
                loadStaff();
                break;
            case 'lab':
                loadLabTests();
                break;
            case 'pharmacy':
                loadPharmacy();
                break;
            case 'billing':
                loadBilling();
                break;
            case 'departments':
                loadDepartments();
                break;
            case 'opd':
                loadOPD();
                break;
            case 'dashboard':
                loadDashboard();
                break;
        }
    }
}

// Dashboard
async function loadDashboard() {
    try {
        // Load statistics
        const stats = await fetch(`${API_BASE_URL}/dashboard/statistics`).then(r => r.json()).catch(() => ({}));
        
        document.getElementById('total-patients').textContent = stats.totalPatients || '0';
        document.getElementById('bed-occupancy').textContent = `${stats.bedOccupancy || 0}%`;
        document.getElementById('today-revenue').textContent = formatCurrency(stats.todayRevenue || 0);
        document.getElementById('pending-tasks').textContent = stats.pendingTasks || '0';

        // Load activities
        const activities = await fetch(`${API_BASE_URL}/dashboard/activities`).then(r => r.json()).catch(() => []);
        displayActivities(activities.slice(0, 5));
    } catch (error) {
        console.error('Error loading dashboard:', error);
    }
}

function displayActivities(activities) {
    const listElement = document.getElementById('activities-list');
    listElement.innerHTML = activities.map(activity => `
        <div class="activity-item">
            <div class="activity-icon">
                <i class="fas fa-${getActivityIcon(activity.type)}"></i>
            </div>
            <div class="activity-content">
                <p>${activity.description}</p>
                <p>${formatDateTime(activity.timestamp)}</p>
            </div>
        </div>
    `).join('');
}

function getActivityIcon(type) {
    const icons = {
        'patient_admission': 'bed',
        'patient_discharge': 'door-open',
        'billing': 'receipt',
        'lab_test': 'flask',
        'prescription': 'pills'
    };
    return icons[type] || 'info-circle';
}

// Patients
async function loadPatients() {
    try {
        const patients = await fetch(`${API_BASE_URL}/v1/patients`).then(r => r.json()).catch(() => []);
        displayPatientsTable(patients);
    } catch (error) {
        console.error('Error loading patients:', error);
    }
}

function displayPatientsTable(patients) {
    const tbody = document.getElementById('patients-tbody');
    tbody.innerHTML = patients.map(patient => `
        <tr>
            <td>${patient.id}</td>
            <td>${patient.firstName} ${patient.lastName}</td>
            <td>${patient.email}</td>
            <td>${patient.phoneNumber}</td>
            <td>${formatDate(patient.dateOfBirth)}</td>
            <td><span class="status-badge status-${patient.status.toLowerCase()}">${patient.status}</span></td>
            <td>
                <button class="btn btn-secondary" onclick="viewPatient('${patient.id}')"><i class="fas fa-eye"></i></button>
                <button class="btn btn-primary" onclick="editPatient('${patient.id}')"><i class="fas fa-edit"></i></button>
                <button class="btn btn-danger" onclick="deletePatient('${patient.id}')"><i class="fas fa-trash"></i></button>
            </td>
        </tr>
    `).join('');
}

function openPatientForm() {
    document.getElementById('form-modal').classList.add('show');
    document.getElementById('form-container').innerHTML = `
        <h2>Add New Patient</h2>
        <form onsubmit="submitPatientForm(event)">
            <div class="form-group">
                <label>First Name</label>
                <input type="text" id="firstName" required>
            </div>
            <div class="form-group">
                <label>Last Name</label>
                <input type="text" id="lastName" required>
            </div>
            <div class="form-group">
                <label>Email</label>
                <input type="email" id="email" required>
            </div>
            <div class="form-group">
                <label>Phone</label>
                <input type="tel" id="phone" required>
            </div>
            <div class="form-group">
                <label>Date of Birth</label>
                <input type="date" id="dob" required>
            </div>
            <div class="form-group">
                <label>Gender</label>
                <select id="gender" required>
                    <option value="MALE">Male</option>
                    <option value="FEMALE">Female</option>
                    <option value="OTHER">Other</option>
                </select>
            </div>
            <div class="form-actions">
                <button type="button" class="btn btn-secondary" onclick="closeModal()">Cancel</button>
                <button type="submit" class="btn btn-primary">Save Patient</button>
            </div>
        </form>
    `;
}

async function submitPatientForm(event) {
    event.preventDefault();
    const patientData = {
        firstName: document.getElementById('firstName').value,
        lastName: document.getElementById('lastName').value,
        email: document.getElementById('email').value,
        phoneNumber: document.getElementById('phone').value,
        dateOfBirth: document.getElementById('dob').value,
        gender: document.getElementById('gender').value
    };

    try {
        await fetch(`${API_BASE_URL}/v1/patients`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(patientData)
        });
        closeModal();
        loadPatients();
        alert('Patient added successfully!');
    } catch (error) {
        alert('Error adding patient: ' + error.message);
    }
}

function searchPatients(query) {
    const rows = document.querySelectorAll('#patients-tbody tr');
    rows.forEach(row => {
        const text = row.textContent.toLowerCase();
        row.style.display = text.includes(query.toLowerCase()) ? '' : 'none';
    });
}

// Admissions
async function loadAdmissions() {
    try {
        const admissions = await fetch(`${API_BASE_URL}/v1/admissions`).then(r => r.json()).catch(() => []);
        displayAdmissionsTable(admissions);
    } catch (error) {
        console.error('Error loading admissions:', error);
    }
}

function displayAdmissionsTable(admissions) {
    const tbody = document.getElementById('admissions-tbody');
    tbody.innerHTML = admissions.map(admission => `
        <tr>
            <td>${admission.id}</td>
            <td>${admission.patientName}</td>
            <td>${admission.department}</td>
            <td>${admission.bedNumber}</td>
            <td>${formatDate(admission.admissionDate)}</td>
            <td><span class="status-badge status-${admission.status.toLowerCase()}">${admission.status}</span></td>
            <td>
                <button class="btn btn-secondary" onclick="viewAdmission('${admission.id}')"><i class="fas fa-eye"></i></button>
                <button class="btn btn-danger" onclick="dischargePatient('${admission.id}')"><i class="fas fa-sign-out-alt"></i></button>
            </td>
        </tr>
    `).join('');
}

function openAdmissionForm() {
    document.getElementById('form-modal').classList.add('show');
    document.getElementById('form-container').innerHTML = `
        <h2>New Admission</h2>
        <form onsubmit="submitAdmissionForm(event)">
            <div class="form-group">
                <label>Patient ID</label>
                <input type="text" id="patientId" required>
            </div>
            <div class="form-group">
                <label>Department</label>
                <input type="text" id="department" required>
            </div>
            <div class="form-group">
                <label>Bed Number</label>
                <input type="text" id="bedNumber" required>
            </div>
            <div class="form-group">
                <label>Admission Notes</label>
                <textarea id="notes" rows="4"></textarea>
            </div>
            <div class="form-actions">
                <button type="button" class="btn btn-secondary" onclick="closeModal()">Cancel</button>
                <button type="submit" class="btn btn-primary">Create Admission</button>
            </div>
        </form>
    `;
}

async function submitAdmissionForm(event) {
    event.preventDefault();
    const admissionData = {
        patientId: document.getElementById('patientId').value,
        department: document.getElementById('department').value,
        bedNumber: document.getElementById('bedNumber').value,
        notes: document.getElementById('notes').value
    };

    try {
        await fetch(`${API_BASE_URL}/v1/admissions`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(admissionData)
        });
        closeModal();
        loadAdmissions();
        alert('Admission created successfully!');
    } catch (error) {
        alert('Error creating admission: ' + error.message);
    }
}

// Staff
async function loadStaff() {
    try {
        const staff = await fetch(`${API_BASE_URL}/v1/staff`).then(r => r.json()).catch(() => []);
        displayStaffTable(staff);
    } catch (error) {
        console.error('Error loading staff:', error);
    }
}

function displayStaffTable(staff) {
    const tbody = document.getElementById('staff-tbody');
    tbody.innerHTML = staff.map(member => `
        <tr>
            <td>${member.id}</td>
            <td>${member.firstName} ${member.lastName}</td>
            <td>${member.role}</td>
            <td>${member.department}</td>
            <td>${member.email}</td>
            <td><span class="status-badge status-${member.status.toLowerCase()}">${member.status}</span></td>
            <td>
                <button class="btn btn-secondary" onclick="viewStaff('${member.id}')"><i class="fas fa-eye"></i></button>
            </td>
        </tr>
    `).join('');
}

function openStaffForm() {
    document.getElementById('form-modal').classList.add('show');
    document.getElementById('form-container').innerHTML = `
        <h2>Add Staff Member</h2>
        <form onsubmit="submitStaffForm(event)">
            <div class="form-group">
                <label>First Name</label>
                <input type="text" id="staffFirstName" required>
            </div>
            <div class="form-group">
                <label>Last Name</label>
                <input type="text" id="staffLastName" required>
            </div>
            <div class="form-group">
                <label>Role</label>
                <select id="staffRole" required>
                    <option value="DOCTOR">Doctor</option>
                    <option value="NURSE">Nurse</option>
                    <option value="ADMIN">Administrator</option>
                    <option value="PHARMACIST">Pharmacist</option>
                    <option value="LAB_TECH">Lab Technician</option>
                </select>
            </div>
            <div class="form-group">
                <label>Department</label>
                <input type="text" id="staffDepartment" required>
            </div>
            <div class="form-group">
                <label>Email</label>
                <input type="email" id="staffEmail" required>
            </div>
            <div class="form-actions">
                <button type="button" class="btn btn-secondary" onclick="closeModal()">Cancel</button>
                <button type="submit" class="btn btn-primary">Add Staff</button>
            </div>
        </form>
    `;
}

async function submitStaffForm(event) {
    event.preventDefault();
    const staffData = {
        firstName: document.getElementById('staffFirstName').value,
        lastName: document.getElementById('staffLastName').value,
        role: document.getElementById('staffRole').value,
        department: document.getElementById('staffDepartment').value,
        email: document.getElementById('staffEmail').value
    };

    try {
        await fetch(`${API_BASE_URL}/v1/staff`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(staffData)
        });
        closeModal();
        loadStaff();
        alert('Staff member added successfully!');
    } catch (error) {
        alert('Error adding staff: ' + error.message);
    }
}

// Stub functions for other modules
async function loadLabTests() { }
async function loadPharmacy() { }
async function loadBilling() { }
async function loadDepartments() { }
async function loadOPD() { }

function openLabForm() { alert('Lab form coming soon'); }
function openPharmacyForm() { alert('Pharmacy form coming soon'); }
function openBillingForm() { alert('Billing form coming soon'); }
function openDepartmentForm() { alert('Department form coming soon'); }
function openOPDForm() { alert('OPD form coming soon'); }

function viewPatient(id) { alert(`Viewing patient: ${id}`); }
function editPatient(id) { alert(`Editing patient: ${id}`); }
function deletePatient(id) { 
    if (confirm('Delete this patient?')) {
        alert(`Deleted patient: ${id}`);
        loadPatients();
    }
}

function viewAdmission(id) { alert(`Viewing admission: ${id}`); }
function dischargePatient(id) { 
    if (confirm('Discharge this patient?')) {
        alert(`Discharged patient: ${id}`);
        loadAdmissions();
    }
}

function viewStaff(id) { alert(`Viewing staff: ${id}`); }

function closeModal() {
    document.getElementById('form-modal').classList.remove('show');
}

function logout() {
    localStorage.removeItem('authToken');
    window.location.href = '/login.html';
}

// Utility function for currency formatting
function formatCurrency(amount) {
    return new Intl.NumberFormat('en-KE', {
        style: 'currency',
        currency: 'KES'
    }).format(amount || 0);
}

// Utility function for date formatting
function formatDate(dateString) {
    if (!dateString) return '';
    return new Date(dateString).toLocaleDateString('en-US', {
        year: 'numeric',
        month: 'short',
        day: 'numeric'
    });
}

function formatDateTime(dateString) {
    if (!dateString) return '';
    return new Date(dateString).toLocaleString('en-US', {
        year: 'numeric',
        month: 'short',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });
}

const API_BASE_URL = window.location.hostname === 'localhost' 
    ? 'http://localhost:8080/api'
    : 'https://carebridge-api.onrender.com/api';
