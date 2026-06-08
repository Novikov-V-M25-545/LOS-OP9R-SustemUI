package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LazyLayoutItemContentFactoryKt {
    /* JADX INFO: renamed from: SkippableItem-JVlU9Rs, reason: not valid java name */
    public static final void m165SkippableItemJVlU9Rs(LazyLayoutItemProvider lazyLayoutItemProvider, Object obj, int i, Object obj2, Composer composer, int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1439843069);
        int i3 = i2 | (composerStartRestartGroup.changed(lazyLayoutItemProvider) ? 4 : 2) | (composerStartRestartGroup.changed(obj) ? 32 : 16) | (composerStartRestartGroup.changed(i) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(obj2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.lazy.layout.SkippableItem (LazyLayoutItemContentFactory.kt:124)");
            }
            LazyLayoutItemContentFactoryKt$SkippableItem$1 lazyLayoutItemContentFactoryKt$SkippableItem$1 = new LazyLayoutItemContentFactoryKt$SkippableItem$1();
            lazyLayoutItemContentFactoryKt$SkippableItem$1.$itemProvider = lazyLayoutItemProvider;
            lazyLayoutItemContentFactoryKt$SkippableItem$1.$index = i;
            lazyLayoutItemContentFactoryKt$SkippableItem$1.$key = obj2;
            VarHandle.storeStoreFence();
            ((SaveableStateHolder) obj).SaveableStateProvider(obj2, ComposableLambdaKt.rememberComposableLambda(980966366, true, lazyLayoutItemContentFactoryKt$SkippableItem$1, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0 lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0 = new LazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0();
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0.f$0 = lazyLayoutItemProvider;
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0.f$1 = obj;
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0.f$2 = i;
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0.f$3 = obj2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0);
        }
    }
}
