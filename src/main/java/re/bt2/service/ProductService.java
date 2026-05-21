package re.bt2.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(String name) {

        System.out.println("Đã thêm sản phẩm: " + name);
    }
}