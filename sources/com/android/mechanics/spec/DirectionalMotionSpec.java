package com.android.mechanics.spec;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$None;
import com.android.mechanics.spec.Mapping;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DirectionalMotionSpec {
    public static final DirectionalMotionSpec Identity;
    public static final DirectionalMotionSpec InitiallyUndefined;
    public final Map breakpointIndexByKey;
    public final List breakpoints;
    public final List haptics;
    public final List mappings;
    public final List semantics;

    static {
        Breakpoint breakpoint = Breakpoint.minLimit;
        Breakpoint breakpoint2 = Breakpoint.maxLimit;
        List listAsList = Arrays.asList(breakpoint, breakpoint2);
        List listSingletonList = Collections.singletonList(Mapping.Identity.INSTANCE);
        SegmentHaptics$None segmentHaptics$None = SegmentHaptics$None.INSTANCE;
        Identity = new DirectionalMotionSpec(listAsList, listSingletonList, Collections.singletonList(segmentHaptics$None));
        InitiallyUndefined = new DirectionalMotionSpec(Arrays.asList(breakpoint, breakpoint2), Collections.singletonList(new DirectionalMotionSpec$Companion$InitiallyUndefined$1()), Collections.singletonList(segmentHaptics$None));
    }

    public DirectionalMotionSpec(List list, List list2, List list3) {
        this(list, list2, list3, EmptyList.INSTANCE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectionalMotionSpec)) {
            return false;
        }
        DirectionalMotionSpec directionalMotionSpec = (DirectionalMotionSpec) obj;
        return Intrinsics.areEqual(this.breakpoints, directionalMotionSpec.breakpoints) && Intrinsics.areEqual(this.mappings, directionalMotionSpec.mappings) && Intrinsics.areEqual(this.haptics, directionalMotionSpec.haptics) && Intrinsics.areEqual(this.semantics, directionalMotionSpec.semantics);
    }

    public final int findSegmentIndex(SegmentKey segmentKey) {
        Integer num = (Integer) this.breakpointIndexByKey.get(segmentKey.minBreakpoint);
        if (num == null) {
            return -1;
        }
        int iIntValue = num.intValue();
        if (Intrinsics.areEqual(((Breakpoint) this.breakpoints.get(iIntValue + 1)).key, segmentKey.maxBreakpoint)) {
            return iIntValue;
        }
        return -1;
    }

    public final int hashCode() {
        return this.semantics.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.haptics, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.mappings, this.breakpoints.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return MotionSpecDebugFormatterKt.toDebugString(this);
    }

    public DirectionalMotionSpec(List list, List list2, List list3, List list4) {
        Collection collection;
        this.breakpoints = list;
        this.mappings = list2;
        this.haptics = list3;
        this.semantics = list4;
        if (list.size() >= 2) {
            if (Intrinsics.areEqual(CollectionsKt.first(list), Breakpoint.minLimit)) {
                if (Intrinsics.areEqual(CollectionsKt.last(list), Breakpoint.maxLimit)) {
                    Iterator it = list.iterator();
                    int i = 0;
                    if (!it.hasNext()) {
                        collection = EmptyList.INSTANCE;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        Object next = it.next();
                        while (it.hasNext()) {
                            Object next2 = it.next();
                            arrayList.add(Boolean.valueOf(Float.compare(((Breakpoint) next).position, ((Breakpoint) next2).position) <= 0));
                            next = next2;
                        }
                        collection = arrayList;
                    }
                    if (collection == null || !collection.isEmpty()) {
                        Iterator it2 = collection.iterator();
                        while (it2.hasNext()) {
                            if (!((Boolean) it2.next()).booleanValue()) {
                                List<Breakpoint> list5 = this.breakpoints;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                                for (Breakpoint breakpoint : list5) {
                                    arrayList2.add(breakpoint.key + "@" + breakpoint.position);
                                }
                                throw new IllegalArgumentException(("Breakpoints are not sorted ascending " + arrayList2).toString());
                            }
                        }
                    }
                    if (this.mappings.size() == this.breakpoints.size() - 1) {
                        if (this.haptics.size() == this.breakpoints.size() - 1) {
                            List list6 = this.breakpoints;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                            for (Object obj : list6) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    throw null;
                                }
                                arrayList3.add(new Pair(((Breakpoint) obj).key, Integer.valueOf(i)));
                                i = i2;
                            }
                            this.breakpointIndexByKey = MapsKt.toMap(arrayList3);
                            for (SegmentSemanticValues segmentSemanticValues : this.semantics) {
                                if (segmentSemanticValues.values.size() != this.mappings.size()) {
                                    SemanticKey semanticKey = segmentSemanticValues.key;
                                    int size = segmentSemanticValues.values.size();
                                    int size2 = this.mappings.size();
                                    StringBuilder sb = new StringBuilder("Semantics ");
                                    sb.append(semanticKey);
                                    sb.append(" contains ");
                                    sb.append(size);
                                    sb.append(" values vs ");
                                    throw new IllegalArgumentException(FixedIntInsets$$ExternalSyntheticOutline0.m(sb, size2, " expected").toString());
                                }
                            }
                            return;
                        }
                        throw new IllegalArgumentException((this.haptics.size() + " segment haptics were provided but " + (this.breakpoints.size() - 1) + " are required").toString());
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
