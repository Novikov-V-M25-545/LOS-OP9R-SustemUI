package com.android.systemui.unfold;

import android.content.ContentResolver;
import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.input.InputManagerGlobal;
import android.os.Handler;
import android.view.DisplayInfo;
import android.view.animation.PathInterpolator;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.statusbar.LinearLightRevealEffect;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.PendingTasksContainer;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldLightRevealOverlayAnimation implements FullscreenLightRevealAnimation {
    public ExecutorImpl bgExecutor;
    public final ContentResolver contentResolver;
    public final Context context;
    public FullscreenLightRevealAnimationController controller;
    public final DeviceStateManager deviceStateManager;
    public final FeatureFlagsClassicDebug featureFlags;
    public final DaggerReferenceGlobalRootComponent.SysUIUnfoldComponentImpl.SwitchingProvider.AnonymousClass1 fullscreenLightRevealAnimationControllerFactory;
    public boolean isFolded;
    public boolean isUnfoldHandled;
    public AddOverlayReason overlayAddReason;
    public final ThreadFactoryImpl threadFactory;
    public final TransitionListener transitionListener;
    public final Handler unfoldProgressHandler;
    public final Provider unfoldTransitionBgProgressProvider;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AddOverlayReason {
        public static final /* synthetic */ AddOverlayReason[] $VALUES;
        public static final AddOverlayReason FOLD;
        public static final AddOverlayReason UNFOLD;

        static {
            AddOverlayReason addOverlayReason = new AddOverlayReason("FOLD", 0);
            FOLD = addOverlayReason;
            AddOverlayReason addOverlayReason2 = new AddOverlayReason("UNFOLD", 1);
            UNFOLD = addOverlayReason2;
            AddOverlayReason[] addOverlayReasonArr = {addOverlayReason, addOverlayReason2};
            $VALUES = addOverlayReasonArr;
            EnumEntriesKt.enumEntries(addOverlayReasonArr);
        }

        public static AddOverlayReason valueOf(String str) {
            return (AddOverlayReason) Enum.valueOf(AddOverlayReason.class, str);
        }

        public static AddOverlayReason[] values() {
            return (AddOverlayReason[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FoldListener extends DeviceStateManager.FoldStateListener {

        /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation$FoldListener$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Consumer {
            public /* synthetic */ UnfoldLightRevealOverlayAnimation this$0;

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue()) {
                    FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = this.this$0.controller;
                    if (fullscreenLightRevealAnimationController == null) {
                        fullscreenLightRevealAnimationController = null;
                    }
                    fullscreenLightRevealAnimationController.ensureOverlayRemoved();
                    this.this$0.isUnfoldHandled = false;
                }
                this.this$0.isFolded = bool.booleanValue();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionListener implements UnfoldTransitionProgressProvider.TransitionProgressListener {
        public /* synthetic */ UnfoldLightRevealOverlayAnimation this$0;

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinished() {
            UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.this$0;
            UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 = new UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0(1);
            unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0.f$0 = unfoldLightRevealOverlayAnimation;
            VarHandle.storeStoreFence();
            unfoldLightRevealOverlayAnimation.executeInBackground(unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionProgress(float f) {
            UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.this$0;
            UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2 unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2 = new UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2();
            unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2.f$0 = unfoldLightRevealOverlayAnimation;
            unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2.f$1 = f;
            VarHandle.storeStoreFence();
            unfoldLightRevealOverlayAnimation.executeInBackground(unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionStarted() {
            UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.this$0;
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = unfoldLightRevealOverlayAnimation.controller;
            if (fullscreenLightRevealAnimationController == null) {
                fullscreenLightRevealAnimationController = null;
            }
            if (fullscreenLightRevealAnimationController.scrimView == null) {
                UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 = new UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0(0);
                unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0.f$0 = unfoldLightRevealOverlayAnimation;
                VarHandle.storeStoreFence();
                unfoldLightRevealOverlayAnimation.executeInBackground(unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0);
            }
            InputManagerGlobal.getInstance().cancelCurrentTouch();
        }
    }

    public UnfoldLightRevealOverlayAnimation(Context context, FeatureFlagsClassicDebug featureFlagsClassicDebug, ContentResolver contentResolver, Handler handler, Provider provider, Provider provider2, DeviceStateManager deviceStateManager, ThreadFactoryImpl threadFactoryImpl, DaggerReferenceGlobalRootComponent.SysUIUnfoldComponentImpl.SwitchingProvider.AnonymousClass1 anonymousClass1) {
        this.context = context;
        this.featureFlags = featureFlagsClassicDebug;
        this.contentResolver = contentResolver;
        this.unfoldProgressHandler = handler;
        this.unfoldTransitionBgProgressProvider = provider;
        this.deviceStateManager = deviceStateManager;
        this.threadFactory = threadFactoryImpl;
        this.fullscreenLightRevealAnimationControllerFactory = anonymousClass1;
        TransitionListener transitionListener = new TransitionListener();
        transitionListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.transitionListener = transitionListener;
        this.isUnfoldHandled = true;
        this.overlayAddReason = AddOverlayReason.UNFOLD;
    }

    public final float calculateRevealAmount(Float f) {
        AddOverlayReason addOverlayReason = this.overlayAddReason;
        if (f != null) {
            if (this.featureFlags.isEnabledInternal(Flags.ENABLE_DARK_VIGNETTE_WHEN_FOLDING) || addOverlayReason != AddOverlayReason.FOLD) {
                return f.floatValue();
            }
            return 1.0f;
        }
        int iOrdinal = addOverlayReason.ordinal();
        if (iOrdinal == 0) {
            return 1.0f;
        }
        if (iOrdinal == 1) {
            return 0.0f;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void executeInBackground(Function0 function0) {
        Handler handler = this.unfoldProgressHandler;
        if (handler.getLooper().isCurrentThread()) {
            function0.invoke();
            return;
        }
        UnfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0 unfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0 = new UnfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0();
        unfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0.function = function0;
        VarHandle.storeStoreFence();
        handler.post(unfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0);
    }

    @Override // com.android.systemui.unfold.FullscreenLightRevealAnimation
    public final void init() {
        final int i = 0;
        final int i2 = 1;
        FullscreenLightRevealAnimationController fullscreenLightRevealAnimationControllerCreate = this.fullscreenLightRevealAnimationControllerFactory.create(new Function1() { // from class: com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object obj2;
                switch (i) {
                    case 0:
                        Iterator it = ((List) obj).iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int naturalWidth = ((DisplayInfo) next).getNaturalWidth();
                                do {
                                    Object next2 = it.next();
                                    int naturalWidth2 = ((DisplayInfo) next2).getNaturalWidth();
                                    if (naturalWidth < naturalWidth2) {
                                        next = next2;
                                        naturalWidth = naturalWidth2;
                                    }
                                } while (it.hasNext());
                            }
                            obj2 = next;
                        } else {
                            obj2 = null;
                        }
                        return (DisplayInfo) obj2;
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        boolean z = iIntValue == 0 || iIntValue == 2;
                        LinearLightRevealEffect linearLightRevealEffect = new LinearLightRevealEffect();
                        linearLightRevealEffect.isVertical = z;
                        linearLightRevealEffect.interpolator = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
                        VarHandle.storeStoreFence();
                        return linearLightRevealEffect;
                }
            }
        }, new Function1() { // from class: com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object obj2;
                switch (i2) {
                    case 0:
                        Iterator it = ((List) obj).iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int naturalWidth = ((DisplayInfo) next).getNaturalWidth();
                                do {
                                    Object next2 = it.next();
                                    int naturalWidth2 = ((DisplayInfo) next2).getNaturalWidth();
                                    if (naturalWidth < naturalWidth2) {
                                        next = next2;
                                        naturalWidth = naturalWidth2;
                                    }
                                } while (it.hasNext());
                            }
                            obj2 = next;
                        } else {
                            obj2 = null;
                        }
                        return (DisplayInfo) obj2;
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        boolean z = iIntValue == 0 || iIntValue == 2;
                        LinearLightRevealEffect linearLightRevealEffect = new LinearLightRevealEffect();
                        linearLightRevealEffect.isVertical = z;
                        linearLightRevealEffect.interpolator = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
                        VarHandle.storeStoreFence();
                        return linearLightRevealEffect;
                }
            }
        }, "unfold-animation-overlay");
        this.controller = fullscreenLightRevealAnimationControllerCreate;
        fullscreenLightRevealAnimationControllerCreate.init();
        ExecutorImpl executorImpl = new ExecutorImpl(this.unfoldProgressHandler.getLooper());
        this.bgExecutor = executorImpl;
        DeviceStateManager deviceStateManager = this.deviceStateManager;
        Context context = this.context;
        FoldListener.AnonymousClass1 anonymousClass1 = new FoldListener.AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        deviceStateManager.registerCallback(executorImpl, new FoldListener(context, anonymousClass1));
        ((UnfoldTransitionProgressProvider) this.unfoldTransitionBgProgressProvider.get()).addCallback(this.transitionListener);
    }

    @Override // com.android.systemui.unfold.FullscreenLightRevealAnimation
    public final void onScreenTurningOn(PendingTasksContainer.AnonymousClass1 anonymousClass1) {
        UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0 unfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0 = new UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0();
        unfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0.f$0 = this;
        unfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0.f$1 = anonymousClass1;
        VarHandle.storeStoreFence();
        executeInBackground(unfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0);
    }
}
