package com.example.inventory.web;

import com.example.inventory.model.Category;
import com.example.inventory.model.Product;
import com.example.inventory.model.Supplier;
import com.example.inventory.service.CategoryService;
import com.example.inventory.service.ProductService;
import com.example.inventory.service.ReportService;
import com.example.inventory.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class WebController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private SupplierService supplierService;

    @Autowired
    private ReportService reportService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Map<String, Object> summary = reportService.getInventorySummary();
        Map<Long, java.math.BigDecimal> valueByCategory = reportService.getValueByCategory();
        List<Category> categories = categoryService.getAllCategories();

        model.addAttribute("summary", summary);
        model.addAttribute("valueByCategory", valueByCategory);
        model.addAttribute("categoriesCount", categories.size());

        return "dashboard";
    }

    @GetMapping("/products")
    public String products(Model model) {
        List<Product> products = productService.getAllProducts();
        List<Category> categories = categoryService.getAllCategories();
        List<Supplier> suppliers = supplierService.getAllSuppliers();

        model.addAttribute("products", products);
        model.addAttribute("categories", categories);
        model.addAttribute("suppliers", suppliers);

        return "products";
    }

    @GetMapping("/categories")
    public String categories(Model model) {
        List<Category> categories = categoryService.getAllCategories();
        model.addAttribute("categories", categories);
        return "categories";
    }

    @GetMapping("/suppliers")
    public String suppliers(Model model) {
        List<Supplier> suppliers = supplierService.getAllSuppliers();
        model.addAttribute("suppliers", suppliers);
        return "suppliers";
    }

    @GetMapping("/stock")
    public String stockMovements(Model model) {
        // This would show stock movements - for now just return the template
        return "stock";
    }

    @GetMapping("/reports")
    public String reports(Model model) {
        Map<String, Object> summary = reportService.getInventorySummary();
        Map<Long, java.math.BigDecimal> valueByCategory = reportService.getValueByCategory();

        model.addAttribute("summary", summary);
        model.addAttribute("valueByCategory", valueByCategory);

        return "reports";
    }
}