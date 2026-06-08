package com.android.mechanics.spec.builder;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.BreakpointHaptics$None;
import com.android.mechanics.haptics.SegmentHaptics$None;
import com.android.mechanics.spec.Breakpoint;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.DirectionalMotionSpec;
import com.android.mechanics.spec.Guarantee$None;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SegmentSemanticValues;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValue;
import com.android.mechanics.spec.builder.SemanticValueHolder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class DirectionalBuilderImpl implements DirectionalBuilderScope {
    public BreakpointKey breakpointKey;
    public final long defaultSpring;
    public final List breakpoints = CollectionsKt__CollectionsKt.mutableListOf(Breakpoint.minLimit);
    public final List semantics = new ArrayList();
    public final List mappings = new ArrayList();
    public final List segmentHaptics = new ArrayList();
    public final SegmentHaptics$None currentSegmentHaptics = SegmentHaptics$None.INSTANCE;
    public float sourceValue = Float.NaN;
    public float targetValue = Float.NaN;
    public float fractionalMapping = Float.NaN;
    public float breakpointPosition = Float.NaN;

    public DirectionalBuilderImpl(long j, List list) {
        this.defaultSpring = j;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SemanticValue semanticValue = (SemanticValue) it.next();
            getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics(semanticValue.key).set(0, semanticValue.value);
        }
    }

    public final DirectionalMotionSpec build() {
        SemanticValueHolder.Specified specified;
        List listSingletonList;
        if (((ArrayList) this.mappings).size() != ((ArrayList) this.breakpoints).size() - 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (((ArrayList) this.segmentHaptics).size() != ((ArrayList) this.breakpoints).size() - 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!Intrinsics.areEqual(CollectionsKt.last(this.breakpoints), Breakpoint.maxLimit)) {
            throw new IllegalStateException("Check failed.");
        }
        int size = ((ArrayList) this.mappings).size();
        List<SegmentSemanticValuesBuilder> list = this.semantics;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (SegmentSemanticValuesBuilder segmentSemanticValuesBuilder : list) {
            int size2 = size - ((ArrayList) segmentSemanticValuesBuilder.values).size();
            for (int i = 0; i < size2; i++) {
                segmentSemanticValuesBuilder.values.add(segmentSemanticValuesBuilder.unspecified);
            }
            Iterator it = segmentSemanticValuesBuilder.values.iterator();
            do {
                specified = null;
                if (!it.hasNext()) {
                    break;
                }
                SemanticValueHolder semanticValueHolder = (SemanticValueHolder) it.next();
                if (semanticValueHolder instanceof SemanticValueHolder.Specified) {
                    specified = (SemanticValueHolder.Specified) semanticValueHolder;
                }
            } while (specified == null);
            if (specified == null) {
                throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
            }
            Object obj = specified.value;
            SemanticKey semanticKey = segmentSemanticValuesBuilder.key;
            List<SemanticValueHolder> listDrop = CollectionsKt.drop(segmentSemanticValuesBuilder.values, 1);
            int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(listDrop, 9);
            if (iCollectionSizeOrDefault == 0) {
                listSingletonList = Collections.singletonList(obj);
            } else {
                ArrayList arrayList2 = new ArrayList(iCollectionSizeOrDefault + 1);
                arrayList2.add(obj);
                for (SemanticValueHolder semanticValueHolder2 : listDrop) {
                    if (semanticValueHolder2 instanceof SemanticValueHolder.Specified) {
                        obj = ((SemanticValueHolder.Specified) semanticValueHolder2).value;
                    }
                    arrayList2.add(obj);
                }
                listSingletonList = arrayList2;
            }
            arrayList.add(new SegmentSemanticValues(semanticKey, listSingletonList));
        }
        return new DirectionalMotionSpec(CollectionsKt.toList(this.breakpoints), CollectionsKt.toList(this.mappings), CollectionsKt.toList(this.segmentHaptics), arrayList);
    }

    /* JADX INFO: renamed from: doAddBreakpointImpl-La0_ouQ, reason: not valid java name */
    public final Breakpoint m876doAddBreakpointImplLa0_ouQ(long j, Guarantee$None guarantee$None, BreakpointHaptics$None breakpointHaptics$None) {
        Breakpoint breakpoint = Breakpoint.minLimit;
        BreakpointKey breakpointKey = this.breakpointKey;
        if (breakpointKey == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Breakpoint breakpointM875xb11c5ed7 = Breakpoint.Companion.m875xb11c5ed7(breakpointKey, this.breakpointPosition, j, guarantee$None, breakpointHaptics$None);
        this.breakpoints.add(breakpointM875xb11c5ed7);
        this.breakpointPosition = Float.NaN;
        this.breakpointKey = null;
        return breakpointM875xb11c5ed7;
    }

    /* JADX INFO: renamed from: finalizeBuilderFn-VpjdckA, reason: not valid java name */
    public final void m877finalizeBuilderFnVpjdckA(float f, BreakpointKey breakpointKey, BreakpointHaptics$None breakpointHaptics$None, long j, Guarantee$None guarantee$None, List list) {
        if (Float.isNaN(this.targetValue) && Float.isNaN(this.fractionalMapping)) {
            if (((ArrayList) this.mappings).size() != ((ArrayList) this.breakpoints).size()) {
                throw new IllegalStateException("Check failed.");
            }
            if (((ArrayList) this.segmentHaptics).size() != ((ArrayList) this.breakpoints).size()) {
                throw new IllegalStateException(MutableVectorKt$$ExternalSyntheticOutline0.m(((ArrayList) this.segmentHaptics).size(), ((ArrayList) this.breakpoints).size(), "Total segment haptics: ", ". A total of ", " was expected").toString());
            }
        } else {
            if (((ArrayList) this.mappings).size() != ((ArrayList) this.breakpoints).size() - 1) {
                throw new IllegalStateException("Check failed.");
            }
            if (((ArrayList) this.segmentHaptics).size() != ((ArrayList) this.breakpoints).size() - 1) {
                throw new IllegalStateException("Check failed.");
            }
        }
        BreakpointKey breakpointKey2 = BreakpointKey.MinLimit;
        if (Intrinsics.areEqual(breakpointKey, BreakpointKey.MaxLimit)) {
            if (!Float.isNaN(this.targetValue)) {
                throw new IllegalStateException("cant specify target value for last segment");
            }
            if (!list.isEmpty()) {
                throw new IllegalStateException("cant specify semantics for last breakpoint");
            }
        } else {
            if (Math.abs(f) > Float.MAX_VALUE) {
                throw new IllegalStateException("Check failed.");
            }
            if (f <= ((Breakpoint) CollectionsKt.last(this.breakpoints)).position) {
                throw new IllegalStateException(("Breakpoint " + CollectionsKt.last(this.breakpoints) + " placed after partial sequence (end=" + f + ")").toString());
            }
        }
        toBreakpointImpl(f, breakpointKey, list);
        m876doAddBreakpointImplLa0_ouQ(j, guarantee$None, breakpointHaptics$None);
    }

    public final SegmentSemanticValuesBuilder getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics(SemanticKey semanticKey) {
        Object next;
        Iterator it = this.semantics.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((SegmentSemanticValuesBuilder) next).key, semanticKey)) {
                break;
            }
        }
        SegmentSemanticValuesBuilder segmentSemanticValuesBuilder = (SegmentSemanticValuesBuilder) next;
        if (segmentSemanticValuesBuilder != null) {
            return segmentSemanticValuesBuilder;
        }
        SegmentSemanticValuesBuilder segmentSemanticValuesBuilder2 = new SegmentSemanticValuesBuilder();
        segmentSemanticValuesBuilder2.key = semanticKey;
        segmentSemanticValuesBuilder2.values = new ArrayList();
        segmentSemanticValuesBuilder2.unspecified = new SemanticValueHolder.Unspecified();
        VarHandle.storeStoreFence();
        this.semantics.add(segmentSemanticValuesBuilder2);
        return segmentSemanticValuesBuilder2;
    }

    /* JADX INFO: renamed from: jumpToImpl-6jUyM0U, reason: not valid java name */
    public final void m878jumpToImpl6jUyM0U(float f, long j) {
        if (!Float.isNaN(this.sourceValue)) {
            throw new IllegalStateException("Check failed.");
        }
        m876doAddBreakpointImplLa0_ouQ(j, Guarantee$None.INSTANCE, BreakpointHaptics$None.INSTANCE);
        this.sourceValue = f;
    }

    /* JADX INFO: renamed from: mapping-C4nXjoE, reason: not valid java name */
    public final void m879mappingC4nXjoE(float f, long j, Guarantee$None guarantee$None, BreakpointKey breakpointKey, List list, BreakpointHaptics$None breakpointHaptics$None, Mapping mapping) {
        toBreakpointImpl(f, breakpointKey, list);
        if (!Float.isNaN(this.sourceValue)) {
            throw new IllegalStateException("Check failed.");
        }
        m876doAddBreakpointImplLa0_ouQ(j, guarantee$None, breakpointHaptics$None);
        this.mappings.add(mapping);
        this.segmentHaptics.add(this.currentSegmentHaptics);
    }

    public final void prepareBuilderFn(Mapping mapping, SegmentHaptics$None segmentHaptics$None, List list) {
        if (((ArrayList) this.mappings).size() != ((ArrayList) this.breakpoints).size() - 1) {
            throw new IllegalStateException("Check failed.");
        }
        if (((ArrayList) this.segmentHaptics).size() != ((ArrayList) this.breakpoints).size() - 1) {
            throw new IllegalStateException("Check failed.");
        }
        this.mappings.add(mapping);
        this.segmentHaptics.add(segmentHaptics$None);
        int size = ((ArrayList) this.mappings).size() - 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SemanticValue semanticValue = (SemanticValue) it.next();
            getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics(semanticValue.key).set(size, semanticValue.value);
        }
    }

    public final void toBreakpointImpl(float f, BreakpointKey breakpointKey, List list) {
        Mapping linear;
        if (!Float.isNaN(this.breakpointPosition)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.breakpointKey != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (f < ((Breakpoint) CollectionsKt.last(this.breakpoints)).position) {
            throw new IllegalStateException("Breakpoint position specified is before last breakpoint");
        }
        if (!Float.isNaN(this.targetValue) || !Float.isNaN(this.fractionalMapping)) {
            if (Float.isNaN(this.sourceValue)) {
                throw new IllegalStateException("Check failed.");
            }
            float f2 = ((Breakpoint) CollectionsKt.last(this.breakpoints)).position;
            float f3 = f - f2;
            if (f3 == 0.0f) {
                linear = new Mapping.Fixed(this.sourceValue);
            } else {
                if (Float.isNaN(this.fractionalMapping)) {
                    this.fractionalMapping = (this.targetValue - this.sourceValue) / f3;
                } else {
                    this.targetValue = this.sourceValue + (f3 * this.fractionalMapping);
                }
                float f4 = this.sourceValue;
                float f5 = this.fractionalMapping;
                linear = new Mapping.Linear(f5, f4 - (f2 * f5));
            }
            this.mappings.add(linear);
            this.segmentHaptics.add(this.currentSegmentHaptics);
            this.targetValue = Float.NaN;
            this.sourceValue = Float.NaN;
            this.fractionalMapping = Float.NaN;
        }
        this.breakpointPosition = f;
        this.breakpointKey = breakpointKey;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SemanticValue semanticValue = (SemanticValue) it.next();
            SemanticKey semanticKey = semanticValue.key;
            getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics(semanticKey).set(((ArrayList) this.mappings).size(), semanticValue.value);
        }
    }
}
