package com.re.ex4.controller;

import com.re.ex4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("legacyControllerBai1")
public class LegacyController {
    private OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping("/bai2/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/bai3/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable("id") Long id) {
        return "Chi tiet don hang so" + id;
    }


    @GetMapping("/bai2/menu")
    @ResponseBody
    public String getMenu(@RequestParam(value = "category", required = false, defaultValue = "chay") String category) {
        return "menu duoc lay";
    }

    @GetMapping("/bai4/menu")
    public String getMenu4(@RequestParam("category") String category, @RequestParam("limit") int limit, ModelMap modelMap) {

        modelMap.addAttribute("message", "category: " + category + ", limit: " + limit + ". Tìm kiếm thành công");
        return "productList";
    }
}

