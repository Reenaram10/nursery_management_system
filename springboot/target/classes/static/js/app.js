async function fetchStats() {
    try {
        const plants = await fetch('/api/plants').then(res => res.json());
        const sales = await fetch('/api/sales').then(res => res.json());
        const revenue = await fetch('/api/sales/revenue').then(res => res.json());
        const lowStock = await fetch('/api/plants/low-stock').then(res => res.json());

        document.getElementById('totalPlants').innerText = plants.length;
        document.getElementById('totalSales').innerText = sales.length;
        document.getElementById('totalRevenue').innerText = `$${revenue.toFixed(2)}`;
        document.getElementById('lowStockCount').innerText = lowStock.length;

        renderPlantTable(plants.slice(0, 5), 'recentPlantsTable');
    } catch (error) {
        console.error("Error fetching stats:", error);
    }
}

function renderPlantTable(plants, tableId) {
    const tbody = document.querySelector(`#${tableId} tbody`);
    tbody.innerHTML = '';
    plants.forEach(plant => {
        const row = `<tr>
            <td>${plant.name}</td>
            <td>${plant.category}</td>
            <td>$${plant.price}</td>
            <td>${plant.quantity}</td>
            <td>${plant.growthStage}</td>
        </tr>`;
        tbody.innerHTML += row;
    });
}

function showSection(sectionId, element) {
    const sections = ['dashboard', 'plants', 'tools', 'seeds', 'inventory', 'sales', 'customers'];

    sections.forEach(id => {
        const section = document.getElementById(id);
        if (section) section.style.display = 'none';
    });

    const target = document.getElementById(sectionId);
    if (target) {
        target.style.display = 'block';
    }

    document.querySelectorAll('.nav-links li').forEach(li => li.classList.remove('active'));
    if (element) element.classList.add('active');

    if (sectionId === 'plants') loadAllPlants();
    else if (sectionId === 'tools') loadAllTools();
    else if (sectionId === 'seeds') loadAllSeeds();
    else if (sectionId === 'inventory') loadInventory();
    else if (sectionId === 'sales') loadSales();
    else if (sectionId === 'customers') loadCustomers();
}

async function loadAllTools() {
    const tools = await fetch('/api/tools').then(res => res.json());
    const tbody = document.querySelector('#allToolsTable tbody');
    tbody.innerHTML = '';
    tools.forEach(tool => {
        const row = `<tr>
            <td>${tool.name}</td>
            <td>${tool.category}</td>
            <td>$${tool.price.toFixed(2)}</td>
            <td>${tool.quantity}</td>
            <td>
                <button class="btn" style="background:#3498db; color:white;" onclick='editTool(${JSON.stringify(tool)})'>Edit</button>
                <button class="btn" style="background:#e74c3c; color:white;" onclick="deleteTool(${tool.id})">Delete</button>
            </td>
        </tr>`;
        tbody.innerHTML += row;
    });
}

function editTool(tool) {
    document.getElementById('toolId').value = tool.id;
    document.getElementById('toolName').value = tool.name;
    document.getElementById('toolCategory').value = tool.category;
    document.getElementById('toolPrice').value = tool.price;
    document.getElementById('toolQty').value = tool.quantity;
    document.getElementById('toolDescription').value = tool.description;
    document.getElementById('toolModalTitle').innerText = 'Edit Tool';
    document.getElementById('toolModal').style.display = 'flex';
}

function openToolModal() {
    document.getElementById('toolForm').reset();
    document.getElementById('toolId').value = '';
    document.getElementById('toolModalTitle').innerText = 'Add New Tool';
    document.getElementById('toolModal').style.display = 'flex';
}

function closeToolModal() {
    document.getElementById('toolModal').style.display = 'none';
}

async function saveTool() {
    const tool = {
        id: document.getElementById('toolId').value || null,
        name: document.getElementById('toolName').value,
        category: document.getElementById('toolCategory').value,
        price: parseFloat(document.getElementById('toolPrice').value),
        quantity: parseInt(document.getElementById('toolQty').value),
        description: document.getElementById('toolDescription').value
    };

    const response = await fetch('/api/tools', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(tool)
    });

    if (response.ok) {
        closeToolModal();
        loadAllTools();
        fetchStats();
    }
}

async function deleteTool(id) {
    if (confirm('Delete this tool?')) {
        await fetch(`/api/tools/${id}`, { method: 'DELETE' });
        loadAllTools();
        fetchStats();
    }
}

async function loadSales() {
    const sales = await fetch('/api/sales').then(res => res.json());
    const tbody = document.querySelector('#salesTable tbody');
    tbody.innerHTML = '';
    sales.forEach(sale => {
        const itemName = sale.plant ? `🌿 ${sale.plant.name}` : sale.tool ? `🛠️ ${sale.tool.name}` : `🌱 ${sale.seed.name}`;
        const row = `<tr>
            <td>${new Date(sale.saleDate).toLocaleDateString()}</td>
            <td>${itemName}</td>
            <td>${sale.quantity}</td>
            <td>$${sale.totalPrice.toFixed(2)}</td>
        </tr>`;
        tbody.innerHTML += row;
    });
}

async function loadInventory() {
    const plants = await fetch('/api/plants').then(res => res.json());
    const tbody = document.querySelector('#inventoryTable tbody');
    tbody.innerHTML = '';
    plants.forEach(plant => {
        const row = `<tr>
            <td>${plant.name}</td>
            <td>${plant.category}</td>
            <td>${plant.quantity}</td>
            <td><span style="color: ${plant.quantity < 10 ? '#e74c3c' : '#27ae60'}">${plant.quantity < 10 ? 'Low Stock' : 'In Stock'}</span></td>
        </tr>`;
        tbody.innerHTML += row;
    });
}

async function loadCustomers() {
    const customers = await fetch('/api/customers').then(res => res.json());
    const tbody = document.querySelector('#customersTable tbody');
    tbody.innerHTML = '';
    customers.forEach(c => {
        const row = `<tr>
            <td>${c.name}</td>
            <td>${c.contact}</td>
            <td>${c.email}</td>
            <td>${c.address}</td>
        </tr>`;
        tbody.innerHTML += row;
    });
}

async function loadAllPlants() {
    const plants = await fetch('/api/plants').then(res => res.json());
    const tbody = document.querySelector('#allPlantsTable tbody');
    tbody.innerHTML = '';
    plants.forEach(plant => {
        const row = `<tr>
            <td>${plant.name}</td>
            <td>${plant.category}</td>
            <td>$${plant.price}</td>
            <td>${plant.quantity}</td>
            <td>
                <button class="btn" style="background:#3498db; color:white;" onclick='editPlant(${JSON.stringify(plant)})'>Edit</button>
                <button class="btn" style="background:#e74c3c; color:white;" onclick="deletePlant(${plant.id})">Delete</button>
            </td>
        </tr>`;
        tbody.innerHTML += row;
    });
}

function openPlantModal() {
    document.getElementById('plantForm').reset();
    document.getElementById('plantId').value = '';
    document.getElementById('plantModalTitle').innerText = 'Add New Plant';
    document.getElementById('plantModal').style.display = 'flex';
}

function closePlantModal() {
    document.getElementById('plantModal').style.display = 'none';
}

function editPlant(plant) {
    document.getElementById('plantId').value = plant.id;
    document.getElementById('plantName').value = plant.name;
    document.getElementById('plantCategory').value = plant.category;
    document.getElementById('plantPrice').value = plant.price;
    document.getElementById('plantQty').value = plant.quantity;
    document.getElementById('plantGrowthStage').value = plant.growthStage;
    document.getElementById('plantDescription').value = plant.description;
    document.getElementById('plantModalTitle').innerText = 'Edit Plant';
    document.getElementById('plantModal').style.display = 'flex';
}

async function savePlant() {
    const plant = {
        id: document.getElementById('plantId').value || null,
        name: document.getElementById('plantName').value,
        category: document.getElementById('plantCategory').value,
        price: parseFloat(document.getElementById('plantPrice').value),
        quantity: parseInt(document.getElementById('plantQty').value),
        growthStage: document.getElementById('plantGrowthStage').value,
        description: document.getElementById('plantDescription').value
    };

    const response = await fetch('/api/plants', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(plant)
    });

    if (response.ok) {
        closePlantModal();
        loadAllPlants();
        fetchStats();
    }
}

async function deletePlant(id) {
    if (confirm('Are you sure you want to delete this plant?')) {
        await fetch(`/api/plants/${id}`, { method: 'DELETE' });
        loadAllPlants();
        fetchStats();
    }
}

// ===== SEED CRUD =====
async function loadAllSeeds() {
    const seeds = await fetch('/api/seeds').then(res => res.json());
    const tbody = document.querySelector('#allSeedsTable tbody');
    tbody.innerHTML = '';
    seeds.forEach(seed => {
        const row = `<tr>
            <td>${seed.name}</td>
            <td>${seed.category}</td>
            <td>$${seed.price.toFixed(2)}</td>
            <td>${seed.quantity}</td>
            <td>
                <button class="btn" style="background:#3498db; color:white;" onclick='editSeed(${JSON.stringify(seed)})'>Edit</button>
                <button class="btn" style="background:#e74c3c; color:white;" onclick="deleteSeed(${seed.id})">Delete</button>
            </td>
        </tr>`;
        tbody.innerHTML += row;
    });
}

function openSeedModal() {
    document.getElementById('seedForm').reset();
    document.getElementById('seedId').value = '';
    document.getElementById('seedModalTitle').innerText = 'Add New Seed';
    document.getElementById('seedModal').style.display = 'flex';
}

function closeSeedModal() {
    document.getElementById('seedModal').style.display = 'none';
}

function editSeed(seed) {
    document.getElementById('seedId').value = seed.id;
    document.getElementById('seedName').value = seed.name;
    document.getElementById('seedCategory').value = seed.category;
    document.getElementById('seedPrice').value = seed.price;
    document.getElementById('seedQty').value = seed.quantity;
    document.getElementById('seedDescription').value = seed.description;
    document.getElementById('seedModalTitle').innerText = 'Edit Seed';
    document.getElementById('seedModal').style.display = 'flex';
}

async function saveSeed() {
    const seed = {
        id: document.getElementById('seedId').value || null,
        name: document.getElementById('seedName').value,
        category: document.getElementById('seedCategory').value,
        price: parseFloat(document.getElementById('seedPrice').value),
        quantity: parseInt(document.getElementById('seedQty').value),
        description: document.getElementById('seedDescription').value
    };

    const response = await fetch('/api/seeds', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(seed)
    });

    if (response.ok) {
        closeSeedModal();
        loadAllSeeds();
        fetchStats();
    }
}

async function deleteSeed(id) {
    if (confirm('Delete this seed?')) {
        await fetch(`/api/seeds/${id}`, { method: 'DELETE' });
        loadAllSeeds();
        fetchStats();
    }
}


// Initial Load
document.addEventListener('DOMContentLoaded', () => {
    fetchStats();
});
