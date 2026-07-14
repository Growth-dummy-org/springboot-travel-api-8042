package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TravelService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Travel> items = new ArrayList<>();
    private long seq = 0;

    public List<Travel> findAll() {
        return items;
    }

    public Travel create(String name) {
        Travel item = new Travel(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Travel item) {
        System.out.println("created travel " + item.getId());
    }
}
