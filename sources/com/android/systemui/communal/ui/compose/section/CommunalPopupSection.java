package com.android.systemui.communal.ui.compose.section;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.PopupType;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalPopupSection {
    public CommunalViewModel viewModel;

    public final void ButtonToEditWidgets(AnimatedVisibilityScope animatedVisibilityScope, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(824270661);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(animatedVisibilityScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.section.CommunalPopupSection.ButtonToEditWidgets (CommunalPopupSection.kt:98)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new CommunalPopupSection$ButtonToEditWidgets$1$1(focusRequester, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, Unit.INSTANCE, (Function2) objRememberedValue3);
            Alignment.Companion.getClass();
            CommunalPopupSection$$ExternalSyntheticLambda5 communalPopupSection$$ExternalSyntheticLambda5 = new CommunalPopupSection$$ExternalSyntheticLambda5();
            communalPopupSection$$ExternalSyntheticLambda5.f$0 = animatedVisibilityScope;
            communalPopupSection$$ExternalSyntheticLambda5.f$1 = focusRequester;
            communalPopupSection$$ExternalSyntheticLambda5.f$2 = mutableInteractionSource;
            communalPopupSection$$ExternalSyntheticLambda5.f$3 = function0;
            VarHandle.storeStoreFence();
            AndroidPopup_androidKt.m784PopupK5zGePQ(Alignment.Companion.TopCenter, (((long) 0) << 32) | (((long) 40) & 4294967295L), function02, null, ComposableLambdaKt.rememberComposableLambda(-1145349246, true, communalPopupSection$$ExternalSyntheticLambda5, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 896) | 24630, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalPopupSection$$ExternalSyntheticLambda6 communalPopupSection$$ExternalSyntheticLambda6 = new CommunalPopupSection$$ExternalSyntheticLambda6();
            communalPopupSection$$ExternalSyntheticLambda6.f$0 = this;
            communalPopupSection$$ExternalSyntheticLambda6.f$1 = animatedVisibilityScope;
            communalPopupSection$$ExternalSyntheticLambda6.f$2 = function0;
            communalPopupSection$$ExternalSyntheticLambda6.f$3 = function02;
            communalPopupSection$$ExternalSyntheticLambda6.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalPopupSection$$ExternalSyntheticLambda6);
        }
    }

    public final void Popup(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2073420952);
        int i2 = i | (composerStartRestartGroup.changedInstance(this) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.section.CommunalPopupSection.Popup (CommunalPopupSection.kt:70)");
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(this.viewModel.currentPopup, null, composerStartRestartGroup, 48);
            if (Intrinsics.areEqual((PopupType) mutableStateCollectAsStateWithLifecycle.getValue(), PopupType.CtaTile.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(-935891323);
                CommunalViewModel communalViewModel = this.viewModel;
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(communalViewModel);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    CommunalPopupSection$Popup$1$1 communalPopupSection$Popup$1$1 = new CommunalPopupSection$Popup$1$1(0, communalViewModel, CommunalViewModel.class, "onHidePopup", "onHidePopup()V", 0);
                    composerStartRestartGroup.updateRememberedValue(communalPopupSection$Popup$1$1);
                    objRememberedValue = communalPopupSection$Popup$1$1;
                }
                PopupOnDismissCtaTile((Function0) ((FunctionReference) objRememberedValue), composerStartRestartGroup, (i2 << 3) & 112);
            } else {
                composerStartRestartGroup.startReplaceGroup(-938908150);
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean zAreEqual = Intrinsics.areEqual((PopupType) mutableStateCollectAsStateWithLifecycle.getValue(), PopupType.CustomizeWidgetButton.INSTANCE);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null);
            CommunalPopupSection$$ExternalSyntheticLambda0 communalPopupSection$$ExternalSyntheticLambda0 = new CommunalPopupSection$$ExternalSyntheticLambda0();
            communalPopupSection$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(zAreEqual, modifierFillMaxSize$default, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1233446720, true, communalPopupSection$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 196656, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalPopupSection$$ExternalSyntheticLambda1 communalPopupSection$$ExternalSyntheticLambda1 = new CommunalPopupSection$$ExternalSyntheticLambda1();
            communalPopupSection$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalPopupSection$$ExternalSyntheticLambda1);
        }
    }

    public final void PopupOnDismissCtaTile(Function0 function0, Composer composer, int i) {
        int i2;
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(1734221839);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.section.CommunalPopupSection.PopupOnDismissCtaTile (CommunalPopupSection.kt:177)");
            }
            Alignment.Companion.getClass();
            function02 = function0;
            AndroidPopup_androidKt.m784PopupK5zGePQ(Alignment.Companion.TopCenter, (((long) 40) & 4294967295L) | (((long) 0) << 32), function02, null, ComposableSingletons$CommunalPopupSectionKt.f21lambda$900706228, composerStartRestartGroup, ((i2 << 6) & 896) | 24630, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalPopupSection$$ExternalSyntheticLambda2 communalPopupSection$$ExternalSyntheticLambda2 = new CommunalPopupSection$$ExternalSyntheticLambda2();
            communalPopupSection$$ExternalSyntheticLambda2.f$0 = this;
            communalPopupSection$$ExternalSyntheticLambda2.f$1 = function02;
            communalPopupSection$$ExternalSyntheticLambda2.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalPopupSection$$ExternalSyntheticLambda2);
        }
    }
}
