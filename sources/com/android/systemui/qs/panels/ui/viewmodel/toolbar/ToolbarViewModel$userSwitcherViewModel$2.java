package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class ToolbarViewModel$userSwitcherViewModel$2 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Expandable expandable = (Expandable) obj;
        ToolbarViewModel toolbarViewModel = (ToolbarViewModel) this.receiver;
        if (!toolbarViewModel.falsingInteractor.manager.isFalseTap(1)) {
            ((FooterActionsInteractorImpl) toolbarViewModel.footerActionsInteractor).userSwitcherInteractor.showUserSwitcher(null, expandable);
        }
        return Unit.INSTANCE;
    }
}
