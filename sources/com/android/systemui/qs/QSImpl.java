package com.android.systemui.qs;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.IndentingPrintWriter;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.app.animation.Interpolators;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.customize.QSCustomizer;
import com.android.systemui.qs.customize.QSCustomizerController;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.settings.brightness.BrightnessController;
import com.android.systemui.shade.transition.LargeScreenShadeInterpolator;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSImpl implements QS, CommandQueue.Callbacks, StatusBarStateController.StateListener, Dumpable {
    public final KeyguardBypassController mBypassController;
    public final CommandQueue mCommandQueue;
    public QSContainerImpl mContainer;
    public final DumpManager mDumpManager;
    public QSFooter mFooter;
    public final FooterActionsController mFooterActionsController;
    public ComposeView mFooterActionsView;
    public final FooterActionsViewModel.Factory mFooterActionsViewModelFactory;
    public QuickStatusBarHeader mHeader;
    public boolean mHeaderAnimating;
    public boolean mInSplitShade;
    public boolean mIsSmallScreen;
    public final LargeScreenShadeInterpolator mLargeScreenShadeInterpolator;
    public float mLastHeaderTranslation;
    public boolean mLastKeyguardAndExpanded;
    public float mLastPanelFraction;
    public int mLastViewHeight;
    public int mLayoutDirection;
    public boolean mListening;
    public final ListeningAndVisibilityLifecycleOwner mListeningAndVisibilityLifecycleOwner;
    public float mLockscreenToShadeProgress;
    public final QSLogger mLogger;
    public boolean mOverScrolling;
    public QS.HeightListener mPanelView;
    public QSAnimator mQSAnimator;
    public QSContainerImplController mQSContainerImplController;
    public QSCustomizerController mQSCustomizerController;
    public FooterActionsViewModel mQSFooterActionsViewModel;
    public QSPanelController mQSPanelController;
    public NonInterceptingScrollView mQSPanelScrollView;
    public QSSquishinessController mQSSquishinessController;
    public final MediaHost mQqsMediaHost;
    public final QSDisableFlagsLogger mQsDisableFlagsLogger;
    public boolean mQsDisabled;
    public boolean mQsExpanded;
    public final MediaHost mQsMediaHost;
    public boolean mQsVisible;
    public QuickQSPanelController mQuickQSPanelController;
    public final RemoteInputQuickSettingsDisabler mRemoteInputQuickSettingsDisabler;
    public View mRootView;
    public QS.ScrollListener mScrollListener;
    public boolean mShouldUpdateMediaSquishiness;
    public boolean mShowCollapsedOnKeyguard;
    public boolean mStackScrollerOverscrolling;
    public final StatusBarStateControllerImpl mStatusBarStateController;
    public boolean mTransitioningToFullShade;
    public final Rect mQsBounds = new Rect();
    public float mLastQSExpansion = -1.0f;
    public float mSquishinessFraction = 1.0f;
    public final int[] mLocationTemp = new int[2];
    public int mStatusBarState = -1;
    public final int[] mTmpLocation = new int[2];

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class ListeningAndVisibilityLifecycleOwner implements LifecycleOwner {
        public boolean mDestroyed;
        public LifecycleRegistry mLifecycleRegistry;
        public /* synthetic */ QSImpl this$0;

        @Override // androidx.lifecycle.LifecycleOwner
        public final Lifecycle getLifecycle() {
            return this.mLifecycleRegistry;
        }

        public final void updateState() {
            LifecycleRegistry lifecycleRegistry = this.mLifecycleRegistry;
            if (this.mDestroyed) {
                lifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED);
                return;
            }
            QSImpl qSImpl = this.this$0;
            if (!qSImpl.mListening) {
                lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
            } else if (qSImpl.mQsVisible) {
                lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
            } else {
                lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
            }
        }
    }

    public QSImpl(RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler, StatusBarStateControllerImpl statusBarStateControllerImpl, CommandQueue commandQueue, MediaHost mediaHost, MediaHost mediaHost2, KeyguardBypassController keyguardBypassController, QSDisableFlagsLogger qSDisableFlagsLogger, DumpManager dumpManager, QSLogger qSLogger, FooterActionsController footerActionsController, FooterActionsViewModel.Factory factory, LargeScreenShadeInterpolator largeScreenShadeInterpolator) {
        this.mRemoteInputQuickSettingsDisabler = remoteInputQuickSettingsDisabler;
        this.mQsMediaHost = mediaHost;
        this.mQqsMediaHost = mediaHost2;
        this.mQsDisableFlagsLogger = qSDisableFlagsLogger;
        this.mLogger = qSLogger;
        this.mLargeScreenShadeInterpolator = largeScreenShadeInterpolator;
        this.mCommandQueue = commandQueue;
        this.mBypassController = keyguardBypassController;
        this.mStatusBarStateController = statusBarStateControllerImpl;
        this.mDumpManager = dumpManager;
        this.mFooterActionsController = footerActionsController;
        this.mFooterActionsViewModelFactory = factory;
        ListeningAndVisibilityLifecycleOwner listeningAndVisibilityLifecycleOwner = new ListeningAndVisibilityLifecycleOwner();
        listeningAndVisibilityLifecycleOwner.this$0 = this;
        listeningAndVisibilityLifecycleOwner.mLifecycleRegistry = new LifecycleRegistry(listeningAndVisibilityLifecycleOwner, true);
        listeningAndVisibilityLifecycleOwner.mDestroyed = false;
        listeningAndVisibilityLifecycleOwner.updateState();
        VarHandle.storeStoreFence();
        this.mListeningAndVisibilityLifecycleOwner = listeningAndVisibilityLifecycleOwner;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void animateHeaderSlidingOut() {
        if (this.mRootView.getY() == (-this.mHeader.getHeight())) {
            return;
        }
        this.mHeaderAnimating = true;
        this.mRootView.animate().y(-this.mHeader.getHeight()).setStartDelay(0L).setDuration(360L).setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.qs.QSImpl.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                View view = QSImpl.this.mRootView;
                if (view != null) {
                    view.animate().setListener(null);
                }
                QSImpl qSImpl = QSImpl.this;
                qSImpl.mHeaderAnimating = false;
                qSImpl.updateQsState();
            }
        }).start();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeCustomizer() {
        this.mQSCustomizerController.hide();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeDetail() {
        QSCustomizerController qSCustomizerController = ((QSPanelControllerBase) this.mQSPanelController).mQsCustomizerController;
        if (((QSCustomizer) qSCustomizerController.mView).isShown) {
            qSCustomizerController.hide();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        if (i != this.mRootView.getContext().getDisplayId()) {
            return;
        }
        int iAdjustDisableFlags = this.mRemoteInputQuickSettingsDisabler.adjustDisableFlags(i3);
        QSDisableFlagsLogger qSDisableFlagsLogger = this.mQsDisableFlagsLogger;
        LogBuffer logBuffer = qSDisableFlagsLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        QSDisableFlagsLogger$$ExternalSyntheticLambda0 qSDisableFlagsLogger$$ExternalSyntheticLambda0 = new QSDisableFlagsLogger$$ExternalSyntheticLambda0();
        qSDisableFlagsLogger$$ExternalSyntheticLambda0.f$0 = qSDisableFlagsLogger;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("QSDisableFlagsLog", logLevel, qSDisableFlagsLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i2;
        logMessageImpl.int2 = i3;
        logMessageImpl.long1 = i2;
        logMessageImpl.long2 = iAdjustDisableFlags;
        logBuffer.commit(logMessageObtain);
        int i4 = iAdjustDisableFlags & 1;
        boolean z2 = i4 != 0;
        if (z2 == this.mQsDisabled) {
            return;
        }
        this.mQsDisabled = z2;
        QSContainerImpl qSContainerImpl = this.mContainer;
        qSContainerImpl.getClass();
        boolean z3 = i4 != 0;
        if (z3 != qSContainerImpl.mQsDisabled) {
            qSContainerImpl.mQsDisabled = z3;
        }
        QuickStatusBarHeader quickStatusBarHeader = this.mHeader;
        quickStatusBarHeader.getClass();
        boolean z4 = i4 != 0;
        if (z4 != quickStatusBarHeader.mQsDisabled) {
            quickStatusBarHeader.mQsDisabled = z4;
            QuickQSPanel quickQSPanel = quickStatusBarHeader.mHeaderQsPanel;
            if (z4 != quickQSPanel.mDisabledByPolicy) {
                quickQSPanel.mDisabledByPolicy = z4;
                quickQSPanel.setVisibility(z4 ? 8 : 0);
            }
            quickStatusBarHeader.updateResources();
        }
        QSFooterView qSFooterView = (QSFooterView) ((QSFooterViewController) this.mFooter).mView;
        qSFooterView.getClass();
        boolean z5 = i4 != 0;
        if (z5 != qSFooterView.mQsDisabled) {
            qSFooterView.mQsDisabled = z5;
            QSFooterView$$ExternalSyntheticLambda0 qSFooterView$$ExternalSyntheticLambda0 = new QSFooterView$$ExternalSyntheticLambda0();
            qSFooterView$$ExternalSyntheticLambda0.f$0 = qSFooterView;
            VarHandle.storeStoreFence();
            qSFooterView.post(qSFooterView$$ExternalSyntheticLambda0);
        }
        updateQsState();
    }

    @Override // com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("QSImpl:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("mQsBounds: " + this.mQsBounds);
        indentingPrintWriter.println("mQsExpanded: " + this.mQsExpanded);
        indentingPrintWriter.println("mHeaderAnimating: " + this.mHeaderAnimating);
        indentingPrintWriter.println("mStackScrollerOverscrolling: " + this.mStackScrollerOverscrolling);
        indentingPrintWriter.println("mListening: " + this.mListening);
        indentingPrintWriter.println("mQsVisible: " + this.mQsVisible);
        indentingPrintWriter.println("mLayoutDirection: " + this.mLayoutDirection);
        indentingPrintWriter.println("mLastQSExpansion: " + this.mLastQSExpansion);
        indentingPrintWriter.println("mLastPanelFraction: " + this.mLastPanelFraction);
        indentingPrintWriter.println("mSquishinessFraction: " + this.mSquishinessFraction);
        indentingPrintWriter.println("mQsDisabled: " + this.mQsDisabled);
        indentingPrintWriter.println("mTemp: " + Arrays.toString(this.mLocationTemp));
        indentingPrintWriter.println("mShowCollapsedOnKeyguard: " + this.mShowCollapsedOnKeyguard);
        indentingPrintWriter.println("mLastKeyguardAndExpanded: " + this.mLastKeyguardAndExpanded);
        indentingPrintWriter.println("mStatusBarState: ".concat(StatusBarState.toString(this.mStatusBarState)));
        indentingPrintWriter.println("mTmpLocation: " + Arrays.toString(this.mTmpLocation));
        indentingPrintWriter.println("mLastViewHeight: " + this.mLastViewHeight);
        indentingPrintWriter.println("mLastHeaderTranslation: " + this.mLastHeaderTranslation);
        indentingPrintWriter.println("mInSplitShade: " + this.mInSplitShade);
        indentingPrintWriter.println("mTransitioningToFullShade: " + this.mTransitioningToFullShade);
        indentingPrintWriter.println("mLockscreenToShadeProgress: " + this.mLockscreenToShadeProgress);
        indentingPrintWriter.println("mOverScrolling: " + this.mOverScrolling);
        indentingPrintWriter.println("mShouldUpdateMediaSquishiness: " + this.mShouldUpdateMediaSquishiness);
        indentingPrintWriter.println("isCustomizing: " + this.mQSCustomizerController.isCustomizing());
        View view = this.mRootView;
        if (view != null) {
            indentingPrintWriter.println("top: " + view.getTop());
            indentingPrintWriter.println("y: " + view.getY());
            indentingPrintWriter.println("translationY: " + view.getTranslationY());
            indentingPrintWriter.println("alpha: " + view.getAlpha());
            indentingPrintWriter.println("height: " + view.getHeight());
            indentingPrintWriter.println("measuredHeight: " + view.getMeasuredHeight());
            indentingPrintWriter.println("clipBounds: " + view.getClipBounds());
        } else {
            indentingPrintWriter.println("getView(): null");
        }
        QuickStatusBarHeader quickStatusBarHeader = this.mHeader;
        if (quickStatusBarHeader == null) {
            indentingPrintWriter.println("mHeader: null");
            return;
        }
        indentingPrintWriter.println("headerHeight: " + quickStatusBarHeader.getHeight());
        int visibility = quickStatusBarHeader.getVisibility();
        indentingPrintWriter.println("Header visibility: ".concat(visibility == 0 ? "VISIBLE" : visibility == 4 ? "INVISIBLE" : "GONE"));
    }

    @Override // com.android.systemui.plugins.FragmentBase
    public final Context getContext() {
        return this.mRootView.getContext();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getDesiredHeight() {
        return this.mQSCustomizerController.isCustomizing() ? this.mRootView.getHeight() : this.mRootView.getMeasuredHeight();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final View getHeader() {
        throw new IllegalStateException("Legacy code path not supported when com.android.systemui.qs_ui_refactor_compose_fragment is enabled.");
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeaderBottom() {
        return this.mHeader.getBottom();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void getHeaderBoundsOnScreen(Rect rect) {
        this.mHeader.getBoundsOnScreen(rect);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeaderLeft() {
        return this.mHeader.getLeft();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeaderTop() {
        return this.mHeader.getTop();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeightDiff() {
        return this.mHeader.getPaddingBottom() + (this.mQSPanelScrollView.getBottom() - this.mHeader.getBottom());
    }

    public ListeningAndVisibilityLifecycleOwner getListeningAndVisibilityLifecycleOwner() {
        return this.mListeningAndVisibilityLifecycleOwner;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getQsMinExpansionHeight() {
        if (!this.mInSplitShade) {
            return this.mHeader.getHeight();
        }
        this.mRootView.getLocationOnScreen(this.mLocationTemp);
        return this.mRootView.getHeight() + ((int) (r1[1] - this.mRootView.getTranslationY()));
    }

    public int getStatusBarState() {
        return this.mStatusBarState;
    }

    @Override // com.android.systemui.plugins.FragmentBase
    public final View getView() {
        return this.mRootView;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void hideImmediately() {
        this.mRootView.animate().cancel();
        this.mRootView.setY(-getQsMinExpansionHeight());
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isCustomizing() {
        return this.mQSCustomizerController.isCustomizing();
    }

    public boolean isExpanded() {
        return this.mQsExpanded;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isFullyCollapsed() {
        float f = this.mLastQSExpansion;
        return f == 0.0f || f == -1.0f;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isHeaderShown() {
        return this.mHeader.isShown();
    }

    public boolean isKeyguardState() {
        return this.mStatusBarStateController.mUpcomingState == 1;
    }

    public boolean isListening() {
        return this.mListening;
    }

    public boolean isQsVisible() {
        return this.mQsVisible;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isShowingDetail() {
        return this.mQSCustomizerController.isCustomizing();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void notifyCustomizeChanged() {
        this.mContainer.updateExpansion();
        boolean zIsCustomizing = this.mQSCustomizerController.isCustomizing();
        this.mQSPanelScrollView.setVisibility(!zIsCustomizing ? 0 : 4);
        ((QSFooterViewController) this.mFooter).setVisibility(!zIsCustomizing ? 0 : 4);
        ComposeView composeView = this.mFooterActionsView;
        if (composeView != null) {
            composeView.setVisibility(!zIsCustomizing ? 0 : 4);
        }
        this.mHeader.setVisibility(zIsCustomizing ? 4 : 0);
        QS.HeightListener heightListener = this.mPanelView;
        if (heightListener != null) {
            heightListener.onQsHeightChanged();
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        if (i == this.mStatusBarState) {
            return;
        }
        this.mStatusBarState = i;
        boolean z = i == 1;
        this.mLastQSExpansion = -1.0f;
        QSAnimator qSAnimator = this.mQSAnimator;
        if (qSAnimator != null) {
            qSAnimator.mOnKeyguard = z;
            qSAnimator.updateQQSVisibility();
            if (qSAnimator.mOnKeyguard) {
                qSAnimator.clearAnimationState();
            }
        }
        QSFooterView qSFooterView = (QSFooterView) ((QSFooterViewController) this.mFooter).mView;
        float f = qSFooterView.mExpansionAmount;
        qSFooterView.mExpansionAmount = f;
        TouchAnimator touchAnimator = qSFooterView.mFooterAnimator;
        if (touchAnimator != null) {
            touchAnimator.setPosition(f);
        }
        updateQsState();
        updateShowCollapsedOnKeyguard();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onUpcomingStateChanged(int i) {
        if (i == 1) {
            onStateChanged(i);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setCollapseExpandAction(Runnable runnable) {
        ((QSPanel) this.mQSPanelController.mView).mCollapseExpandAction = runnable;
        ((QSPanel) this.mQuickQSPanelController.mView).mCollapseExpandAction = runnable;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setCollapsedMediaVisibilityChangedListener(Consumer consumer) {
        this.mQuickQSPanelController.mMediaVisibilityChangedListener = consumer;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setContainerController(QSContainerController qSContainerController) {
        ((QSCustomizer) this.mQSCustomizerController.mView).mQsContainerController = qSContainerController;
    }

    public final void setEditLocation(View view) {
        View viewFindViewById = view.findViewById(R.id.edit);
        int[] locationOnScreen = viewFindViewById.getLocationOnScreen();
        int width = (viewFindViewById.getWidth() / 2) + locationOnScreen[0];
        int height = (viewFindViewById.getHeight() / 2) + locationOnScreen[1];
        QSCustomizer qSCustomizer = (QSCustomizer) this.mQSCustomizerController.mView;
        int[] locationOnScreen2 = qSCustomizer.findViewById(com.android.wm.shell.R.id.customize_container).getLocationOnScreen();
        qSCustomizer.mX = width - locationOnScreen2[0];
        qSCustomizer.mY = height - locationOnScreen2[1];
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setExpanded(boolean z) {
        this.mQsExpanded = z;
        if (this.mInSplitShade && z) {
            setListening(true);
        } else {
            updateQsPanelControllerListening();
        }
        updateQsState();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setFancyClipping(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        View view = this.mRootView;
        if (view instanceof QSContainerImpl) {
            QSContainerImpl qSContainerImpl = (QSContainerImpl) view;
            float[] fArr = qSContainerImpl.mFancyClippingRadii;
            boolean z3 = false;
            float f = i5;
            boolean z4 = true;
            if (fArr[0] != f) {
                fArr[0] = f;
                fArr[1] = f;
                fArr[2] = f;
                fArr[3] = f;
                z3 = true;
            }
            if (qSContainerImpl.mFancyClippingLeftInset != i) {
                qSContainerImpl.mFancyClippingLeftInset = i;
                z3 = true;
            }
            if (qSContainerImpl.mFancyClippingTop != i2) {
                qSContainerImpl.mFancyClippingTop = i2;
                z3 = true;
            }
            if (qSContainerImpl.mFancyClippingRightInset != i3) {
                qSContainerImpl.mFancyClippingRightInset = i3;
                z3 = true;
            }
            if (qSContainerImpl.mFancyClippingBottom != i4) {
                qSContainerImpl.mFancyClippingBottom = i4;
                z3 = true;
            }
            if (qSContainerImpl.mClippingEnabled != z) {
                qSContainerImpl.mClippingEnabled = z;
                z3 = true;
            }
            if (qSContainerImpl.mIsFullWidth != z2) {
                qSContainerImpl.mIsFullWidth = z2;
            } else {
                z4 = z3;
            }
            if (z4) {
                qSContainerImpl.updateClippingPath();
            }
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHeaderListening(boolean z) {
        QuickStatusBarHeaderController quickStatusBarHeaderController = this.mQSContainerImplController.mQuickStatusBarHeaderController;
        QuickQSPanelController quickQSPanelController = quickStatusBarHeaderController.mQuickQSPanelController;
        if (z == quickStatusBarHeaderController.mListening) {
            return;
        }
        quickStatusBarHeaderController.mListening = z;
        quickQSPanelController.setListening(z);
        if (quickQSPanelController.switchTileLayout(false)) {
            ((QuickStatusBarHeader) quickStatusBarHeaderController.mView).updateResources();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHeightOverride(int i) {
        QSContainerImpl qSContainerImpl = this.mContainer;
        qSContainerImpl.mHeightOverride = i;
        qSContainerImpl.updateExpansion();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setInSplitShade(boolean z) {
        this.mInSplitShade = z;
        updateShowCollapsedOnKeyguard();
        updateQsState();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setIsNotificationPanelFullWidth(boolean z) {
        this.mIsSmallScreen = z;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setListening(boolean z) {
        this.mListening = z;
        QSContainerImplController qSContainerImplController = this.mQSContainerImplController;
        boolean z2 = z && this.mQsVisible;
        QuickStatusBarHeaderController quickStatusBarHeaderController = qSContainerImplController.mQuickStatusBarHeaderController;
        QuickQSPanelController quickQSPanelController = quickStatusBarHeaderController.mQuickQSPanelController;
        if (z2 != quickStatusBarHeaderController.mListening) {
            quickStatusBarHeaderController.mListening = z2;
            quickQSPanelController.setListening(z2);
            if (quickQSPanelController.switchTileLayout(false)) {
                ((QuickStatusBarHeader) quickStatusBarHeaderController.mView).updateResources();
            }
        }
        this.mListeningAndVisibilityLifecycleOwner.updateState();
        updateQsPanelControllerListening();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setOverScrollAmount(int i) {
        this.mOverScrolling = i != 0;
        View view = this.mRootView;
        if (view != null) {
            view.setTranslationY(i);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setOverscrolling(boolean z) {
        this.mStackScrollerOverscrolling = z;
        updateQsState();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setPanelView(QS.HeightListener heightListener) {
        this.mPanelView = heightListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011f  */
    @Override // com.android.systemui.plugins.qs.QS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setQsExpansion(float r21, float r22, float r23, float r24) {
        /*
            Method dump skipped, instruction units count: 759
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.QSImpl.setQsExpansion(float, float, float, float):void");
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQsVisible(boolean z) {
        this.mQsVisible = z;
        setListening(this.mListening);
        this.mListeningAndVisibilityLifecycleOwner.updateState();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setScrollListener(QS.ScrollListener scrollListener) {
        this.mScrollListener = scrollListener;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setShouldUpdateSquishinessOnMedia(boolean z) {
        this.mShouldUpdateMediaSquishiness = z;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setTransitionToFullShadeProgress(boolean z, float f, float f2) {
        if (z != this.mTransitioningToFullShade) {
            this.mTransitioningToFullShade = z;
            updateShowCollapsedOnKeyguard();
        }
        this.mLockscreenToShadeProgress = f;
        float f3 = this.mLastQSExpansion;
        float f4 = this.mLastPanelFraction;
        float f5 = this.mLastHeaderTranslation;
        if (!z) {
            f2 = this.mSquishinessFraction;
        }
        setQsExpansion(f3, f4, f5, f2);
    }

    public void updateQsBounds() {
        if (this.mLastQSExpansion == 1.0f) {
            int dimensionPixelSize = this.mRootView.getContext().getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.qs_tiles_page_horizontal_margin) * 2;
            this.mQsBounds.set(-dimensionPixelSize, 0, this.mQSPanelScrollView.getWidth() + dimensionPixelSize, this.mQSPanelScrollView.getHeight());
        }
        this.mQSPanelScrollView.setClipBounds(this.mQsBounds);
        NonInterceptingScrollView nonInterceptingScrollView = this.mQSPanelScrollView;
        int[] iArr = this.mLocationTemp;
        nonInterceptingScrollView.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.mQsMediaHost.currentClipping.set(i, i2, this.mRootView.getMeasuredWidth() + i, (this.mQSPanelScrollView.getMeasuredHeight() + i2) - ((QSPanel) this.mQSPanelController.mView).getPaddingBottom());
    }

    public final void updateQsPanelControllerListening() {
        QSPanelController qSPanelController = this.mQSPanelController;
        boolean z = this.mListening && this.mQsVisible;
        boolean z2 = this.mQsExpanded;
        qSPanelController.getClass();
        qSPanelController.setListening(z && z2);
        if (z != qSPanelController.mListening) {
            qSPanelController.mListening = z;
            if (z) {
                BrightnessController brightnessController = qSPanelController.mBrightnessController;
                Handler handler = brightnessController.mBackgroundHandler;
                BrightnessController.AnonymousClass2 anonymousClass2 = brightnessController.mStartListeningRunnable;
                handler.removeCallbacks(anonymousClass2);
                handler.post(anonymousClass2);
                return;
            }
            BrightnessController brightnessController2 = qSPanelController.mBrightnessController;
            Handler handler2 = brightnessController2.mBackgroundHandler;
            BrightnessController.AnonymousClass2 anonymousClass22 = brightnessController2.mStopListeningRunnable;
            handler2.removeCallbacks(anonymousClass22);
            handler2.post(anonymousClass22);
            brightnessController2.mControlValueInitialized = false;
        }
    }

    public final void updateQsState() {
        boolean z = this.mQsExpanded;
        boolean z2 = true;
        boolean z3 = z || this.mStackScrollerOverscrolling || this.mHeaderAnimating;
        this.mQSPanelController.setExpanded(z);
        boolean zIsKeyguardState = isKeyguardState();
        this.mHeader.setVisibility((this.mQsExpanded || !zIsKeyguardState || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) ? 0 : 4);
        QuickStatusBarHeader quickStatusBarHeader = this.mHeader;
        boolean z4 = !(!zIsKeyguardState || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) || (this.mQsExpanded && !this.mStackScrollerOverscrolling);
        QuickQSPanelController quickQSPanelController = this.mQuickQSPanelController;
        if (quickStatusBarHeader.mExpanded != z4) {
            quickStatusBarHeader.mExpanded = z4;
            quickQSPanelController.setExpanded(z4);
        }
        boolean z5 = !this.mQsDisabled && z3;
        boolean z6 = z5 && (this.mQsExpanded || !zIsKeyguardState || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard);
        ((QSFooterViewController) this.mFooter).setVisibility(z6 ? 0 : 4);
        ComposeView composeView = this.mFooterActionsView;
        if (composeView != null) {
            composeView.setVisibility(z6 ? 0 : 4);
        }
        QSFooter qSFooter = this.mFooter;
        if ((!zIsKeyguardState || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) && (!this.mQsExpanded || this.mStackScrollerOverscrolling)) {
            z2 = false;
        }
        QSFooterView qSFooterView = (QSFooterView) ((QSFooterViewController) qSFooter).mView;
        if (qSFooterView.mExpanded != z2) {
            qSFooterView.mExpanded = z2;
            QSFooterView$$ExternalSyntheticLambda0 qSFooterView$$ExternalSyntheticLambda0 = new QSFooterView$$ExternalSyntheticLambda0();
            qSFooterView$$ExternalSyntheticLambda0.f$0 = qSFooterView;
            VarHandle.storeStoreFence();
            qSFooterView.post(qSFooterView$$ExternalSyntheticLambda0);
        }
        ((QSPanel) this.mQSPanelController.mView).setVisibility(z5 ? 0 : 4);
    }

    public final void updateShowCollapsedOnKeyguard() {
        boolean z = this.mBypassController.getBypassEnabled() || (this.mTransitioningToFullShade && !this.mInSplitShade);
        if (z != this.mShowCollapsedOnKeyguard) {
            this.mShowCollapsedOnKeyguard = z;
            updateQsState();
            QSAnimator qSAnimator = this.mQSAnimator;
            if (qSAnimator != null) {
                qSAnimator.mShowCollapsedOnKeyguard = z;
                qSAnimator.updateQQSVisibility();
                qSAnimator.setPosition(qSAnimator.mLastPosition);
            }
            if (z || !isKeyguardState()) {
                return;
            }
            setQsExpansion(this.mLastQSExpansion, this.mLastPanelFraction, 0.0f, this.mSquishinessFraction);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHasNotifications(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHeaderClickable(boolean z) {
    }
}
