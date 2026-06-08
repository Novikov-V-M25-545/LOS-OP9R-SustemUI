package com.android.systemui.media.controls.ui.controller;

import android.content.Context;
import android.util.IndentingPrintWriter;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.Dumpable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.controls.ui.view.MediaHost$$ExternalSyntheticLambda0;
import com.android.systemui.media.remedia.ui.viewmodel.MediaFalsingSystemImpl;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.MediaContainerView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$$ExternalSyntheticLambda11;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.animation.UniqueObjectHostView;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardMediaController implements Dumpable {
    public final KeyguardBypassController bypassController;
    public final Context context;
    public final MediaFalsingSystemImpl falsingSystem;
    public int lastUsedStatusBarState = -1;
    public final KeyguardMediaControllerLogger logger;
    public final MediaCarouselInteractor mediaCarouselInteractor;
    public final MediaHost mediaHost;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 mediaViewModelFactory;
    public MediaContainerView singlePaneContainer;
    public ViewGroup splitShadeContainer;
    public final SplitShadeStateControllerImpl splitShadeStateController;
    public final StatusBarStateControllerImpl statusBarStateController;
    public boolean useSplitShade;
    public NotificationStackScrollLayoutController$$ExternalSyntheticLambda11 visibilityChangedListener;
    public boolean visible;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.KeyguardMediaController$attachSinglePaneContainer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((KeyguardMediaController) this.receiver).onMediaHostVisibilityChanged(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    public KeyguardMediaController(MediaHost mediaHost, CoroutineScope coroutineScope, KeyguardBypassController keyguardBypassController, StatusBarStateControllerImpl statusBarStateControllerImpl, Context context, ConfigurationController configurationController, SplitShadeStateControllerImpl splitShadeStateControllerImpl, KeyguardMediaControllerLogger keyguardMediaControllerLogger, DumpManager dumpManager, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 anonymousClass14, MediaCarouselInteractor mediaCarouselInteractor, MediaFalsingSystemImpl mediaFalsingSystemImpl) {
        this.mediaHost = mediaHost;
        this.bypassController = keyguardBypassController;
        this.statusBarStateController = statusBarStateControllerImpl;
        this.context = context;
        this.splitShadeStateController = splitShadeStateControllerImpl;
        this.logger = keyguardMediaControllerLogger;
        this.mediaViewModelFactory = anonymousClass14;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.falsingSystem = mediaFalsingSystemImpl;
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new KeyguardMediaController$composeView$1$1(composeView, this, null), 3);
        dumpManager.registerDumpable(this);
        mediaHost.setExpansion(1.0f);
        mediaHost.setShowsOnlyActiveMedia(true);
        MediaHost.MediaHostStateHolder mediaHostStateHolder = mediaHost.state;
        if (!mediaHostStateHolder.falsingProtectionNeeded) {
            mediaHostStateHolder.falsingProtectionNeeded = true;
            MediaHost$$ExternalSyntheticLambda0 mediaHost$$ExternalSyntheticLambda0 = mediaHostStateHolder.changedListener;
            if (mediaHost$$ExternalSyntheticLambda0 != null) {
                mediaHost$$ExternalSyntheticLambda0.invoke();
            }
        }
        mediaHost.init(2);
        KeyguardMediaController$setUpListenersAndCallbacks$2 keyguardMediaController$setUpListenersAndCallbacks$2 = new KeyguardMediaController$setUpListenersAndCallbacks$2();
        keyguardMediaController$setUpListenersAndCallbacks$2.this$0 = this;
        VarHandle.storeStoreFence();
        statusBarStateControllerImpl.addCallback((StatusBarStateController.StateListener) keyguardMediaController$setUpListenersAndCallbacks$2);
        KeyguardMediaController$setUpListenersAndCallbacks$3 keyguardMediaController$setUpListenersAndCallbacks$3 = new KeyguardMediaController$setUpListenersAndCallbacks$3();
        keyguardMediaController$setUpListenersAndCallbacks$3.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(keyguardMediaController$setUpListenersAndCallbacks$3);
        boolean zShouldUseSplitNotificationShade = splitShadeStateControllerImpl.shouldUseSplitNotificationShade(context.getResources());
        if (this.useSplitShade == zShouldUseSplitNotificationShade) {
            return;
        }
        this.useSplitShade = zShouldUseSplitNotificationShade;
        reattachHostView();
        refreshMediaPosition("useSplitShade changed");
    }

    public final void attachSinglePaneContainer(MediaContainerView mediaContainerView) {
        KeyguardMediaController keyguardMediaController;
        boolean z = this.singlePaneContainer == null;
        this.singlePaneContainer = mediaContainerView;
        MediaHost mediaHost = this.mediaHost;
        if (z) {
            keyguardMediaController = this;
            mediaHost.visibleChangedListeners.add(new AnonymousClass1(1, keyguardMediaController, KeyguardMediaController.class, "onMediaHostVisibilityChanged", "onMediaHostVisibilityChanged(Z)V", 0));
        } else {
            keyguardMediaController = this;
        }
        keyguardMediaController.reattachHostView();
        keyguardMediaController.onMediaHostVisibilityChanged(mediaHost.state.visible);
        MediaContainerView mediaContainerView2 = keyguardMediaController.singlePaneContainer;
        if (mediaContainerView2 != null) {
            mediaContainerView2.setImportantForAccessibility(2);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("KeyguardMediaController");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "Self", this);
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "visible", Boolean.valueOf(this.visible));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "useSplitShade", Boolean.valueOf(this.useSplitShade));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "bypassController.bypassEnabled", Boolean.valueOf(this.bypassController.getBypassEnabled()));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "singlePaneContainer", this.singlePaneContainer);
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "splitShadeContainer", this.splitShadeContainer);
            int i = this.lastUsedStatusBarState;
            if (i != -1) {
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "lastUsedStatusBarState", StatusBarState.toString(i));
            }
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "statusBarStateController.state", StatusBarState.toString(this.statusBarStateController.mState));
            indentingPrintWriterAsIndenting.decreaseIndent();
        } catch (Throwable th) {
            indentingPrintWriterAsIndenting.decreaseIndent();
            throw th;
        }
    }

    public final void onMediaHostVisibilityChanged(boolean z) {
        refreshMediaPosition("onMediaHostVisibilityChanged");
        if (!z || this.useSplitShade) {
            return;
        }
        UniqueObjectHostView uniqueObjectHostView = this.mediaHost.hostView;
        if (uniqueObjectHostView == null) {
            uniqueObjectHostView = null;
        }
        ViewGroup.LayoutParams layoutParams = uniqueObjectHostView.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -1;
    }

    public final void reattachHostView() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.useSplitShade) {
            viewGroup2 = this.splitShadeContainer;
            viewGroup = this.singlePaneContainer;
        } else {
            viewGroup = this.splitShadeContainer;
            viewGroup2 = this.singlePaneContainer;
        }
        if (viewGroup != null && viewGroup.getChildCount() == 1) {
            viewGroup.removeAllViews();
        }
        if (viewGroup2 == null || viewGroup2.getChildCount() != 0) {
            return;
        }
        MediaHost mediaHost = this.mediaHost;
        UniqueObjectHostView uniqueObjectHostView = mediaHost.hostView;
        if (uniqueObjectHostView == null) {
            uniqueObjectHostView = null;
        }
        ViewParent parent = uniqueObjectHostView.getParent();
        if (parent != null) {
            ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup3 != null) {
                UniqueObjectHostView uniqueObjectHostView2 = mediaHost.hostView;
                if (uniqueObjectHostView2 == null) {
                    uniqueObjectHostView2 = null;
                }
                viewGroup3.removeView(uniqueObjectHostView2);
            }
        }
        UniqueObjectHostView uniqueObjectHostView3 = mediaHost.hostView;
        viewGroup2.addView(uniqueObjectHostView3 != null ? uniqueObjectHostView3 : null);
    }

    public final void refreshMediaPosition(String str) {
        int i = this.statusBarStateController.mState;
        boolean z = i == 1;
        boolean z2 = this.mediaHost.state.visible;
        boolean bypassEnabled = this.bypassController.getBypassEnabled();
        int i2 = !bypassEnabled ? 1 : 0;
        boolean z3 = this.useSplitShade;
        boolean z4 = !z3 ? true : !r0.mIsDozing;
        boolean z5 = z2 && !bypassEnabled && z && z4;
        this.visible = z5;
        KeyguardMediaControllerLogger keyguardMediaControllerLogger = this.logger;
        LogBuffer logBuffer = keyguardMediaControllerLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardMediaControllerLog", LogLevel.DEBUG, new KeyguardMediaControllerLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z5;
        logMessageImpl.bool2 = z3;
        logMessageImpl.int1 = i;
        logMessageImpl.bool3 = z;
        logMessageImpl.bool4 = z2;
        logMessageImpl.int2 = i2;
        logMessageImpl.str2 = String.valueOf(z4);
        logBuffer.commit(logMessageObtain);
        ViewGroup viewGroup = this.useSplitShade ? this.splitShadeContainer : this.singlePaneContainer;
        keyguardMediaControllerLogger.logActiveMediaContainer(viewGroup, "before refreshMediaPosition");
        if (!this.visible) {
            setVisibility(8, this.splitShadeContainer);
            setVisibility(8, this.singlePaneContainer);
        } else if (this.useSplitShade) {
            setVisibility(0, this.splitShadeContainer);
            setVisibility(8, this.singlePaneContainer);
        } else {
            setVisibility(0, this.singlePaneContainer);
            setVisibility(8, this.splitShadeContainer);
        }
        keyguardMediaControllerLogger.logActiveMediaContainer(viewGroup, "after refreshMediaPosition");
        this.lastUsedStatusBarState = i;
    }

    public final void setVisibility(int i, ViewGroup viewGroup) {
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda11 notificationStackScrollLayoutController$$ExternalSyntheticLambda11;
        if (viewGroup == null) {
            return;
        }
        boolean z = i == 0;
        if (!(viewGroup instanceof MediaContainerView)) {
            viewGroup.setVisibility(i);
            return;
        }
        MediaContainerView mediaContainerView = (MediaContainerView) viewGroup;
        int visibility = mediaContainerView.getVisibility();
        ExpandableViewState expandableViewState = mediaContainerView.mViewState;
        if (expandableViewState instanceof MediaContainerView.MediaContainerViewState) {
            ((MediaContainerView.MediaContainerViewState) expandableViewState).shouldBeVisible = z;
        }
        mediaContainerView.setVisibility(z ? 0 : 8);
        if (visibility == i || (notificationStackScrollLayoutController$$ExternalSyntheticLambda11 = this.visibilityChangedListener) == null) {
            return;
        }
        notificationStackScrollLayoutController$$ExternalSyntheticLambda11.invoke(Boolean.valueOf(z));
    }

    public static /* synthetic */ void getUseSplitShade$annotations() {
    }
}
