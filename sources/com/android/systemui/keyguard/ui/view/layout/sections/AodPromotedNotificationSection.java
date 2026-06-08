package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.notification.promoted.PromotedNotificationLogger;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.text.HexExtensionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodPromotedNotificationSection extends KeyguardSection {
    public Context context;
    public PromotedNotificationLogger logger;
    public ShadeModeInteractorImpl shadeModeInteractor;
    public ComposeView view;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass93 viewModelFactory;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        if (this.view != null) {
            throw new IllegalStateException("Check failed.");
        }
        ComposeView composeView = new ComposeView(constraintLayout.getContext(), null, 0, 6, null);
        AodPromotedNotificationSection$$ExternalSyntheticLambda0 aodPromotedNotificationSection$$ExternalSyntheticLambda0 = new AodPromotedNotificationSection$$ExternalSyntheticLambda0();
        aodPromotedNotificationSection$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-1669156464, true, aodPromotedNotificationSection$$ExternalSyntheticLambda0));
        composeView.setId(R.id.aod_promoted_notification_frame);
        constraintLayout.addView(composeView);
        this.view = composeView;
        this.logger.buffer.log("AodPromotedNotificationSection", LogLevel.INFO, ContentInViewNode$Request$$ExternalSyntheticOutline0.m("section ", HexExtensionsKt.toHexString$default(System.identityHashCode(this)), " added views"), null);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        ConstraintSet constraintSet2;
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.below_clock_padding_start_icons);
        if (((Boolean) this.shadeModeInteractor.isFullWidthShade.$$delegate_0.getValue()).booleanValue()) {
            constraintSet.connect(R.id.aod_promoted_notification_frame, 3, R.id.smart_space_barrier_bottom, 4, dimensionPixelSize);
            constraintSet2 = constraintSet;
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 6, 0, 6, 0);
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 7, 0, 7, 0);
        } else {
            constraintSet2 = constraintSet;
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 3, R.id.smart_space_barrier_top, 3, 0);
            int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.notification_panel_margin_horizontal);
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 6, R.id.split_shade_guideline, 6, 0);
            constraintSet2.connect(R.id.aod_promoted_notification_frame, 7, 0, 7, dimensionPixelSize2);
        }
        constraintSet2.constrainWidth(R.id.aod_promoted_notification_frame, 0);
        constraintSet2.constrainHeight(R.id.aod_promoted_notification_frame, -2);
        this.logger.buffer.log("AodPromotedNotificationSection", LogLevel.INFO, ContentInViewNode$Request$$ExternalSyntheticOutline0.m("section ", HexExtensionsKt.toHexString$default(System.identityHashCode(this)), " applied constraints"), null);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        if (this.view == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.logger.buffer.log("AodPromotedNotificationSection", LogLevel.INFO, ContentInViewNode$Request$$ExternalSyntheticOutline0.m("section ", HexExtensionsKt.toHexString$default(System.identityHashCode(this)), " bound data"), null);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        ComposeView composeView = this.view;
        if (composeView == null) {
            throw new IllegalStateException("Required value was null.");
        }
        constraintLayout.removeView(composeView);
        this.view = null;
        this.logger.buffer.log("AodPromotedNotificationSection", LogLevel.INFO, ContentInViewNode$Request$$ExternalSyntheticOutline0.m("section ", HexExtensionsKt.toHexString$default(System.identityHashCode(this)), " removed views"), null);
    }
}
