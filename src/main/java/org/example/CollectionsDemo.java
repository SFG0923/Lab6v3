package org.example;

import java.util.*;

public class CollectionsDemo {

    // 1. Количество строк, у которых первый символ совпадает с заданным
    public static long countStringsStartingWith(List<String> strings, char ch) {
        if (strings == null) throw new IllegalArgumentException("Список строк не может быть null");
        return strings.stream()
                .filter(s -> s != null && !s.isEmpty() && s.charAt(0) == ch)
                .count();
    }

    // 2. Список однофамильцев
    public static List<Human> getSameLastName(List<Human> humans, Human target) {
        if (humans == null || target == null) throw new IllegalArgumentException("Список и целевой человек не могут быть null");
        List<Human> result = new ArrayList<>();
        for (Human h : humans) {
            if (h != null && h.getLastName().equals(target.getLastName())) {
                result.add(h);
            }
        }
        return result;
    }

    // 3. Копия списка без заданного человека (глубокое копирование)
    public static List<Human> copyWithoutHuman(List<Human> humans, Human target) {
        if (humans == null || target == null) throw new IllegalArgumentException("Список и целевой человек не могут быть null");
        List<Human> copy = new ArrayList<>();
        for (Human h : humans) {
            if (h != null && !h.equals(target)) {
                copy.add(new Human(h.getLastName(), h.getFirstName(), h.getPatronymic(), h.getAge()));
            }
        }
        return copy;
    }

    // 4. Список множеств, не пересекающихся с заданным
    public static List<Set<Integer>> getNonIntersectingSets(List<Set<Integer>> sets, Set<Integer> target) {
        if (sets == null || target == null) throw new IllegalArgumentException("Список множеств и целевое множество не могут быть null");
        List<Set<Integer>> result = new ArrayList<>();
        for (Set<Integer> set : sets) {
            if (set != null) {
                boolean intersect = false;
                for (Integer num : target) {
                    if (set.contains(num)) {
                        intersect = true;
                        break;
                    }
                }
                if (!intersect) result.add(set);
            }
        }
        return result;
    }

    // 5. Множество людей с максимальным возрастом
    public static Set<Human> getMaxAgePeople(List<? extends Human> people) {
        if (people == null || people.isEmpty()) throw new IllegalArgumentException("Список людей не может быть null или пустым");
        int maxAge = Integer.MIN_VALUE;
        for (Human h : people) {
            if (h != null && h.getAge() > maxAge) maxAge = h.getAge();
        }
        Set<Human> result = new HashSet<>();
        for (Human h : people) {
            if (h != null && h.getAge() == maxAge) result.add(h);
        }
        return result;
    }

    // 7. Получить людей по идентификаторам
    public static Set<Human> getPeopleByIds(Map<Integer, Human> map, Set<Integer> ids) {
        if (map == null || ids == null) throw new IllegalArgumentException("Карта и множество ID не могут быть null");
        Set<Human> result = new HashSet<>();
        for (Integer id : ids) {
            if (map.containsKey(id)) result.add(map.get(id));
        }
        return result;
    }

    // 8. Список ID людей старше 18 лет
    public static List<Integer> getAdultIds(Map<Integer, Human> map) {
        if (map == null) throw new IllegalArgumentException("Карта не может быть null");
        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Human> entry : map.entrySet()) {
            if (entry.getValue() != null && entry.getValue().getAge() >= 18) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    // 9. Карта: ID -> возраст
    public static Map<Integer, Integer> mapIdToAge(Map<Integer, Human> map) {
        if (map == null) throw new IllegalArgumentException("Карта не может быть null");
        Map<Integer, Integer> result = new HashMap<>();
        for (Map.Entry<Integer, Human> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                result.put(entry.getKey(), entry.getValue().getAge());
            }
        }
        return result;
    }

    // 10. Карта: возраст -> список людей
    public static Map<Integer, List<Human>> groupByAge(Set<Human> humans) {
        if (humans == null) throw new IllegalArgumentException("Множество людей не может быть null");
        Map<Integer, List<Human>> result = new HashMap<>();
        for (Human h : humans) {
            if (h != null) {
                result.computeIfAbsent(h.getAge(), k -> new ArrayList<>()).add(h);
            }
        }
        return result;
    }
}