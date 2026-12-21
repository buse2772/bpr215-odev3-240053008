public class PhoneIndex {
    private static class Entry {
        String phone;
        Contact contact;
        Entry next;

        Entry(String phone, Contact contact, Entry next) {
            this.phone = phone;
            this.contact = contact;
            this.next = next;
        }
    }

    private Entry[] buckets;
    private int count;

    public PhoneIndex() {
        this.buckets = new Entry[8];
        this.count = 0;
    }

    private int bucketIndex(String phone) {
        return Math.floorMod(phone.hashCode(), buckets.length);
    }

    public void put(String phone, Contact contact) {
        int index = bucketIndex(phone);
        Entry current = buckets[index];
        while (current != null) {
            if (current.phone.equals(phone)) {
                current.contact = contact;
                return;
            }
            current = current.next;
        }

        buckets[index] = new Entry(phone, contact, buckets[index]);
        count++;

        if (count > buckets.length * 0.75) {
            resize();
        }
    }

    private void resize() {
        int oldCapacity = buckets.length;
        Entry[] oldBuckets = buckets;
        buckets = new Entry[oldCapacity * 2];

        for (int index = 0; index < oldBuckets.length; index++) {
            Entry current = oldBuckets[index];
            while (current != null) {
                Entry nextEntry = current.next;
                int newIndex = bucketIndex(current.phone);
                current.next = buckets[newIndex];
                buckets[newIndex] = current;
                current = nextEntry;
            }
        }
        System.out.println("PhoneIndex capacity increased: " + oldCapacity + " -> " + buckets.length);
    }

    public Contact get(String phone) {
        int index = bucketIndex(phone);
        Entry current = buckets[index];
        while (current != null) {
            if (current.phone.equals(phone)) {
                return current.contact;
            }
            current = current.next;
        }
        return null;
    }

    public boolean remove(String phone) {
        int index = bucketIndex(phone);
        Entry current = buckets[index];
        Entry previous = null;

        while (current != null) {
            if (current.phone.equals(phone)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                count--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return count;
    }

    public int capacity() {
        return buckets.length;
    }

    public void printBuckets() {
        for (int index = 0; index < buckets.length; index++) {
            int bucketCount = 0;
            Entry current = buckets[index];
            while (current != null) {
                bucketCount++;
                current = current.next;
            }
            System.out.println("Kova " + index + ": " + bucketCount + " kayıt");
        }
    }
}