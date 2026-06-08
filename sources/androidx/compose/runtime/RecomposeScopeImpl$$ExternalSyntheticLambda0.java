package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.collection.ScopeMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RecomposeScopeImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ RecomposeScopeImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ MutableObjectIntMap f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2;
        int i3;
        RecomposeScopeImpl recomposeScopeImpl = this.f$0;
        int i4 = this.f$1;
        MutableObjectIntMap mutableObjectIntMap = this.f$2;
        Composition composition = (Composition) obj;
        if (recomposeScopeImpl.currentToken == i4 && Intrinsics.areEqual(mutableObjectIntMap, recomposeScopeImpl.trackedInstances) && (composition instanceof CompositionImpl)) {
            long[] jArr = mutableObjectIntMap.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j = jArr[i5];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((255 & j) < 128) {
                                int i9 = (i5 << 3) + i8;
                                Object obj2 = mutableObjectIntMap.keys[i9];
                                boolean z = mutableObjectIntMap.values[i9] != i4;
                                if (z) {
                                    CompositionImpl compositionImpl = (CompositionImpl) composition;
                                    i3 = i6;
                                    MutableScatterMap mutableScatterMap = compositionImpl.observations;
                                    ScopeMap.m338removeimpl(mutableScatterMap, obj2, recomposeScopeImpl);
                                    i2 = i4;
                                    if (obj2 instanceof DerivedSnapshotState) {
                                        DerivedSnapshotState derivedSnapshotState = (DerivedSnapshotState) obj2;
                                        if (!mutableScatterMap.containsKey(derivedSnapshotState)) {
                                            ScopeMap.m339removeScopeimpl(compositionImpl.derivedStates, derivedSnapshotState);
                                        }
                                        MutableScatterMap mutableScatterMap2 = recomposeScopeImpl.trackedDependencies;
                                        if (mutableScatterMap2 != null) {
                                            mutableScatterMap2.remove(obj2);
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                    i3 = i6;
                                }
                                if (z) {
                                    mutableObjectIntMap.removeValueAt(i9);
                                }
                            } else {
                                i2 = i4;
                                i3 = i6;
                            }
                            j >>= i3;
                            i8++;
                            i6 = i3;
                            i4 = i2;
                        }
                        i = i4;
                        if (i7 != i6) {
                            break;
                        }
                    } else {
                        i = i4;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    i4 = i;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
