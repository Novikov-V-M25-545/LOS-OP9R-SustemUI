package com.android.systemui.qs;

import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ViewController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSContainerImplController extends ViewController {
    public ConfigurationController mConfigurationController;
    public AnonymousClass1 mConfigurationListener;
    public AnonymousClass2 mContainerTouchHandler;
    public FalsingManager mFalsingManager;
    public NonInterceptingScrollView mQSPanelContainer;
    public QSPanelController mQsPanelController;
    public QuickStatusBarHeaderController mQuickStatusBarHeaderController;

    /* JADX INFO: renamed from: com.android.systemui.qs.QSContainerImplController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ QSContainerImplController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            QSContainerImplController qSContainerImplController = this.this$0;
            ((QSContainerImpl) qSContainerImplController.mView).updateResources(qSContainerImplController.mQsPanelController, qSContainerImplController.mQuickStatusBarHeaderController);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.QSContainerImplController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnTouchListener {
        public /* synthetic */ QSContainerImplController this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 1) {
                return false;
            }
            QSContainerImplController qSContainerImplController = this.this$0;
            if (!qSContainerImplController.mQSPanelContainer.mPreventingIntercept) {
                return false;
            }
            qSContainerImplController.mFalsingManager.isFalseTouch(17);
            return false;
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.mQuickStatusBarHeaderController.init();
        ((QSContainerImpl) this.mView).getClass();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        ((QSContainerImpl) this.mView).updateResources(this.mQsPanelController, this.mQuickStatusBarHeaderController);
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        NonInterceptingScrollView nonInterceptingScrollView = this.mQSPanelContainer;
        if (nonInterceptingScrollView != null) {
            nonInterceptingScrollView.setOnTouchListener(this.mContainerTouchHandler);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        NonInterceptingScrollView nonInterceptingScrollView = this.mQSPanelContainer;
        if (nonInterceptingScrollView != null) {
            nonInterceptingScrollView.setOnTouchListener(null);
        }
    }
}
