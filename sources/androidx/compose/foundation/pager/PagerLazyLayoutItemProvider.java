package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.IntervalList$Interval;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PagerLazyLayoutItemProvider implements LazyLayoutItemProvider {
    public PagerLayoutIntervalContent intervalContent;
    public NearestRangeKeyIndexMap keyIndexMap;
    public PagerState state;

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.PagerLazyLayoutItemProvider$Item$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function2 {
        public /* synthetic */ int $index;
        public /* synthetic */ PagerLazyLayoutItemProvider this$0;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item.<anonymous> (LazyLayoutPager.kt:211)");
                }
                PagerLayoutIntervalContent pagerLayoutIntervalContent = this.this$0.intervalContent;
                int i = this.$index;
                IntervalList$Interval intervalList$Interval = pagerLayoutIntervalContent.intervals.get(i);
                ((PagerIntervalContent) intervalList$Interval.value).item.invoke(PagerScopeImpl.INSTANCE, Integer.valueOf(i - intervalList$Interval.startIndex), composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final void Item(int i, Object obj, Composer composer, int i2) {
        int i3;
        Object obj2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1201380429);
        int i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2 | (composerStartRestartGroup.changedInstance(obj) ? 32 : 16) | (composerStartRestartGroup.changed(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item (LazyLayoutPager.kt:209)");
            }
            LazyLayoutPinnedItemList lazyLayoutPinnedItemList = this.state.pinnedPages;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$index = i;
            VarHandle.storeStoreFence();
            i3 = i;
            obj2 = obj;
            LazyLayoutPinnableItemKt.LazyLayoutPinnableItem(obj2, i3, lazyLayoutPinnedItemList, ComposableLambdaKt.rememberComposableLambda(1142237095, true, anonymousClass1, composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i3 = i;
            obj2 = obj;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PagerLazyLayoutItemProvider$$ExternalSyntheticLambda0 pagerLazyLayoutItemProvider$$ExternalSyntheticLambda0 = new PagerLazyLayoutItemProvider$$ExternalSyntheticLambda0();
            pagerLazyLayoutItemProvider$$ExternalSyntheticLambda0.f$0 = this;
            pagerLazyLayoutItemProvider$$ExternalSyntheticLambda0.f$1 = i3;
            pagerLazyLayoutItemProvider$$ExternalSyntheticLambda0.f$2 = obj2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(pagerLazyLayoutItemProvider$$ExternalSyntheticLambda0);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PagerLazyLayoutItemProvider) {
            return Intrinsics.areEqual(this.intervalContent, ((PagerLazyLayoutItemProvider) obj).intervalContent);
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int getIndex(Object obj) {
        return this.keyIndexMap.getIndex(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int getItemCount() {
        return this.intervalContent.intervals.size;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Object getKey(int i) {
        Object key = this.keyIndexMap.getKey(i);
        return key == null ? this.intervalContent.getKey(i) : key;
    }

    public final int hashCode() {
        return this.intervalContent.hashCode();
    }
}
