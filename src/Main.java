import java.util.*;

public class Main {

    // Massivin bütün təkrarsız elementlərini tapan metod
    public static HashSet<Integer> findUniqueElements(Integer[] numbers) {

        // Yeni HashSet yaradırıq
        HashSet<Integer> uniqueElements = new HashSet<>();

        System.out.println("📋 Massiv elementlərini HashSet-ə əlavə edirik:");

        // Massivin hər elementini HashSet-ə əlavə edirik
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Əlavə edilir: " + numbers[i]);
            uniqueElements.add(numbers[i]);
            System.out.println("HashSet indi: " + uniqueElements);
            System.out.println("---");
        }

        return uniqueElements;
    }

    // HashSet haqqında məlumat verən metod
    public static void explainHashSet(HashSet<Integer> set) {
        System.out.println("🔍 HashSet haqqında:");
        System.out.println("• HashSet təkrarsız elementləri saxlayır");
        System.out.println("• Dublikat elementləri avtomatik silir");
        System.out.println("• Sıranı saxlamır (random sıra)");
        System.out.println("• Çox sürətli axtarış (O(1))");
        System.out.println("• Element sayı: " + set.size());
        System.out.println("• Boşdurmu? " + set.isEmpty());
    }

    public static void main(String[] args) {

        System.out.println("🎯 HASHSET TƏKRARSİZ ELEMENT TAPICI 🎯\n");

        // Test massivi (təkrarlanan elementlərlə)
        Integer[] numbers = {1, 2, 3, 2, 4, 1, 5, 3, 6, 4, 7};

        System.out.println("🔸 Input massiv: " + Arrays.toString(numbers));
        System.out.println("🔸 Massiv uzunluğu: " + numbers.length);
        System.out.println("========================\n");

        // Təkrarsız elementləri tap
        HashSet<Integer> result = findUniqueElements(numbers);

        System.out.println("========================");
        System.out.println("✅ NƏTİCƏ:");
        System.out.println("🔸 Output HashSet: " + result);
        System.out.println("🔸 Təkrarsız element sayı: " + result.size());

        System.out.println("\n========================");
        explainHashSet(result);

        System.out.println("\n🔍 HASHSET METODLARI TEST:");
        System.out.println("• 3 var mı? " + result.contains(3));
        System.out.println("• 10 var mı? " + result.contains(10));

        // Element əlavə etməyi test et
        System.out.println("\n➕ 8 rəqəmini əlavə edirik:");
        result.add(8);
        System.out.println("HashSet indi: " + result);

        // Dublikat əlavə etməyi test et
        System.out.println("\n➕ 3 rəqəmini yenidən əlavə etməyə çalışırıq:");
        boolean added = result.add(3);
        System.out.println("Əlavə olundu? " + added + " (çünki artıq var)");
        System.out.println("HashSet dəyişmədi: " + result);

        System.out.println("\n🗑️ 5 rəqəmini silirik:");
        result.remove(5);
        System.out.println("HashSet indi: " + result);
    }
}