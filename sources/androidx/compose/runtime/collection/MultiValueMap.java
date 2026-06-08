package androidx.compose.runtime.collection;

import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ObjectListKt;
import androidx.compose.runtime.MovableContent;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MultiValueMap {
    public MutableScatterMap map;

    /* JADX INFO: renamed from: add-impl, reason: not valid java name */
    public static final void m332addimpl(MutableScatterMap mutableScatterMap, Object obj, Object obj2) {
        int iFindInsertIndex = mutableScatterMap.findInsertIndex(obj);
        boolean z = iFindInsertIndex < 0;
        Object obj3 = z ? null : mutableScatterMap.values[iFindInsertIndex];
        boolean z2 = obj3 instanceof List;
        if (obj3 != null) {
            if (obj3 instanceof MutableObjectList) {
                MutableObjectList mutableObjectList = (MutableObjectList) obj3;
                mutableObjectList.add(obj2);
                obj2 = mutableObjectList;
            } else {
                Object[] objArr = ObjectListKt.EmptyArray;
                MutableObjectList mutableObjectList2 = new MutableObjectList(2);
                mutableObjectList2.add(obj3);
                mutableObjectList2.add(obj2);
                obj2 = mutableObjectList2;
            }
        }
        if (!z) {
            mutableScatterMap.values[iFindInsertIndex] = obj2;
            return;
        }
        int i = ~iFindInsertIndex;
        mutableScatterMap.keys[i] = obj;
        mutableScatterMap.values[i] = obj2;
    }

    /* JADX INFO: renamed from: removeLast-impl, reason: not valid java name */
    public static final Object m333removeLastimpl(MutableScatterMap mutableScatterMap, MovableContent movableContent) {
        Object obj = mutableScatterMap.get(movableContent);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof MutableObjectList)) {
            mutableScatterMap.remove(movableContent);
            return obj;
        }
        MutableObjectList mutableObjectList = (MutableObjectList) obj;
        if (mutableObjectList.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        int i = mutableObjectList._size - 1;
        Object obj2 = mutableObjectList.get(i);
        mutableObjectList.removeAt(i);
        if (mutableObjectList.isEmpty()) {
            mutableScatterMap.remove(movableContent);
        }
        if (mutableObjectList._size == 1) {
            mutableScatterMap.set(movableContent, mutableObjectList.first());
        }
        return obj2;
    }

    /* JADX INFO: renamed from: removeValueIf-impl, reason: not valid java name */
    public static final void m334removeValueIfimpl(MutableScatterMap mutableScatterMap, MovableContent movableContent, Function1 function1) {
        Object obj = mutableScatterMap.get(movableContent);
        if (obj != null) {
            if (!(obj instanceof MutableObjectList)) {
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    mutableScatterMap.remove(movableContent);
                    return;
                }
                return;
            }
            MutableObjectList mutableObjectList = (MutableObjectList) obj;
            int i = mutableObjectList._size;
            Object[] objArr = mutableObjectList.content;
            int i2 = 0;
            IntRange intRangeUntil = RangesKt.until(0, i);
            int i3 = intRangeUntil.first;
            int i4 = intRangeUntil.last;
            if (i3 <= i4) {
                while (true) {
                    objArr[i3 - i2] = objArr[i3];
                    if (((Boolean) function1.invoke(objArr[i3])).booleanValue()) {
                        i2++;
                    }
                    if (i3 == i4) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            Arrays.fill(objArr, i - i2, i, (Object) null);
            mutableObjectList._size -= i2;
            if (mutableObjectList.isEmpty()) {
                mutableScatterMap.remove(movableContent);
            }
            if (mutableObjectList._size == 0) {
                mutableScatterMap.set(movableContent, mutableObjectList.first());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX INFO: renamed from: values-impl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.collection.MutableObjectList m335valuesimpl(androidx.collection.MutableScatterMap r15) {
        /*
            boolean r0 = r15.isEmpty()
            if (r0 == 0) goto L9
            androidx.collection.MutableObjectList r15 = androidx.collection.ObjectListKt.EmptyObjectList
            return r15
        L9:
            androidx.collection.MutableObjectList r0 = new androidx.collection.MutableObjectList
            r0.<init>()
            java.lang.Object[] r1 = r15.values
            long[] r15 = r15.metadata
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L7e
            r3 = 0
            r4 = r3
        L19:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L79
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L33:
            if (r9 >= r7) goto L77
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L73
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r10 instanceof androidx.collection.MutableObjectList
            if (r11 == 0) goto L70
            androidx.collection.MutableObjectList r10 = (androidx.collection.MutableObjectList) r10
            boolean r11 = r10.isEmpty()
            if (r11 == 0) goto L50
            goto L73
        L50:
            int r11 = r0._size
            int r12 = r10._size
            int r11 = r11 + r12
            java.lang.Object[] r12 = r0.content
            int r13 = r12.length
            if (r13 >= r11) goto L5d
            r0.resizeStorage(r11, r12)
        L5d:
            java.lang.Object[] r11 = r0.content
            java.lang.Object[] r12 = r10.content
            int r13 = r0._size
            int r14 = r10._size
            kotlin.collections.ArraysKt.copyInto(r13, r3, r14, r12, r11)
            int r11 = r0._size
            int r10 = r10._size
            int r11 = r11 + r10
            r0._size = r11
            goto L73
        L70:
            r0.add(r10)
        L73:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L33
        L77:
            if (r7 != r8) goto L7e
        L79:
            if (r4 == r2) goto L7e
            int r4 = r4 + 1
            goto L19
        L7e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.collection.MultiValueMap.m335valuesimpl(androidx.collection.MutableScatterMap):androidx.collection.MutableObjectList");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MultiValueMap) && Intrinsics.areEqual(this.map, ((MultiValueMap) obj).map);
    }

    public final int hashCode() {
        return this.map.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.map + ')';
    }
}
