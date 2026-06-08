package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import android.os.Build;
import android.util.IndentingPrintWriter;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.BaseShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.domain.interactor.RemoteInputInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.LockscreenNotificationDisplayConfigInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor;
import com.android.systemui.util.kotlin.ActivatableFlowDumperImpl;
import com.android.systemui.util.kotlin.FlowDumper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationScrollViewModel extends ExclusiveActivatable implements FlowDumper {
    public final /* synthetic */ ActivatableFlowDumperImpl $$delegate_0;
    public final Function1 accessibilityScrollEventConsumer;
    public final ReadonlyStateFlow alphaForLockscreenFadeIn;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 blurFraction;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 brightnessMirrorShowing;
    public final Function1 currentGestureExpandingNotifConsumer;
    public final Function1 currentGestureInGutsConsumer;
    public final SafeFlow expandFraction;
    public final SafeFlow interactive;
    public final Lazy isDozing$delegate;
    public final SafeFlow isOccluded;
    public final Lazy isPulsing$delegate;
    public final SafeFlow isScrollable;
    public final Flow isShowingStackOnLockscreen;
    public final LockscreenNotificationDisplayConfigInteractor lockscreenAppearanceInteractor;
    public final ReadonlyStateFlow maxAlpha;
    public final SafeFlow qsExpandFraction;
    public final Function1 remoteInputRowBottomBoundConsumer;
    public final SafeFlow shadeScrimClipping;
    public final ReadonlyStateFlow shadeScrollState;
    public final Lazy shouldAnimatePulse$delegate;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 shouldCloseGuts;
    public final NotificationStackAppearanceInteractor stackAppearanceInteractor;
    public final SafeFlow suppressHeightUpdates;
    public final Function1 syntheticScrollConsumer;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            NotificationScrollViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public NotificationScrollViewModel(DumpManager dumpManager, NotificationStackAppearanceInteractor notificationStackAppearanceInteractor, LockscreenNotificationDisplayConfigInteractor lockscreenNotificationDisplayConfigInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, BouncerInteractor bouncerInteractor, RemoteInputInteractor remoteInputInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, SceneInteractor sceneInteractor, dagger.Lazy lazy) {
        ActivatableFlowDumperImpl activatableFlowDumperImpl = new ActivatableFlowDumperImpl(dumpManager, "NotificationScrollViewModel");
        this.$$delegate_0 = activatableFlowDumperImpl;
        this.stackAppearanceInteractor = notificationStackAppearanceInteractor;
        this.lockscreenAppearanceInteractor = lockscreenNotificationDisplayConfigInteractor;
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) shadeInteractor;
        this.qsExpandFraction = (SafeFlow) activatableFlowDumperImpl.dumpWhileCollecting(shadeInteractorImpl.baseShadeInteractor.getQsExpansion(), "qsExpandFraction");
        StateFlow stateFlow = sceneInteractor.transitionState;
        final int i = 0;
        NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$1 = new NotificationScrollViewModel$special$$inlined$map$1(i);
        notificationScrollViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        this.suppressHeightUpdates = (SafeFlow) activatableFlowDumperImpl.dumpWhileCollecting(notificationScrollViewModel$special$$inlined$map$1, "suppressHeightUpdates");
        BaseShadeInteractor baseShadeInteractor = shadeInteractorImpl.baseShadeInteractor;
        this.expandFraction = (SafeFlow) activatableFlowDumperImpl.dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(baseShadeInteractor.getShadeExpansion(), baseShadeInteractor.getQsExpansion(), shadeModeInteractorImpl.shadeMode, sceneInteractor.transitionState, sceneInteractor.currentOverlays, new NotificationScrollViewModel$expandFraction$1(this, null))), "expandFraction");
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1 = bouncerInteractor.bouncerExpansion;
        final int i2 = 2;
        NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$12 = new NotificationScrollViewModel$special$$inlined$map$1(i2);
        notificationScrollViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
        VarHandle.storeStoreFence();
        this.isOccluded = (SafeFlow) activatableFlowDumperImpl.dumpWhileCollecting(FlowKt.distinctUntilChanged(notificationScrollViewModel$special$$inlined$map$12), "isOccluded");
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(Float.valueOf(0.0f));
        this.blurFraction = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf;
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf2 = FlowKt.flowOf(Boolean.FALSE);
        this.brightnessMirrorShowing = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf2;
        this.interactive = (SafeFlow) activatableFlowDumperImpl.dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf2, headsUpNotificationInteractor.hasPinnedRows, new NotificationScrollViewModel$interactive$1(4, null))), "interactive");
        this.shouldCloseGuts = notificationStackAppearanceInteractor.shouldCloseGuts;
        StateFlow stateFlow2 = sceneInteractor.transitionState;
        final int i3 = 1;
        NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$13 = new NotificationScrollViewModel$special$$inlined$map$1(i3);
        notificationScrollViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = stateFlow2;
        VarHandle.storeStoreFence();
        this.isShowingStackOnLockscreen = FlowKt.distinctUntilChanged(notificationScrollViewModel$special$$inlined$map$13);
        this.alphaForLockscreenFadeIn = notificationStackAppearanceInteractor.alphaForLockscreenFadeIn;
        this.shadeScrimClipping = (SafeFlow) activatableFlowDumperImpl.dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(FlowKt.distinctUntilChanged(FlowKt.combine(shadeModeInteractorImpl.shadeMode, baseShadeInteractor.getQsExpansion(), stateFlow2, new NotificationScrollViewModel$allowScrimClipping$1(4, null))), notificationStackAppearanceInteractor.notificationShadeScrimBounds, notificationStackAppearanceInteractor.shadeScrimRounding, new NotificationScrollViewModel$shadeScrimClipping$1(4, null))), "stackClipping");
        ReadonlyStateFlow readonlyStateFlow = notificationStackAppearanceInteractor.alphaForBrightnessMirror;
        activatableFlowDumperImpl.dumpValue("maxAlpha", readonlyStateFlow);
        this.maxAlpha = readonlyStateFlow;
        this.shadeScrollState = notificationStackAppearanceInteractor.shadeScrollState;
        this.syntheticScrollConsumer = new NotificationScrollViewModel$syntheticScrollConsumer$1(1, notificationStackAppearanceInteractor, NotificationStackAppearanceInteractor.class, "setSyntheticScroll", "setSyntheticScroll(F)V", 0);
        this.accessibilityScrollEventConsumer = new NotificationScrollViewModel$accessibilityScrollEventConsumer$1(1, notificationStackAppearanceInteractor, NotificationStackAppearanceInteractor.class, "sendAccessibilityScrollEvent", "sendAccessibilityScrollEvent(Lcom/android/systemui/statusbar/notification/stack/shared/model/AccessibilityScrollEvent;)V", 0);
        this.currentGestureExpandingNotifConsumer = new NotificationScrollViewModel$currentGestureExpandingNotifConsumer$1(1, notificationStackAppearanceInteractor, NotificationStackAppearanceInteractor.class, "setCurrentGestureExpandingNotif", "setCurrentGestureExpandingNotif(Z)V", 0);
        this.currentGestureInGutsConsumer = new NotificationScrollViewModel$currentGestureInGutsConsumer$1(1, notificationStackAppearanceInteractor, NotificationStackAppearanceInteractor.class, "setCurrentGestureInGuts", "setCurrentGestureInGuts(Z)V", 0);
        this.remoteInputRowBottomBoundConsumer = new NotificationScrollViewModel$remoteInputRowBottomBoundConsumer$1(1, remoteInputInteractor, RemoteInputInteractor.class, "setRemoteInputRowBottomBound", "setRemoteInputRowBottomBound(Ljava/lang/Float;)V", 0);
        this.isScrollable = (SafeFlow) activatableFlowDumperImpl.dumpWhileCollecting(FlowKt.flowCombine(sceneInteractor.currentScene, sceneInteractor.currentOverlays, new NotificationScrollViewModel$isScrollable$1(this, null)), "isScrollable");
        Function0 function0 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.isDozing$delegate = LazyKt__LazyJVMKt.lazy(function0);
        Function0 function02 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.isPulsing$delegate = LazyKt__LazyJVMKt.lazy(function02);
        Function0 function03 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.shouldAnimatePulse$delegate = LazyKt__LazyJVMKt.lazy(function03);
    }

    public static final float access$expandFractionDuringOverlayTransition(NotificationScrollViewModel notificationScrollViewModel, ObservableTransitionState.Transition transition, SceneKey sceneKey, Set set, float f) {
        notificationScrollViewModel.getClass();
        if (Intrinsics.areEqual(sceneKey, Scenes.Lockscreen)) {
            return 1.0f;
        }
        OverlayKey overlayKey = Overlays.NotificationsShade;
        transition.getClass();
        return (ObservableTransitionState.isTransitioning$default(transition, overlayKey, null, 2) || ObservableTransitionState.isTransitioning$default(transition, null, overlayKey, 1)) ? f : set.contains(overlayKey) ? 1.0f : 0.0f;
    }

    public static boolean expandedInScene(SceneKey sceneKey) {
        return Intrinsics.areEqual(sceneKey, Scenes.Lockscreen) || Intrinsics.areEqual(sceneKey, Scenes.Shade) || Intrinsics.areEqual(sceneKey, Scenes.QuickSettings);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        this.$$delegate_0.dump(printWriter, strArr);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public final void dumpFlows(IndentingPrintWriter indentingPrintWriter) {
        this.$$delegate_0.dumpFlows(indentingPrintWriter);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$onActivated$1 r0 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$onActivated$1 r0 = new com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            com.android.systemui.util.kotlin.ActivatableFlowDumperImpl r4 = r4.$$delegate_0
            r4.activateFlowDumper(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
