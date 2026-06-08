package com.android.systemui.qs.footer.ui.viewmodel;

import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.FgsManagerControllerImpl;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ FooterActionsInteractor $footerActionsInteractor;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        FooterActionsInteractor footerActionsInteractor = this.$footerActionsInteractor;
        ((FgsManagerControllerImpl) ((FooterActionsInteractorImpl) footerActionsInteractor).fgsManagerController).showDialog$2(this.$expandable);
        return false;
    }
}
