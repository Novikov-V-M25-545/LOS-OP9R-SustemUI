package com.android.wm.shell.common.split;

import com.android.mechanics.haptics.BreakpointHaptics$None;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Guarantee$None;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValueKt;
import com.android.mechanics.spec.builder.CanBeLastSegmentImpl;
import com.android.mechanics.spec.builder.DirectionalBuilderImpl;
import com.android.mechanics.spec.builder.DirectionalBuilderScope;
import com.android.mechanics.view.ViewMotionBuilderContext;
import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MagneticDividerUtils$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ ViewMotionBuilderContext f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Iterable iterable;
        List list = this.f$0;
        ViewMotionBuilderContext viewMotionBuilderContext = this.f$1;
        float f = this.f$2;
        DirectionalBuilderScope directionalBuilderScope = (DirectionalBuilderScope) obj;
        SemanticKey semanticKey = MagneticDividerUtils.SNAP_POSITION_KEY;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                arrayList.add(Float.valueOf(((DividerSnapAlgorithm.SnapTarget) next2).position - ((DividerSnapAlgorithm.SnapTarget) next).position));
                next = next2;
            }
            iterable = arrayList;
        } else {
            iterable = EmptyList.INSTANCE;
        }
        Iterator it2 = iterable.iterator();
        if (!it2.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next3 = it2.next();
        while (it2.hasNext()) {
            next3 = Float.valueOf(Math.min(((Number) next3).floatValue(), ((Number) it2.next()).floatValue()));
        }
        float fMin = Math.min(viewMotionBuilderContext.mo58toPx0680j_4(MagneticDividerUtils.DEFAULT_MAGNETIC_ATTACH_THRESHOLD), (((Number) next3).floatValue() - viewMotionBuilderContext.mo58toPx0680j_4(MagneticDividerUtils.MINIMUM_SPACE_BETWEEN_SNAP_ZONES)) / 2.0f);
        DirectionalBuilderScope.m880identityyRiQpYE$default(directionalBuilderScope, f, 0L, null, Collections.singletonList(SemanticValueKt.with(semanticKey, null)), 62);
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size() - 1;
        for (int i = 1; i < size; i++) {
            DividerSnapAlgorithm.SnapTarget snapTarget = (DividerSnapAlgorithm.SnapTarget) arrayList2.get(i);
            float f2 = snapTarget.position;
            float f3 = f2 - fMin;
            List listSingletonList = Collections.singletonList(SemanticValueKt.with(semanticKey, Integer.valueOf(snapTarget.snapPosition)));
            float f4 = 0.5f * fMin;
            if ((120 & 4) != 0) {
                f4 = 0.0f;
            }
            long j = ((DirectionalBuilderImpl) directionalBuilderScope).defaultSpring;
            BreakpointKey breakpointKey = (120 & 64) != 0 ? new BreakpointKey(null, 3) : null;
            if ((120 & 128) != 0) {
                listSingletonList = EmptyList.INSTANCE;
            }
            DirectionalBuilderImpl directionalBuilderImpl = (DirectionalBuilderImpl) directionalBuilderScope;
            directionalBuilderImpl.toBreakpointImpl(f3, breakpointKey, listSingletonList);
            if (!Float.isNaN(directionalBuilderImpl.sourceValue)) {
                throw new IllegalStateException("Check failed.");
            }
            float map = ((Mapping) CollectionsKt.last(directionalBuilderImpl.mappings)).map(directionalBuilderImpl.m876doAddBreakpointImplLa0_ouQ(j, Guarantee$None.INSTANCE, BreakpointHaptics$None.INSTANCE).position) + f4;
            directionalBuilderImpl.sourceValue = map;
            if (Math.abs(map) > Float.MAX_VALUE) {
                throw new IllegalStateException("Check failed.");
            }
            directionalBuilderImpl.fractionalMapping = 0.5f;
            DirectionalBuilderScope.m880identityyRiQpYE$default(directionalBuilderScope, f2 + fMin, 0L, null, Collections.singletonList(SemanticValueKt.with(semanticKey, null)), 62);
        }
        DividerSnapAlgorithm.SnapTarget snapTarget2 = (DividerSnapAlgorithm.SnapTarget) CollectionsKt.last(list);
        float f5 = snapTarget2.position;
        List listSingletonList2 = Collections.singletonList(SemanticValueKt.with(semanticKey, Integer.valueOf(snapTarget2.snapPosition)));
        long j2 = ((DirectionalBuilderImpl) directionalBuilderScope).defaultSpring;
        BreakpointKey breakpointKey2 = new BreakpointKey(null, 3);
        if ((60 & 64) != 0) {
            listSingletonList2 = EmptyList.INSTANCE;
        }
        DirectionalBuilderImpl directionalBuilderImpl2 = (DirectionalBuilderImpl) directionalBuilderScope;
        directionalBuilderImpl2.toBreakpointImpl(f5, breakpointKey2, listSingletonList2);
        directionalBuilderImpl2.m878jumpToImpl6jUyM0U(f5, j2);
        if (Math.abs(directionalBuilderImpl2.sourceValue) > Float.MAX_VALUE) {
            throw new IllegalStateException("Check failed.");
        }
        directionalBuilderImpl2.mappings.add(new Mapping.Fixed(directionalBuilderImpl2.sourceValue));
        directionalBuilderImpl2.segmentHaptics.add(directionalBuilderImpl2.currentSegmentHaptics);
        directionalBuilderImpl2.sourceValue = Float.NaN;
        return CanBeLastSegmentImpl.INSTANCE;
    }
}
