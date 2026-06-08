package kotlin.collections.builders;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt__ArraysJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ListBuilder extends AbstractMutableList implements List, RandomAccess, Serializable {
    public static final ListBuilder Empty;
    private Object[] backing;
    private boolean isReadOnly;
    private int length;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BuilderSubList extends AbstractMutableList implements List, RandomAccess, Serializable {
        private Object[] backing;
        private int length;
        private final int offset;
        private final BuilderSubList parent;
        private final ListBuilder root;

        public BuilderSubList(Object[] objArr, int i, int i2, BuilderSubList builderSubList, ListBuilder listBuilder) {
            this.backing = objArr;
            this.offset = i;
            this.length = i2;
            this.parent = builderSubList;
            this.root = listBuilder;
            ((AbstractList) this).modCount = ((AbstractList) listBuilder).modCount;
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() throws NotSerializableException {
            if (this.root.isReadOnly) {
                return new SerializedCollection(0, this);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(Object obj) {
            checkIsMutable();
            checkForComodification$4();
            addAtInternal(this.offset + this.length, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection collection) {
            checkIsMutable();
            checkForComodification$4();
            int size = collection.size();
            addAllInternal(this.offset + this.length, collection, size);
            return size > 0;
        }

        public final void addAllInternal(int i, Collection collection, int i2) {
            ((AbstractList) this).modCount++;
            BuilderSubList builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.addAllInternal(i, collection, i2);
            } else {
                ListBuilder listBuilder = this.root;
                ListBuilder listBuilder2 = ListBuilder.Empty;
                listBuilder.addAllInternal$1(i, collection, i2);
            }
            this.backing = this.root.backing;
            this.length += i2;
        }

        public final void addAtInternal(int i, Object obj) {
            ((AbstractList) this).modCount++;
            BuilderSubList builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.addAtInternal(i, obj);
            } else {
                ListBuilder listBuilder = this.root;
                ListBuilder listBuilder2 = ListBuilder.Empty;
                listBuilder.addAtInternal$1(i, obj);
            }
            this.backing = this.root.backing;
            this.length++;
        }

        public final void checkForComodification$4() {
            if (((AbstractList) this.root).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        public final void checkIsMutable() {
            if (this.root.isReadOnly) {
                throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            checkIsMutable();
            checkForComodification$4();
            removeRangeInternal(this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            checkForComodification$4();
            if (obj == this) {
                return true;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                Object[] objArr = this.backing;
                int i = this.offset;
                int i2 = this.length;
                if (i2 == list.size()) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (Intrinsics.areEqual(objArr[i + i3], list.get(i3))) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i) {
            checkForComodification$4();
            int i2 = this.length;
            if (i < 0 || i >= i2) {
                throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
            }
            return this.backing[this.offset + i];
        }

        @Override // kotlin.collections.AbstractMutableList
        public final int getSize() {
            checkForComodification$4();
            return this.length;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            checkForComodification$4();
            Object[] objArr = this.backing;
            int i = this.offset;
            int i2 = this.length;
            int iHashCode = 1;
            for (int i3 = 0; i3 < i2; i3++) {
                Object obj = objArr[i + i3];
                iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            checkForComodification$4();
            for (int i = 0; i < this.length; i++) {
                if (Intrinsics.areEqual(this.backing[this.offset + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            checkForComodification$4();
            return this.length == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            checkForComodification$4();
            for (int i = this.length - 1; i >= 0; i--) {
                if (Intrinsics.areEqual(this.backing[this.offset + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object obj) {
            checkIsMutable();
            checkForComodification$4();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                removeAt(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(Collection collection) {
            checkIsMutable();
            checkForComodification$4();
            return retainOrRemoveAllInternal(false, collection, this.offset, this.length) > 0;
        }

        @Override // kotlin.collections.AbstractMutableList
        public final Object removeAt(int i) {
            checkIsMutable();
            checkForComodification$4();
            int i2 = this.length;
            if (i < 0 || i >= i2) {
                throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
            }
            return removeAtInternal(this.offset + i);
        }

        public final Object removeAtInternal(int i) {
            Object objRemoveAtInternal$1;
            ((AbstractList) this).modCount++;
            BuilderSubList builderSubList = this.parent;
            if (builderSubList != null) {
                objRemoveAtInternal$1 = builderSubList.removeAtInternal(i);
            } else {
                ListBuilder listBuilder = this.root;
                ListBuilder listBuilder2 = ListBuilder.Empty;
                objRemoveAtInternal$1 = listBuilder.removeAtInternal$1(i);
            }
            this.length--;
            return objRemoveAtInternal$1;
        }

        public final void removeRangeInternal(int i, int i2) {
            if (i2 > 0) {
                ((AbstractList) this).modCount++;
            }
            BuilderSubList builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.removeRangeInternal(i, i2);
            } else {
                ListBuilder listBuilder = this.root;
                ListBuilder listBuilder2 = ListBuilder.Empty;
                listBuilder.removeRangeInternal$1(i, i2);
            }
            this.length -= i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(Collection collection) {
            checkIsMutable();
            checkForComodification$4();
            return retainOrRemoveAllInternal(true, collection, this.offset, this.length) > 0;
        }

        public final int retainOrRemoveAllInternal(boolean z, Collection collection, int i, int i2) {
            int iRetainOrRemoveAllInternal$1;
            BuilderSubList builderSubList = this.parent;
            if (builderSubList != null) {
                iRetainOrRemoveAllInternal$1 = builderSubList.retainOrRemoveAllInternal(z, collection, i, i2);
            } else {
                ListBuilder listBuilder = this.root;
                ListBuilder listBuilder2 = ListBuilder.Empty;
                iRetainOrRemoveAllInternal$1 = listBuilder.retainOrRemoveAllInternal$1(z, collection, i, i2);
            }
            if (iRetainOrRemoveAllInternal$1 > 0) {
                ((AbstractList) this).modCount++;
            }
            this.length -= iRetainOrRemoveAllInternal$1;
            return iRetainOrRemoveAllInternal$1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i, Object obj) {
            checkIsMutable();
            checkForComodification$4();
            int i2 = this.length;
            if (i < 0 || i >= i2) {
                throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
            }
            Object[] objArr = this.backing;
            int i3 = this.offset;
            Object obj2 = objArr[i3 + i];
            objArr[i3 + i] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List subList(int i, int i2) {
            AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, this.length);
            return new BuilderSubList(this.backing, this.offset + i, i2 - i, this, this.root);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray(Object[] objArr) {
            checkForComodification$4();
            int length = objArr.length;
            int i = this.length;
            if (length < i) {
                Object[] objArr2 = this.backing;
                int i2 = this.offset;
                return Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            }
            Object[] objArr3 = this.backing;
            int i3 = this.offset;
            ArraysKt.copyInto(0, i3, i + i3, objArr3, objArr);
            int i4 = this.length;
            if (i4 < objArr.length) {
                objArr[i4] = null;
            }
            return objArr;
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            checkForComodification$4();
            return ListBuilderKt.access$subarrayContentToString(this.backing, this.offset, this.length, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator listIterator(int i) {
            checkForComodification$4();
            int i2 = this.length;
            if (i < 0 || i > i2) {
                throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
            }
            Itr itr = new Itr(1);
            itr.list = this;
            itr.index = i;
            itr.lastIndex = -1;
            itr.expectedModCount = ((java.util.AbstractList) this).modCount;
            VarHandle.storeStoreFence();
            return itr;
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i, Object obj) {
            checkIsMutable();
            checkForComodification$4();
            int i2 = this.length;
            if (i >= 0 && i <= i2) {
                addAtInternal(this.offset + i, obj);
                return;
            }
            throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i, Collection collection) {
            checkIsMutable();
            checkForComodification$4();
            int i2 = this.length;
            if (i >= 0 && i <= i2) {
                int size = collection.size();
                addAllInternal(this.offset + i, collection, size);
                return size > 0;
            }
            throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray() {
            checkForComodification$4();
            Object[] objArr = this.backing;
            int i = this.offset;
            int i2 = this.length + i;
            ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, objArr.length);
            return Arrays.copyOfRange(objArr, i, i2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Itr implements ListIterator, KMappedMarker {
        public final /* synthetic */ int $r8$classId;
        public int expectedModCount;
        public int index;
        public int lastIndex;
        public AbstractMutableList list;

        public /* synthetic */ Itr(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    checkForComodification$3();
                    ListBuilder listBuilder = (ListBuilder) this.list;
                    int i = this.index;
                    this.index = i + 1;
                    listBuilder.add(i, obj);
                    this.lastIndex = -1;
                    this.expectedModCount = ((java.util.AbstractList) ((ListBuilder) this.list)).modCount;
                    break;
                default:
                    checkForComodification$2();
                    BuilderSubList builderSubList = (BuilderSubList) this.list;
                    int i2 = this.index;
                    this.index = i2 + 1;
                    builderSubList.add(i2, obj);
                    this.lastIndex = -1;
                    this.expectedModCount = ((java.util.AbstractList) ((BuilderSubList) this.list)).modCount;
                    break;
            }
        }

        public void checkForComodification$2() {
            if (((java.util.AbstractList) ((BuilderSubList) this.list).root).modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        public void checkForComodification$3() {
            if (((java.util.AbstractList) ((ListBuilder) this.list)).modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.index < ((ListBuilder) this.list).length) {
                    }
                    break;
                default:
                    if (this.index < ((BuilderSubList) this.list).length) {
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.index > 0) {
                    }
                    break;
                default:
                    if (this.index > 0) {
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            switch (this.$r8$classId) {
                case 0:
                    checkForComodification$3();
                    if (this.index >= ((ListBuilder) this.list).length) {
                        throw new NoSuchElementException();
                    }
                    int i = this.index;
                    this.index = i + 1;
                    this.lastIndex = i;
                    return ((ListBuilder) this.list).backing[this.lastIndex];
                default:
                    checkForComodification$2();
                    if (this.index >= ((BuilderSubList) this.list).length) {
                        throw new NoSuchElementException();
                    }
                    int i2 = this.index;
                    this.index = i2 + 1;
                    this.lastIndex = i2;
                    return ((BuilderSubList) this.list).backing[((BuilderSubList) this.list).offset + this.lastIndex];
            }
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            switch (this.$r8$classId) {
            }
            return this.index;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            switch (this.$r8$classId) {
                case 0:
                    checkForComodification$3();
                    int i = this.index;
                    if (i <= 0) {
                        throw new NoSuchElementException();
                    }
                    int i2 = i - 1;
                    this.index = i2;
                    this.lastIndex = i2;
                    return ((ListBuilder) this.list).backing[this.lastIndex];
                default:
                    checkForComodification$2();
                    int i3 = this.index;
                    if (i3 <= 0) {
                        throw new NoSuchElementException();
                    }
                    int i4 = i3 - 1;
                    this.index = i4;
                    this.lastIndex = i4;
                    return ((BuilderSubList) this.list).backing[((BuilderSubList) this.list).offset + this.lastIndex];
            }
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            int i;
            switch (this.$r8$classId) {
                case 0:
                    i = this.index;
                    break;
                default:
                    i = this.index;
                    break;
            }
            return i - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            switch (this.$r8$classId) {
                case 0:
                    checkForComodification$3();
                    int i = this.lastIndex;
                    if (i == -1) {
                        throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                    }
                    ((ListBuilder) this.list).removeAt(i);
                    this.index = this.lastIndex;
                    this.lastIndex = -1;
                    this.expectedModCount = ((java.util.AbstractList) ((ListBuilder) this.list)).modCount;
                    return;
                default:
                    checkForComodification$2();
                    int i2 = this.lastIndex;
                    if (i2 == -1) {
                        throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                    }
                    ((BuilderSubList) this.list).removeAt(i2);
                    this.index = this.lastIndex;
                    this.lastIndex = -1;
                    this.expectedModCount = ((java.util.AbstractList) ((BuilderSubList) this.list)).modCount;
                    return;
            }
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    checkForComodification$3();
                    int i = this.lastIndex;
                    if (i == -1) {
                        throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                    }
                    ((ListBuilder) this.list).set(i, obj);
                    return;
                default:
                    checkForComodification$2();
                    int i2 = this.lastIndex;
                    if (i2 == -1) {
                        throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                    }
                    ((BuilderSubList) this.list).set(i2, obj);
                    return;
            }
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        Empty = listBuilder;
    }

    public ListBuilder(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.backing = new Object[i];
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedCollection(0, this);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        checkIsMutable$1();
        addAtInternal$1(this.length, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        checkIsMutable$1();
        int size = collection.size();
        addAllInternal$1(this.length, collection, size);
        return size > 0;
    }

    public final void addAllInternal$1(int i, Collection collection, int i2) {
        ((java.util.AbstractList) this).modCount++;
        insertAtInternal(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.backing[i + i3] = it.next();
        }
    }

    public final void addAtInternal$1(int i, Object obj) {
        ((java.util.AbstractList) this).modCount++;
        insertAtInternal(i, 1);
        this.backing[i] = obj;
    }

    public final ListBuilder build() {
        checkIsMutable$1();
        this.isReadOnly = true;
        return this.length > 0 ? this : Empty;
    }

    public final void checkIsMutable$1() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        checkIsMutable$1();
        removeRangeInternal$1(0, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.backing;
            int i = this.length;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (Intrinsics.areEqual(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.length;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
        }
        return this.backing[i];
    }

    @Override // kotlin.collections.AbstractMutableList
    public final int getSize() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.backing;
        int i = this.length;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.length; i++) {
            if (Intrinsics.areEqual(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    public final void insertAtInternal(int i, int i2) {
        int i3 = this.length + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.backing;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.backing = Arrays.copyOf(objArr, i4);
        }
        Object[] objArr2 = this.backing;
        ArraysKt.copyInto(i + i2, i, this.length, objArr2, objArr2);
        this.length += i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.length - 1; i >= 0; i--) {
            if (Intrinsics.areEqual(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        checkIsMutable$1();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        checkIsMutable$1();
        return retainOrRemoveAllInternal$1(false, collection, 0, this.length) > 0;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final Object removeAt(int i) {
        checkIsMutable$1();
        int i2 = this.length;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
        }
        return removeAtInternal$1(i);
    }

    public final Object removeAtInternal$1(int i) {
        ((java.util.AbstractList) this).modCount++;
        Object[] objArr = this.backing;
        Object obj = objArr[i];
        ArraysKt.copyInto(i, i + 1, this.length, objArr, objArr);
        Object[] objArr2 = this.backing;
        int i2 = this.length;
        objArr2[i2 - 1] = null;
        this.length = i2 - 1;
        return obj;
    }

    public final void removeRangeInternal$1(int i, int i2) {
        if (i2 > 0) {
            ((java.util.AbstractList) this).modCount++;
        }
        Object[] objArr = this.backing;
        ArraysKt.copyInto(i, i + i2, this.length, objArr, objArr);
        Object[] objArr2 = this.backing;
        int i3 = this.length;
        ListBuilderKt.resetRange(objArr2, i3 - i2, i3);
        this.length -= i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        checkIsMutable$1();
        return retainOrRemoveAllInternal$1(true, collection, 0, this.length) > 0;
    }

    public final int retainOrRemoveAllInternal$1(boolean z, Collection collection, int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + i3;
            if (collection.contains(this.backing[i5]) == z) {
                Object[] objArr = this.backing;
                i3++;
                objArr[i4 + i] = objArr[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        Object[] objArr2 = this.backing;
        ArraysKt.copyInto(i + i4, i2 + i, this.length, objArr2, objArr2);
        Object[] objArr3 = this.backing;
        int i7 = this.length;
        ListBuilderKt.resetRange(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((java.util.AbstractList) this).modCount++;
        }
        this.length -= i6;
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        checkIsMutable$1();
        int i2 = this.length;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
        }
        Object[] objArr = this.backing;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, this.length);
        return new BuilderSubList(this.backing, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.length;
        if (length < i) {
            return Arrays.copyOfRange(this.backing, 0, i, objArr.getClass());
        }
        ArraysKt.copyInto(0, 0, i, this.backing, objArr);
        int i2 = this.length;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return ListBuilderKt.access$subarrayContentToString(this.backing, 0, this.length, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.length;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
        }
        Itr itr = new Itr(0);
        itr.list = this;
        itr.index = i;
        itr.lastIndex = -1;
        itr.expectedModCount = ((java.util.AbstractList) this).modCount;
        VarHandle.storeStoreFence();
        return itr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        checkIsMutable$1();
        int i2 = this.length;
        if (i >= 0 && i <= i2) {
            addAtInternal$1(i, obj);
            return;
        }
        throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        checkIsMutable$1();
        int i2 = this.length;
        if (i >= 0 && i <= i2) {
            int size = collection.size();
            addAllInternal$1(i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        Object[] objArr = this.backing;
        int i = this.length;
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i, objArr.length);
        return Arrays.copyOfRange(objArr, 0, i);
    }
}
