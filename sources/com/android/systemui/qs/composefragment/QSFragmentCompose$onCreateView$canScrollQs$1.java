package com.android.systemui.qs.composefragment;

import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentCompose$onCreateView$canScrollQs$1 {
    public /* synthetic */ QSFragmentCompose this$0;

    public final boolean forward() {
        QSFragmentCompose qSFragmentCompose = this.this$0;
        if (qSFragmentCompose.scrollState.getCanScrollForward()) {
            QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
            if (qSFragmentComposeViewModel == null) {
                qSFragmentComposeViewModel = null;
            }
            if (((Boolean) qSFragmentComposeViewModel.isQsFullyExpanded$delegate.getValue()).booleanValue()) {
                return true;
            }
        }
        return qSFragmentCompose.isCustomizing();
    }
}
