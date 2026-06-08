package androidx.room;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AmbiguousColumnResolver {
    public static final AmbiguousColumnResolver INSTANCE = null;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Match {
        public final List resultIndices;
        public final IntRange resultRange;

        public Match(IntRange intRange, List list) {
            this.resultRange = intRange;
            this.resultIndices = list;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResultColumn {
        public int index;
        public String name;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResultColumn)) {
                return false;
            }
            ResultColumn resultColumn = (ResultColumn) obj;
            return Intrinsics.areEqual(this.name, resultColumn.name) && this.index == resultColumn.index;
        }

        public final int hashCode() {
            return Integer.hashCode(this.index) + (this.name.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ResultColumn(name=");
            sb.append(this.name);
            sb.append(", index=");
            return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.index, ')');
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Solution implements Comparable {
        public static final Solution NO_SOLUTION = new Solution(EmptyList.INSTANCE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        public final int coverageOffset;
        public final List matches;
        public final int overlaps;

        public Solution(List list, int i, int i2) {
            this.matches = list;
            this.coverageOffset = i;
            this.overlaps = i2;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            Solution solution = (Solution) obj;
            int iCompare = Intrinsics.compare(this.overlaps, solution.overlaps);
            return iCompare != 0 ? iCompare : Intrinsics.compare(this.coverageOffset, solution.coverageOffset);
        }
    }

    public static void dfs(List list, List list2, int i, Function1 function1) {
        ArrayList arrayList = (ArrayList) list;
        if (i == arrayList.size()) {
            function1.invoke(CollectionsKt.toList(list2));
            return;
        }
        Iterator it = ((Iterable) arrayList.get(i)).iterator();
        while (it.hasNext()) {
            list2.add(it.next());
            dfs(list, list2, i + 1, function1);
            list2.remove(((ArrayList) list2).size() - 1);
        }
    }

    public static final int[][] resolve(List list, String[][] strArr) {
        int i = 0;
        String[] strArr2 = (String[]) list.toArray(new String[0]);
        int length = strArr2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String strSubstring = strArr2[i2];
            if (strSubstring.charAt(0) == '`' && strSubstring.charAt(strSubstring.length() - 1) == '`') {
                strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
            }
            strArr2[i2] = strSubstring.toLowerCase(Locale.ROOT);
        }
        int length2 = strArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            int length3 = strArr[i3].length;
            for (int i4 = 0; i4 < length3; i4++) {
                String[] strArr3 = strArr[i3];
                strArr3[i4] = strArr3[i4].toLowerCase(Locale.ROOT);
            }
        }
        SetBuilder setBuilder = new SetBuilder();
        for (String[] strArr4 : strArr) {
            CollectionsKt__MutableCollectionsKt.addAll(setBuilder, strArr4);
        }
        SetBuilder setBuilderBuild = setBuilder.build();
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int length4 = strArr2.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length4) {
            String str = strArr2[i5];
            int i7 = i6 + 1;
            if (setBuilderBuild.contains(str)) {
                ResultColumn resultColumn = new ResultColumn();
                resultColumn.name = str;
                resultColumn.index = i6;
                VarHandle.storeStoreFence();
                listBuilderCreateListBuilder.add(resultColumn);
            }
            i5++;
            i6 = i7;
        }
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        int length5 = strArr.length;
        ArrayList arrayList = new ArrayList(length5);
        for (int i8 = 0; i8 < length5; i8++) {
            arrayList.add(new ArrayList());
        }
        int length6 = strArr.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length6) {
            String[] strArr5 = strArr[i9];
            int i11 = i10 + 1;
            AmbiguousColumnResolver$$ExternalSyntheticLambda0 ambiguousColumnResolver$$ExternalSyntheticLambda0 = new AmbiguousColumnResolver$$ExternalSyntheticLambda0();
            ambiguousColumnResolver$$ExternalSyntheticLambda0.f$0 = strArr5;
            ambiguousColumnResolver$$ExternalSyntheticLambda0.f$1 = arrayList;
            ambiguousColumnResolver$$ExternalSyntheticLambda0.f$2 = i10;
            VarHandle.storeStoreFence();
            int length7 = strArr5.length;
            int i12 = i;
            int iHashCode = i12;
            while (i12 < length7) {
                iHashCode += strArr5[i12].hashCode();
                i12++;
            }
            int length8 = strArr5.length;
            ListIterator listIterator = ((ListBuilder.BuilderSubList) listBuilderBuild.subList(i, length8)).listIterator(i);
            int iHashCode2 = i;
            while (true) {
                ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                if (!itr.hasNext()) {
                    break;
                }
                iHashCode2 += ((ResultColumn) itr.next()).name.hashCode();
            }
            int i13 = i;
            while (true) {
                if (iHashCode == iHashCode2) {
                    ambiguousColumnResolver$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i13), Integer.valueOf(length8), listBuilderBuild.subList(i13, length8));
                }
                int i14 = i13 + 1;
                int i15 = length8 + 1;
                if (i15 > listBuilderBuild.getSize()) {
                    break;
                }
                iHashCode2 = (iHashCode2 - ((ResultColumn) listBuilderBuild.get(i13)).name.hashCode()) + ((ResultColumn) listBuilderBuild.get(length8)).name.hashCode();
                i13 = i14;
                length8 = i15;
            }
            if (((List) arrayList.get(i10)).isEmpty()) {
                ArrayList arrayList2 = new ArrayList(strArr5.length);
                for (String str2 : strArr5) {
                    ListBuilder listBuilderCreateListBuilder2 = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    ListIterator listIterator2 = listBuilderBuild.listIterator(0);
                    while (true) {
                        ListBuilder.Itr itr2 = (ListBuilder.Itr) listIterator2;
                        if (!itr2.hasNext()) {
                            break;
                        }
                        ResultColumn resultColumn2 = (ResultColumn) itr2.next();
                        if (Intrinsics.areEqual(str2, resultColumn2.name)) {
                            listBuilderCreateListBuilder2.add(Integer.valueOf(resultColumn2.index));
                        }
                    }
                    ListBuilder listBuilderBuild2 = listBuilderCreateListBuilder2.build();
                    if (listBuilderBuild2.isEmpty()) {
                        throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Column ", str2, " not found in result").toString());
                    }
                    arrayList2.add(listBuilderBuild2);
                }
                AmbiguousColumnResolver$$ExternalSyntheticLambda1 ambiguousColumnResolver$$ExternalSyntheticLambda1 = new AmbiguousColumnResolver$$ExternalSyntheticLambda1();
                ambiguousColumnResolver$$ExternalSyntheticLambda1.f$0 = arrayList;
                ambiguousColumnResolver$$ExternalSyntheticLambda1.f$1 = i10;
                VarHandle.storeStoreFence();
                dfs(arrayList2, new ArrayList(), 0, ambiguousColumnResolver$$ExternalSyntheticLambda1);
            }
            i9++;
            i10 = i11;
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i16 = 0;
            while (i16 < size) {
                Object obj = arrayList.get(i16);
                i16++;
                if (((List) obj).isEmpty()) {
                    throw new IllegalStateException("Failed to find matches for all mappings");
                }
            }
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = Solution.NO_SOLUTION;
        AmbiguousColumnResolver$$ExternalSyntheticLambda2 ambiguousColumnResolver$$ExternalSyntheticLambda2 = new AmbiguousColumnResolver$$ExternalSyntheticLambda2();
        ambiguousColumnResolver$$ExternalSyntheticLambda2.f$0 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        dfs(arrayList, new ArrayList(), 0, ambiguousColumnResolver$$ExternalSyntheticLambda2);
        List list2 = ((Solution) ref$ObjectRef.element).matches;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList3.add(CollectionsKt.toIntArray(((Match) it.next()).resultIndices));
        }
        return (int[][]) arrayList3.toArray(new int[0][]);
    }
}
