import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public final class AllOne {
    private static final class Bucket {
        final long count;
        final LinkedHashSet<String> keys = new LinkedHashSet<>();
        Bucket previous;
        Bucket next;

        Bucket(long count) {
            this.count = count;
        }
    }

    private final Map<String, Bucket> locations = new HashMap<>();
    private final Bucket head = new Bucket(0);
    private final Bucket tail = new Bucket(0);

    public AllOne() {
        head.next = tail;
        tail.previous = head;
    }

    public void inc(String key) {
        if (key == null || key.isEmpty()) throw new IllegalArgumentException("Expected a nonempty key");
        Bucket old = locations.get(key);
        Bucket before = old == null ? head : old;
        long count = Math.incrementExact(before.count);
        Bucket target = before.next;
        if (target == tail || target.count != count) target = insertAfter(before, count);
        target.keys.add(key);
        locations.put(key, target);
        if (old != null) removeFrom(old, key);
    }

    public void dec(String key) {
        Bucket old = locations.get(key);
        if (old == null) return;
        if (old.count == 1) {
            locations.remove(key);
        } else {
            Bucket target = old.previous;
            if (target.count != old.count - 1) target = insertAfter(target, old.count - 1);
            target.keys.add(key);
            locations.put(key, target);
        }
        removeFrom(old, key);
    }

    public String getMinKey() {
        return head.next == tail ? "" : head.next.keys.iterator().next();
    }

    public String getMaxKey() {
        return tail.previous == head ? "" : tail.previous.keys.iterator().next();
    }

    private static Bucket insertAfter(Bucket before, long count) {
        Bucket bucket = new Bucket(count);
        bucket.next = before.next;
        bucket.previous = before;
        before.next.previous = bucket;
        before.next = bucket;
        return bucket;
    }

    private static void removeFrom(Bucket bucket, String key) {
        bucket.keys.remove(key);
        if (bucket.keys.isEmpty()) {
            bucket.previous.next = bucket.next;
            bucket.next.previous = bucket.previous;
        }
    }

    public static void main(String[] args) {
        AllOne counts = new AllOne();
        counts.inc("apple");
        counts.inc("pear");
        counts.inc("apple");
        System.out.println(counts.getMinKey());
        System.out.println(counts.getMaxKey());
        counts.dec("pear");
        System.out.println(counts.getMinKey());
    }
}
