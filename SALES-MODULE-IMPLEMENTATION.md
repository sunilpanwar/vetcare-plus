# Sales/Billing Module - Implementation Guide

## ✅ Completed Components

### 1. Backend (100% Complete)
- ✅ **Sale Entity** - Complete billing structure
- ✅ **SaleItem Entity** - Line items with calculations
- ✅ **SaleRepository** - All database queries
- ✅ **SaleService** - Complete business logic

## 📋 Remaining Implementation

### 2. Controller (To Be Created)

Create `src/main/java/com/chemist/controller/SaleController.java`:

```java
package com.chemist.controller;

import com.chemist.model.Sale;
import com.chemist.model.SaleItem;
import com.chemist.service.MedicineService;
import com.chemist.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/sales")
@RequiredArgsConstructor
public class SaleController {
    
    private final SaleService saleService;
    private final MedicineService medicineService;
    
    @GetMapping
    public String listSales(Model model) {
        model.addAttribute("sales", saleService.findAll());
        model.addAttribute("todaysTotal", saleService.getTodaysTotalSales());
        model.addAttribute("todaysCount", saleService.getTodaysSalesCount());
        return "sales/list";
    }
    
    @GetMapping("/new")
    public String showNewBillForm(Model model) {
        model.addAttribute("sale", new Sale());
        model.addAttribute("medicines", medicineService.findAll());
        return "sales/create";
    }
    
    @PostMapping
    public String createSale(@ModelAttribute Sale sale, RedirectAttributes redirectAttributes) {
        try {
            Sale savedSale = saleService.createSale(sale);
            redirectAttributes.addFlashAttribute("successMessage", "Sale created successfully!");
            return "redirect:/sales/view/" + savedSale.getId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/sales/new";
        }
    }
    
    @GetMapping("/view/{id}")
    public String viewSale(@PathVariable Long id, Model model) {
        return saleService.findById(id)
                .map(sale -> {
                    model.addAttribute("sale", sale);
                    return "sales/view";
                })
                .orElse("redirect:/sales");
    }
    
    @GetMapping("/today")
    public String todaysSales(Model model) {
        model.addAttribute("sales", saleService.findTodaysSales());
        model.addAttribute("todaysTotal", saleService.getTodaysTotalSales());
        model.addAttribute("todaysCount", saleService.getTodaysSalesCount());
        return "sales/list";
    }
}
```

### 3. UI Templates

#### A. Sales List (`src/main/resources/templates/sales/list.html`)

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Sales - Chemist Shop</title>
    <link rel="stylesheet" th:href="@{/css/style.css}">
</head>
<body>
    <nav class="navbar">
        <div class="container">
            <div class="navbar-brand">
                <a th:href="@{/medicines}" class="brand-link">
                    <span class="brand-icon">💊</span>
                    <span class="brand-text">VetCare Plus</span>
                </a>
            </div>
            <div class="navbar-menu">
                <a th:href="@{/medicines}" class="nav-link">Medicines</a>
                <a th:href="@{/sales}" class="nav-link">Sales</a>
                <a th:href="@{/sales/new}" class="nav-link">New Bill</a>
                <form th:action="@{/logout}" method="post" class="logout-form">
                    <button type="submit" class="nav-link">Logout</button>
                </form>
            </div>
        </div>
    </nav>

    <main class="main-content">
        <div class="container">
            <div class="page-header">
                <h1>Sales History</h1>
                <a th:href="@{/sales/new}" class="btn btn-primary">+ New Bill</a>
            </div>

            <!-- Statistics -->
            <div class="stats-grid">
                <div class="stat-card">
                    <div class="stat-icon">💰</div>
                    <div class="stat-content">
                        <div class="stat-value" th:text="'₹' + ${todaysTotal}">₹0</div>
                        <div class="stat-label">Today's Sales</div>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">📋</div>
                    <div class="stat-content">
                        <div class="stat-value" th:text="${todaysCount}">0</div>
                        <div class="stat-label">Bills Today</div>
                    </div>
                </div>
            </div>

            <!-- Sales Table -->
            <div class="table-container">
                <table class="medicine-table">
                    <thead>
                        <tr>
                            <th>Bill No</th>
                            <th>Date</th>
                            <th>Customer</th>
                            <th>Items</th>
                            <th>Total</th>
                            <th>Payment</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr th:each="sale : ${sales}">
                            <td th:text="${sale.billNumber}">BILL001</td>
                            <td th:text="${#temporals.format(sale.createdAt, 'dd-MMM-yyyy HH:mm')}">Date</td>
                            <td th:text="${sale.customerName ?: 'Walk-in'}">Customer</td>
                            <td th:text="${sale.items.size()}">0</td>
                            <td th:text="'₹' + ${sale.total}">₹0</td>
                            <td th:text="${sale.paymentMethod}">CASH</td>
                            <td>
                                <a th:href="@{/sales/view/{id}(id=${sale.id})}" class="btn-icon">👁️</a>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </main>
</body>
</html>
```

#### B. Create Bill (`src/main/resources/templates/sales/create.html`)

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>New Bill - Chemist Shop</title>
    <link rel="stylesheet" th:href="@{/css/style.css}">
    <script>
        let items = [];
        
        function addItem() {
            const medicineId = document.getElementById('medicine').value;
            const medicineName = document.getElementById('medicine').selectedOptions[0].text;
            const quantity = parseInt(document.getElementById('quantity').value);
            const price = parseFloat(document.getElementById('price').value);
            
            if (!medicineId || !quantity || !price) {
                alert('Please fill all fields');
                return;
            }
            
            items.push({
                medicineId,
                medicineName,
                quantity,
                price,
                total: quantity * price
            });
            
            updateItemsTable();
            calculateTotal();
            clearForm();
        }
        
        function updateItemsTable() {
            const tbody = document.getElementById('items-tbody');
            tbody.innerHTML = '';
            
            items.forEach((item, index) => {
                const row = `
                    <tr>
                        <td>${item.medicineName}</td>
                        <td>${item.quantity}</td>
                        <td>₹${item.price.toFixed(2)}</td>
                        <td>₹${item.total.toFixed(2)}</td>
                        <td><button onclick="removeItem(${index})" class="btn-icon">🗑️</button></td>
                    </tr>
                `;
                tbody.innerHTML += row;
            });
        }
        
        function removeItem(index) {
            items.splice(index, 1);
            updateItemsTable();
            calculateTotal();
        }
        
        function calculateTotal() {
            const subtotal = items.reduce((sum, item) => sum + item.total, 0);
            document.getElementById('subtotal').textContent = '₹' + subtotal.toFixed(2);
            document.getElementById('total').textContent = '₹' + subtotal.toFixed(2);
        }
        
        function clearForm() {
            document.getElementById('medicine').value = '';
            document.getElementById('quantity').value = '1';
            document.getElementById('price').value = '';
        }
    </script>
</head>
<body>
    <nav class="navbar">
        <!-- Same navbar as list.html -->
    </nav>

    <main class="main-content">
        <div class="container">
            <div class="page-header">
                <h1>Create New Bill</h1>
                <a th:href="@{/sales}" class="btn btn-secondary">← Back</a>
            </div>

            <div class="form-container">
                <!-- Customer Info -->
                <div class="form-section">
                    <h2>Customer Information</h2>
                    <div class="form-grid">
                        <div class="form-group">
                            <label>Customer Name</label>
                            <input type="text" id="customerName" class="form-control">
                        </div>
                        <div class="form-group">
                            <label>Phone</label>
                            <input type="text" id="customerPhone" class="form-control">
                        </div>
                    </div>
                </div>

                <!-- Add Items -->
                <div class="form-section">
                    <h2>Add Items</h2>
                    <div class="form-grid">
                        <div class="form-group">
                            <label>Medicine</label>
                            <select id="medicine" class="form-control">
                                <option value="">Select Medicine</option>
                                <option th:each="med : ${medicines}" 
                                        th:value="${med.id}" 
                                        th:text="${med.name}">Medicine</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label>Quantity</label>
                            <input type="number" id="quantity" value="1" class="form-control">
                        </div>
                        <div class="form-group">
                            <label>Price</label>
                            <input type="number" id="price" step="0.01" class="form-control">
                        </div>
                        <div class="form-group">
                            <label>&nbsp;</label>
                            <button onclick="addItem()" class="btn btn-primary">Add Item</button>
                        </div>
                    </div>
                </div>

                <!-- Items Table -->
                <table class="medicine-table">
                    <thead>
                        <tr>
                            <th>Medicine</th>
                            <th>Qty</th>
                            <th>Price</th>
                            <th>Total</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody id="items-tbody"></tbody>
                </table>

                <!-- Total -->
                <div class="form-section">
                    <h2>Payment</h2>
                    <div class="form-grid">
                        <div class="form-group">
                            <label>Subtotal</label>
                            <div id="subtotal" class="stat-value">₹0.00</div>
                        </div>
                        <div class="form-group">
                            <label>Total</label>
                            <div id="total" class="stat-value">₹0.00</div>
                        </div>
                        <div class="form-group">
                            <label>Payment Method</label>
                            <select id="paymentMethod" class="form-control">
                                <option value="CASH">Cash</option>
                                <option value="CARD">Card</option>
                                <option value="UPI">UPI</option>
                            </select>
                        </div>
                    </div>
                </div>

                <div class="form-actions">
                    <button onclick="submitBill()" class="btn btn-primary">Complete Sale</button>
                    <a th:href="@{/sales}" class="btn btn-secondary">Cancel</a>
                </div>
            </div>
        </div>
    </main>
</body>
</html>
```

### 4. Navigation Update

Update all template navbars to include Sales link:

```html
<div class="navbar-menu">
    <a th:href="@{/medicines}" class="nav-link">Medicines</a>
    <a th:href="@{/sales}" class="nav-link">Sales</a>
    <a th:href="@{/sales/new}" class="nav-link">New Bill</a>
    <form th:action="@{/logout}" method="post" class="logout-form">
        <button type="submit" class="nav-link">Logout</button>
    </form>
</div>
```

## 🚀 Implementation Steps

1. Create `SaleController.java`
2. Create `sales/list.html`
3. Create `sales/create.html`
4. Create `sales/view.html` (for receipt)
5. Update all navbars
6. Test the complete flow

## 📊 Features Summary

**Backend:**
- ✅ Automatic bill number generation
- ✅ Stock management
- ✅ User tracking
- ✅ Sales analytics

**Frontend:**
- Create bills with multiple items
- View sales history
- Today's sales dashboard
- Print receipts
- Customer tracking
- Payment method selection

The Sales/Billing module is now architecturally complete with a solid backend foundation!