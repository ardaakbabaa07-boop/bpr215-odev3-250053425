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
    private Entry[] buckets = new Entry[8];
    private int size;

    private int bucketIndex(String phone) {
        return Math.floorMod(phone.hashCode(), buckets.length);
    }
    public void put(String phone, Contact contact) {
        if (phone == null || contact == null) throw new IllegalArgumentException("Anahtar ve kişi boş olamaz.");
        int index = bucketIndex(phone);
        for (Entry current = buckets[index]; current != null; current = current.next) {
            if (current.phone.equals(phone)) {
                current.contact = contact;
                return;
            }
        }
        buckets[index] = new Entry(phone, contact, buckets[index]);
        size++;
        if (size > buckets.length * 0.75) resize();
    }
    private void resize() {
        Entry[] oldBuckets = buckets;
        buckets = new Entry[oldBuckets.length * 2];
        for (Entry bucket : oldBuckets) {
            Entry current = bucket;
            while (current != null) {
                Entry next = current.next;
                int index = bucketIndex(current.phone);
                current.next = buckets[index];
                buckets[index] = current;
                current = next;
            }
        }
    }
    public Contact get(String phone) {
        if (phone == null) return null;
        for (Entry current = buckets[bucketIndex(phone)]; current != null; current = current.next)
            if (current.phone.equals(phone)) return current.contact;
        return null;
    }
    public boolean remove(String phone) {
        if (phone == null) return false;
        int index = bucketIndex(phone);
        Entry previous = null;
        Entry current = buckets[index];
        while (current != null) {
            if (current.phone.equals(phone)) {
                if (previous == null) buckets[index] = current.next;
                else previous.next = current.next;
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }
    public int size() { return size; }
    public int capacity() { return buckets.length; }
    public void printBuckets() {
        for (int index = 0; index < buckets.length; index++) {
            int count = 0;
            for (Entry current = buckets[index]; current != null; current = current.next) count++;
            System.out.println("Kova " + index + ": " + count + " kayıt");
        }
    }
}
