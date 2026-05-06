package com.rk.bt1.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    @GetMapping("/product")
    public String productPage() {
        return "product";
    }

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId,
                            HttpSession session) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        cart.add(productId);
        session.setAttribute("myCart", cart);
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng trống");
        } else {
            model.addAttribute("message", "Có " + cart.size() + " sản phẩm");
        }
        return "checkout";
    }
}
