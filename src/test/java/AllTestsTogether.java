import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import org.example.*;

public class AllTestsTogether {

    // ==================== TEST DATA ====================
    private Human ivanov1, ivanov2, petrov, ivanov3, original, same1, same2, other;
    private List<Human> humansForTask2;
    private List<Human> humansForTask3;
    private Set<Integer> set1, set2, set3, set4, set5;
    private List<Set<Integer>> setsForTask4;
    private Human h1, h2, h3;
    private Student s1, s2;
    private Map<Integer, Human> mapForTasks7_8_9;

    @BeforeEach
    void setUp() {
        // Data for task 2
        ivanov1 = new Human("Иванов", "Иван", "Иванович", 25);
        ivanov2 = new Human("Иванов", "Петр", "Иванович", 30);
        petrov = new Human("Петров", "Сидор", "Петрович", 35);
        ivanov3 = new Human("Иванов", "Алексей", "Сергеевич", 40);
        humansForTask2 = new ArrayList<>(Arrays.asList(ivanov1, ivanov2, petrov, ivanov3, null));

        // Data for task 3
        original = new Human("Иванов", "Иван", "Иванович", 25);
        same1 = new Human("Иванов", "Петр", "Иванович", 30);
        same2 = new Human("Иванов", "Сидор", "Иванович", 35);
        other = new Human("Петров", "Иван", "Петрович", 40);
        humansForTask3 = new ArrayList<>(Arrays.asList(original, same1, same2, other));

        // Data for task 4
        set1 = new HashSet<>(Arrays.asList(1, 2, 3));
        set2 = new HashSet<>(Arrays.asList(4, 5, 6));
        set3 = new HashSet<>(Arrays.asList(7, 8, 9));
        set4 = new HashSet<>(Arrays.asList(3, 4, 5));
        set5 = new HashSet<>(Arrays.asList(10, 11));
        setsForTask4 = Arrays.asList(set1, set2, set3, set4, null, set5);

        // Data for task 5
        h1 = new Human("A", "A", "A", 20);
        h2 = new Human("B", "B", "B", 30);
        h3 = new Human("C", "C", "C", 20);
        s1 = new Student("D", "D", "D", 30, "Math");
        s2 = new Student("E", "E", "E", 25, "Physics");

        // Data for tasks 7,8,9
        mapForTasks7_8_9 = new HashMap<>();
        mapForTasks7_8_9.put(1, new Human("Иванов", "Иван", "Иванович", 25));
        mapForTasks7_8_9.put(2, new Human("Петров", "Петр", "Петрович", 30));
        mapForTasks7_8_9.put(3, new Human("Сидоров", "Сидор", "Сидорович", 35));
        mapForTasks7_8_9.put(4, null);
    }

    // ==================== TASK 1 TESTS ====================
    @Test
    void testCountStringsStartingWith_shouldReturnCorrectCount() {
        List<String> strings = Arrays.asList("apple", "ape", "banana", "cat", "ant");
        long result = CollectionsDemo.countStringsStartingWith(strings, 'a');
        assertEquals(3, result, "Должно быть 3 строки на 'a'");
    }

    @Test
    void testCountStringsStartingWith_emptyList_shouldReturnZero() {
        List<String> strings = new ArrayList<>();
        long result = CollectionsDemo.countStringsStartingWith(strings, 'a');
        assertEquals(0, result, "Пустой список должен вернуть 0");
    }

    @Test
    void testCountStringsStartingWith_listWithNullElements_shouldIgnoreNulls() {
        List<String> strings = Arrays.asList("apple", null, "ape", "", "ant");
        long result = CollectionsDemo.countStringsStartingWith(strings, 'a');
        assertEquals(3, result, "Null и пустые строки должны игнорироваться");
    }

    @Test
    void testCountStringsStartingWith_noMatches_shouldReturnZero() {
        List<String> strings = Arrays.asList("banana", "cat", "dog");
        long result = CollectionsDemo.countStringsStartingWith(strings, 'a');
        assertEquals(0, result, "Нет строк на 'a' - должно быть 0");
    }

    @Test
    void testCountStringsStartingWith_caseSensitive_shouldRespectCase() {
        List<String> strings = Arrays.asList("Apple", "ape", "Apple", "banana");
        long result = CollectionsDemo.countStringsStartingWith(strings, 'A');
        assertEquals(2, result, "Должно быть 2 строки на 'A' (регистр важен)");
    }

    @Test
    void testCountStringsStartingWith_nullList_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.countStringsStartingWith(null, 'a'),
                "При null списке должно быть исключение");
    }

    // ==================== TASK 2 TESTS ====================
    @Test
    void testGetSameLastName_shouldReturnAllPeopleWithSameLastName() {
        List<Human> result = CollectionsDemo.getSameLastName(humansForTask2, ivanov1);
        assertEquals(3, result.size(), "Должно быть 3 однофамильца Иванова");
        assertTrue(result.contains(ivanov1));
        assertTrue(result.contains(ivanov2));
        assertTrue(result.contains(ivanov3));
    }

    @Test
    void testGetSameLastName_noMatches_shouldReturnEmptyList() {
        Human sidorov = new Human("Сидоров", "Иван", "Иванович", 20);
        List<Human> result = CollectionsDemo.getSameLastName(humansForTask2, sidorov);
        assertEquals(0, result.size(), "Не должно быть однофамильцев");
    }

    @Test
    void testGetSameLastName_emptyInputList_shouldReturnEmptyList() {
        List<Human> result = CollectionsDemo.getSameLastName(new ArrayList<>(), ivanov1);
        assertEquals(0, result.size(), "Пустой список должен вернуть пустой результат");
    }

    @Test
    void testGetSameLastName_listWithOnlyNulls_shouldIgnoreNulls() {
        List<Human> onlyNulls = Arrays.asList(null, null, null);
        List<Human> result = CollectionsDemo.getSameLastName(onlyNulls, ivanov1);
        assertEquals(0, result.size(), "Null элементы должны игнорироваться");
    }

    @Test
    void testGetSameLastName_nullList_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getSameLastName(null, ivanov1),
                "При null списке должно быть исключение");
    }

    @Test
    void testGetSameLastName_nullTarget_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getSameLastName(humansForTask2, null),
                "При null target должно быть исключение");
    }

    // ==================== TASK 3 TESTS ====================
    @Test
    void testCopyWithoutHuman_shouldRemoveTargetPerson() {
        List<Human> copy = CollectionsDemo.copyWithoutHuman(humansForTask3, original);
        assertEquals(3, copy.size(), "Размер должен уменьшиться на 1");
        assertFalse(copy.contains(original), "Копия не должна содержать удаленного человека");
        assertTrue(copy.contains(same1));
        assertTrue(copy.contains(same2));
        assertTrue(copy.contains(other));
    }

    @Test
    void testCopyWithoutHuman_shouldBeIndependentFromOriginal() {
        List<Human> copy = CollectionsDemo.copyWithoutHuman(humansForTask3, original);
        humansForTask3.get(0).setAge(99);

        assertNotEquals(humansForTask3.get(0).getAge(), copy.get(0).getAge(),
                "Изменение оригинала не должно влиять на копию");
        assertEquals(30, copy.get(0).getAge(), "Возраст в копии должен остаться прежним");
    }

    @Test
    void testCopyWithoutHuman_targetNotInList_shouldReturnFullCopy() {
        Human notExist = new Human("Сидоров", "Иван", "Иванович", 50);
        List<Human> copy = CollectionsDemo.copyWithoutHuman(humansForTask3, notExist);
        assertEquals(4, copy.size(), "Размер не должен измениться");
        assertEquals(humansForTask3.size(), copy.size(), "Размеры должны совпадать");
    }

    @Test
    void testCopyWithoutHuman_emptyList_shouldReturnEmptyList() {
        List<Human> copy = CollectionsDemo.copyWithoutHuman(new ArrayList<>(), original);
        assertEquals(0, copy.size(), "Пустой список должен вернуть пустой список");
    }

    @Test
    void testCopyWithoutHuman_listWithNulls_shouldPreserveNulls() {
        List<Human> withNulls = Arrays.asList(original, null, same1);
        List<Human> copy = CollectionsDemo.copyWithoutHuman(withNulls, original);
        assertEquals(2, copy.size(), "Null элементы должны остаться");
        assertNull(copy.get(0), "Первый элемент должен быть null");
    }

    @Test
    void testCopyWithoutHuman_nullList_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.copyWithoutHuman(null, original));
    }

    @Test
    void testCopyWithoutHuman_nullTarget_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.copyWithoutHuman(humansForTask3, null));
    }

    // ==================== TASK 4 TESTS ====================
    @Test
    void testGetNonIntersectingSets_shouldReturnSetsWithNoIntersection() {
        Set<Integer> target = new HashSet<>(Arrays.asList(3, 10));
        List<Set<Integer>> result = CollectionsDemo.getNonIntersectingSets(setsForTask4, target);
        assertEquals(3, result.size(), "Должно быть 3 непересекающихся множества");
        assertTrue(result.contains(set2));
        assertTrue(result.contains(set3));
        assertTrue(result.contains(set5));
    }

    @Test
    void testGetNonIntersectingSets_emptyTargetSet_shouldReturnAllSets() {
        Set<Integer> target = new HashSet<>();
        List<Set<Integer>> result = CollectionsDemo.getNonIntersectingSets(setsForTask4, target);
        assertEquals(5, result.size(), "Все множества (кроме null) не пересекаются с пустым");
    }

    @Test
    void testGetNonIntersectingSets_allIntersect_shouldReturnEmptyList() {
        Set<Integer> target = new HashSet<>(Arrays.asList(1, 4, 7, 10));
        List<Set<Integer>> result = CollectionsDemo.getNonIntersectingSets(setsForTask4, target);
        assertEquals(0, result.size(), "Ни одно множество не должно подойти");
    }

    @Test
    void testGetNonIntersectingSets_emptySetsList_shouldReturnEmptyList() {
        List<Set<Integer>> result = CollectionsDemo.getNonIntersectingSets(new ArrayList<>(), set1);
        assertEquals(0, result.size(), "Пустой список должен вернуть пустой результат");
    }

    @Test
    void testGetNonIntersectingSets_nullList_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getNonIntersectingSets(null, set1));
    }

    @Test
    void testGetNonIntersectingSets_nullTarget_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getNonIntersectingSets(setsForTask4, null));
    }

    // ==================== TASK 5 TESTS ====================
    @Test
    void testGetMaxAgePeople_shouldReturnPeopleWithMaxAge() {
        List<Human> people = Arrays.asList(h1, h2, s1, s2, h3);
        Set<Human> result = CollectionsDemo.getMaxAgePeople(people);
        assertEquals(2, result.size(), "Должно быть 2 человека с максимальным возрастом 30");
        assertTrue(result.contains(h2));
        assertTrue(result.contains(s1));
    }

    @Test
    void testGetMaxAgePeople_singlePerson_shouldReturnThatPerson() {
        List<Human> people = List.of(h1);
        Set<Human> result = CollectionsDemo.getMaxAgePeople(people);
        assertEquals(1, result.size(), "Должен быть 1 человек");
        assertTrue(result.contains(h1));
    }

    @Test
    void testGetMaxAgePeople_allSameAge_shouldReturnAll() {
        List<Human> people = Arrays.asList(h1, h3, new Human("F", "F", "F", 20));
        Set<Human> result = CollectionsDemo.getMaxAgePeople(people);
        assertEquals(3, result.size(), "Все 3 человека должны быть с максимальным возрастом");
    }

    @Test
    void testGetMaxAgePeople_listWithNulls_shouldIgnoreNulls() {
        List<Human> people = Arrays.asList(h1, null, h2, null, s1);
        Set<Human> result = CollectionsDemo.getMaxAgePeople(people);
        assertEquals(2, result.size(), "Null элементы должны игнорироваться");
        assertTrue(result.contains(h2));
        assertTrue(result.contains(s1));
    }

    @Test
    void testGetMaxAgePeople_worksWithStudents() {
        List<Student> students = Arrays.asList(s1, s2);
        Set<Human> result = CollectionsDemo.getMaxAgePeople(students);
        assertEquals(1, result.size(), "Должен быть 1 студент с возрастом 30");
        assertTrue(result.contains(s1));
    }

    @Test
    void testGetMaxAgePeople_emptyList_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getMaxAgePeople(new ArrayList<>()),
                "Пустой список должен вызвать исключение");
    }

    @Test
    void testGetMaxAgePeople_nullList_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getMaxAgePeople(null));
    }

    @Test
    void testGetMaxAgePeople_onlyNulls_shouldThrowException() {
        List<Human> onlyNulls = Arrays.asList(null, null, null);
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getMaxAgePeople(onlyNulls),
                "Список только из null должен вызвать исключение");
    }

    // ==================== TASK 7 TESTS ====================
    @Test
    void testGetPeopleByIds_shouldReturnPeopleForExistingIds() {
        Set<Integer> ids = new HashSet<>(Arrays.asList(1, 3));
        Set<Human> result = CollectionsDemo.getPeopleByIds(mapForTasks7_8_9, ids);
        assertEquals(2, result.size(), "Должно быть 2 человека");
        assertTrue(result.contains(new Human("Иванов", "Иван", "Иванович", 25)));
        assertTrue(result.contains(new Human("Сидоров", "Сидор", "Сидорович", 35)));
    }

    @Test
    void testGetPeopleByIds_someIdsMissing_shouldReturnOnlyExisting() {
        Set<Integer> ids = new HashSet<>(Arrays.asList(1, 99, 100));
        Set<Human> result = CollectionsDemo.getPeopleByIds(mapForTasks7_8_9, ids);
        assertEquals(1, result.size(), "Только один ID существует");
        assertTrue(result.contains(new Human("Иванов", "Иван", "Иванович", 25)));
    }

    @Test
    void testGetPeopleByIds_emptyIdSet_shouldReturnEmptySet() {
        Set<Human> result = CollectionsDemo.getPeopleByIds(mapForTasks7_8_9, new HashSet<>());
        assertEquals(0, result.size(), "Пустое множество ID должно вернуть пустой результат");
    }

    @Test
    void testGetPeopleByIds_emptyMap_shouldReturnEmptySet() {
        Set<Integer> ids = new HashSet<>(Arrays.asList(1, 2));
        Set<Human> result = CollectionsDemo.getPeopleByIds(new HashMap<>(), ids);
        assertEquals(0, result.size(), "Пустая карта должна вернуть пустой результат");
    }

    @Test
    void testGetPeopleByIds_idPointsToNull_shouldIgnore() {
        Set<Integer> ids = new HashSet<>(Arrays.asList(4));
        Set<Human> result = CollectionsDemo.getPeopleByIds(mapForTasks7_8_9, ids);
        assertEquals(0, result.size(), "ID с null значением не должен добавляться");
    }

    @Test
    void testGetPeopleByIds_nullMap_shouldThrowException() {
        Set<Integer> ids = new HashSet<>(Arrays.asList(1, 2));
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getPeopleByIds(null, ids));
    }

    @Test
    void testGetPeopleByIds_nullIdSet_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getPeopleByIds(mapForTasks7_8_9, null));
    }

    // ==================== TASK 8 TESTS ====================
    @Test
    void testGetAdultIds_shouldReturnIdsOfPeopleAge18Plus() {
        Map<Integer, Human> map = new HashMap<>();
        map.put(1, new Human("A", "A", "A", 15));
        map.put(2, new Human("B", "B", "B", 18));
        map.put(3, new Human("C", "C", "C", 25));
        map.put(4, new Human("D", "D", "D", 17));
        map.put(5, null);
        map.put(6, new Human("E", "E", "E", 30));

        List<Integer> result = CollectionsDemo.getAdultIds(map);
        assertEquals(3, result.size(), "Должно быть 3 взрослых (18, 25, 30)");
        assertTrue(result.containsAll(Arrays.asList(2, 3, 6)));
    }

    @Test
    void testGetAdultIds_emptyMap_shouldReturnEmptyList() {
        List<Integer> result = CollectionsDemo.getAdultIds(new HashMap<>());
        assertEquals(0, result.size(), "Пустая карта должна вернуть пустой список");
    }

    @Test
    void testGetAdultIds_allMinors_shouldReturnEmptyList() {
        Map<Integer, Human> minors = new HashMap<>();
        minors.put(1, new Human("A", "A", "A", 10));
        minors.put(2, new Human("B", "B", "B", 12));
        minors.put(3, new Human("C", "C", "C", 17));

        List<Integer> result = CollectionsDemo.getAdultIds(minors);
        assertEquals(0, result.size(), "Не должно быть взрослых");
    }

    @Test
    void testGetAdultIds_allAdults_shouldReturnAllIds() {
        Map<Integer, Human> adults = new HashMap<>();
        adults.put(1, new Human("A", "A", "A", 20));
        adults.put(2, new Human("B", "B", "B", 25));
        adults.put(3, new Human("C", "C", "C", 30));

        List<Integer> result = CollectionsDemo.getAdultIds(adults);
        assertEquals(3, result.size(), "Все должны быть взрослыми");
    }

    @Test
    void testGetAdultIds_ageExactly18_shouldBeIncluded() {
        Map<Integer, Human> map = new HashMap<>();
        map.put(1, new Human("A", "A", "A", 18));

        List<Integer> result = CollectionsDemo.getAdultIds(map);
        assertEquals(1, result.size(), "Возраст 18 считается взрослым");
        assertTrue(result.contains(1));
    }

    @Test
    void testGetAdultIds_nullMap_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.getAdultIds(null));
    }

    // ==================== TASK 9 TESTS ====================
    @Test
    void testMapIdToAge_shouldReturnMapOfIdToAge() {
        Map<Integer, Integer> result = CollectionsDemo.mapIdToAge(mapForTasks7_8_9);
        assertEquals(3, result.size(), "Должно быть 3 записи");
        assertEquals(25, result.get(1));
        assertEquals(30, result.get(2));
        assertEquals(35, result.get(3));
        assertNull(result.get(4));
    }

    @Test
    void testMapIdToAge_emptyMap_shouldReturnEmptyMap() {
        Map<Integer, Integer> result = CollectionsDemo.mapIdToAge(new HashMap<>());
        assertEquals(0, result.size(), "Пустая карта должна вернуть пустую карту");
    }

    @Test
    void testMapIdToAge_allValuesNull_shouldReturnEmptyMap() {
        Map<Integer, Human> allNull = new HashMap<>();
        allNull.put(1, null);
        allNull.put(2, null);
        allNull.put(3, null);

        Map<Integer, Integer> result = CollectionsDemo.mapIdToAge(allNull);
        assertEquals(0, result.size(), "Null значения не должны попадать в результат");
    }

    @Test
    void testMapIdToAge_partialNulls_shouldSkipNulls() {
        Map<Integer, Human> map = new HashMap<>();
        map.put(1, new Human("A", "A", "A", 20));
        map.put(2, null);
        map.put(3, new Human("B", "B", "B", 30));

        Map<Integer, Integer> result = CollectionsDemo.mapIdToAge(map);
        assertEquals(2, result.size(), "Только не-null значения");
        assertEquals(20, result.get(1));
        assertEquals(30, result.get(3));
    }

    @Test
    void testMapIdToAge_nullMap_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.mapIdToAge(null));
    }

    // ==================== TASK 10 TESTS ====================
    @Test
    void testGroupByAge_shouldGroupPeopleByAge() {
        Set<Human> humans = new HashSet<>();
        humans.add(new Human("A", "A", "A", 20));
        humans.add(new Human("B", "B", "B", 20));
        humans.add(new Human("C", "C", "C", 25));
        humans.add(new Human("D", "D", "D", 25));
        humans.add(new Human("E", "E", "E", 30));
        humans.add(null);

        Map<Integer, List<Human>> result = CollectionsDemo.groupByAge(humans);
        assertEquals(3, result.size(), "Должно быть 3 разных возраста");
        assertEquals(2, result.get(20).size(), "Должно быть 2 человека 20 лет");
        assertEquals(2, result.get(25).size(), "Должно быть 2 человека 25 лет");
        assertEquals(1, result.get(30).size(), "Должен быть 1 человек 30 лет");
    }

    @Test
    void testGroupByAge_emptySet_shouldReturnEmptyMap() {
        Map<Integer, List<Human>> result = CollectionsDemo.groupByAge(new HashSet<>());
        assertEquals(0, result.size(), "Пустое множество должно вернуть пустую карту");
    }

    @Test
    void testGroupByAge_allSameAge_shouldReturnSingleKey() {
        Set<Human> sameAge = new HashSet<>();
        sameAge.add(new Human("A", "A", "A", 30));
        sameAge.add(new Human("B", "B", "B", 30));
        sameAge.add(new Human("C", "C", "C", 30));

        Map<Integer, List<Human>> result = CollectionsDemo.groupByAge(sameAge);
        assertEquals(1, result.size(), "Должен быть один возраст");
        assertEquals(3, result.get(30).size(), "Все 3 человека должны быть в списке");
    }

    @Test
    void testGroupByAge_onlyNulls_shouldReturnEmptyMap() {
        Set<Human> onlyNulls = new HashSet<>();
        onlyNulls.add(null);
        onlyNulls.add(null);

        Map<Integer, List<Human>> result = CollectionsDemo.groupByAge(onlyNulls);
        assertEquals(0, result.size(), "Null значения должны игнорироваться");
    }

    @Test
    void testGroupByAge_multipleAges_shouldGroupCorrectly() {
        Set<Human> humans = new HashSet<>();
        for (int i = 1; i <= 10; i++) {
            humans.add(new Human("Name" + i, "Name" + i, "Name" + i, i));
        }

        Map<Integer, List<Human>> result = CollectionsDemo.groupByAge(humans);
        assertEquals(10, result.size(), "Должно быть 10 разных возрастов");
        for (int i = 1; i <= 10; i++) {
            assertEquals(1, result.get(i).size(), "Каждый возраст должен иметь 1 человека");
        }
    }

    @Test
    void testGroupByAge_nullSet_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionsDemo.groupByAge(null));
    }

    // ==================== TASK 13 TESTS ====================
    @Test
    void testDataGetAll_shouldReturnAllNumbersFromAllGroups() {
        Group g1 = new Group(100, 1, 2, 3);
        Group g2 = new Group(200, 4, 5);
        Group g3 = new Group(300, 6, 7, 8, 9);
        Data data = new Data("Тест", g1, g2, g3);

        List<Integer> result = DataDemo.getAll(data);
        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9), result);
        assertEquals(9, result.size());
    }

    @Test
    void testDataGetAll_emptyGroup_shouldSkipEmptyGroup() {
        Group g1 = new Group(100);
        Group g2 = new Group(200, 1, 2);
        Data data = new Data("Тест", g1, g2);

        List<Integer> result = DataDemo.getAll(data);
        assertEquals(Arrays.asList(1, 2), result);
        assertEquals(2, result.size());
    }

    @Test
    void testDataGetAll_emptyData_shouldReturnEmptyList() {
        Data data = new Data("Пустой");
        List<Integer> result = DataDemo.getAll(data);
        assertEquals(0, result.size());
        assertTrue(result.isEmpty());
    }

    @Test
    void testDataGetAll_withNullGroups_shouldSkipNullGroups() {
        Group g1 = new Group(100, 1, 2);
        Group g2 = null;
        Group g3 = new Group(300, 3, 4);
        Data data = new Data("Тест", g1, g2, g3);

        List<Integer> result = DataDemo.getAll(data);
        assertEquals(Arrays.asList(1, 2, 3, 4), result);
        assertEquals(4, result.size());
    }

    @Test
    void testDataIterator_shouldIterateInCorrectOrder() {
        Group g1 = new Group(100, 1, 2);
        Group g2 = new Group(200, 3, 4);
        Data data = new Data("Тест", g1, g2);

        Iterator<Integer> it = data.iterator();
        assertTrue(it.hasNext());
        assertEquals(1, it.next());
        assertEquals(2, it.next());
        assertEquals(3, it.next());
        assertEquals(4, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void testDataIterator_withEmptyGroup_shouldSkipEmptyGroup() {
        Group g1 = new Group(100);
        Group g2 = new Group(200, 1, 2);
        Data data = new Data("Тест", g1, g2);

        Iterator<Integer> it = data.iterator();
        assertEquals(1, it.next());
        assertEquals(2, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void testDataIterator_nextOnEmpty_shouldThrowException() {
        Group g1 = new Group(100);
        Data data = new Data("Тест", g1);
        Iterator<Integer> it = data.iterator();

        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next, "next() должен выбросить исключение");
    }

    @Test
    void testDataGetAll_nullData_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> DataDemo.getAll(null));
    }

    @Test
    void testGroupConstructor_shouldCreateDefensiveCopy() {
        int[] originalData = {1, 2, 3};
        Group group = new Group(100, originalData);

        originalData[0] = 999;

        int[] groupData = group.getData();
        assertEquals(1, groupData[0], "Изменение исходного массива не должно влиять на группу");
    }

    @Test
    void testGroupGetData_shouldReturnDefensiveCopy() {
        Group group = new Group(100, 1, 2, 3);
        int[] data = group.getData();
        data[0] = 999;

        int[] groupDataAgain = group.getData();
        assertEquals(1, groupDataAgain[0], "Изменение полученного массива не должно влиять на группу");
    }

    @Test
    void testDataConstructor_nullName_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Data(null, new Group(100)));
    }

    @Test
    void testDataConstructor_shouldCreateDefensiveCopyOfGroups() {
        Group[] groups = {new Group(100, 1, 2)};
        Data data = new Data("Тест", groups);

        groups[0] = new Group(200, 3, 4);

        assertEquals(100, data.getGroups()[0].getId(), "Изменение исходного массива не должно влиять на Data");
    }

    @Test
    void testDataGetGroups_shouldReturnDefensiveCopy() {
        Data data = new Data("Тест", new Group(100, 1, 2));
        Group[] groups = data.getGroups();
        groups[0] = new Group(200, 3, 4);

        assertEquals(100, data.getGroups()[0].getId(), "Изменение полученного массива не должно влиять на Data");
    }
}