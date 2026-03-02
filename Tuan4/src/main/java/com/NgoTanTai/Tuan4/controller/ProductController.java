package com.NgoTanTai.Tuan4.controller;

import com.NgoTanTai.Tuan4.model.Category;
import com.NgoTanTai.Tuan4.model.Product;
import com.NgoTanTai.Tuan4.repository.CategoryRepository;
import com.NgoTanTai.Tuan4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // Hiển thị danh sách sản phẩm
    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "product/products"; // Trỏ đúng vào thư mục product, file products.html
    }

    // Hiển thị form thêm mới
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepository.findAll());
        return "product/create";
    }

    // Lưu sản phẩm mới (Đã sửa lỗi 400 Bad Request)
    @PostMapping("/create")
    public String saveProduct(@ModelAttribute("product") Product product, @RequestParam("categoryId") Integer categoryId) {
        Category category = categoryRepository.findById(categoryId).orElse(null);
        product.setCategory(category);

        productRepository.save(product);
        return "redirect:/products";
    }

    // Hiển thị form sửa sản phẩm
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryRepository.findAll());
        return "product/edit";
    }

    // Cập nhật sản phẩm (Đã sửa lỗi 400 Bad Request)
    @PostMapping("/edit/{id}")
    public String updateProduct(@PathVariable("id") Integer id, @ModelAttribute("product") Product product, @RequestParam("categoryId") Integer categoryId) {
        product.setId(id);

        Category category = categoryRepository.findById(categoryId).orElse(null);
        product.setCategory(category);

        productRepository.save(product);
        return "redirect:/products";
    }

    // Xóa sản phẩm
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        productRepository.delete(product);
        return "redirect:/products";
    }
}