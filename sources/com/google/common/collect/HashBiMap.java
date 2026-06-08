package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HashBiMap extends AbstractMap implements BiMap, Serializable {
    public transient KeySet entrySet;
    public transient int firstInInsertionOrder;
    public transient int[] hashTableKToV;
    public transient int[] hashTableVToK;
    public transient BiMap inverse;
    public transient KeySet keySet;
    public transient Object[] keys;
    public transient int lastInInsertionOrder;
    public transient int modCount;
    public transient int[] nextInBucketKToV;
    public transient int[] nextInBucketVToK;
    public transient int[] nextInInsertionOrder;
    public transient int[] prevInInsertionOrder;
    public transient int size;
    public transient KeySet valueSet;
    public transient Object[] values;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EntryForKey extends AbstractMapEntry {
        public final /* synthetic */ int $r8$classId;
        public int index;
        public Object key;
        public HashBiMap this$0;

        public /* synthetic */ EntryForKey(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            switch (this.$r8$classId) {
            }
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            switch (this.$r8$classId) {
                case 0:
                    updateIndex();
                    int i = this.index;
                    if (i == -1) {
                        return null;
                    }
                    return this.this$0.values[i];
                default:
                    updateIndex$1();
                    int i2 = this.index;
                    if (i2 == -1) {
                        return null;
                    }
                    return this.this$0.keys[i2];
            }
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    updateIndex();
                    int i = this.index;
                    if (i == -1) {
                        this.this$0.put(this.key, obj);
                        return null;
                    }
                    Object obj2 = this.this$0.values[i];
                    if (Objects.equal(obj2, obj)) {
                        return obj;
                    }
                    this.this$0.replaceValueInEntry(this.index, obj);
                    return obj2;
                default:
                    updateIndex$1();
                    int i2 = this.index;
                    if (i2 == -1) {
                        this.this$0.putInverse(this.key, obj);
                        return null;
                    }
                    Object obj3 = this.this$0.keys[i2];
                    if (Objects.equal(obj3, obj)) {
                        return obj;
                    }
                    this.this$0.replaceKeyInEntry(this.index, obj);
                    return obj3;
            }
        }

        public void updateIndex() {
            int i = this.index;
            if (i != -1) {
                HashBiMap hashBiMap = this.this$0;
                if (i <= hashBiMap.size && Objects.equal(hashBiMap.keys[i], this.key)) {
                    return;
                }
            }
            HashBiMap hashBiMap2 = this.this$0;
            Object obj = this.key;
            this.index = hashBiMap2.findEntryByKey(Hashing.smearedHash(obj), obj);
        }

        public void updateIndex$1() {
            int i = this.index;
            if (i != -1) {
                HashBiMap hashBiMap = this.this$0;
                if (i <= hashBiMap.size && Objects.equal(this.key, hashBiMap.values[i])) {
                    return;
                }
            }
            HashBiMap hashBiMap2 = this.this$0;
            Object obj = this.key;
            hashBiMap2.getClass();
            this.index = hashBiMap2.findEntryByValue(Hashing.smearedHash(obj), obj);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class Inverse extends AbstractMap implements BiMap, Serializable {
        private final HashBiMap forward;
        public transient InverseEntrySet inverseEntrySet;

        public Inverse(HashBiMap hashBiMap) {
            this.forward = hashBiMap;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.forward.inverse = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            return this.forward.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsValue(Object obj) {
            return this.forward.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set entrySet() {
            InverseEntrySet inverseEntrySet = this.inverseEntrySet;
            if (inverseEntrySet != null) {
                return inverseEntrySet;
            }
            InverseEntrySet inverseEntrySet2 = new InverseEntrySet(this.forward);
            this.inverseEntrySet = inverseEntrySet2;
            return inverseEntrySet2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            HashBiMap hashBiMap = this.forward;
            hashBiMap.getClass();
            int iFindEntryByValue = hashBiMap.findEntryByValue(Hashing.smearedHash(obj), obj);
            if (iFindEntryByValue == -1) {
                return null;
            }
            return hashBiMap.keys[iFindEntryByValue];
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object put(Object obj, Object obj2) {
            return this.forward.putInverse(obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            HashBiMap hashBiMap = this.forward;
            hashBiMap.getClass();
            int iSmearedHash = Hashing.smearedHash(obj);
            int iFindEntryByValue = hashBiMap.findEntryByValue(iSmearedHash, obj);
            if (iFindEntryByValue == -1) {
                return null;
            }
            Object obj2 = hashBiMap.keys[iFindEntryByValue];
            hashBiMap.removeEntry(iFindEntryByValue, Hashing.smearedHash(obj2), iSmearedHash);
            return obj2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            return this.forward.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Collection values() {
            return this.forward.keySet();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InverseEntrySet extends View {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            HashBiMap hashBiMap = this.biMap;
            hashBiMap.getClass();
            int iFindEntryByValue = hashBiMap.findEntryByValue(Hashing.smearedHash(key), key);
            return iFindEntryByValue != -1 && Objects.equal(this.biMap.keys[iFindEntryByValue], value);
        }

        @Override // com.google.common.collect.HashBiMap.View
        public final Object forEntry(int i) {
            HashBiMap hashBiMap = this.biMap;
            EntryForKey entryForKey = new EntryForKey(1);
            entryForKey.this$0 = hashBiMap;
            entryForKey.key = hashBiMap.values[i];
            entryForKey.index = i;
            VarHandle.storeStoreFence();
            return entryForKey;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iSmearedHash = Hashing.smearedHash(key);
            int iFindEntryByValue = this.biMap.findEntryByValue(iSmearedHash, key);
            if (iFindEntryByValue == -1 || !Objects.equal(this.biMap.keys[iFindEntryByValue], value)) {
                return false;
            }
            HashBiMap hashBiMap = this.biMap;
            hashBiMap.removeEntry(iFindEntryByValue, Hashing.smearedHash(hashBiMap.keys[iFindEntryByValue]), iSmearedHash);
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class KeySet extends View {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ HashBiMap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ KeySet(HashBiMap hashBiMap, int i) {
            super(hashBiMap);
            this.$r8$classId = i;
            this.this$0 = hashBiMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return this.this$0.containsKey(obj);
                case 1:
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        int iFindEntryByKey = this.this$0.findEntryByKey(Hashing.smearedHash(key), key);
                        if (iFindEntryByKey != -1 && Objects.equal(value, this.this$0.values[iFindEntryByKey])) {
                            return true;
                        }
                    }
                    return false;
                default:
                    return this.this$0.containsValue(obj);
            }
        }

        @Override // com.google.common.collect.HashBiMap.View
        public final Object forEntry(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return this.this$0.keys[i];
                case 1:
                    HashBiMap hashBiMap = this.this$0;
                    EntryForKey entryForKey = new EntryForKey(0);
                    entryForKey.this$0 = hashBiMap;
                    entryForKey.key = hashBiMap.keys[i];
                    entryForKey.index = i;
                    VarHandle.storeStoreFence();
                    return entryForKey;
                default:
                    return this.this$0.values[i];
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    int iSmearedHash = Hashing.smearedHash(obj);
                    int iFindEntryByKey = this.this$0.findEntryByKey(iSmearedHash, obj);
                    if (iFindEntryByKey != -1) {
                        this.this$0.removeEntryKeyHashKnown(iFindEntryByKey, iSmearedHash);
                    }
                    break;
                case 1:
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        int iSmearedHash2 = Hashing.smearedHash(key);
                        int iFindEntryByKey2 = this.this$0.findEntryByKey(iSmearedHash2, key);
                        if (iFindEntryByKey2 != -1 && Objects.equal(value, this.this$0.values[iFindEntryByKey2])) {
                            this.this$0.removeEntryKeyHashKnown(iFindEntryByKey2, iSmearedHash2);
                        }
                    }
                    break;
                default:
                    int iSmearedHash3 = Hashing.smearedHash(obj);
                    int iFindEntryByValue = this.this$0.findEntryByValue(iSmearedHash3, obj);
                    if (iFindEntryByValue != -1) {
                        HashBiMap hashBiMap = this.this$0;
                        hashBiMap.removeEntry(iFindEntryByValue, Hashing.smearedHash(hashBiMap.keys[iFindEntryByValue]), iSmearedHash3);
                    }
                    break;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class View extends AbstractSet {
        public final HashBiMap biMap;

        /* JADX INFO: renamed from: com.google.common.collect.HashBiMap$View$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Iterator {
            public int expectedModCount;
            public int index;
            public int indexToRemove;
            public int remaining;
            public /* synthetic */ View this$0;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.this$0.biMap.modCount == this.expectedModCount) {
                    return this.index != -2 && this.remaining > 0;
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public final Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object objForEntry = this.this$0.forEntry(this.index);
                int i = this.index;
                this.indexToRemove = i;
                this.index = this.this$0.biMap.nextInInsertionOrder[i];
                this.remaining--;
                return objForEntry;
            }

            @Override // java.util.Iterator
            public final void remove() {
                HashBiMap hashBiMap = this.this$0.biMap;
                if (hashBiMap.modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
                int i = this.indexToRemove;
                if (!(i != -1)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                hashBiMap.removeEntryKeyHashKnown(i, Hashing.smearedHash(hashBiMap.keys[i]));
                int i2 = this.index;
                HashBiMap hashBiMap2 = this.this$0.biMap;
                if (i2 == hashBiMap2.size) {
                    this.index = this.indexToRemove;
                }
                this.indexToRemove = -1;
                this.expectedModCount = hashBiMap2.modCount;
            }
        }

        public View(HashBiMap hashBiMap) {
            this.biMap = hashBiMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.biMap.clear();
        }

        public abstract Object forEntry(int i);

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            HashBiMap hashBiMap = this.biMap;
            anonymousClass1.index = hashBiMap.firstInInsertionOrder;
            anonymousClass1.indexToRemove = -1;
            anonymousClass1.expectedModCount = hashBiMap.modCount;
            anonymousClass1.remaining = hashBiMap.size;
            VarHandle.storeStoreFence();
            return anonymousClass1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.biMap.size;
        }
    }

    public static HashBiMap create() {
        HashBiMap hashBiMap = new HashBiMap();
        hashBiMap.init();
        return hashBiMap;
    }

    public static int[] createFilledWithAbsent(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        init();
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.size);
        for (Map.Entry entry : (View) entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public final int bucket(int i) {
        return (this.hashTableKToV.length - 1) & i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.hashTableKToV, -1);
        Arrays.fill(this.hashTableVToK, -1);
        Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return findEntryByKey(Hashing.smearedHash(obj), obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        return findEntryByValue(Hashing.smearedHash(obj), obj) != -1;
    }

    public final void deleteFromTableKToV(int i, int i2) {
        Preconditions.checkArgument(i != -1);
        int iBucket = bucket(i2);
        int[] iArr = this.hashTableKToV;
        int i3 = iArr[iBucket];
        if (i3 == i) {
            int[] iArr2 = this.nextInBucketKToV;
            iArr[iBucket] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.nextInBucketKToV[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.keys[i]);
            }
            if (i3 == i) {
                int[] iArr3 = this.nextInBucketKToV;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.nextInBucketKToV[i3];
        }
    }

    public final void deleteFromTableVToK(int i, int i2) {
        Preconditions.checkArgument(i != -1);
        int iBucket = bucket(i2);
        int[] iArr = this.hashTableVToK;
        int i3 = iArr[iBucket];
        if (i3 == i) {
            int[] iArr2 = this.nextInBucketVToK;
            iArr[iBucket] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.nextInBucketVToK[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.values[i]);
            }
            if (i3 == i) {
                int[] iArr3 = this.nextInBucketVToK;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.nextInBucketVToK[i3];
        }
    }

    public final void ensureCapacity(int i) {
        int[] iArr = this.nextInBucketKToV;
        if (iArr.length < i) {
            int iExpandedCapacity = ImmutableList.Builder.expandedCapacity(iArr.length, i);
            this.keys = Arrays.copyOf(this.keys, iExpandedCapacity);
            this.values = Arrays.copyOf(this.values, iExpandedCapacity);
            int[] iArr2 = this.nextInBucketKToV;
            int length = iArr2.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr2, iExpandedCapacity);
            Arrays.fill(iArrCopyOf, length, iExpandedCapacity, -1);
            this.nextInBucketKToV = iArrCopyOf;
            int[] iArr3 = this.nextInBucketVToK;
            int length2 = iArr3.length;
            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, iExpandedCapacity);
            Arrays.fill(iArrCopyOf2, length2, iExpandedCapacity, -1);
            this.nextInBucketVToK = iArrCopyOf2;
            int[] iArr4 = this.prevInInsertionOrder;
            int length3 = iArr4.length;
            int[] iArrCopyOf3 = Arrays.copyOf(iArr4, iExpandedCapacity);
            Arrays.fill(iArrCopyOf3, length3, iExpandedCapacity, -1);
            this.prevInInsertionOrder = iArrCopyOf3;
            int[] iArr5 = this.nextInInsertionOrder;
            int length4 = iArr5.length;
            int[] iArrCopyOf4 = Arrays.copyOf(iArr5, iExpandedCapacity);
            Arrays.fill(iArrCopyOf4, length4, iExpandedCapacity, -1);
            this.nextInInsertionOrder = iArrCopyOf4;
        }
        if (this.hashTableKToV.length < i) {
            int iMax = Math.max(i, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > ((int) (1.0d * ((double) iHighestOneBit))) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
                iHighestOneBit = 1073741824;
            }
            this.hashTableKToV = createFilledWithAbsent(iHighestOneBit);
            this.hashTableVToK = createFilledWithAbsent(iHighestOneBit);
            for (int i2 = 0; i2 < this.size; i2++) {
                int iBucket = bucket(Hashing.smearedHash(this.keys[i2]));
                int[] iArr6 = this.nextInBucketKToV;
                int[] iArr7 = this.hashTableKToV;
                iArr6[i2] = iArr7[iBucket];
                iArr7[iBucket] = i2;
                int iBucket2 = bucket(Hashing.smearedHash(this.values[i2]));
                int[] iArr8 = this.nextInBucketVToK;
                int[] iArr9 = this.hashTableVToK;
                iArr8[i2] = iArr9[iBucket2];
                iArr9[iBucket2] = i2;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        KeySet keySet = this.entrySet;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet(this, 1);
        this.entrySet = keySet2;
        return keySet2;
    }

    public final int findEntryByKey(int i, Object obj) {
        int[] iArr = this.hashTableKToV;
        int[] iArr2 = this.nextInBucketKToV;
        Object[] objArr = this.keys;
        for (int i2 = iArr[bucket(i)]; i2 != -1; i2 = iArr2[i2]) {
            if (Objects.equal(objArr[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    public final int findEntryByValue(int i, Object obj) {
        int[] iArr = this.hashTableVToK;
        int[] iArr2 = this.nextInBucketVToK;
        Object[] objArr = this.values;
        for (int i2 = iArr[bucket(i)]; i2 != -1; i2 = iArr2[i2]) {
            if (Objects.equal(objArr[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        int iFindEntryByKey = findEntryByKey(Hashing.smearedHash(obj), obj);
        if (iFindEntryByKey == -1) {
            return null;
        }
        return this.values[iFindEntryByKey];
    }

    public final void init() {
        CollectPreconditions.checkNonnegative(16, "expectedSize");
        int iMax = Math.max(16, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (1.0d * ((double) iHighestOneBit))) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
            iHighestOneBit = 1073741824;
        }
        this.size = 0;
        this.keys = new Object[16];
        this.values = new Object[16];
        this.hashTableKToV = createFilledWithAbsent(iHighestOneBit);
        this.hashTableVToK = createFilledWithAbsent(iHighestOneBit);
        this.nextInBucketKToV = createFilledWithAbsent(16);
        this.nextInBucketVToK = createFilledWithAbsent(16);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = createFilledWithAbsent(16);
        this.nextInInsertionOrder = createFilledWithAbsent(16);
    }

    public final void insertIntoTableKToV(int i, int i2) {
        Preconditions.checkArgument(i != -1);
        int iBucket = bucket(i2);
        int[] iArr = this.nextInBucketKToV;
        int[] iArr2 = this.hashTableKToV;
        iArr[i] = iArr2[iBucket];
        iArr2[iBucket] = i;
    }

    public final void insertIntoTableVToK(int i, int i2) {
        Preconditions.checkArgument(i != -1);
        int iBucket = bucket(i2);
        int[] iArr = this.nextInBucketVToK;
        int[] iArr2 = this.hashTableVToK;
        iArr[i] = iArr2[iBucket];
        iArr2[iBucket] = i;
    }

    public final BiMap inverse() {
        BiMap biMap = this.inverse;
        if (biMap != null) {
            return biMap;
        }
        Inverse inverse = new Inverse(this);
        this.inverse = inverse;
        return inverse;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        KeySet keySet = this.keySet;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet(this, 0);
        this.keySet = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iSmearedHash = Hashing.smearedHash(obj);
        int iFindEntryByKey = findEntryByKey(iSmearedHash, obj);
        if (iFindEntryByKey != -1) {
            Object obj3 = this.values[iFindEntryByKey];
            if (Objects.equal(obj3, obj2)) {
                return obj2;
            }
            replaceValueInEntry(iFindEntryByKey, obj2);
            return obj3;
        }
        int iSmearedHash2 = Hashing.smearedHash(obj2);
        if (!(findEntryByValue(iSmearedHash2, obj2) == -1)) {
            throw new IllegalArgumentException(Strings.lenientFormat("Value already present: %s", obj2));
        }
        ensureCapacity(this.size + 1);
        Object[] objArr = this.keys;
        int i = this.size;
        objArr[i] = obj;
        this.values[i] = obj2;
        insertIntoTableKToV(i, iSmearedHash);
        insertIntoTableVToK(this.size, iSmearedHash2);
        setSucceeds(this.lastInInsertionOrder, this.size);
        setSucceeds(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    public final Object putInverse(Object obj, Object obj2) {
        int iSmearedHash = Hashing.smearedHash(obj);
        int iFindEntryByValue = findEntryByValue(iSmearedHash, obj);
        if (iFindEntryByValue != -1) {
            Object obj3 = this.keys[iFindEntryByValue];
            if (Objects.equal(obj3, obj2)) {
                return obj2;
            }
            replaceKeyInEntry(iFindEntryByValue, obj2);
            return obj3;
        }
        int i = this.lastInInsertionOrder;
        int iSmearedHash2 = Hashing.smearedHash(obj2);
        if (!(findEntryByKey(iSmearedHash2, obj2) == -1)) {
            throw new IllegalArgumentException(Strings.lenientFormat("Key already present: %s", obj2));
        }
        ensureCapacity(this.size + 1);
        Object[] objArr = this.keys;
        int i2 = this.size;
        objArr[i2] = obj2;
        this.values[i2] = obj;
        insertIntoTableKToV(i2, iSmearedHash2);
        insertIntoTableVToK(this.size, iSmearedHash);
        int i3 = i == -2 ? this.firstInInsertionOrder : this.nextInInsertionOrder[i];
        setSucceeds(i, this.size);
        setSucceeds(this.size, i3);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        int iSmearedHash = Hashing.smearedHash(obj);
        int iFindEntryByKey = findEntryByKey(iSmearedHash, obj);
        if (iFindEntryByKey == -1) {
            return null;
        }
        Object obj2 = this.values[iFindEntryByKey];
        removeEntryKeyHashKnown(iFindEntryByKey, iSmearedHash);
        return obj2;
    }

    public final void removeEntry(int i, int i2, int i3) {
        int i4;
        int i5;
        Preconditions.checkArgument(i != -1);
        deleteFromTableKToV(i, i2);
        deleteFromTableVToK(i, i3);
        setSucceeds(this.prevInInsertionOrder[i], this.nextInInsertionOrder[i]);
        int i6 = this.size - 1;
        if (i6 != i) {
            int i7 = this.prevInInsertionOrder[i6];
            int i8 = this.nextInInsertionOrder[i6];
            setSucceeds(i7, i);
            setSucceeds(i, i8);
            Object[] objArr = this.keys;
            Object obj = objArr[i6];
            Object[] objArr2 = this.values;
            Object obj2 = objArr2[i6];
            objArr[i] = obj;
            objArr2[i] = obj2;
            int iBucket = bucket(Hashing.smearedHash(obj));
            int[] iArr = this.hashTableKToV;
            int i9 = iArr[iBucket];
            if (i9 == i6) {
                iArr[iBucket] = i;
            } else {
                int i10 = this.nextInBucketKToV[i9];
                while (true) {
                    i4 = i9;
                    i9 = i10;
                    if (i9 == i6) {
                        break;
                    } else {
                        i10 = this.nextInBucketKToV[i9];
                    }
                }
                this.nextInBucketKToV[i4] = i;
            }
            int[] iArr2 = this.nextInBucketKToV;
            iArr2[i] = iArr2[i6];
            iArr2[i6] = -1;
            int iBucket2 = bucket(Hashing.smearedHash(obj2));
            int[] iArr3 = this.hashTableVToK;
            int i11 = iArr3[iBucket2];
            if (i11 == i6) {
                iArr3[iBucket2] = i;
            } else {
                int i12 = this.nextInBucketVToK[i11];
                while (true) {
                    i5 = i11;
                    i11 = i12;
                    if (i11 == i6) {
                        break;
                    } else {
                        i12 = this.nextInBucketVToK[i11];
                    }
                }
                this.nextInBucketVToK[i5] = i;
            }
            int[] iArr4 = this.nextInBucketVToK;
            iArr4[i] = iArr4[i6];
            iArr4[i6] = -1;
        }
        Object[] objArr3 = this.keys;
        int i13 = this.size;
        objArr3[i13 - 1] = null;
        this.values[i13 - 1] = null;
        this.size = i13 - 1;
        this.modCount++;
    }

    public final void removeEntryKeyHashKnown(int i, int i2) {
        removeEntry(i, i2, Hashing.smearedHash(this.values[i]));
    }

    public final void replaceKeyInEntry(int i, Object obj) {
        Preconditions.checkArgument(i != -1);
        int iFindEntryByKey = findEntryByKey(Hashing.smearedHash(obj), obj);
        int i2 = this.lastInInsertionOrder;
        if (iFindEntryByKey != -1) {
            throw new IllegalArgumentException("Key already present in map: " + obj);
        }
        if (i2 == i) {
            i2 = this.prevInInsertionOrder[i];
        } else if (i2 == this.size) {
            i2 = iFindEntryByKey;
        }
        if (-2 == i) {
            iFindEntryByKey = this.nextInInsertionOrder[i];
        } else if (-2 != this.size) {
            iFindEntryByKey = -2;
        }
        setSucceeds(this.prevInInsertionOrder[i], this.nextInInsertionOrder[i]);
        deleteFromTableKToV(i, Hashing.smearedHash(this.keys[i]));
        this.keys[i] = obj;
        insertIntoTableKToV(i, Hashing.smearedHash(obj));
        setSucceeds(i2, i);
        setSucceeds(i, iFindEntryByKey);
    }

    public final void replaceValueInEntry(int i, Object obj) {
        Preconditions.checkArgument(i != -1);
        int iSmearedHash = Hashing.smearedHash(obj);
        if (findEntryByValue(iSmearedHash, obj) != -1) {
            throw new IllegalArgumentException("Value already present in map: " + obj);
        }
        deleteFromTableVToK(i, Hashing.smearedHash(this.values[i]));
        this.values[i] = obj;
        insertIntoTableVToK(i, iSmearedHash);
    }

    public final void setSucceeds(int i, int i2) {
        if (i == -2) {
            this.firstInInsertionOrder = i2;
        } else {
            this.nextInInsertionOrder[i] = i2;
        }
        if (i2 == -2) {
            this.lastInInsertionOrder = i;
        } else {
            this.prevInInsertionOrder[i2] = i;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set values() {
        KeySet keySet = this.valueSet;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet(this, 2);
        this.valueSet = keySet2;
        return keySet2;
    }
}
