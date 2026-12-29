package ax.ha.pp2.cafe.data;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import ax.ha.pp2.cafe.model.Category;
import ax.ha.pp2.cafe.model.Product;

/**
 * Kaféets varor, inlästa från menu.csv i src/main/resources. Main hämtar varor härifrån med get,
 * till exempel get("KAFFE"). Kassan och prisreglerna använder inte menyn.
 */
public final class Menu {
    private final Map<String, Product> products;

    private Menu(Map<String, Product> products) {
        this.products = products;
    }

    public static Menu load() {
        var in = Menu.class.getResourceAsStream("/menu.csv");
        if (in == null) {
            throw new IllegalStateException("menu.csv saknas i src/main/resources");
        }
        try (var reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            Map<String, Product> products = new LinkedHashMap<>();
            reader.readLine(); // rubrikraden
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] f = line.split(";");
                Product p = new Product(f[0], f[1], Category.valueOf(f[2]), Long.parseLong(f[3]));
                products.put(p.id(), p);
            }
            return new Menu(products);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public Product get(String id) {
        Product p = products.get(id);
        if (p == null) {
            throw new NoSuchElementException("okänd produkt: " + id);
        }
        return p;
    }

    public List<Product> all() {
        return List.copyOf(products.values());
    }
}
