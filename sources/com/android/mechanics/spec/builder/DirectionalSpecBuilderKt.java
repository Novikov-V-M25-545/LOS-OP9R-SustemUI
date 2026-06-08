package com.android.mechanics.spec.builder;

import com.android.mechanics.haptics.SegmentHaptics$None;
import com.android.mechanics.spec.Breakpoint;
import com.android.mechanics.spec.DirectionalMotionSpec;
import com.android.mechanics.spec.Mapping;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyIterator;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DirectionalSpecBuilderKt {
    public static DirectionalMotionSpec directionalMotionSpec$default(Mapping mapping) {
        EmptyList emptyList = EmptyList.INSTANCE;
        List listAsList = Arrays.asList(Breakpoint.minLimit, Breakpoint.maxLimit);
        List listSingletonList = Collections.singletonList(mapping);
        List listSingletonList2 = Collections.singletonList(SegmentHaptics$None.INSTANCE);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(emptyList, 10));
        emptyList.getClass();
        EmptyIterator emptyIterator = EmptyIterator.INSTANCE;
        return new DirectionalMotionSpec(listAsList, listSingletonList, listSingletonList2, arrayList);
    }
}
