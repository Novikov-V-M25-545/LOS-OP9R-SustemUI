package androidx.window.core.layout;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowSizeClass {
    public static final Set BREAKPOINTS_V2;
    public final int minHeightDp;
    public final int minWidthDp;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final Set access$createBreakpointSet(Companion companion, List list, List list2) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new WindowSizeClass(iIntValue, ((Number) it2.next()).intValue()));
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayList);
            }
            return CollectionsKt.toSet(arrayList);
        }
    }

    static {
        Companion companion = new Companion();
        List listAsList = Arrays.asList(0, 600, 840);
        List listPlus = CollectionsKt.plus((Iterable) Arrays.asList(1200, 1600), (Collection) listAsList);
        List listAsList2 = Arrays.asList(0, 480, 900);
        Companion.access$createBreakpointSet(companion, listAsList, listAsList2);
        BREAKPOINTS_V2 = Companion.access$createBreakpointSet(companion, listPlus, listAsList2);
    }

    public WindowSizeClass(int i, int i2) {
        this.minWidthDp = i;
        this.minHeightDp = i2;
        if (i < 0) {
            throw new IllegalArgumentException(("Expected minWidthDp to be at least 0, minWidthDp: " + i + '.').toString());
        }
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Expected minHeightDp to be at least 0, minHeightDp: " + i2 + '.').toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WindowSizeClass.class != obj.getClass()) {
            return false;
        }
        WindowSizeClass windowSizeClass = (WindowSizeClass) obj;
        return this.minWidthDp == windowSizeClass.minWidthDp && this.minHeightDp == windowSizeClass.minHeightDp;
    }

    public final int hashCode() {
        return (this.minWidthDp * 31) + this.minHeightDp;
    }

    public final boolean isAtLeastBreakpoint(int i, int i2) {
        return this.minWidthDp >= i && isHeightAtLeastBreakpoint(i2);
    }

    public final boolean isHeightAtLeastBreakpoint(int i) {
        return this.minHeightDp >= i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WindowSizeClass(minWidthDp=");
        sb.append(this.minWidthDp);
        sb.append(", minHeightDp=");
        return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.minHeightDp, ')');
    }
}
