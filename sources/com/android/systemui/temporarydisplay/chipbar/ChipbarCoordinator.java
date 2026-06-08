package com.android.systemui.temporarydisplay.chipbar;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.animation.ViewHierarchyAnimator;
import com.android.systemui.animation.ViewHierarchyAnimator$Companion$createListener$1;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.shared.model.TintedIcon;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.common.ui.binder.TextViewBinder;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.VibratorHelper$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;
import com.android.systemui.temporarydisplay.TemporaryViewInfo;
import com.android.systemui.temporarydisplay.TemporaryViewLogger$$ExternalSyntheticLambda0;
import com.android.systemui.temporarydisplay.TemporaryViewUiEventLogger;
import com.android.systemui.temporarydisplay.chipbar.ChipbarEndItem;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.view.ViewUtil;
import com.android.systemui.util.view.ViewUtilKt;
import com.android.systemui.util.wakelock.WakeLock;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChipbarCoordinator extends TemporaryViewDisplayController {
    public static final VibrationAttributes VIBRATION_ATTRIBUTES = VibrationAttributes.createForUsage(50);
    public final ChipbarAnimator chipbarAnimator;
    public final FalsingCollector falsingCollector;
    public final FalsingManager falsingManager;
    public LoadingDetails loadingDetails;
    public final SwipeChipbarAwayGestureHandler swipeChipbarAwayGestureHandler;
    public final VibratorHelper vibratorHelper;
    public final ViewUtil viewUtil;
    public final WindowManager.LayoutParams windowLayoutParams;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LoadingDetails {
        public ObjectAnimator animator;
        public View loadingView;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoadingDetails)) {
                return false;
            }
            LoadingDetails loadingDetails = (LoadingDetails) obj;
            return Intrinsics.areEqual(this.loadingView, loadingDetails.loadingView) && Intrinsics.areEqual(this.animator, loadingDetails.animator);
        }

        public final int hashCode() {
            return this.animator.hashCode() + (this.loadingView.hashCode() * 31);
        }

        public final String toString() {
            return "LoadingDetails(loadingView=" + this.loadingView + ", animator=" + this.animator + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator$updateView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Gefingerpoken {
        public /* synthetic */ ChipbarCoordinator this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            this.this$0.falsingCollector.onTouchEvent(motionEvent);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator$updateView$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(1000L));
        }
    }

    public ChipbarCoordinator(Context context, ChipbarLogger chipbarLogger, WindowManager windowManager, DelayableExecutor delayableExecutor, AccessibilityManager accessibilityManager, ConfigurationController configurationController, DumpManager dumpManager, PowerManager powerManager, ChipbarAnimator chipbarAnimator, FalsingManager falsingManager, FalsingCollector falsingCollector, SwipeChipbarAwayGestureHandler swipeChipbarAwayGestureHandler, ViewUtil viewUtil, VibratorHelper vibratorHelper, WakeLock.Builder builder, SystemClock systemClock, TemporaryViewUiEventLogger temporaryViewUiEventLogger) {
        super(context, chipbarLogger, windowManager, delayableExecutor, accessibilityManager, configurationController, dumpManager, powerManager, R.layout.chipbar, builder, systemClock, temporaryViewUiEventLogger);
        this.chipbarAnimator = chipbarAnimator;
        this.falsingManager = falsingManager;
        this.falsingCollector = falsingCollector;
        this.swipeChipbarAwayGestureHandler = swipeChipbarAwayGestureHandler;
        this.viewUtil = viewUtil;
        this.vibratorHelper = vibratorHelper;
        WindowManager.LayoutParams layoutParams = this.commonWindowLayoutParams;
        layoutParams.gravity = 49;
        this.windowLayoutParams = layoutParams;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final void animateViewIn$frameworks__base__packages__SystemUI__android_common__SystemUI_core(ViewGroup viewGroup) {
        ChipbarCoordinator$animateViewIn$onAnimationEnd$1 chipbarCoordinator$animateViewIn$onAnimationEnd$1 = new ChipbarCoordinator$animateViewIn$onAnimationEnd$1(0);
        chipbarCoordinator$animateViewIn$onAnimationEnd$1.$view = viewGroup;
        chipbarCoordinator$animateViewIn$onAnimationEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner);
        this.chipbarAnimator.getClass();
        ViewHierarchyAnimator.Companion companion = ViewHierarchyAnimator.Companion;
        ViewHierarchyAnimator.Hotspot hotspot = ViewHierarchyAnimator.Hotspot.TOP;
        Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
        Interpolator interpolator2 = ViewHierarchyAnimator.DEFAULT_FADE_IN_INTERPOLATOR;
        if (ViewHierarchyAnimator.Companion.occupiesSpace(viewGroup2.getVisibility(), viewGroup2.getLeft(), viewGroup2.getTop(), viewGroup2.getRight(), viewGroup2.getBottom())) {
            ChipbarLogger chipbarLogger = (ChipbarLogger) this.logger;
            LogBuffer logBuffer = chipbarLogger.buffer;
            logBuffer.commit(logBuffer.obtain(chipbarLogger.tag, LogLevel.WARNING, new TemporaryViewLogger$$ExternalSyntheticLambda0(0), null));
            ChipbarAnimator.forceDisplayView((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner));
            chipbarCoordinator$animateViewIn$onAnimationEnd$1.run();
            return;
        }
        ViewHierarchyAnimator$Companion$createListener$1 viewHierarchyAnimator$Companion$createListener$1 = new ViewHierarchyAnimator$Companion$createListener$1();
        viewHierarchyAnimator$Companion$createListener$1.$origin = hotspot;
        viewHierarchyAnimator$Companion$createListener$1.$ignorePreviousValues = false;
        viewHierarchyAnimator$Companion$createListener$1.$interpolator = interpolator;
        viewHierarchyAnimator$Companion$createListener$1.$duration = 500L;
        viewHierarchyAnimator$Companion$createListener$1.$onAnimationEnd = chipbarCoordinator$animateViewIn$onAnimationEnd$1;
        VarHandle.storeStoreFence();
        ViewHierarchyAnimator.Companion.addListener$default(viewGroup2, viewHierarchyAnimator$Companion$createListener$1, true);
        long j = 500 / ((long) 6);
        ViewHierarchyAnimator.Companion.createAndStartFadeInAnimator(viewGroup2, j, 0L, interpolator2);
        long j2 = 500 / ((long) 3);
        int childCount = viewGroup2.getChildCount();
        for (int i = 0; i < childCount; i++) {
            long j3 = j;
            View childAt = viewGroup2.getChildAt(i);
            childAt.getClass();
            Interpolator interpolator3 = interpolator2;
            ViewHierarchyAnimator.Companion.createAndStartFadeInAnimator(childAt, j2, j3, interpolator3);
            j = j3;
            interpolator2 = interpolator3;
        }
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final void animateViewOut$frameworks__base__packages__SystemUI__android_common__SystemUI_core(ViewGroup viewGroup, String str, TemporaryViewDisplayController.AnonymousClass1 anonymousClass1) {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner);
        viewGroup2.setAccessibilityLiveRegion(0);
        ChipbarCoordinator$animateViewIn$onAnimationEnd$1 chipbarCoordinator$animateViewIn$onAnimationEnd$1 = new ChipbarCoordinator$animateViewIn$onAnimationEnd$1(1);
        chipbarCoordinator$animateViewIn$onAnimationEnd$1.this$0 = this;
        chipbarCoordinator$animateViewIn$onAnimationEnd$1.$view = anonymousClass1;
        VarHandle.storeStoreFence();
        this.chipbarAnimator.getClass();
        ViewHierarchyAnimator.Companion companion = ViewHierarchyAnimator.Companion;
        ViewHierarchyAnimator.Hotspot hotspot = ViewHierarchyAnimator.Hotspot.TOP;
        if (!ViewHierarchyAnimator.Companion.animateRemoval(viewGroup2, Interpolators.EMPHASIZED_ACCELERATE, chipbarCoordinator$animateViewIn$onAnimationEnd$1)) {
            ChipbarLogger chipbarLogger = (ChipbarLogger) this.logger;
            LogBuffer logBuffer = chipbarLogger.buffer;
            logBuffer.commit(logBuffer.obtain(chipbarLogger.tag, LogLevel.WARNING, new TemporaryViewLogger$$ExternalSyntheticLambda0(4), null));
            chipbarCoordinator$animateViewIn$onAnimationEnd$1.run();
        }
        updateGestureListening$1();
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final void getTouchableRegion(Rect rect, View view) {
        this.viewUtil.getClass();
        ViewUtilKt.viewBoundsOnScreen(rect, view);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final WindowManager.LayoutParams getWindowLayoutParams$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        return this.windowLayoutParams;
    }

    public final void updateGestureListening$1() {
        TemporaryViewDisplayController.DisplayInfo displayInfo = (TemporaryViewDisplayController.DisplayInfo) CollectionsKt.getOrNull(0, this.activeViews);
        SwipeChipbarAwayGestureHandler swipeChipbarAwayGestureHandler = this.swipeChipbarAwayGestureHandler;
        if (displayInfo == null || !((ChipbarInfo) displayInfo.info).allowSwipeToDismiss) {
            swipeChipbarAwayGestureHandler.viewFetcher = SwipeChipbarAwayGestureHandler$viewFetcher$1.INSTANCE$1;
            swipeChipbarAwayGestureHandler.removeOnGestureDetectedCallback("ChipbarCoordinator");
            return;
        }
        ChipbarCoordinator$$ExternalSyntheticLambda0 chipbarCoordinator$$ExternalSyntheticLambda0 = new ChipbarCoordinator$$ExternalSyntheticLambda0();
        chipbarCoordinator$$ExternalSyntheticLambda0.f$0 = displayInfo;
        VarHandle.storeStoreFence();
        swipeChipbarAwayGestureHandler.viewFetcher = chipbarCoordinator$$ExternalSyntheticLambda0;
        ChipbarCoordinator$$ExternalSyntheticLambda1 chipbarCoordinator$$ExternalSyntheticLambda1 = new ChipbarCoordinator$$ExternalSyntheticLambda1();
        chipbarCoordinator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        swipeChipbarAwayGestureHandler.addOnGestureDetectedCallback("ChipbarCoordinator", chipbarCoordinator$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final void updateView(TemporaryViewInfo temporaryViewInfo, ViewGroup viewGroup) {
        String strM;
        String strM2;
        String string;
        ChipbarInfo chipbarInfo = (ChipbarInfo) temporaryViewInfo;
        updateGestureListening$1();
        ChipbarLogger chipbarLogger = (ChipbarLogger) this.logger;
        String str = chipbarInfo.windowTitle;
        TintedIcon tintedIcon = chipbarInfo.startIcon;
        Icon icon = tintedIcon.icon;
        Text text = chipbarInfo.text;
        String strLoadText = Text.Companion.loadText(text, this.context);
        ChipbarEndItem chipbarEndItem = chipbarInfo.endItem;
        if (chipbarEndItem == null) {
            strM = "null";
        } else if (chipbarEndItem instanceof ChipbarEndItem.Loading) {
            strM = "loading";
        } else if (chipbarEndItem instanceof ChipbarEndItem.Error) {
            strM = "error";
        } else {
            if (!(chipbarEndItem instanceof ChipbarEndItem.Button)) {
                throw new NoWhenBranchMatchedException();
            }
            strM = ContentInViewNode$Request$$ExternalSyntheticOutline0.m("button(", Text.Companion.loadText(((ChipbarEndItem.Button) chipbarEndItem).text, this.context), ")");
        }
        LogBuffer logBuffer = chipbarLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(chipbarLogger.tag, LogLevel.DEBUG, new ChipbarLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = strLoadText;
        logMessageImpl.str3 = strM;
        logBuffer.commit(logMessageObtain);
        viewGroup.setTag(R.id.tag_chipbar_info, chipbarInfo);
        ChipbarRootView chipbarRootView = (ChipbarRootView) viewGroup.requireViewById(R.id.chipbar_root_view);
        if (chipbarRootView == null) {
            chipbarRootView = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        chipbarRootView.touchHandler = anonymousClass1;
        CachingIconView cachingIconViewRequireViewById = viewGroup.requireViewById(R.id.start_icon);
        IconViewBinder.bind(icon, cachingIconViewRequireViewById);
        Integer num = tintedIcon.tint;
        cachingIconViewRequireViewById.setImageTintList(num != null ? cachingIconViewRequireViewById.getContext().getColorStateList(num.intValue()) : null);
        TextView textView = (TextView) viewGroup.requireViewById(R.id.text);
        TextViewBinder.bind(textView, text);
        textView.requestLayout();
        boolean zAreEqual = Intrinsics.areEqual(chipbarEndItem, ChipbarEndItem.Loading.INSTANCE);
        ImageView imageView = (ImageView) viewGroup.requireViewById(R.id.loading);
        imageView.setVisibility(zAreEqual ? 0 : 8);
        if (zAreEqual) {
            LoadingDetails loadingDetails = this.loadingDetails;
            if (loadingDetails == null || !loadingDetails.loadingView.equals(imageView)) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
                objectAnimatorOfFloat.setDuration(1000L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
                LoadingDetails loadingDetails2 = new LoadingDetails();
                loadingDetails2.loadingView = imageView;
                loadingDetails2.animator = objectAnimatorOfFloat;
                VarHandle.storeStoreFence();
                objectAnimatorOfFloat.start();
                LoadingDetails loadingDetails3 = this.loadingDetails;
                if (loadingDetails3 != null) {
                    loadingDetails3.animator.cancel();
                }
                this.loadingDetails = loadingDetails2;
            }
        } else {
            LoadingDetails loadingDetails4 = this.loadingDetails;
            if (loadingDetails4 != null) {
                loadingDetails4.animator.cancel();
            }
            this.loadingDetails = null;
        }
        viewGroup.requireViewById(R.id.error).setVisibility(Intrinsics.areEqual(chipbarEndItem, ChipbarEndItem.Error.INSTANCE) ? 0 : 8);
        TextView textView2 = (TextView) viewGroup.requireViewById(R.id.end_button);
        boolean z = chipbarEndItem instanceof ChipbarEndItem.Button;
        if (z) {
            TextViewBinder.bind(textView2, ((ChipbarEndItem.Button) chipbarEndItem).text);
            ChipbarCoordinator$updateView$onClickListener$1 chipbarCoordinator$updateView$onClickListener$1 = new ChipbarCoordinator$updateView$onClickListener$1();
            chipbarCoordinator$updateView$onClickListener$1.this$0 = this;
            chipbarCoordinator$updateView$onClickListener$1.$newInfo = chipbarInfo;
            VarHandle.storeStoreFence();
            textView2.setOnClickListener(chipbarCoordinator$updateView$onClickListener$1);
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner);
        viewGroup2.setPaddingRelative(viewGroup2.getPaddingStart(), viewGroup2.getPaddingTop(), viewGroup2.getContext().getResources().getDimensionPixelSize(z ? R.dimen.chipbar_outer_padding_half : R.dimen.chipbar_outer_padding), viewGroup2.getPaddingBottom());
        ContentDescription contentDescription = icon.getContentDescription();
        if (contentDescription != null) {
            Context context = this.context;
            if (contentDescription instanceof ContentDescription.Loaded) {
                string = ((ContentDescription.Loaded) contentDescription).description;
            } else {
                if (!(contentDescription instanceof ContentDescription.Resource)) {
                    throw new NoWhenBranchMatchedException();
                }
                string = context.getString(((ContentDescription.Resource) contentDescription).res);
            }
            strM2 = TextUndoManager$$ExternalSyntheticOutline0.m(string, " ");
        } else {
            strM2 = "";
        }
        String strM3 = chipbarEndItem instanceof ChipbarEndItem.Loading ? ContentInViewNode$Request$$ExternalSyntheticOutline0.m(". ", this.context.getResources().getString(R.string.media_transfer_loading), ".") : "";
        ViewGroup viewGroup3 = (ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner);
        viewGroup3.setContentDescription(strM2 + Text.Companion.loadText(text, this.context) + strM3);
        viewGroup3.setAccessibilityLiveRegion(2);
        viewGroup3.setAccessibilityDelegate(new AnonymousClass2());
        if (chipbarEndItem instanceof ChipbarEndItem.Button) {
            ((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner)).requestAccessibilityFocus();
        } else {
            ((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner)).clearAccessibilityFocus();
        }
        VibrationEffect vibrationEffect = chipbarInfo.vibrationEffect;
        if (vibrationEffect != null) {
            int iMyUid = Process.myUid();
            String packageName = this.context.getApplicationContext().getPackageName();
            String str2 = chipbarInfo.windowTitle;
            VibrationAttributes vibrationAttributes = VIBRATION_ATTRIBUTES;
            VibratorHelper vibratorHelper = this.vibratorHelper;
            if (vibratorHelper.hasVibrator()) {
                Executor executor = vibratorHelper.mExecutor;
                VibratorHelper$$ExternalSyntheticLambda4 vibratorHelper$$ExternalSyntheticLambda4 = new VibratorHelper$$ExternalSyntheticLambda4();
                vibratorHelper$$ExternalSyntheticLambda4.f$0 = vibratorHelper;
                vibratorHelper$$ExternalSyntheticLambda4.f$1 = iMyUid;
                vibratorHelper$$ExternalSyntheticLambda4.f$2 = packageName;
                vibratorHelper$$ExternalSyntheticLambda4.f$3 = vibrationEffect;
                vibratorHelper$$ExternalSyntheticLambda4.f$4 = str2;
                vibratorHelper$$ExternalSyntheticLambda4.f$5 = vibrationAttributes;
                VarHandle.storeStoreFence();
                executor.execute(vibratorHelper$$ExternalSyntheticLambda4);
            }
        }
    }

    public static /* synthetic */ void getLoadingDetails$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
