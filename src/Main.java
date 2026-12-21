import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 3 | Arda Akbaba | 250053425");
        Contact[] contacts = {
            new Contact("Hande Yurt", "5376397250", "Alanya"),
            new Contact("Derya Polat", "5334234785", "Antalya"),
            new Contact("Murat Er", "5366496171", "Alanya"),
            new Contact("Berk Aslan", "5463383683", "Konya"),
            new Contact("Fatma Gezer", "5550951092", "Manavgat"),
            new Contact("Kerem Bal", "5312597620", "Alanya"),
            new Contact("Okan Tekin", "5403804733", "Antalya"),
            new Contact("Ahmet Kaya", "5458085012", "Alanya"),
            new Contact("Cansu Er", "5500282669", "İzmir"),
            new Contact("Emre Tan", "5559778857", "Alanya"),
            new Contact("Gökhan Uslu", "5496843463", "Konya"),
            new Contact("Irmak Sezer", "5379343270", "Antalya"),
            new Contact("Leyla Kurt", "5342604684", "Alanya"),
            new Contact("Nazlı Koç", "5302996023", "Manavgat"),
            new Contact("Pelin Ateş", "5387180606", "Alanya")
        };
        ContactTree tree = new ContactTree();
        for (Contact contact : contacts) tree.insert(contact);
        System.out.println("Inorder:"); tree.printInOrder();
        System.out.println("Preorder:"); tree.printPreOrder();
        System.out.println("İlk ağaç size=" + tree.size() + ", height=" + tree.height());
        System.out.println("Bulundu: " + tree.find("Pelin Ateş"));
        System.out.println("Bulundu: " + tree.find("Zeki Can"));
        System.out.println("K ile başlayanlar:"); tree.printByPrefix("K");
        System.out.println("Le ile başlayanlar:"); tree.printByPrefix("Le");
        System.out.println("Tekrar isim eklendi mi? " + tree.insert(new Contact("Hande Yurt", "5000000000", "Ankara")));
        for (String name : new String[]{"Ahmet Kaya", "Berk Aslan", "Hande Yurt"}) {
            System.out.println("Sil " + name + ": " + tree.delete(name));
            tree.printPreOrder();
            System.out.println("size=" + tree.size() + ", height=" + tree.height());
        }
        // Alfabetik ekleme için orijinal sırayı değiştirmeden bir kopya oluştur.
        Contact[] ordered = contacts.clone();
        for (int index = 1; index < ordered.length; index++) {
            Contact current = ordered[index];
            int position = index - 1;
            while (position >= 0 && ordered[position].getName().compareTo(current.getName()) > 0) {
                ordered[position + 1] = ordered[position];
                position--;
            }
            ordered[position + 1] = current;
        }
        ContactTree skewed = new ContactTree();
        for (Contact contact : ordered) skewed.insert(contact);
        System.out.println("Dengesiz ağaç height=" + skewed.height());
        System.out.println("Bulundu: " + skewed.find("Pelin Ateş"));

        PhoneIndex phoneIndex = new PhoneIndex();
        String sample = contacts[0].getPhone();
        System.out.println("Hash deneyi: " + sample + " hashCode=" + sample.hashCode()
                + ", capacity=8, bucket=" + Math.floorMod(sample.hashCode(), 8));
        for (Contact contact : contacts) {
            int oldCapacity = phoneIndex.capacity();
            phoneIndex.put(contact.getPhone(), contact);
            if (phoneIndex.capacity() != oldCapacity)
                System.out.println("Kapasite: " + oldCapacity + " -> " + phoneIndex.capacity());
        }
        System.out.println("Hash size=" + phoneIndex.size()); phoneIndex.printBuckets();
        System.out.println("Var olan: " + phoneIndex.get(sample));
        System.out.println("Olmayan: " + phoneIndex.get("5999999999"));
        System.out.println("Silindi: " + phoneIndex.remove(sample));
        System.out.println("Silmeden sonra: " + phoneIndex.get(sample) + ", size=" + phoneIndex.size());

        Contact[] imported = {
            new Contact("Selin Ak", "5459990001", "Alanya"), new Contact("Tolga Yaman", "5459990002", "Konya"),
            new Contact("Selin Ak", "5459990001", "Alanya"), new Contact("Umut Ece", "5459990003", "Antalya"),
            new Contact("Veli Oral", "5459990004", "İzmir"), new Contact("Tolga Yaman", "5459990002", "Konya")
        };
        Set<Contact> unique = new HashSet<>();
        for (Contact contact : imported) unique.add(contact);
        System.out.println("HashSet boyutu: " + unique.size());
        Map<String, Integer> cityCounts = new HashMap<>();
        for (Contact contact : contacts)
            cityCounts.put(contact.getCity(), cityCounts.getOrDefault(contact.getCity(), 0) + 1);
        System.out.println("Şehir sayıları: " + cityCounts);
    }
}
