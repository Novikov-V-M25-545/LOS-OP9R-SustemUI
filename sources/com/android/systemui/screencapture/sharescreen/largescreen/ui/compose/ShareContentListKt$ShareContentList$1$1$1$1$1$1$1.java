package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.ShareContentListViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShareContentListKt$ShareContentList$1$1$1$1$1$1$1 implements Function0 {
    public /* synthetic */ Object $currentRecentTaskViewModel;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $viewModel;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ShareContentListViewModel shareContentListViewModel = (ShareContentListViewModel) this.$viewModel;
                shareContentListViewModel.selectedRecentTaskViewModel$delegate.setValue((RecentTaskViewModel) this.$currentRecentTaskViewModel);
                return Unit.INSTANCE;
            default:
                return ((RecentTaskViewModel.Factory) this.$viewModel).create((ScreenCaptureRecentTask) this.$currentRecentTaskViewModel);
        }
    }
}
