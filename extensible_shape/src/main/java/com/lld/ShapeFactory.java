package com.lld;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class ShapeFactory {
    private static final Map<String, Function<double[], Shape>> registry = new HashMap<>();

    static {
        registry.put("CIRCLE", (d) -> new Circle(d[0]));
        registry.put("RECTANGLE", (d) -> new Rectangle(d[0], d[1]));
    }

    static void register(String shapeType, Function<double[], Shape> function) {
        registry.put(shapeType.toUpperCase(), function);
    }

    static Shape getShape(String type, double... args) {
        return registry.get(type).apply(args);
    }

}
