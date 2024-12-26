package org.example.service.DI;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

public class DependencyInjector {
    private static final Map<Class<?>, Object> componentRegistry = new HashMap<>();

    public static void registerComponent(Class<?> componentClass) throws Exception {
        Constructor<?> constructor = componentClass.getDeclaredConstructor();
        Object instance = constructor.newInstance();
        componentRegistry.put(componentClass, instance);
    }

    public static void inject(Object component) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        for (Field field : component.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Inject.class)) {
                Constructor<?> constructor = field.getType().getDeclaredConstructor();
                Object object = constructor.newInstance();
                boolean isAccessible = field.canAccess(component);
                field.setAccessible(true);
                field.set(component, object);
                field.setAccessible(isAccessible);
            }
        }
    }
}
