package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LazyLayoutKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function3 {
        public /* synthetic */ MutableState $currentItemProvider;
        public /* synthetic */ LazyLayoutMeasurePolicy $measurePolicy;
        public /* synthetic */ Modifier $modifier;
        public /* synthetic */ LazyLayoutPrefetchState $prefetchState;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x010d  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0161  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x01b3  */
        /* JADX WARN: Type inference failed for: r11v19, types: [android.view.View, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v20 */
        /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.runtime.Composer] */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v16 */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v6, types: [android.view.View$OnAttachStateChangeListener, androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v8 */
        @Override // kotlin.jvm.functions.Function3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12, java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 472
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutKt.AnonymousClass2.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final void LazyLayout(Function0 function0, Modifier modifier, LazyLayoutPrefetchState lazyLayoutPrefetchState, LazyLayoutMeasurePolicy lazyLayoutMeasurePolicy, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1055276397);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | (composerStartRestartGroup.changed(modifier) ? 32 : 16) | (composerStartRestartGroup.changed(lazyLayoutPrefetchState) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(lazyLayoutMeasurePolicy) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:111)");
            }
            MutableState mutableStateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function0, composerStartRestartGroup);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$prefetchState = lazyLayoutPrefetchState;
            anonymousClass2.$modifier = modifier;
            anonymousClass2.$measurePolicy = lazyLayoutMeasurePolicy;
            anonymousClass2.$currentItemProvider = mutableStateRememberUpdatedState;
            VarHandle.storeStoreFence();
            LazySaveableStateHolderKt.LazySaveableStateHolderProvider(ComposableLambdaKt.rememberComposableLambda(-933153643, true, anonymousClass2, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LazyLayoutKt$$ExternalSyntheticLambda0 lazyLayoutKt$$ExternalSyntheticLambda0 = new LazyLayoutKt$$ExternalSyntheticLambda0();
            lazyLayoutKt$$ExternalSyntheticLambda0.f$0 = function0;
            lazyLayoutKt$$ExternalSyntheticLambda0.f$1 = modifier;
            lazyLayoutKt$$ExternalSyntheticLambda0.f$2 = lazyLayoutPrefetchState;
            lazyLayoutKt$$ExternalSyntheticLambda0.f$3 = lazyLayoutMeasurePolicy;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lazyLayoutKt$$ExternalSyntheticLambda0);
        }
    }
}
