package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CombinedSpec implements FiniteAnimationSpec {
    public List specs;

    @Override // androidx.compose.animation.core.AnimationSpec
    public final VectorizedFiniteAnimationSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        ArrayList arrayList = (ArrayList) this.specs;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Pair pair = (Pair) arrayList.get(i);
            arrayList2.add(new Pair(Long.valueOf(((long) ((Number) pair.component1()).intValue()) * 1000000), ((FiniteAnimationSpec) pair.component2()).vectorize(twoWayConverterImpl)));
        }
        VectorizedCombinedSpec vectorizedCombinedSpec = new VectorizedCombinedSpec();
        vectorizedCombinedSpec.animations = arrayList2;
        VarHandle.storeStoreFence();
        return vectorizedCombinedSpec;
    }
}
