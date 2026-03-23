# UI Design - Chemist Shop Management System

## Overview
This document describes the user interface design for the JavaFX-based desktop application.

## Design Principles

1. **Simplicity**: Clean, intuitive interface for easy navigation
2. **Efficiency**: Quick access to frequently used features
3. **Clarity**: Clear labels and visual feedback
4. **Consistency**: Uniform design patterns across all screens
5. **Responsiveness**: Smooth interactions and immediate feedback

## Color Scheme

```
Primary Color:     #2196F3 (Blue)
Secondary Color:   #4CAF50 (Green)
Accent Color:      #FF9800 (Orange)
Error Color:       #F44336 (Red)
Warning Color:     #FFC107 (Amber)
Background:        #FAFAFA (Light Gray)
Text Primary:      #212121 (Dark Gray)
Text Secondary:    #757575 (Medium Gray)
```

## Screen Layouts

### 1. Main Dashboard Screen

```
┌────────────────────────────────────────────────────────────────────┐
│  Chemist Shop Management System                    [_] [□] [X]     │
├────────────────────────────────────────────────────────────────────┤
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  📊 Dashboard                                                │  │
│  │                                                              │  │
│  │  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐     │  │
│  │  │ Total Meds   │  │ Low Stock    │  │ Expired      │     │  │
│  │  │    150       │  │     12       │  │      3       │     │  │
│  │  └──────────────┘  └──────────────┘  └──────────────┘     │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  🔍 Search: [_________________]  [🔍 Search]  [+ Add New]   │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  Medicine Inventory                                          │  │
│  ├──────┬─────────────┬──────────────┬────────┬─────┬─────────┤  │
│  │ Code │ Name        │ Manufacturer │ Expiry │ Qty │ Actions │  │
│  ├──────┼─────────────┼──────────────┼────────┼─────┼─────────┤  │
│  │ 8901 │ Paracetamol │ ABC Pharma   │ Jan 26 │ 100 │ [✏️] [🗑️]│  │
│  │ 8902 │ Amoxicillin │ XYZ Pharma   │ Aug 25 │  50 │ [✏️] [🗑️]│  │
│  │ 8903 │ Cough Syrup │ DEF Pharma   │ Mar 25 │  30 │ [✏️] [🗑️]│  │
│  │ ...  │ ...         │ ...          │ ...    │ ... │ ...     │  │
│  └──────┴─────────────┴──────────────┴────────┴─────┴─────────┘  │
│                                                                     │
│  [◀ Previous]  Page 1 of 10  [Next ▶]                             │
│                                                                     │
└────────────────────────────────────────────────────────────────────┘
```

### 2. Add Medicine Screen

```
┌────────────────────────────────────────────────────────────────────┐
│  Add New Medicine                                  [_] [□] [X]     │
├────────────────────────────────────────────────────────────────────┤
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  Basic Information                                           │  │
│  │                                                              │  │
│  │  Barcode *          [________________________]  [📷 Scan]   │  │
│  │  Medicine Name *    [________________________]              │  │
│  │  Manufacturer       [________________________]              │  │
│  │  Category           [▼ Select Category      ]              │  │
│  │  Description        [________________________]              │  │
│  │                     [________________________]              │  │
│  │                     [________________________]              │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  Dates                                                       │  │
│  │                                                              │  │
│  │  Manufacturing Date [📅 DD/MM/YYYY]                         │  │
│  │  Expiry Date *      [📅 DD/MM/YYYY]                         │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  Pricing & Stock                                             │  │
│  │                                                              │  │
│  │  MRP *              [__________] ₹                          │  │
│  │  Buying Price *     [__________] ₹                          │  │
│  │  Selling Price *    [__________] ₹                          │  │
│  │  GST Percentage     [__________] %                          │  │
│  │  Quantity *         [__________] units                      │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  * Required fields                                                 │
│                                                                     │
│  [💾 Save]  [🔄 Reset]  [❌ Cancel]                                │
│                                                                     │
└────────────────────────────────────────────────────────────────────┘
```

### 3. Edit Medicine Screen

```
┌────────────────────────────────────────────────────────────────────┐
│  Edit Medicine - Paracetamol 500mg                [_] [□] [X]     │
├────────────────────────────────────────────────────────────────────┤
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  Basic Information                                           │  │
│  │                                                              │  │
│  │  Barcode *          [8901234567890___________]  [📷 Scan]   │  │
│  │  Medicine Name *    [Paracetamol 500mg_______]              │  │
│  │  Manufacturer       [ABC Pharma______________]              │  │
│  │  Category           [▼ Tablet                ]              │  │
│  │  Description        [Pain reliever and fever_]              │  │
│  │                     [reducer_________________]              │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  Dates                                                       │  │
│  │                                                              │  │
│  │  Manufacturing Date [📅 15/01/2024]                         │  │
│  │  Expiry Date *      [📅 15/01/2026]                         │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  Pricing & Stock                                             │  │
│  │                                                              │  │
│  │  MRP *              [50.00______] ₹                         │  │
│  │  Buying Price *     [35.00______] ₹                         │  │
│  │  Selling Price *    [45.00______] ₹                         │  │
│  │  GST Percentage     [12.00______] %                         │  │
│  │  Quantity *         [100________] units                     │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  Created: 15/01/2024 10:30 AM  |  Last Updated: 10/03/2024 2:15 PM│
│                                                                     │
│  [💾 Update]  [🔄 Reset]  [❌ Cancel]                              │
│                                                                     │
└────────────────────────────────────────────────────────────────────┘
```

### 4. View Medicine Details Screen

```
┌────────────────────────────────────────────────────────────────────┐
│  Medicine Details - Paracetamol 500mg             [_] [□] [X]     │
├────────────────────────────────────────────────────────────────────┤
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  📦 Basic Information                                        │  │
│  │  ─────────────────────────────────────────────────────────  │  │
│  │  Barcode:           8901234567890                           │  │
│  │  Medicine Name:     Paracetamol 500mg                       │  │
│  │  Manufacturer:      ABC Pharma                              │  │
│  │  Category:          Tablet                                  │  │
│  │  Description:       Pain reliever and fever reducer         │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  📅 Date Information                                         │  │
│  │  ─────────────────────────────────────────────────────────  │  │
│  │  Manufacturing Date: 15/01/2024                             │  │
│  │  Expiry Date:        15/01/2026  ✅ Valid                   │  │
│  │  Days Until Expiry:  673 days                               │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  💰 Pricing Information                                      │  │
│  │  ─────────────────────────────────────────────────────────  │  │
│  │  MRP:               ₹50.00                                  │  │
│  │  Buying Price:      ₹35.00                                  │  │
│  │  Selling Price:     ₹45.00                                  │  │
│  │  GST Percentage:    12.00%                                  │  │
│  │  Profit per Unit:   ₹10.00                                  │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  📊 Stock Information                                        │  │
│  │  ─────────────────────────────────────────────────────────  │  │
│  │  Current Quantity:  100 units  ✅ In Stock                  │  │
│  │  Stock Value:       ₹3,500.00 (buying)                      │  │
│  │  Potential Revenue: ₹4,500.00 (selling)                     │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │  ℹ️ System Information                                       │  │
│  │  ─────────────────────────────────────────────────────────  │  │
│  │  Created:           15/01/2024 10:30 AM                     │  │
│  │  Last Updated:      10/03/2024 02:15 PM                     │  │
│  │  Status:            Active                                  │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  [✏️ Edit]  [🗑️ Delete]  [❌ Close]                                │
│                                                                     │
└────────────────────────────────────────────────────────────────────┘
```

### 5. Search Results Screen

```
┌────────────────────────────────────────────────────────────────────┐
│  Search Results                                    [_] [□] [X]     │
├────────────────────────────────────────────────────────────────────┤
│                                                                     │
│  🔍 Search: [paracetamol_________]  [🔍 Search]  [🔄 Clear]       │
│                                                                     │
│  Found 3 results for "paracetamol"                                 │
│                                                                     │
│  ┌─────────────────────────────────────────────────────────────┐  │
│  │ 1. Paracetamol 500mg                                         │  │
│  │    Barcode: 8901234567890  |  ABC Pharma                     │  │
│  │    Expiry: 15/01/2026  |  Qty: 100  |  Price: ₹45.00        │  │
│  │    [👁️ View]  [✏️ Edit]                                       │  │
│  ├─────────────────────────────────────────────────────────────┤  │
│  │ 2. Paracetamol 650mg                                         │  │
│  │    Barcode: 8901234567895  |  XYZ Pharma                     │  │
│  │    Expiry: 20/06/2025  |  Qty: 75  |  Price: ₹55.00         │  │
│  │    [👁️ View]  [✏️ Edit]                                       │  │
│  ├─────────────────────────────────────────────────────────────┤  │
│  │ 3. Paracetamol Syrup 60ml                                    │  │
│  │    Barcode: 8901234567898  |  DEF Pharma                     │  │
│  │    Expiry: 10/12/2025  |  Qty: 40  |  Price: ₹65.00         │  │
│  │    [👁️ View]  [✏️ Edit]                                       │  │
│  └─────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  [❌ Close]                                                         │
│                                                                     │
└────────────────────────────────────────────────────────────────────┘
```

## UI Components

### 1. Dashboard Cards
```
┌──────────────────┐
│  📊 Total Meds   │
│                  │
│      150         │
│                  │
│  ▲ 5 this week   │
└──────────────────┘
```

### 2. Status Indicators

**Stock Status:**
- 🟢 In Stock (quantity > 10)
- 🟡 Low Stock (quantity 1-10)
- 🔴 Out of Stock (quantity = 0)

**Expiry Status:**
- ✅ Valid (expiry > 30 days)
- ⚠️ Expiring Soon (expiry 1-30 days)
- ❌ Expired (expiry < today)

### 3. Action Buttons

```
Primary:   [💾 Save]     - Blue background
Secondary: [🔄 Reset]    - Gray background
Danger:    [🗑️ Delete]   - Red background
Success:   [✅ Confirm]  - Green background
Info:      [👁️ View]     - Light blue background
```

### 4. Form Validation

**Valid Input:**
```
Medicine Name *  [Paracetamol 500mg_______] ✅
```

**Invalid Input:**
```
Medicine Name *  [___________________________] ❌
                 ⚠️ Medicine name is required
```

**Warning:**
```
Selling Price *  [30.00______] ⚠️
                 ⚠️ Selling price is less than buying price
```

## Responsive Design

### Window Sizes
- **Minimum**: 1024x768
- **Recommended**: 1280x800
- **Maximum**: Unlimited (scales appropriately)

### Font Sizes
- **Headings**: 18-24px
- **Body Text**: 14px
- **Labels**: 12px
- **Small Text**: 10px

## Keyboard Shortcuts

| Shortcut | Action |
|----------|--------|
| Ctrl+N | Add New Medicine |
| Ctrl+F | Focus Search Box |
| Ctrl+S | Save Current Form |
| Ctrl+R | Refresh List |
| Esc | Close Dialog/Cancel |
| Enter | Submit Form/Search |
| F5 | Refresh Data |

## Accessibility Features

1. **Tab Navigation**: All form fields accessible via Tab key
2. **Keyboard Shortcuts**: Common actions available via keyboard
3. **Clear Labels**: All fields have descriptive labels
4. **Error Messages**: Clear, actionable error messages
5. **Visual Feedback**: Immediate feedback for user actions
6. **Color Contrast**: High contrast for readability

## Dialog Boxes

### Confirmation Dialog
```
┌─────────────────────────────────────┐
│  ⚠️ Confirm Delete                  │
├─────────────────────────────────────┤
│                                     │
│  Are you sure you want to delete    │
│  "Paracetamol 500mg"?               │
│                                     │
│  This action cannot be undone.      │
│                                     │
│  [🗑️ Delete]  [❌ Cancel]           │
│                                     │
└─────────────────────────────────────┘
```

### Success Message
```
┌─────────────────────────────────────┐
│  ✅ Success                          │
├─────────────────────────────────────┤
│                                     │
│  Medicine added successfully!       │
│                                     │
│  [✅ OK]                             │
│                                     │
└─────────────────────────────────────┘
```

### Error Message
```
┌─────────────────────────────────────┐
│  ❌ Error                            │
├─────────────────────────────────────┤
│                                     │
│  Failed to save medicine.           │
│  Barcode already exists.            │
│                                     │
│  [✅ OK]                             │
│                                     │
└─────────────────────────────────────┘
```

## CSS Styling Guidelines

### Button Styles
```css
.primary-button {
    -fx-background-color: #2196F3;
    -fx-text-fill: white;
    -fx-padding: 10px 20px;
    -fx-font-size: 14px;
    -fx-cursor: hand;
}

.primary-button:hover {
    -fx-background-color: #1976D2;
}

.danger-button {
    -fx-background-color: #F44336;
    -fx-text-fill: white;
}

.danger-button:hover {
    -fx-background-color: #D32F2F;
}
```

### Table Styles
```css
.table-view {
    -fx-background-color: white;
    -fx-border-color: #E0E0E0;
}

.table-row-cell:selected {
    -fx-background-color: #E3F2FD;
}

.table-row-cell:hover {
    -fx-background-color: #F5F5F5;
}
```

### Form Styles
```css
.text-field {
    -fx-padding: 8px;
    -fx-border-color: #BDBDBD;
    -fx-border-radius: 4px;
}

.text-field:focused {
    -fx-border-color: #2196F3;
    -fx-border-width: 2px;
}

.text-field.error {
    -fx-border-color: #F44336;
}
```

## Future UI Enhancements

1. **Dark Mode**: Toggle between light and dark themes
2. **Dashboard Charts**: Visual charts for sales and inventory
3. **Notifications**: Toast notifications for important events
4. **Print Support**: Print medicine labels and reports
5. **Export**: Export data to Excel/PDF
6. **Advanced Filters**: Multi-criteria filtering
7. **Batch Operations**: Select multiple items for bulk actions
8. **Barcode Scanner Integration**: Real-time scanner input