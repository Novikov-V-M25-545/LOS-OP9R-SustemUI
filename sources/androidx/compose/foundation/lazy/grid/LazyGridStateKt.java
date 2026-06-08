package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.DensityKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LazyGridStateKt {
    public static final LazyGridMeasureResult EmptyLazyGridLayoutInfo;

    static {
        LazyGridStateKt$EmptyLazyGridLayoutInfo$1 lazyGridStateKt$EmptyLazyGridLayoutInfo$1 = new LazyGridStateKt$EmptyLazyGridLayoutInfo$1();
        lazyGridStateKt$EmptyLazyGridLayoutInfo$1.alignmentLines = MapsKt.emptyMap();
        VarHandle.storeStoreFence();
        EmptyList emptyList = EmptyList.INSTANCE;
        Orientation orientation = Orientation.Vertical;
        EmptyLazyGridLayoutInfo = new LazyGridMeasureResult(null, 0, false, 0.0f, lazyGridStateKt$EmptyLazyGridLayoutInfo$1, 0.0f, false, CoroutineScopeKt.CoroutineScope(EmptyCoroutineContext.INSTANCE), DensityKt.Density(1.0f, 1.0f), 0, new LazyGridStateKt$$ExternalSyntheticLambda1(), emptyList, 0, 0, 0, orientation, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.foundation.lazy.grid.LazyGridState rememberLazyGridState(int r4, int r5, androidx.compose.runtime.Composer r6, int r7) {
        /*
            r0 = r7 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r7 = r7 & 2
            if (r7 == 0) goto Lb
            r5 = r1
        Lb:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L16
            java.lang.String r7 = "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:77)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r7)
        L16:
            java.lang.Object[] r7 = new java.lang.Object[r1]
            androidx.compose.runtime.saveable.SaverKt$Saver$1 r0 = androidx.compose.foundation.lazy.grid.LazyGridState.Saver
            boolean r2 = r6.changed(r4)
            boolean r3 = r6.changed(r5)
            r2 = r2 | r3
            java.lang.Object r3 = r6.rememberedValue()
            if (r2 != 0) goto L31
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L40
        L31:
            androidx.compose.foundation.lazy.grid.LazyGridStateKt$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.lazy.grid.LazyGridStateKt$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r4
            r3.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r3)
        L40:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            java.lang.Object r4 = androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable(r7, r0, r3, r6, r1)
            androidx.compose.foundation.lazy.grid.LazyGridState r4 = (androidx.compose.foundation.lazy.grid.LazyGridState) r4
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L51
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L51:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridStateKt.rememberLazyGridState(int, int, androidx.compose.runtime.Composer, int):androidx.compose.foundation.lazy.grid.LazyGridState");
    }
}
