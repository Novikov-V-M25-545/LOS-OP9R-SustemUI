package com.android.systemui.qs;

import android.view.View;
import android.widget.TextView;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.retail.domain.interactor.impl.RetailModeInteractorImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.ViewController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFooterViewController extends ViewController implements QSFooter {
    public ActivityStarter mActivityStarter;
    public TextView mBuildText;
    public View mEditButton;
    public FalsingManager mFalsingManager;
    public PageIndicator mPageIndicator;
    public QSPanelController mQsPanelController;
    public RetailModeInteractorImpl mRetailModeInteractor;
    public UserTracker mUserTracker;

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        TextView textView = this.mBuildText;
        QSFooterViewController$$ExternalSyntheticLambda0 qSFooterViewController$$ExternalSyntheticLambda0 = new QSFooterViewController$$ExternalSyntheticLambda0();
        qSFooterViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        textView.setOnLongClickListener(qSFooterViewController$$ExternalSyntheticLambda0);
        View view = this.mEditButton;
        QSFooterViewController$$ExternalSyntheticLambda1 qSFooterViewController$$ExternalSyntheticLambda1 = new QSFooterViewController$$ExternalSyntheticLambda1();
        qSFooterViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnClickListener(qSFooterViewController$$ExternalSyntheticLambda1);
        QSPanelController qSPanelController = this.mQsPanelController;
        PageIndicator pageIndicator = this.mPageIndicator;
        QSPanel qSPanel = (QSPanel) qSPanelController.mView;
        if (qSPanel.mTileLayout instanceof PagedTileLayout) {
            qSPanel.mFooterPageIndicator = pageIndicator;
            qSPanel.updatePageIndicator();
        }
        QSFooterView qSFooterView = (QSFooterView) this.mView;
        qSFooterView.getClass();
        QSFooterView$$ExternalSyntheticLambda0 qSFooterView$$ExternalSyntheticLambda0 = new QSFooterView$$ExternalSyntheticLambda0();
        qSFooterView$$ExternalSyntheticLambda0.f$0 = qSFooterView;
        VarHandle.storeStoreFence();
        qSFooterView.post(qSFooterView$$ExternalSyntheticLambda0);
    }

    public final void setVisibility(int i) {
        ((QSFooterView) this.mView).setVisibility(i);
        this.mEditButton.setVisibility(this.mRetailModeInteractor.repository.getInRetailMode() ? 8 : 0);
        this.mEditButton.setClickable(i == 0);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
    }
}
