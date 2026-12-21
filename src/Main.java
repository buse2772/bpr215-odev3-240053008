import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 3 | Busenur Yalçın | 240053008");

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

        // 2. BST olusturma ve yazdirma
        ContactTree tree = new ContactTree();
        for (Contact contact : contacts) {
            tree.insert(contact);
        }

        System.out.println("\n--- InOrder ---");
        tree.printInOrder();
        System.out.println("\n--- PreOrder ---");
        tree.printPreOrder();
        System.out.println("Size: " + tree.size() + " | Height: " + tree.height());

        // 3. Arama, prefix ve mukerrer ekleme
        System.out.println("\n--- Search & Prefix ---");
        System.out.println("Found: " + tree.find("Pelin Ateş"));
        System.out.println("Not Found: " + tree.find("Zeynep Ak"));

        System.out.println("\nPrefix K:");
        tree.printByPrefix("K");
        System.out.println("\nPrefix Le:");
        tree.printByPrefix("Le");

        boolean duplicateInserted = tree.insert(new Contact("Hande Yurt", "5390001122", "İzmir"));
        System.out.println("Duplicate name inserted? " + duplicateInserted);

        // 4. Silme adimlari
        String[] deleteNames = {"Ahmet Kaya", "Berk Aslan", "Hande Yurt"};
        for (String targetName : deleteNames) {
            System.out.println("\n--- Delete: " + targetName + " ---");
            System.out.println("Deleted: " + tree.delete(targetName));
            tree.printPreOrder();
            System.out.println("Height after delete: " + tree.height());
        }

        // 5. Dengesiz agac deneyi
        System.out.println("\n--- Unbalanced Tree Experiment ---");
        Contact[] sortedContacts = Arrays.copyOf(contacts, contacts.length);
        Arrays.sort(sortedContacts, Comparator.comparing(Contact::getName));
        ContactTree unbalancedTree = new ContactTree();
        for (Contact contact : sortedContacts) {
            unbalancedTree.insert(contact);
        }
        System.out.println("Unbalanced height: " + unbalancedTree.height());
        System.out.println("Unbalanced search: " + unbalancedTree.find("Pelin Ateş"));

        // 6. PhoneIndex (Hash Table)
        System.out.println("\n--- PhoneIndex ---");
        PhoneIndex phoneIndex = new PhoneIndex();
        for (Contact contact : contacts) {
            phoneIndex.put(contact.getPhone(), contact);
        }
        phoneIndex.printBuckets();
        System.out.println("Lookup existing (5376397250): " + phoneIndex.get("5376397250"));
        System.out.println("Lookup missing (5399999999): " + phoneIndex.get("5399999999"));
        System.out.println("Remove 5376397250: " + phoneIndex.remove("5376397250"));
        System.out.println("Lookup after remove (5376397250): " + phoneIndex.get("5376397250"));

        // 7. Java Collections: HashSet ve HashMap
        System.out.println("\n--- Java Collections ---");
        Set<Contact> importedContacts = new HashSet<>();
        importedContacts.add(new Contact("Selin Ak", "5459990001", "Alanya"));
        importedContacts.add(new Contact("Tolga Yaman", "5459990002", "Konya"));
        importedContacts.add(new Contact("Selin Ak", "5459990001", "Alanya"));
        importedContacts.add(new Contact("Umut Ece", "5459990003", "Antalya"));
        importedContacts.add(new Contact("Veli Oral", "5459990004", "İzmir"));
        importedContacts.add(new Contact("Tolga Yaman", "5459990002", "Konya"));
        System.out.println("HashSet size (imported): " + importedContacts.size());

        Map<String, Integer> cityCounts = new HashMap<>();
        for (Contact contact : contacts) {
            cityCounts.put(contact.getCity(), cityCounts.getOrDefault(contact.getCity(), 0) + 1);
        }
        System.out.println("City counts: " + cityCounts);
    }
}