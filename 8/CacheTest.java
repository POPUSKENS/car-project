public class CacheTest {
    public static void main(String[] args) {
        System.out.println("=== Тестирование Cache<Integer> ===");
        Cache<Integer> intCache = new Cache<>(3);
        System.out.println("\n1. Добавление элементов:");
        intCache.add(1);
        intCache.add(2);
        intCache.add(3);
        System.out.println("После добавления 1,2,3: " + intCache);


        intCache.add(4);
        System.out.println("После добавления 4: " + intCache);

        

        System.out.println("\n2. Проверка существования элементов:");
        System.out.println("exists(2): " + intCache.exists(2));
        System.out.println("exists(1): " + intCache.exists(1));

        System.out.println("\n3. Получение первого и последнего элемента:");
        System.out.println("getFirst(): " + intCache.getFirst());
        System.out.println("getLast(): " + intCache.getLast());

        System.out.println("\n4. Получение по индексу:");
        for (int i = 0; i < 4; i++) {
            System.out.println("getItemByIndex(" + i + "): " + intCache.getItemByIndex(i));
        }

        System.out.println("\n5. Удаление элементов:");
        System.out.println("remove(2): " + intCache.remove(2));
        System.out.println("После удаления 2: " + intCache);
        System.out.println("remove(999): " + intCache.remove(999));

        System.out.println("\n\n=== Тестирование Cache<String> ===");
        Cache<String> stringCache = new Cache<>(2);
        
        stringCache.add("Hello");
        stringCache.add("World");
        System.out.println("После добавления строк: " + stringCache);
        
        stringCache.add("Java");
        System.out.println("После добавления 'Java': " + stringCache);
        
        System.out.println("exists('Java'): " + stringCache.exists("Java"));
        System.out.println("exists('Hello'): " + stringCache.exists("Hello"));
        
        
        System.out.println("\n\n=== Тестирование Cache<Person> ===");
        Cache<Person> personCache = new Cache<>(2);
        
        personCache.add(new Person("Alice", 25));
        personCache.add(new Person("Bob", 30));
        System.out.println("После добавления persons: " + personCache);
        
        personCache.add(new Person("Charlie", 35));
        System.out.println("После добавления Charlie: " + personCache);
        
        System.out.println("exists(new Person('Bob', 30)): " + 
            personCache.exists(new Person("Bob", 30)));
    }

    static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Person person = (Person) obj;
            return age == person.age && java.util.Objects.equals(name, person.name);
        }
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(name, age);
        }
        
        @Override
        public String toString() {
            return name + "(" + age + ")";
        }
    }
}