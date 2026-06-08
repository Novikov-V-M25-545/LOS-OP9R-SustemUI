package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserModeImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import javax.inject.Provider;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterActionsViewModel {
    public StateFlowImpl _alpha;
    public StateFlowImpl _backgroundAlpha;
    public ReadonlyStateFlow alpha;
    public ReadonlyStateFlow backgroundAlpha;
    public Flow foregroundServices;
    public Function2 observeDeviceMonitoringDialogRequests;
    public FooterActionsButtonViewModel.PowerActionViewModel power;
    public Flow security;
    public Flow settings;
    public FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3 textFeedback;
    public Flow userSwitcher;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public ActivityStarter activityStarter;
        public Context context;
        public FalsingManager falsingManager;
        public FooterActionsInteractor footerActionsInteractor;
        public Provider globalActionsDialogLiteProvider;
        public HeadlessSystemUserModeImpl hsum;
        public SelectedUserInteractor selectedUserInteractor;
        public boolean showPowerButton;
        public TextFeedbackInteractor textFeedbackInteractor;

        public final FooterActionsViewModel create(LifecycleCoroutineScope lifecycleCoroutineScope) {
            GlobalActionsDialogLite globalActionsDialogLite = (GlobalActionsDialogLite) this.globalActionsDialogLiteProvider.get();
            if (CoroutineScopeKt.isActive(lifecycleCoroutineScope)) {
                CoroutineTracingKt.launchTraced$default(lifecycleCoroutineScope, null, null, CoroutineStart.ATOMIC, new FooterActionsViewModel$Factory$create$2(globalActionsDialogLite, null), 3);
            } else {
                globalActionsDialogLite.destroy();
            }
            Context context = this.context;
            FooterActionsInteractor footerActionsInteractor = this.footerActionsInteractor;
            TextFeedbackInteractor textFeedbackInteractor = this.textFeedbackInteractor;
            FalsingManager falsingManager = this.falsingManager;
            globalActionsDialogLite.getClass();
            return FooterActionsViewModelKt.createFooterActionsViewModel(context, footerActionsInteractor, textFeedbackInteractor, falsingManager, globalActionsDialogLite, this.activityStarter, this.showPowerButton, this.selectedUserInteractor, this.hsum);
        }
    }
}
