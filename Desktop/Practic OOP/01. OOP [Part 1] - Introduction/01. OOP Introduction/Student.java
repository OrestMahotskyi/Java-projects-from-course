//package university; // пакет
//
//public class Student { //клас
//    private String name; // поле
//    private int age;//поле
//    private int course; //поле
//    private static int studentCount = 0;// статичне поле тобто початкове значення все 0
//
//    public Student() { конструктор без аргументів
//        this("Unknown", 18, 1); вказівник на name age course
//    }
//
//    public Student(String name, int age) { конструктор з параметрами
//        this(name, age, 1); вказівник на вік та імя та вік причому назва name and age така сама як і в поля тому this must have
//    }
//
//    public Student(String name, int age, int course) { конструктор з усіма агрументами
//        this.name = name; // вказівник на імя
//        this.age = age; вказівник на вік
//        this.course = course; вказівник на курс
//        studentCount++; збільшуємо статичне значення
//    }
//
//    public String getName() { return name; } вертаємо ім'я і використовуємо return бо немає void це гетер отримуємо значення
//    public void setName(String name) { тут є войд тому вертати нічого не потрібно також це сетер він змінює значення
//        if (name.length() >= 2) { перевірка якщо імя більше або рівне двом то присвоюємо імя
//            this.name = name; вказівник на імя
//        }
//    }
//
//    public int getAge() { return age; } гетер для віку отримуємо число
//    public void setAge(int age) { працюємо з отриманим числом
//        if (age > 0 && age < 120) { тут є логічна операція && тобто і перше і друге має бути true
//            this.age = age; якщо так то присвоюємо значення
//        }
//    }
//
//    public int getCourse() { return course; } гетер отримуємо курс
//    public void setCourse(int course) { сетер змінюємо значення
//        if (course > 0 && course <= 6) { перевірка тут знову логічний оператор тобто перше та друге має бути true якщо так
//            this.course = course; то присвоюємо курс
//        }
//    }
//
//    public String getStudentInfo() { отримуємо інформацію про студента гетер
//        return "Name: " + name + ", Age: " + age + ", Course: " + course; отримуємо інформацію про студента
//    }
//
//    public void sayHello() { виводимо імя
//        System.out.println("Hi, I'm " + name);
//    }
//
//    public void sayHello(String message) {  функція яка виводе стрічку вона войд тому вертати нічого не потрібно
//        System.out.println(message + ", I'm " + name);
//    }
//
//    public static int getStudentCount() { отримати значення яке ми збільшували в одному з методів
//        return studentCount;
//    }
//}
