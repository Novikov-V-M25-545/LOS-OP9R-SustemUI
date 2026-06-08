package com.android.systemui.qs;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Trace;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSImpl;
import com.android.systemui.qs.customize.QSCustomizer;
import com.android.systemui.qs.customize.QSCustomizerController;
import com.android.systemui.qs.dagger.QSFragmentComponent;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel$Factory$create$1;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt;
import com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.LifecycleFragment;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentLegacy extends LifecycleFragment implements QS {
    public final DaggerReferenceGlobalRootComponent.QSFragmentComponentFactory mQsComponentFactory;
    public QSImpl mQsImpl;
    public final Provider mQsImplProvider;

    public QSFragmentLegacy(dagger.internal.Provider provider, DaggerReferenceGlobalRootComponent.QSFragmentComponentFactory qSFragmentComponentFactory) {
        this.mQsComponentFactory = qSFragmentComponentFactory;
        this.mQsImplProvider = provider;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void animateHeaderSlidingOut() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.animateHeaderSlidingOut();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeCustomizer() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.closeDetail();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeDetail() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.closeDetail();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getDesiredHeight() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getDesiredHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final View getHeader() {
        throw new IllegalStateException("Legacy code path not supported when com.android.systemui.qs_ui_refactor_compose_fragment is enabled.");
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeaderBottom() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.mHeader.getBottom();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void getHeaderBoundsOnScreen(Rect rect) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.getHeaderBoundsOnScreen(rect);
        } else {
            rect.setEmpty();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeaderLeft() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.mHeader.getLeft();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeaderTop() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.mHeader.getTop();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeightDiff() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getHeightDiff();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getQsMinExpansionHeight() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getQsMinExpansionHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void hideImmediately() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.hideImmediately();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isCustomizing() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.mQSCustomizerController.isCustomizing();
        }
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isFullyCollapsed() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.isFullyCollapsed();
        }
        return true;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isHeaderShown() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.mHeader.isShown();
        }
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isShowingDetail() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.mQSCustomizerController.isCustomizing();
        }
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void notifyCustomizeChanged() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.notifyCustomizeChanged();
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setEditLocation(qSImpl.mRootView);
            if (configuration.getLayoutDirection() != qSImpl.mLayoutDirection) {
                qSImpl.mLayoutDirection = configuration.getLayoutDirection();
                QSAnimator qSAnimator = qSImpl.mQSAnimator;
                if (qSAnimator != null) {
                    qSAnimator.updateAnimators();
                    qSAnimator.setPosition(qSAnimator.mLastPosition);
                }
            }
            qSImpl.updateQsState();
        }
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            Trace.beginSection("QSFragment#onCreateView");
            return layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), R.style.Theme_SystemUI_QuickSettings)).inflate(R.layout.qs_panel, viewGroup, false);
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            DumpManager dumpManager = qSImpl.mDumpManager;
            qSImpl.mCommandQueue.removeCallback((CommandQueue.Callbacks) qSImpl);
            qSImpl.mStatusBarStateController.removeCallback((StatusBarStateController.StateListener) qSImpl);
            qSImpl.mQSPanelController.destroy();
            qSImpl.mQuickQSPanelController.destroy();
            if (qSImpl.mListening) {
                qSImpl.setListening(false);
            }
            QSCustomizerController qSCustomizerController = qSImpl.mQSCustomizerController;
            if (qSCustomizerController != null) {
                View view = qSCustomizerController.mView;
                ((QSCustomizer) view).mQs = null;
                ((QSCustomizer) view).mQsContainerController = null;
            }
            qSImpl.mScrollListener = null;
            QSContainerImpl qSContainerImpl = qSImpl.mContainer;
            if (qSContainerImpl != null) {
                dumpManager.unregisterDumpable(qSContainerImpl.getClass().getSimpleName());
            }
            dumpManager.unregisterDumpable("QSImpl");
            QSImpl.ListeningAndVisibilityLifecycleOwner listeningAndVisibilityLifecycleOwner = qSImpl.mListeningAndVisibilityLifecycleOwner;
            listeningAndVisibilityLifecycleOwner.mDestroyed = true;
            listeningAndVisibilityLifecycleOwner.updateState();
            ViewGroup viewGroup = (ViewGroup) qSImpl.mRootView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(qSImpl.mRootView);
            }
            this.mQsImpl = null;
        }
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            bundle.putBoolean("expanded", qSImpl.mQsExpanded);
            bundle.putBoolean("listening", qSImpl.mListening);
            bundle.putBoolean("visible", qSImpl.mQsVisible);
            QSCustomizerController qSCustomizerController = qSImpl.mQSCustomizerController;
            if (qSCustomizerController != null) {
                if (((QSCustomizer) qSCustomizerController.mView).isShown) {
                    ((KeyguardStateControllerImpl) qSCustomizerController.mKeyguardStateController).removeCallback(qSCustomizerController.mKeyguardCallback);
                }
                QSCustomizer qSCustomizer = (QSCustomizer) qSCustomizerController.mView;
                bundle.putBoolean("qs_customizing", qSCustomizer.mCustomizing || qSCustomizer.mOpening);
            }
            if (qSImpl.mQsExpanded) {
                qSImpl.mQSPanelController.getTileLayout().saveInstanceState(bundle);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        QSFragmentComponent qSFragmentComponentCreate = this.mQsComponentFactory.create(getView());
        QSImpl qSImpl = (QSImpl) this.mQsImplProvider.get();
        this.mQsImpl = qSImpl;
        qSImpl.mDumpManager.registerDumpable("QSImpl", qSImpl);
        QSImpl qSImpl2 = this.mQsImpl;
        StatusBarStateControllerImpl statusBarStateControllerImpl = qSImpl2.mStatusBarStateController;
        DaggerReferenceGlobalRootComponent.QSFragmentComponentImpl qSFragmentComponentImpl = (DaggerReferenceGlobalRootComponent.QSFragmentComponentImpl) qSFragmentComponentCreate;
        qSImpl2.mRootView = qSFragmentComponentImpl.arg0;
        qSImpl2.mQSPanelController = qSFragmentComponentImpl.getQSPanelController();
        qSImpl2.mQuickQSPanelController = qSFragmentComponentImpl.getQuickQSPanelController();
        qSImpl2.mQSPanelController.init();
        qSImpl2.mQuickQSPanelController.init();
        FooterActionsViewModel.Factory factory = qSImpl2.mFooterActionsViewModelFactory;
        QSImpl.ListeningAndVisibilityLifecycleOwner listeningAndVisibilityLifecycleOwner = qSImpl2.mListeningAndVisibilityLifecycleOwner;
        GlobalActionsDialogLite globalActionsDialogLite = (GlobalActionsDialogLite) factory.globalActionsDialogLiteProvider.get();
        if (((LifecycleRegistry) listeningAndVisibilityLifecycleOwner.getLifecycle()).state == Lifecycle.State.DESTROYED) {
            globalActionsDialogLite.destroy();
        } else {
            Lifecycle lifecycle = listeningAndVisibilityLifecycleOwner.getLifecycle();
            FooterActionsViewModel$Factory$create$1 footerActionsViewModel$Factory$create$1 = new FooterActionsViewModel$Factory$create$1();
            footerActionsViewModel$Factory$create$1.$globalActionsDialogLite = globalActionsDialogLite;
            VarHandle.storeStoreFence();
            lifecycle.addObserver(footerActionsViewModel$Factory$create$1);
        }
        Context context = factory.context;
        FooterActionsInteractor footerActionsInteractor = factory.footerActionsInteractor;
        TextFeedbackInteractor textFeedbackInteractor = factory.textFeedbackInteractor;
        FalsingManager falsingManager = factory.falsingManager;
        globalActionsDialogLite.getClass();
        qSImpl2.mQSFooterActionsViewModel = FooterActionsViewModelKt.createFooterActionsViewModel(context, footerActionsInteractor, textFeedbackInteractor, falsingManager, globalActionsDialogLite, factory.activityStarter, factory.showPowerButton, factory.selectedUserInteractor, factory.hsum);
        ComposeView composeView = (ComposeView) qSImpl2.mRootView.findViewById(R.id.qs_footer_actions);
        qSImpl2.mFooterActionsView = composeView;
        FooterActionsViewModel footerActionsViewModel = qSImpl2.mQSFooterActionsViewModel;
        QSUtils$$ExternalSyntheticLambda0 qSUtils$$ExternalSyntheticLambda0 = new QSUtils$$ExternalSyntheticLambda0();
        qSUtils$$ExternalSyntheticLambda0.f$0 = listeningAndVisibilityLifecycleOwner;
        qSUtils$$ExternalSyntheticLambda0.f$1 = footerActionsViewModel;
        VarHandle.storeStoreFence();
        int i = 1;
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-416510701, true, qSUtils$$ExternalSyntheticLambda0));
        qSImpl2.mFooterActionsController.init();
        NonInterceptingScrollView nonInterceptingScrollView = (NonInterceptingScrollView) qSImpl2.mRootView.findViewById(R.id.expanded_qs_scroll_view);
        qSImpl2.mQSPanelScrollView = nonInterceptingScrollView;
        QSImpl$$ExternalSyntheticLambda0 qSImpl$$ExternalSyntheticLambda0 = new QSImpl$$ExternalSyntheticLambda0(0);
        qSImpl$$ExternalSyntheticLambda0.f$0 = qSImpl2;
        VarHandle.storeStoreFence();
        nonInterceptingScrollView.addOnLayoutChangeListener(qSImpl$$ExternalSyntheticLambda0);
        NonInterceptingScrollView nonInterceptingScrollView2 = qSImpl2.mQSPanelScrollView;
        QSImpl$$ExternalSyntheticLambda1 qSImpl$$ExternalSyntheticLambda1 = new QSImpl$$ExternalSyntheticLambda1();
        qSImpl$$ExternalSyntheticLambda1.f$0 = qSImpl2;
        VarHandle.storeStoreFence();
        nonInterceptingScrollView2.setOnScrollChangeListener(qSImpl$$ExternalSyntheticLambda1);
        qSImpl2.mQSPanelScrollView.mScrollEnabled = true;
        qSImpl2.mHeader = (QuickStatusBarHeader) qSImpl2.mRootView.findViewById(R.id.header);
        qSImpl2.mFooter = qSFragmentComponentImpl.getQSFooter();
        QSContainerImplController qSContainerImplController = qSFragmentComponentImpl.getQSContainerImplController();
        qSImpl2.mQSContainerImplController = qSContainerImplController;
        qSContainerImplController.init();
        QSContainerImpl qSContainerImpl = (QSContainerImpl) qSImpl2.mQSContainerImplController.mView;
        qSImpl2.mContainer = qSContainerImpl;
        qSImpl2.mDumpManager.registerDumpable(qSContainerImpl.getClass().getSimpleName(), qSImpl2.mContainer);
        qSImpl2.mQSAnimator = qSFragmentComponentImpl.getQSAnimator();
        qSImpl2.mQSSquishinessController = qSFragmentComponentImpl.getQSSquishinessController();
        QSCustomizerController qSCustomizerController = qSFragmentComponentImpl.getQSCustomizerController();
        qSImpl2.mQSCustomizerController = qSCustomizerController;
        qSCustomizerController.init();
        ((QSCustomizer) qSImpl2.mQSCustomizerController.mView).mQs = qSImpl2;
        if (bundle != null) {
            qSImpl2.setQsVisible(bundle.getBoolean("visible"));
            qSImpl2.setExpanded(bundle.getBoolean("expanded"));
            qSImpl2.setListening(bundle.getBoolean("listening"));
            qSImpl2.setEditLocation(qSImpl2.mRootView);
            QSCustomizerController qSCustomizerController2 = qSImpl2.mQSCustomizerController;
            qSCustomizerController2.getClass();
            if (bundle.getBoolean("qs_customizing")) {
                ((QSCustomizer) qSCustomizerController2.mView).setVisibility(0);
                QSCustomizer qSCustomizer = (QSCustomizer) qSCustomizerController2.mView;
                QSCustomizerController.AnonymousClass5 anonymousClass5 = new QSCustomizerController.AnonymousClass5();
                anonymousClass5.this$0 = qSCustomizerController2;
                VarHandle.storeStoreFence();
                qSCustomizer.addOnLayoutChangeListener(anonymousClass5);
            }
            if (qSImpl2.mQsExpanded) {
                qSImpl2.mQSPanelController.getTileLayout().restoreInstanceState(bundle);
            }
        }
        statusBarStateControllerImpl.addCallback((StatusBarStateController.StateListener) qSImpl2);
        qSImpl2.onStateChanged(statusBarStateControllerImpl.mState);
        View view2 = qSImpl2.mRootView;
        QSImpl$$ExternalSyntheticLambda0 qSImpl$$ExternalSyntheticLambda02 = new QSImpl$$ExternalSyntheticLambda0(i);
        qSImpl$$ExternalSyntheticLambda02.f$0 = qSImpl2;
        VarHandle.storeStoreFence();
        view2.addOnLayoutChangeListener(qSImpl$$ExternalSyntheticLambda02);
        QSPanelController qSPanelController = qSImpl2.mQSPanelController;
        QSImpl$$ExternalSyntheticLambda3 qSImpl$$ExternalSyntheticLambda3 = new QSImpl$$ExternalSyntheticLambda3();
        qSImpl$$ExternalSyntheticLambda3.f$0 = qSImpl2;
        VarHandle.storeStoreFence();
        qSPanelController.mUsingHorizontalLayoutChangedListener = qSImpl$$ExternalSyntheticLambda3;
        qSImpl2.mCommandQueue.addCallback((CommandQueue.Callbacks) qSImpl2);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setCollapseExpandAction(Runnable runnable) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setCollapseExpandAction(runnable);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setCollapsedMediaVisibilityChangedListener(Consumer consumer) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.mQuickQSPanelController.mMediaVisibilityChangedListener = consumer;
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setContainerController(QSContainerController qSContainerController) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setContainerController(qSContainerController);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setExpanded(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setExpanded(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setFancyClipping(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setFancyClipping(i, i2, i3, i4, i5, z, z2);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHasNotifications(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.getClass();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHeaderClickable(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.getClass();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHeaderListening(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setHeaderListening(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHeightOverride(int i) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setHeightOverride(i);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setInSplitShade(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setInSplitShade(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setIsNotificationPanelFullWidth(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.mIsSmallScreen = z;
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setListening(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setListening(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setOverScrollAmount(int i) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setOverScrollAmount(i);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setOverscrolling(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setOverscrolling(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setPanelView(QS.HeightListener heightListener) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.mPanelView = heightListener;
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQsExpansion(float f, float f2, float f3, float f4) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setQsExpansion(f, f2, f3, f4);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQsVisible(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setQsVisible(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setScrollListener(QS.ScrollListener scrollListener) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.mScrollListener = scrollListener;
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setShouldUpdateSquishinessOnMedia(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.mShouldUpdateMediaSquishiness = z;
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setTransitionToFullShadeProgress(boolean z, float f, float f2) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setTransitionToFullShadeProgress(z, f, f2);
        }
    }
}
