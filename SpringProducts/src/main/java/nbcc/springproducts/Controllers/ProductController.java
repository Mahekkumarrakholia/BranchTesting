package nbcc.springproducts.Controllers;

import nbcc.springproducts.entities.Product;
import nbcc.springproducts.repositories.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping({"/", "/products"})
    public String getAll(Model model) {

        List<Product> products = productRepository.findAll();

        model.addAttribute("products", products);

        return "products";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("product", new Product());
        return "create";
    }

    @PostMapping("/create")
    public String create(Product product) {
        productRepository.insert(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable("id") int id) {

        Product product = productRepository.get(id);
        model.addAttribute("product", product);
        return "edit";
    }

    //@PostMapping("/edit")
    @PostMapping("/edit/{id}")
    public String edit(Product product) {
        productRepository.update(product);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String delete(Model model, @PathVariable("id") int id) {

        Product product = productRepository.get(id);
        model.addAttribute("product", product);

        return "delete";
    }

    @PostMapping("delete/{id}")
    public String delete(@PathVariable("id")  int id) {

        productRepository.deleteById(id);

        return "redirect:/products";
    }

    @GetMapping("/detail/{id}")
    public String details(@PathVariable("id") int id, Model model) {
        Product  product = productRepository.get(id);
        model.addAttribute("product", product);
        return "detail";
    }
}

