# VetCare Plus - UI Guide

## Overview

The VetCare Plus System now includes a modern, responsive web-based user interface built with Thymeleaf and Spring Boot. This guide will help you navigate and use the UI effectively.

## Accessing the Application

1. **Start the Application**:
   ```bash
   ./mvnw spring-boot:run
   ```

2. **Open in Browser**:
   - Navigate to: `http://localhost:8080`
   - You will be automatically redirected to the medicines list page

## Features

### 1. Dashboard / Medicine List
**URL**: `http://localhost:8080/medicines`

**Features**:
- View all medicines in a clean, organized table
- Statistics cards showing:
  - Total medicines count
  - Low stock medicines count
  - Expired medicines count
- Search medicines by name
- Filter medicines by:
  - All medicines
  - Expired medicines
  - Low stock medicines
  - Out of stock medicines
- Quick actions: View, Edit, Delete

**Status Indicators**:
- **Green Badge**: Valid/In Stock
- **Yellow Badge**: Expiring Soon/Low Stock
- **Red Badge**: Expired/Out of Stock

### 2. Add New Medicine
**URL**: `http://localhost:8080/medicines/new`

**Form Sections**:
1. **Basic Information**:
   - Barcode (required, unique)
   - Medicine Name (required)
   - Manufacturer
   - Category

2. **Dates**:
   - Manufacturing Date
   - Expiry Date (required)

3. **Pricing**:
   - MRP (required)
   - Buying Price (required)
   - Selling Price (required)
   - GST Percentage

4. **Stock & Status**:
   - Quantity (required)
   - Status (Active/Inactive)

5. **Additional Information**:
   - Description

**Validation**:
- All required fields are validated
- Barcode must be unique
- Prices must be positive numbers
- Dates must be valid
- Real-time error messages displayed

### 3. Edit Medicine
**URL**: `http://localhost:8080/medicines/edit/{id}`

- Pre-filled form with existing medicine data
- Same validation as add form
- Updates existing medicine record

### 4. View Medicine Details
**URL**: `http://localhost:8080/medicines/view/{id}`

**Displays**:
- All medicine information in organized sections
- Status badges (Expiry Status, Stock Status, Active/Inactive)
- Calculated fields:
  - Profit per unit
  - Stock value
  - Potential revenue
- Timestamps (Created At, Last Updated)
- Quick actions: Edit, Delete, Back to List

### 5. Search & Filter

**Search**:
- Search by medicine name (partial match supported)
- Real-time search results

**Filters**:
- **All**: Shows all active medicines
- **Expired**: Shows medicines past expiry date
- **Low Stock**: Shows medicines with quantity < 10
- **Out of Stock**: Shows medicines with quantity = 0

## UI Components

### Navigation Bar
- **Brand Logo**: Click to return to medicine list
- **All Medicines**: View all medicines
- **Add Medicine**: Quick access to add new medicine
- **Expired**: Filter expired medicines
- **Low Stock**: Filter low stock medicines

### Statistics Cards
- **Total Medicines**: Count of all active medicines
- **Low Stock**: Count of medicines with quantity < 10 (Yellow)
- **Expired**: Count of expired medicines (Red)

### Action Buttons
- **👁️ View**: View detailed information
- **✏️ Edit**: Edit medicine details
- **🗑️ Delete**: Delete medicine (with confirmation)

## Responsive Design

The UI is fully responsive and works on:
- Desktop computers
- Tablets
- Mobile phones

**Mobile Features**:
- Collapsible navigation
- Stacked form fields
- Horizontal scrolling for tables
- Touch-friendly buttons

## Color Coding

### Status Badges
- **Green**: Valid, In Stock, Active
- **Yellow**: Expiring Soon, Low Stock
- **Red**: Expired, Out of Stock
- **Gray**: Inactive

### Buttons
- **Blue**: Primary actions (Add, Update, Save)
- **Gray**: Secondary actions (Cancel, Back)
- **Red**: Destructive actions (Delete)

## Keyboard Shortcuts

- **Tab**: Navigate between form fields
- **Enter**: Submit forms
- **Esc**: Cancel operations (in some browsers)

## Tips for Best Use

1. **Regular Monitoring**:
   - Check the dashboard statistics regularly
   - Monitor expired and low stock medicines

2. **Data Entry**:
   - Use unique barcodes for each medicine
   - Fill in all required fields
   - Double-check expiry dates

3. **Search Efficiency**:
   - Use partial names for quick searches
   - Use filters to narrow down results

4. **Stock Management**:
   - Update quantities regularly
   - Mark medicines as inactive instead of deleting

5. **Data Safety**:
   - Confirm before deleting medicines
   - Keep backup of important data

## Troubleshooting

### Page Not Loading
- Ensure the application is running on port 8080
- Check if another application is using port 8080
- Clear browser cache and reload

### Form Validation Errors
- Check all required fields are filled
- Ensure barcode is unique
- Verify date formats are correct
- Ensure prices are positive numbers

### Search Not Working
- Check if search term is spelled correctly
- Try partial name searches
- Clear search and try again

### Styling Issues
- Clear browser cache
- Ensure CSS file is loaded (check browser console)
- Try a different browser

## Browser Compatibility

**Recommended Browsers**:
- Google Chrome (latest)
- Mozilla Firefox (latest)
- Safari (latest)
- Microsoft Edge (latest)

**Minimum Requirements**:
- JavaScript enabled
- CSS3 support
- HTML5 support

## Accessibility

The UI includes:
- Semantic HTML elements
- ARIA labels where needed
- Keyboard navigation support
- Clear visual indicators
- Readable fonts and colors
- Responsive design for all devices

## Future Enhancements

Planned features:
- Bulk import/export
- Advanced filtering options
- Reporting and analytics
- Print functionality
- Dark mode
- Multi-language support

## Support

For issues or questions:
1. Check this guide
2. Review the main README.md
3. Check application logs
4. Verify database connectivity

## Quick Reference

| Action | URL | Method |
|--------|-----|--------|
| List all medicines | `/medicines` | GET |
| Add new medicine | `/medicines/new` | GET |
| Save new medicine | `/medicines` | POST |
| View medicine | `/medicines/view/{id}` | GET |
| Edit medicine | `/medicines/edit/{id}` | GET |
| Update medicine | `/medicines/edit/{id}` | POST |
| Delete medicine | `/medicines/delete/{id}` | POST |
| Search medicines | `/medicines/search?name={query}` | GET |
| Expired medicines | `/medicines/expired` | GET |
| Low stock medicines | `/medicines/low-stock` | GET |
| Out of stock medicines | `/medicines/out-of-stock` | GET |

---

**Note**: This UI is designed for desktop use but is fully responsive for mobile devices. For the best experience, use a modern web browser with JavaScript enabled.