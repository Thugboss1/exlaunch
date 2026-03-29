// 
// Decompiled by Procyon v0.6.0
// 

package com.google.common.collect;

import java.util.Collection;
import java.util.Spliterators;
import java.util.Spliterator;
import java.util.Map;
import java.util.Set;
import java.util.Arrays;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.annotations.GwtIncompatible;

@GwtIncompatible
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V>
{
    private static final int ENDPOINT = -2;
    @VisibleForTesting
    transient long[] links;
    private transient int firstEntry;
    private transient int lastEntry;
    private final boolean accessOrder;
    
    public static <K, V> CompactLinkedHashMap<K, V> create() {
        return new CompactLinkedHashMap<K, V>();
    }
    
    public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(final int expectedSize) {
        return new CompactLinkedHashMap<K, V>(expectedSize);
    }
    
    CompactLinkedHashMap() {
        this(3);
    }
    
    CompactLinkedHashMap(final int expectedSize) {
        this(expectedSize, false);
    }
    
    CompactLinkedHashMap(final int expectedSize, final boolean accessOrder) {
        super(expectedSize);
        this.accessOrder = accessOrder;
    }
    
    @Override
    void init(final int expectedSize) {
        super.init(expectedSize);
        this.firstEntry = -2;
        this.lastEntry = -2;
    }
    
    @Override
    void allocArrays() {
        super.allocArrays();
        final int expectedSize = this.keys.length;
        Arrays.fill(this.links = new long[expectedSize], -1L);
    }
    
    private int getPredecessor(final int entry) {
        return (int)(this.links[entry] >>> 32);
    }
    
    @Override
    int getSuccessor(final int entry) {
        return (int)this.links[entry];
    }
    
    private void setSuccessor(final int entry, final int succ) {
        final long succMask = 4294967295L;
        this.links[entry] = ((this.links[entry] & ~succMask) | ((long)succ & succMask));
    }
    
    private void setPredecessor(final int entry, final int pred) {
        final long predMask = -4294967296L;
        this.links[entry] = ((this.links[entry] & ~predMask) | (long)pred << 32);
    }
    
    private void setSucceeds(final int pred, final int succ) {
        if (pred == -2) {
            this.firstEntry = succ;
        }
        else {
            this.setSuccessor(pred, succ);
        }
        if (succ == -2) {
            this.lastEntry = pred;
        }
        else {
            this.setPredecessor(succ, pred);
        }
    }
    
    @Override
    void insertEntry(final int entryIndex, final K key, final V value, final int hash) {
        super.insertEntry(entryIndex, key, value, hash);
        this.setSucceeds(this.lastEntry, entryIndex);
        this.setSucceeds(entryIndex, -2);
    }
    
    @Override
    void accessEntry(final int index) {
        if (this.accessOrder) {
            this.setSucceeds(this.getPredecessor(index), this.getSuccessor(index));
            this.setSucceeds(this.lastEntry, index);
            this.setSucceeds(index, -2);
            ++this.modCount;
        }
    }
    
    @Override
    void moveLastEntry(final int dstIndex) {
        final int srcIndex = this.size() - 1;
        super.moveLastEntry(dstIndex);
        this.setSucceeds(this.getPredecessor(dstIndex), this.getSuccessor(dstIndex));
        if (dstIndex < srcIndex) {
            this.setSucceeds(this.getPredecessor(srcIndex), dstIndex);
            this.setSucceeds(dstIndex, this.getSuccessor(srcIndex));
        }
        this.links[srcIndex] = -1L;
    }
    
    @Override
    void resizeEntries(final int newCapacity) {
        super.resizeEntries(newCapacity);
        final int oldCapacity = this.links.length;
        this.links = Arrays.copyOf(this.links, newCapacity);
        if (oldCapacity < newCapacity) {
            Arrays.fill(this.links, oldCapacity, newCapacity, -1L);
        }
    }
    
    @Override
    int firstEntryIndex() {
        return this.firstEntry;
    }
    
    @Override
    int adjustAfterRemove(final int indexBeforeRemove, final int indexRemoved) {
        return (indexBeforeRemove >= this.size()) ? indexRemoved : indexBeforeRemove;
    }
    
    @Override
    Set<Map.Entry<K, V>> createEntrySet() {
        class EntrySetImpl extends EntrySetView
        {
            @Override
            public Spliterator<Map.Entry<K, V>> spliterator() {
                return Spliterators.spliterator((Collection<? extends Map.Entry<K, V>>)this, 17);
            }
        }
        return (Set<Map.Entry<K, V>>)new EntrySetImpl();
    }
    
    @Override
    Set<K> createKeySet() {
        class KeySetImpl extends KeySetView
        {
            @Override
            public Object[] toArray() {
                return ObjectArrays.toArrayImpl(this);
            }
            
            @Override
            public <T> T[] toArray(final T[] a) {
                return ObjectArrays.toArrayImpl(this, a);
            }
            
            @Override
            public Spliterator<K> spliterator() {
                return Spliterators.spliterator((Collection<? extends K>)this, 17);
            }
        }
        return (Set<K>)new KeySetImpl();
    }
    
    @Override
    Collection<V> createValues() {
        class ValuesImpl extends ValuesView
        {
            @Override
            public Object[] toArray() {
                return ObjectArrays.toArrayImpl(this);
            }
            
            @Override
            public <T> T[] toArray(final T[] a) {
                return ObjectArrays.toArrayImpl(this, a);
            }
            
            @Override
            public Spliterator<V> spliterator() {
                return Spliterators.spliterator((Collection<? extends V>)this, 16);
            }
        }
        return (Collection<V>)new ValuesImpl();
    }
    
    @Override
    public void clear() {
        if (this.needsAllocArrays()) {
            return;
        }
        this.firstEntry = -2;
        this.lastEntry = -2;
        Arrays.fill(this.links, 0, this.size(), -1L);
        super.clear();
    }
}
