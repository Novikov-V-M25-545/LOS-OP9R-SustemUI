package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.smartspace.SmartspaceInteractionHandler;
import com.android.systemui.communal.ui.compose.section.CommunalPopupSection;
import com.android.systemui.communal.ui.compose.section.HubOnboardingSection;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.keyguard.ui.composable.elements.IndicationAreaElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.LockIconElementProvider;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalContent {
    public CommunalPopupSection communalPopupSection;
    public CommunalSettingsInteractor communalSettingsInteractor;
    public SystemUIDialogFactory dialogFactory;
    public HubOnboardingSection hubOnboardingSection;
    public IndicationAreaElementProvider indicationAreaElement;
    public SmartspaceInteractionHandler interactionHandler;
    public LockIconElementProvider lockElement;
    public CommunalViewModel viewModel;
    public CommunalAppWidgetSection widgetSection;

    public final void Content(ContentScope contentScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1994133520);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.CommunalContent.Content (CommunalContent.kt:76)");
            }
            boolean z = !this.communalSettingsInteractor.repository.getV2FlagEnabled();
            CommunalViewModel communalViewModel = this.viewModel;
            CommunalContent$$ExternalSyntheticLambda0 communalContent$$ExternalSyntheticLambda0 = new CommunalContent$$ExternalSyntheticLambda0();
            communalContent$$ExternalSyntheticLambda0.f$0 = this;
            communalContent$$ExternalSyntheticLambda0.f$1 = z;
            communalContent$$ExternalSyntheticLambda0.f$2 = contentScope;
            VarHandle.storeStoreFence();
            CommunalTouchableSurfaceKt.CommunalTouchableSurface(communalViewModel, modifier, ComposableLambdaKt.rememberComposableLambda(781207450, true, communalContent$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContent$$ExternalSyntheticLambda1 communalContent$$ExternalSyntheticLambda1 = new CommunalContent$$ExternalSyntheticLambda1();
            communalContent$$ExternalSyntheticLambda1.f$0 = this;
            communalContent$$ExternalSyntheticLambda1.f$1 = contentScope;
            communalContent$$ExternalSyntheticLambda1.f$2 = modifier;
            communalContent$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContent$$ExternalSyntheticLambda1);
        }
    }
}
