// 
// Decompiled by Procyon v0.6.0
// 

package com.google.common.collect;

import java.util.Spliterators;
import java.util.Spliterator;
import java.util.Arrays;
import java.util.Collections;
import java.util.Collection;
import com.google.common.annotations.GwtIncompatible;

@GwtIncompatible
class CompactLinkedHashSet<E> extends CompactHashSet<E>
{
    private static final int ENDPOINT = -2;
    private transient int[] predecessor;
    private transient int[] successor;
    private transient int firstEntry;
    private transient int lastEntry;
    
    public static <E> CompactLinkedHashSet<E> create() {
        return new CompactLinkedHashSet<E>();
    }
    
    public static <E> CompactLinkedHashSet<E> create(final Collection<? extends E> collection) {
        final CompactLinkedHashSet<E> set = createWithExpectedSize(collection.size());
        set.addAll((Collection<?>)collection);
        return set;
    }
    
    public static <E> CompactLinkedHashSet<E> create(final E... elements) {
        final CompactLinkedHashSet<E> set = createWithExpectedSize(elements.length);
        Collections.addAll(set, elements);
        return set;
    }
    
    public static <E> CompactLinkedHashSet<E> createWithExpectedSize(final int expectedSize) {
        return new CompactLinkedHashSet<E>(expectedSize);
    }
    
    CompactLinkedHashSet() {
    }
    
    CompactLinkedHashSet(final int expectedSize) {
        super(expectedSize);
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
        final int expectedSize = this.elements.length;
        this.predecessor = new int[expectedSize];
        this.successor = new int[expectedSize];
        Arrays.fill(this.predecessor, -1);
        Arrays.fill(this.successor, -1);
    }
    
    private int getPredecessor(final int entry) {
        return this.predecessor[entry];
    }
    
    @Override
    int getSuccessor(final int entry) {
        return this.successor[entry];
    }
    
    private void setSuccessor(final int entry, final int succ) {
        this.successor[entry] = succ;
    }
    
    private void setPredecessor(final int entry, final int pred) {
        this.predecessor[entry] = pred;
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
    void insertEntry(final int entryIndex, final E object, final int hash) {
        super.insertEntry(entryIndex, object, hash);
        this.setSucceeds(this.lastEntry, entryIndex);
        this.setSucceeds(entryIndex, -2);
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
        this.predecessor[srcIndex] = -1;
        this.successor[srcIndex] = -1;
    }
    
    @Override
    void resizeEntries(final int newCapacity) {
        super.resizeEntries(newCapacity);
        final int oldCapacity = this.predecessor.length;
        this.predecessor = Arrays.copyOf(this.predecessor, newCapacity);
        this.successor = Arrays.copyOf(this.successor, newCapacity);
        if (oldCapacity < newCapacity) {
            Arrays.fill(this.predecessor, oldCapacity, newCapacity, -1);
            Arrays.fill(this.successor, oldCapacity, newCapacity, -1);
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
    public Object[] toArray() {
        return ObjectArrays.toArrayImpl(this);
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return ObjectArrays.toArrayImpl(this, a);
    }
    
    @Override
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator((Collection<? extends E>)this, 17);
    }
    
    @Override
    public void clear() {
        if (this.needsAllocArrays()) {
            return;
        }
        this.firstEntry = -2;
        this.lastEntry = -2;
        Arrays.fill(this.predecessor, 0, this.size(), -1);
        Arrays.fill(this.successor, 0, this.size(), -1);
        super.clear();
    }
}
