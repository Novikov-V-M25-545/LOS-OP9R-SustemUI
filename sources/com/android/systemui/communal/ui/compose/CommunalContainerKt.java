package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.LinearGradient;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.TransitionDslKt;
import com.android.systemui.communal.util.CommunalColorsImpl;
import java.lang.invoke.VarHandle;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalContainerKt {
    public static final SceneTransitions sceneTransitionsV2 = TransitionDslKt.transitions(new CommunalContainerKt$$ExternalSyntheticLambda0(0));
    public static final SceneTransitions sceneTransitions = TransitionDslKt.transitions(new CommunalContainerKt$$ExternalSyntheticLambda0(11));
    public static final float ANIMATION_OFFSCREEN_OFFSET = Dp.m739constructorimpl(128);

    /* JADX WARN: Removed duplicated region for block: B:29:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AnimatedLinearGradient(androidx.compose.runtime.Composer r13, int r14) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalContainerKt.AnimatedLinearGradient(androidx.compose.runtime.Composer, int):void");
    }

    public static final void Background(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2031071227);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.Background (CommunalContainer.kt:433)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda2 communalContainerKt$$ExternalSyntheticLambda2 = new CommunalContainerKt$$ExternalSyntheticLambda2(4);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void BackgroundTopScrim(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1955833836);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.BackgroundTopScrim (CommunalContainer.kt:426)");
            }
            BoxKt.Box(BackgroundKt.m32backgroundbw27NRU(AlphaKt.alpha(BoxScopeInstance.INSTANCE.matchParentSize(Modifier.Companion), 0.34f), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup) ? Color.Black : Color.White, RectangleShapeKt.RectangleShape), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda2 communalContainerKt$$ExternalSyntheticLambda2 = new CommunalContainerKt$$ExternalSyntheticLambda2(1);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CommunalContainer(androidx.compose.ui.Modifier r23, com.android.systemui.communal.ui.viewmodel.CommunalViewModel r24, com.android.systemui.scene.shared.model.SceneDataSourceDelegator r25, com.android.systemui.communal.util.CommunalColorsImpl r26, com.android.systemui.communal.ui.compose.CommunalContent r27, com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection r28, androidx.compose.runtime.Composer r29, int r30) {
        /*
            Method dump skipped, instruction units count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalContainerKt.CommunalContainer(androidx.compose.ui.Modifier, com.android.systemui.communal.ui.viewmodel.CommunalViewModel, com.android.systemui.scene.shared.model.SceneDataSourceDelegator, com.android.systemui.communal.util.CommunalColorsImpl, com.android.systemui.communal.ui.compose.CommunalContent, com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CommunalScene(com.android.compose.animation.scene.ContentScope r19, com.android.systemui.communal.shared.model.CommunalBackgroundType r20, com.android.systemui.communal.util.CommunalColorsImpl r21, com.android.systemui.communal.ui.compose.CommunalContent r22, com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection r23, com.android.systemui.communal.ui.viewmodel.CommunalViewModel r24, androidx.compose.ui.Modifier r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instruction units count: 687
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalContainerKt.CommunalScene(com.android.compose.animation.scene.ContentScope, com.android.systemui.communal.shared.model.CommunalBackgroundType, com.android.systemui.communal.util.CommunalColorsImpl, com.android.systemui.communal.ui.compose.CommunalContent, com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection, com.android.systemui.communal.ui.viewmodel.CommunalViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void DefaultBackground(CommunalColorsImpl communalColorsImpl, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2110767570);
        int i3 = i & 6;
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        if (i3 == 0) {
            i2 = (composerStartRestartGroup.changed(boxScopeInstance) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(communalColorsImpl) : composerStartRestartGroup.changedInstance(communalColorsImpl) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.DefaultBackground (CommunalContainer.kt:386)");
            }
            BoxKt.Box(BackgroundKt.m32backgroundbw27NRU(boxScopeInstance.matchParentSize(Modifier.Companion), ColorKt.Color(((android.graphics.Color) FlowExtKt.collectAsStateWithLifecycle(communalColorsImpl.backgroundColor, composerStartRestartGroup).getValue()).toArgb()), RectangleShapeKt.RectangleShape), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda5 communalContainerKt$$ExternalSyntheticLambda5 = new CommunalContainerKt$$ExternalSyntheticLambda5();
            communalContainerKt$$ExternalSyntheticLambda5.f$1 = communalColorsImpl;
            communalContainerKt$$ExternalSyntheticLambda5.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void Scrimmed(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1578118355);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.Scrimmed (CommunalContainer.kt:392)");
            }
            BoxKt.Box(BackgroundKt.m32backgroundbw27NRU(AlphaKt.alpha(BoxScopeInstance.INSTANCE.matchParentSize(Modifier.Companion), 0.34f), Color.Black, RectangleShapeKt.RectangleShape), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda2 communalContainerKt$$ExternalSyntheticLambda2 = new CommunalContainerKt$$ExternalSyntheticLambda2(0);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void StaticLinearGradient(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1743878288);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.StaticLinearGradient (CommunalContainer.kt:398)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            BoxKt.Box(BackgroundKt.background(BoxScopeInstance.INSTANCE.matchParentSize(Modifier.Companion), new LinearGradient(Arrays.asList(Color.m434boximpl(colorScheme.primary), Color.m434boximpl(colorScheme.primaryContainer)), null, 0L, 9187343241974906880L), RectangleShapeKt.RectangleShape, 1.0f), composerStartRestartGroup, 0);
            BackgroundTopScrim(composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda2 communalContainerKt$$ExternalSyntheticLambda2 = new CommunalContainerKt$$ExternalSyntheticLambda2(3);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda2);
        }
    }
}
