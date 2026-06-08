package com.android.systemui.media.taptotransfer.receiver;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.TintedIcon;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.taptotransfer.common.IconInfo;
import com.android.systemui.media.taptotransfer.common.MediaTttIcon;
import com.android.systemui.media.taptotransfer.common.MediaTttUtils$Companion;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.surfaceeffects.ripple.RippleShader;
import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;
import com.android.systemui.temporarydisplay.TemporaryViewInfo;
import com.android.systemui.temporarydisplay.TemporaryViewUiEventLogger;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.view.ViewUtil;
import com.android.systemui.util.view.ViewUtilKt;
import com.android.systemui.util.wakelock.WakeLock;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttChipControllerReceiver extends TemporaryViewDisplayController {
    public static final long ICON_ALPHA_ANIM_DURATION = MathKt.roundToLong((5 * 1000.0f) / 60.0f);
    public final ValueAnimator bounceAnimator;
    public final CommandQueue commandQueue;
    public final MediaTttChipControllerReceiver$commandQueueCallbacks$1 commandQueueCallbacks;
    public final MediaTttChipControllerReceiver$displayListener$1 displayListener;
    public final Map instanceMap;
    public final DelayableExecutor mainExecutor;
    public final Handler mainHandler;
    public final MediaTttReceiverRippleController rippleController;
    public final TemporaryViewUiEventLogger temporaryViewUiEventLogger;
    public final MediaTttReceiverUiEventLogger uiEventLogger;
    public final ViewUtil viewUtil;
    public final WindowManager.LayoutParams windowLayoutParams;

    public MediaTttChipControllerReceiver(CommandQueue commandQueue, Context context, MediaTttReceiverLogger mediaTttReceiverLogger, WindowManager windowManager, DelayableExecutor delayableExecutor, AccessibilityManager accessibilityManager, ConfigurationController configurationController, DumpManager dumpManager, PowerManager powerManager, Handler handler, MediaTttReceiverUiEventLogger mediaTttReceiverUiEventLogger, ViewUtil viewUtil, WakeLock.Builder builder, SystemClock systemClock, MediaTttReceiverRippleController mediaTttReceiverRippleController, TemporaryViewUiEventLogger temporaryViewUiEventLogger) {
        super(context, mediaTttReceiverLogger, windowManager, delayableExecutor, accessibilityManager, configurationController, dumpManager, powerManager, R.layout.media_ttt_chip_receiver, builder, systemClock, temporaryViewUiEventLogger);
        this.commandQueue = commandQueue;
        this.mainExecutor = delayableExecutor;
        this.mainHandler = handler;
        this.uiEventLogger = mediaTttReceiverUiEventLogger;
        this.viewUtil = viewUtil;
        this.rippleController = mediaTttReceiverRippleController;
        this.temporaryViewUiEventLogger = temporaryViewUiEventLogger;
        WindowManager.LayoutParams layoutParams = this.commonWindowLayoutParams;
        layoutParams.gravity = 81;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        this.windowLayoutParams = layoutParams;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setDuration(750L);
        this.bounceAnimator = valueAnimatorOfFloat;
        MediaTttChipControllerReceiver$commandQueueCallbacks$1 mediaTttChipControllerReceiver$commandQueueCallbacks$1 = new MediaTttChipControllerReceiver$commandQueueCallbacks$1();
        mediaTttChipControllerReceiver$commandQueueCallbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueueCallbacks = mediaTttChipControllerReceiver$commandQueueCallbacks$1;
        this.instanceMap = new LinkedHashMap();
        MediaTttChipControllerReceiver$displayListener$1 mediaTttChipControllerReceiver$displayListener$1 = new MediaTttChipControllerReceiver$displayListener$1();
        mediaTttChipControllerReceiver$displayListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayListener = mediaTttChipControllerReceiver$displayListener$1;
    }

    public static void animateViewTranslationAndFade$default(MediaTttChipControllerReceiver mediaTttChipControllerReceiver, ViewGroup viewGroup, float f, float f2, TimeInterpolator timeInterpolator, MediaTttChipControllerReceiver$animateViewIn$1 mediaTttChipControllerReceiver$animateViewIn$1, int i) {
        if ((i & 8) != 0) {
            timeInterpolator = null;
        }
        long j = (i & 16) != 0 ? 500L : 167L;
        long j2 = (i & 32) != 0 ? ICON_ALPHA_ANIM_DURATION : 167L;
        if ((i & 64) != 0) {
            mediaTttChipControllerReceiver$animateViewIn$1 = null;
        }
        ViewPropertyAnimator duration = viewGroup.animate().translationYBy(f).setInterpolator(timeInterpolator).setDuration(j);
        MediaTttChipControllerReceiver$animateViewTranslationAndFade$1 mediaTttChipControllerReceiver$animateViewTranslationAndFade$1 = new MediaTttChipControllerReceiver$animateViewTranslationAndFade$1();
        mediaTttChipControllerReceiver$animateViewTranslationAndFade$1.$onAnimationEnd = mediaTttChipControllerReceiver$animateViewIn$1;
        VarHandle.storeStoreFence();
        duration.withEndAction(mediaTttChipControllerReceiver$animateViewTranslationAndFade$1).start();
        viewGroup.animate().alpha(f2).setDuration(j2).start();
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final void animateViewIn$frameworks__base__packages__SystemUI__android_common__SystemUI_core(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.icon_container_view);
        ReceiverChipRippleView receiverChipRippleView = (ReceiverChipRippleView) viewGroup.requireViewById(R.id.icon_glow_ripple);
        ReceiverChipRippleView receiverChipRippleView2 = (ReceiverChipRippleView) viewGroup.requireViewById(R.id.ripple);
        MediaTttReceiverRippleController mediaTttReceiverRippleController = this.rippleController;
        float dimensionPixelSize = mediaTttReceiverRippleController.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_icon_size_receiver) * 2.0f;
        mediaTttReceiverRippleController.expandRipple(receiverChipRippleView2, false);
        mediaTttReceiverRippleController.expandRipple(receiverChipRippleView, true);
        viewGroup2.setTranslationY(mediaTttReceiverRippleController.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_icon_size_receiver));
        Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
        MediaTttChipControllerReceiver$animateViewIn$1 mediaTttChipControllerReceiver$animateViewIn$1 = new MediaTttChipControllerReceiver$animateViewIn$1();
        mediaTttChipControllerReceiver$animateViewIn$1.this$0 = this;
        mediaTttChipControllerReceiver$animateViewIn$1.$iconContainerView = viewGroup2;
        mediaTttChipControllerReceiver$animateViewIn$1.$translationYBy = dimensionPixelSize;
        VarHandle.storeStoreFence();
        animateViewTranslationAndFade$default(this, viewGroup2, (-1) * dimensionPixelSize, 1.0f, interpolator, mediaTttChipControllerReceiver$animateViewIn$1, 48);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final void animateViewOut$frameworks__base__packages__SystemUI__android_common__SystemUI_core(ViewGroup viewGroup, String str, final TemporaryViewDisplayController.AnonymousClass1 anonymousClass1) {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.icon_container_view);
        final ReceiverChipRippleView receiverChipRippleView = (ReceiverChipRippleView) viewGroup.requireViewById(R.id.ripple);
        MediaTttReceiverRippleController mediaTttReceiverRippleController = this.rippleController;
        float dimensionPixelSize = mediaTttReceiverRippleController.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_icon_size_receiver) * 2.0f;
        this.bounceAnimator.removeAllUpdateListeners();
        this.bounceAnimator.cancel();
        final int i = 1;
        if (!Intrinsics.areEqual(str, "TRANSFER_TO_RECEIVER_SUCCEEDED")) {
            final MediaTttReceiverLogger mediaTttReceiverLogger = mediaTttReceiverRippleController.mediaTttReceiverLogger;
            if (receiverChipRippleView.isStarted) {
                receiverChipRippleView.duration = 333L;
                receiverChipRippleView.animator.removeAllListeners();
                receiverChipRippleView.animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.media.taptotransfer.receiver.ReceiverChipRippleView$expandToFull$2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        switch (i) {
                            case 0:
                                onAnimationEnd(animator);
                                break;
                            default:
                                onAnimationEnd(animator);
                                break;
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        switch (i) {
                            case 0:
                                ReceiverChipRippleView receiverChipRippleView2 = receiverChipRippleView;
                                MediaTttReceiverLogger mediaTttReceiverLogger2 = mediaTttReceiverLogger;
                                receiverChipRippleView2.setVisibility(8);
                                mediaTttReceiverLogger2.logRippleAnimationEnd(receiverChipRippleView2.getId(), "expand to full");
                                anonymousClass1.run();
                                receiverChipRippleView.isStarted = false;
                                break;
                            default:
                                ReceiverChipRippleView receiverChipRippleView3 = receiverChipRippleView;
                                MediaTttReceiverLogger mediaTttReceiverLogger3 = mediaTttReceiverLogger;
                                receiverChipRippleView3.setVisibility(8);
                                mediaTttReceiverLogger3.logRippleAnimationEnd(receiverChipRippleView3.getId(), "collapse");
                                anonymousClass1.run();
                                receiverChipRippleView.isStarted = false;
                                break;
                        }
                    }
                });
                receiverChipRippleView.animator.reverse();
                mediaTttReceiverLogger.logRippleAnimationStart(receiverChipRippleView.getId(), "collapse");
            }
            animateViewTranslationAndFade$default(this, viewGroup2, dimensionPixelSize, 0.0f, null, null, 120);
            MediaTttChipControllerReceiver$animateViewOut$1 mediaTttChipControllerReceiver$animateViewOut$1 = new MediaTttChipControllerReceiver$animateViewOut$1();
            mediaTttChipControllerReceiver$animateViewOut$1.$view = viewGroup;
            mediaTttChipControllerReceiver$animateViewOut$1.$onAnimationEnd = anonymousClass1;
            VarHandle.storeStoreFence();
            this.mainExecutor.executeDelayed(mediaTttChipControllerReceiver$animateViewOut$1, 500L);
            return;
        }
        mediaTttReceiverRippleController.layoutRipple(receiverChipRippleView, true);
        float f = mediaTttReceiverRippleController.maxRippleHeight;
        final MediaTttReceiverLogger mediaTttReceiverLogger2 = mediaTttReceiverRippleController.mediaTttReceiverLogger;
        if (receiverChipRippleView.isStarted) {
            receiverChipRippleView.animator.removeAllListeners();
            receiverChipRippleView.animator.removeAllUpdateListeners();
            RippleShader rippleShader = receiverChipRippleView.rippleShader;
            RippleShader rippleShader2 = rippleShader != null ? rippleShader : null;
            RippleShader.FadeParams fadeParams = rippleShader2.baseRingFadeParams;
            fadeParams.fadeOutStart = 0.3f;
            fadeParams.fadeOutEnd = 1.0f;
            RippleShader.FadeParams fadeParams2 = rippleShader2.centerFillFadeParams;
            fadeParams2.getClass();
            fadeParams2.fadeInEnd = 0.0f;
            fadeParams2.fadeOutStart = fadeParams.fadeInEnd;
            fadeParams2.fadeOutEnd = 1.0f;
            if (rippleShader == null) {
                rippleShader = null;
            }
            float f2 = rippleShader.rippleSize.currentHeight / f;
            float fPow = 1 - ((float) Math.pow(r12 - f2, 0.3333333333333333d));
            receiverChipRippleView.animator.setDuration(1000L);
            ValueAnimator valueAnimator = receiverChipRippleView.animator;
            ReceiverChipRippleView$expandToFull$1 receiverChipRippleView$expandToFull$1 = new ReceiverChipRippleView$expandToFull$1();
            receiverChipRippleView$expandToFull$1.this$0 = receiverChipRippleView;
            receiverChipRippleView$expandToFull$1.$startingPercentage = fPow;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(receiverChipRippleView$expandToFull$1);
            final int i2 = 0;
            receiverChipRippleView.animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.media.taptotransfer.receiver.ReceiverChipRippleView$expandToFull$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    switch (i2) {
                        case 0:
                            onAnimationEnd(animator);
                            break;
                        default:
                            onAnimationEnd(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i2) {
                        case 0:
                            ReceiverChipRippleView receiverChipRippleView2 = receiverChipRippleView;
                            MediaTttReceiverLogger mediaTttReceiverLogger22 = mediaTttReceiverLogger2;
                            receiverChipRippleView2.setVisibility(8);
                            mediaTttReceiverLogger22.logRippleAnimationEnd(receiverChipRippleView2.getId(), "expand to full");
                            anonymousClass1.run();
                            receiverChipRippleView.isStarted = false;
                            break;
                        default:
                            ReceiverChipRippleView receiverChipRippleView3 = receiverChipRippleView;
                            MediaTttReceiverLogger mediaTttReceiverLogger3 = mediaTttReceiverLogger2;
                            receiverChipRippleView3.setVisibility(8);
                            mediaTttReceiverLogger3.logRippleAnimationEnd(receiverChipRippleView3.getId(), "collapse");
                            anonymousClass1.run();
                            receiverChipRippleView.isStarted = false;
                            break;
                    }
                }
            });
            receiverChipRippleView.animator.start();
            mediaTttReceiverLogger2.logRippleAnimationStart(receiverChipRippleView.getId(), "expand to full");
        }
        animateViewTranslationAndFade$default(this, viewGroup2, dimensionPixelSize * (-1), 0.0f, null, null, 72);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final void getTouchableRegion(Rect rect, View view) {
        CachingIconView cachingIconViewRequireViewById = view.requireViewById(R.id.app_icon);
        this.viewUtil.getClass();
        ViewUtilKt.viewBoundsOnScreen(rect, cachingIconViewRequireViewById);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final WindowManager.LayoutParams getWindowLayoutParams$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        return this.windowLayoutParams;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController, com.android.systemui.CoreStartable
    public final void start() {
        super.start();
        this.commandQueue.addCallback((CommandQueue.Callbacks) this.commandQueueCallbacks);
        this.listeners.add(this.displayListener);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public final void updateView(TemporaryViewInfo temporaryViewInfo, ViewGroup viewGroup) {
        ChipReceiverInfo chipReceiverInfo = (ChipReceiverInfo) temporaryViewInfo;
        String clientPackageName = chipReceiverInfo.routeInfo.getClientPackageName();
        Context context = this.context;
        MediaTttChipControllerReceiver$$ExternalSyntheticLambda0 mediaTttChipControllerReceiver$$ExternalSyntheticLambda0 = new MediaTttChipControllerReceiver$$ExternalSyntheticLambda0();
        mediaTttChipControllerReceiver$$ExternalSyntheticLambda0.f$0 = clientPackageName;
        mediaTttChipControllerReceiver$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        IconInfo iconInfoFromPackageName = MediaTttUtils$Companion.getIconInfoFromPackageName(context, clientPackageName, true, mediaTttChipControllerReceiver$$ExternalSyntheticLambda0);
        CharSequence charSequence = chipReceiverInfo.appNameOverride;
        if (charSequence != null) {
            iconInfoFromPackageName = IconInfo.copy$default(iconInfoFromPackageName, new ContentDescription.Loaded(charSequence.toString()), null, 14);
        }
        Drawable drawable = chipReceiverInfo.appIconDrawableOverride;
        if (drawable != null) {
            iconInfoFromPackageName = IconInfo.copy$default(iconInfoFromPackageName, null, new MediaTttIcon.Loaded(drawable), 5);
        }
        int dimensionPixelSize = iconInfoFromPackageName.isAppIcon ? 0 : this.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_generic_icon_padding);
        CachingIconView cachingIconViewRequireViewById = viewGroup.requireViewById(R.id.app_icon);
        cachingIconViewRequireViewById.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        TintedIcon tintedIcon = iconInfoFromPackageName.toTintedIcon();
        IconViewBinder.bind(tintedIcon.icon, cachingIconViewRequireViewById);
        Integer num = tintedIcon.tint;
        cachingIconViewRequireViewById.setImageTintList(num != null ? cachingIconViewRequireViewById.getContext().getColorStateList(num.intValue()) : null);
        ((ViewGroup) viewGroup.requireViewById(R.id.icon_container_view)).setAccessibilityLiveRegion(2);
    }
}
