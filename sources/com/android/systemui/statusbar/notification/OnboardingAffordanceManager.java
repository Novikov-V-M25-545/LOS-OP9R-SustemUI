package com.android.systemui.statusbar.notification;

import android.view.View;
import com.android.systemui.statusbar.notification.collection.provider.SectionHeaderVisibilityProvider;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OnboardingAffordanceManager {
    public AffordanceNodeController _nodeController;
    public final StateFlowImpl _view;
    public final String label;
    public final SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider;
    public final ReadonlyStateFlow view;

    public OnboardingAffordanceManager(String str, SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider) {
        this.label = str;
        this.sectionHeaderVisibilityProvider = sectionHeaderVisibilityProvider;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._view = stateFlowImplMutableStateFlow;
        this.view = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }

    public final void setOnboardingAffordanceView(OnboardingAffordanceView onboardingAffordanceView) {
        AffordanceNodeController affordanceNodeController;
        StateFlowImpl stateFlowImpl = this._view;
        if (Intrinsics.areEqual(onboardingAffordanceView, stateFlowImpl.getValue())) {
            return;
        }
        stateFlowImpl.setValue(onboardingAffordanceView);
        if (onboardingAffordanceView != null) {
            affordanceNodeController = new AffordanceNodeController();
            affordanceNodeController.nodeLabel = this.label;
            affordanceNodeController.view = onboardingAffordanceView;
            VarHandle.storeStoreFence();
        } else {
            affordanceNodeController = null;
        }
        this._nodeController = affordanceNodeController;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AffordanceNodeController implements NodeController {
        public String nodeLabel;
        public OnboardingAffordanceView view;

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final String getNodeLabel() {
            return this.nodeLabel;
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final View getView() {
            return this.view;
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final boolean offerToKeepInParentForAnimation() {
            return false;
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final void onViewAdded() {
            this.view.setContentVisibleAnimated(true);
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final boolean removeFromParentIfKeptForAnimation() {
            return false;
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final void resetKeepInParentForAnimation() {
        }
    }
}
