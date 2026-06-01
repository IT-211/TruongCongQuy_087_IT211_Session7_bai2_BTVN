package com.re.ss7.transaction.service;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(String name) {
        System.out.println("SẢN PHẨM ĐÃ ĐƯỢC THÊM THÀNH CÔNG: " + name);
    }
}
