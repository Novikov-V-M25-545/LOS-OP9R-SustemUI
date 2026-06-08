package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.ShareContentListViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShareContentListKt {
    public static final void SelectorItem(RecentTaskViewModel recentTaskViewModel, boolean z, Function0 function0, Composer composer, int i) {
        Bitmap bitmap;
        long j;
        Composer composerStartRestartGroup = composer.startRestartGroup(1369006191);
        int i2 = i | (composerStartRestartGroup.changedInstance(recentTaskViewModel) ? 4 : 2) | (composerStartRestartGroup.changed(z) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.SelectorItem (ShareContentList.kt:106)");
            }
            Result result = (Result) recentTaskViewModel.icon$delegate.getValue();
            CharSequence charSequence = null;
            if (result != null) {
                Object objM2650unboximpl = result.m2650unboximpl();
                if (objM2650unboximpl instanceof Result.Failure) {
                    objM2650unboximpl = null;
                }
                bitmap = (Bitmap) objM2650unboximpl;
            } else {
                bitmap = null;
            }
            Result result2 = (Result) recentTaskViewModel.label$delegate.getValue();
            if (result2 != null) {
                Object objM2650unboximpl2 = result2.m2650unboximpl();
                charSequence = (CharSequence) (objM2650unboximpl2 instanceof Result.Failure ? null : objM2650unboximpl2);
            }
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(4));
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1354971606);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j = colorScheme.primary;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1354973247);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j = colorScheme2.surfaceContainer;
                composerStartRestartGroup.endReplaceGroup();
            }
            ShareContentListKt$$ExternalSyntheticLambda1 shareContentListKt$$ExternalSyntheticLambda1 = new ShareContentListKt$$ExternalSyntheticLambda1();
            shareContentListKt$$ExternalSyntheticLambda1.f$0 = function0;
            shareContentListKt$$ExternalSyntheticLambda1.f$1 = charSequence;
            shareContentListKt$$ExternalSyntheticLambda1.f$2 = bitmap;
            VarHandle.storeStoreFence();
            SurfaceKt.m300SurfaceT9BRK9s(null, roundedCornerShapeM181RoundedCornerShape0680j_4, j, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(1349085236, true, shareContentListKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 121);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShareContentListKt$$ExternalSyntheticLambda2 shareContentListKt$$ExternalSyntheticLambda2 = new ShareContentListKt$$ExternalSyntheticLambda2();
            shareContentListKt$$ExternalSyntheticLambda2.f$0 = recentTaskViewModel;
            shareContentListKt$$ExternalSyntheticLambda2.f$1 = z;
            shareContentListKt$$ExternalSyntheticLambda2.f$2 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shareContentListKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void ShareContentList(Modifier modifier, ShareContentListViewModel shareContentListViewModel, RecentTaskViewModel.Factory factory, RecentTaskViewModel recentTaskViewModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1105562534);
        int i3 = i | 6 | (composerStartRestartGroup.changedInstance(shareContentListViewModel) ? 32 : 16) | (composerStartRestartGroup.changed(factory) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(recentTaskViewModel) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentList (ShareContentList.kt:61)");
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(shareContentListViewModel.recentTasksViewModel.recentTasks, null, composerStartRestartGroup, 48);
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(20));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.surfaceBright;
            Modifier modifierM144width3ABfNKs = SizeKt.m144width3ABfNKs(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(224)), Dp.m739constructorimpl(286));
            ShareContentListKt$$ExternalSyntheticLambda3 shareContentListKt$$ExternalSyntheticLambda3 = new ShareContentListKt$$ExternalSyntheticLambda3(i4);
            shareContentListKt$$ExternalSyntheticLambda3.f$0 = mutableStateCollectAsStateWithLifecycle;
            shareContentListKt$$ExternalSyntheticLambda3.f$1 = factory;
            shareContentListKt$$ExternalSyntheticLambda3.f$2 = recentTaskViewModel;
            shareContentListKt$$ExternalSyntheticLambda3.f$3 = shareContentListViewModel;
            VarHandle.storeStoreFence();
            modifier = companion;
            i2 = 1;
            SurfaceKt.m300SurfaceT9BRK9s(modifierM144width3ABfNKs, roundedCornerShapeM181RoundedCornerShape0680j_4, j, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(786161333, true, shareContentListKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShareContentListKt$$ExternalSyntheticLambda3 shareContentListKt$$ExternalSyntheticLambda32 = new ShareContentListKt$$ExternalSyntheticLambda3(i2);
            shareContentListKt$$ExternalSyntheticLambda32.f$0 = modifier2;
            shareContentListKt$$ExternalSyntheticLambda32.f$3 = shareContentListViewModel;
            shareContentListKt$$ExternalSyntheticLambda32.f$1 = factory;
            shareContentListKt$$ExternalSyntheticLambda32.f$2 = recentTaskViewModel;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shareContentListKt$$ExternalSyntheticLambda32);
        }
    }
}
