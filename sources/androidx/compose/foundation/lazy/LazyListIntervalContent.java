package androidx.compose.foundation.lazy;

import androidx.collection.MutableIntList;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent;
import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyListIntervalContent extends LazyLayoutIntervalContent {
    public MutableIntList _headerIndexes;
    public MutableIntervalList intervals;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyListIntervalContent$item$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Function4 {
        public /* synthetic */ Function3 $content;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj;
            ((Number) obj2).intValue();
            Composer composer = (Composer) obj3;
            int iIntValue = ((Number) obj4).intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= composer.changed(lazyItemScopeImpl) ? 4 : 2;
            }
            if (composer.shouldExecute((iIntValue & 131) != 130, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.lazy.LazyListIntervalContent.item.<anonymous> (LazyListIntervalContent.kt:56)");
                }
                this.$content.invoke(lazyItemScopeImpl, composer, Integer.valueOf(iIntValue & 14));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent
    public final MutableIntervalList getIntervals() {
        return this.intervals;
    }

    public final void item(ComposableLambda composableLambda) {
        MutableIntervalList mutableIntervalList = this.intervals;
        LazyListIntervalContent$$ExternalSyntheticLambda1 lazyListIntervalContent$$ExternalSyntheticLambda1 = new LazyListIntervalContent$$ExternalSyntheticLambda1();
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$content = composableLambda;
        VarHandle.storeStoreFence();
        mutableIntervalList.addInterval(1, new LazyListInterval(null, lazyListIntervalContent$$ExternalSyntheticLambda1, ComposableLambdaKt.composableLambdaInstance(-857469575, true, anonymousClass3)));
    }
}
