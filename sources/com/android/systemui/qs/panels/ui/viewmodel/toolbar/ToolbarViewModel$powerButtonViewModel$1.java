package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import com.android.systemui.animation.Expandable;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class ToolbarViewModel$powerButtonViewModel$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GlobalActionsDialogLite globalActionsDialogLite;
        Expandable expandable = (Expandable) obj;
        ToolbarViewModel toolbarViewModel = (ToolbarViewModel) this.receiver;
        if (!toolbarViewModel.falsingInteractor.manager.isFalseTap(1) && (globalActionsDialogLite = (GlobalActionsDialogLite) toolbarViewModel.globalActionsDialogLite$delegate.getValue()) != null) {
            FooterActionsInteractorImpl footerActionsInteractorImpl = (FooterActionsInteractorImpl) toolbarViewModel.footerActionsInteractor;
            footerActionsInteractorImpl.uiEventLogger.log(GlobalActionsDialogLite.GlobalActionsEvent.GA_OPEN_QS);
            globalActionsDialogLite.showOrHideDialog(((KeyguardStateControllerImpl) footerActionsInteractorImpl.keyguardStateController).mShowing, true, expandable, footerActionsInteractorImpl.context.getDisplayId());
        }
        return Unit.INSTANCE;
    }
}
