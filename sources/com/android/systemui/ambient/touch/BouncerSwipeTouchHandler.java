package com.android.systemui.ambient.touch;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Log;
import android.view.GestureDetector;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.ambient.touch.dagger.BouncerSwipeModule$$ExternalSyntheticLambda0;
import com.android.systemui.ambient.touch.scrim.ScrimController;
import com.android.systemui.ambient.touch.scrim.ScrimManager;
import com.android.systemui.ambient.touch.scrim.ScrimManager$$ExternalSyntheticLambda0;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.animation.FlingAnimationUtils;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerSwipeTouchHandler implements TouchHandler {
    public final ActivityStarter activityStarter;
    public final float bouncerZoneScreenPercentage;
    public Boolean capture;
    public final Optional centralSurfaces;
    public final CommunalViewModel communalViewModel;
    public float currentExpansion;
    public ScrimController currentScrimController;
    public boolean expanded;
    public final FlingAnimationUtils flingAnimationUtils;
    public final FlingAnimationUtils flingAnimationUtilsClosing;
    public boolean isKeyguardScreenRotationAllowed;
    public boolean isUserTrackingExpansionDisabled;
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardStateController keyguardStateController;
    public final float minBouncerZoneScreenPercentage;
    public final BouncerSwipeTouchHandler$onGestureListener$1 onGestureListener;
    public final ScrimManager scrimManager;
    public final BouncerSwipeTouchHandler$scrimManagerCallback$1 scrimManagerCallback;
    public final ShadeRepository shadeRepository;
    public boolean touchAvailable;
    public TouchMonitor.TouchSessionImpl touchSession;
    public final UiEventLogger uiEventLogger;
    public final BouncerSwipeModule$$ExternalSyntheticLambda0 valueAnimatorCreator;
    public VelocityTracker velocityTracker;
    public final BouncerSwipeModule$$ExternalSyntheticLambda0 velocityTrackerFactory;
    public final Lazy windowRootView$delegate;
    public final Optional windowRootViewProvider;

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00401 implements FlowCollector {
            public /* synthetic */ BouncerSwipeTouchHandler this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.onGlanceableTouchAvailable(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BouncerSwipeTouchHandler.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BouncerSwipeTouchHandler bouncerSwipeTouchHandler = BouncerSwipeTouchHandler.this;
                Flow flow = bouncerSwipeTouchHandler.communalViewModel.glanceableTouchAvailable;
                C00401 c00401 = new C00401();
                c00401.this$0 = bouncerSwipeTouchHandler;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c00401, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DreamEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ DreamEvent[] $VALUES;
        public static final DreamEvent DREAM_BOUNCER_FULLY_VISIBLE;
        public static final DreamEvent DREAM_SWIPED;
        private final int mId;

        static {
            DreamEvent dreamEvent = new DreamEvent("DREAM_SWIPED", 0, 988);
            DREAM_SWIPED = dreamEvent;
            DreamEvent dreamEvent2 = new DreamEvent("DREAM_BOUNCER_FULLY_VISIBLE", 1, 1056);
            DREAM_BOUNCER_FULLY_VISIBLE = dreamEvent2;
            DreamEvent[] dreamEventArr = {dreamEvent, dreamEvent2};
            $VALUES = dreamEventArr;
            EnumEntriesKt.enumEntries(dreamEventArr);
        }

        public DreamEvent(String str, int i, int i2) {
            this.mId = i2;
        }

        public static DreamEvent valueOf(String str) {
            return (DreamEvent) Enum.valueOf(DreamEvent.class, str);
        }

        public static DreamEvent[] values() {
            return (DreamEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$onSessionStart$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements TouchHandler$TouchSession$Callback {
        public /* synthetic */ BouncerSwipeTouchHandler this$0;

        @Override // com.android.systemui.ambient.touch.TouchHandler$TouchSession$Callback
        public final void onRemoved() {
            BouncerSwipeTouchHandler bouncerSwipeTouchHandler = this.this$0;
            if (Intrinsics.areEqual(bouncerSwipeTouchHandler.capture, Boolean.TRUE)) {
                ((ShadeRepositoryImpl) bouncerSwipeTouchHandler.shadeRepository).setLegacyShadeTracking(false);
            }
            VelocityTracker velocityTracker = bouncerSwipeTouchHandler.velocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            bouncerSwipeTouchHandler.velocityTracker = null;
            ScrimManager scrimManager = bouncerSwipeTouchHandler.scrimManager;
            BouncerSwipeTouchHandler$scrimManagerCallback$1 bouncerSwipeTouchHandler$scrimManagerCallback$1 = bouncerSwipeTouchHandler.scrimManagerCallback;
            Executor executor = scrimManager.mExecutor;
            ScrimManager$$ExternalSyntheticLambda0 scrimManager$$ExternalSyntheticLambda0 = new ScrimManager$$ExternalSyntheticLambda0(1);
            scrimManager$$ExternalSyntheticLambda0.f$0 = scrimManager;
            scrimManager$$ExternalSyntheticLambda0.f$1 = bouncerSwipeTouchHandler$scrimManagerCallback$1;
            VarHandle.storeStoreFence();
            executor.execute(scrimManager$$ExternalSyntheticLambda0);
            bouncerSwipeTouchHandler.capture = null;
            bouncerSwipeTouchHandler.touchSession = null;
            bouncerSwipeTouchHandler.isUserTrackingExpansionDisabled = false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$onSessionStart$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements InputChannelCompat$InputEventListener {
        public /* synthetic */ BouncerSwipeTouchHandler this$0;

        @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
        public final void onInputEvent(InputEvent inputEvent) {
            TouchMonitor.TouchSessionImpl touchSessionImpl;
            ValueAnimator valueAnimator;
            final BouncerSwipeTouchHandler bouncerSwipeTouchHandler = this.this$0;
            if (!(inputEvent instanceof MotionEvent)) {
                Log.e("BouncerSwipeTouchHandler", "non MotionEvent received:" + inputEvent);
                return;
            }
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            int action = motionEvent.getAction();
            if (action != 1 && action != 3) {
                VelocityTracker velocityTracker = bouncerSwipeTouchHandler.velocityTracker;
                velocityTracker.getClass();
                velocityTracker.addMovement(motionEvent);
                return;
            }
            if (Intrinsics.areEqual(bouncerSwipeTouchHandler.capture, Boolean.TRUE)) {
                bouncerSwipeTouchHandler.communalViewModel.onResetTouchState();
            }
            TouchMonitor.TouchSessionImpl touchSessionImpl2 = bouncerSwipeTouchHandler.touchSession;
            if (touchSessionImpl2 != null) {
                touchSessionImpl2.pop();
            }
            Boolean bool = bouncerSwipeTouchHandler.capture;
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            if (bouncerSwipeTouchHandler.isUserTrackingExpansionDisabled) {
                bouncerSwipeTouchHandler.isUserTrackingExpansionDisabled = false;
                return;
            }
            VelocityTracker velocityTracker2 = bouncerSwipeTouchHandler.velocityTracker;
            velocityTracker2.getClass();
            velocityTracker2.computeCurrentVelocity(1000);
            VelocityTracker velocityTracker3 = bouncerSwipeTouchHandler.velocityTracker;
            velocityTracker3.getClass();
            float yVelocity = velocityTracker3.getYVelocity();
            VelocityTracker velocityTracker4 = bouncerSwipeTouchHandler.velocityTracker;
            velocityTracker4.getClass();
            boolean zShouldExpandBouncer = bouncerSwipeTouchHandler.shouldExpandBouncer(yVelocity, velocityTracker4.getXVelocity(), 0.5f, bouncerSwipeTouchHandler.currentExpansion);
            bouncerSwipeTouchHandler.expanded = zShouldExpandBouncer;
            float f = zShouldExpandBouncer ? 0.0f : 1.0f;
            if (f == 0.0f) {
                bouncerSwipeTouchHandler.uiEventLogger.log(DreamEvent.DREAM_SWIPED);
            }
            if (!bouncerSwipeTouchHandler.centralSurfaces.isPresent() || ((Boolean) bouncerSwipeTouchHandler.keyguardInteractor.isKeyguardDismissible.getValue()).booleanValue() || (touchSessionImpl = bouncerSwipeTouchHandler.touchSession) == null) {
                return;
            }
            float fHeight = touchSessionImpl.mBounds.height();
            float f2 = bouncerSwipeTouchHandler.currentExpansion;
            float f3 = fHeight * f2;
            float f4 = fHeight * f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
            BouncerSwipeTouchHandler$createExpansionAnimator$1 bouncerSwipeTouchHandler$createExpansionAnimator$1 = new BouncerSwipeTouchHandler$createExpansionAnimator$1();
            bouncerSwipeTouchHandler$createExpansionAnimator$1.this$0 = bouncerSwipeTouchHandler;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(bouncerSwipeTouchHandler$createExpansionAnimator$1);
            if (f == 0.0f) {
                valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$createExpansionAnimator$2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        bouncerSwipeTouchHandler.uiEventLogger.log(BouncerSwipeTouchHandler.DreamEvent.DREAM_BOUNCER_FULLY_VISIBLE);
                    }
                });
            }
            if (f == 1.0f) {
                valueAnimator = valueAnimatorOfFloat;
                bouncerSwipeTouchHandler.flingAnimationUtilsClosing.apply(valueAnimator, f3, f4, yVelocity, fHeight);
            } else {
                valueAnimator = valueAnimatorOfFloat;
                bouncerSwipeTouchHandler.flingAnimationUtils.apply(valueAnimator, f3, f4, yVelocity, fHeight);
            }
            valueAnimator.start();
        }
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$onGestureListener$1] */
    public BouncerSwipeTouchHandler(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, ScrimManager scrimManager, Optional optional, NotificationShadeWindowController notificationShadeWindowController, BouncerSwipeModule$$ExternalSyntheticLambda0 bouncerSwipeModule$$ExternalSyntheticLambda0, BouncerSwipeModule$$ExternalSyntheticLambda0 bouncerSwipeModule$$ExternalSyntheticLambda02, CommunalViewModel communalViewModel, FlingAnimationUtils flingAnimationUtils, FlingAnimationUtils flingAnimationUtils2, float f, float f2, UiEventLogger uiEventLogger, ActivityStarter activityStarter, KeyguardInteractor keyguardInteractor, SceneInteractor sceneInteractor, ShadeRepository shadeRepository, Optional optional2, KeyguardStateController keyguardStateController, final CommunalSettingsInteractor communalSettingsInteractor) {
        this.scrimManager = scrimManager;
        this.centralSurfaces = optional;
        this.valueAnimatorCreator = bouncerSwipeModule$$ExternalSyntheticLambda0;
        this.velocityTrackerFactory = bouncerSwipeModule$$ExternalSyntheticLambda02;
        this.communalViewModel = communalViewModel;
        this.flingAnimationUtils = flingAnimationUtils;
        this.flingAnimationUtilsClosing = flingAnimationUtils2;
        this.bouncerZoneScreenPercentage = f;
        this.minBouncerZoneScreenPercentage = f2;
        this.uiEventLogger = uiEventLogger;
        this.activityStarter = activityStarter;
        this.keyguardInteractor = keyguardInteractor;
        this.shadeRepository = shadeRepository;
        this.windowRootViewProvider = optional2;
        this.keyguardStateController = keyguardStateController;
        BouncerSwipeTouchHandler$scrimManagerCallback$1 bouncerSwipeTouchHandler$scrimManagerCallback$1 = new BouncerSwipeTouchHandler$scrimManagerCallback$1();
        bouncerSwipeTouchHandler$scrimManagerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scrimManagerCallback = bouncerSwipeTouchHandler$scrimManagerCallback$1;
        BouncerSwipeTouchHandler$$ExternalSyntheticLambda0 bouncerSwipeTouchHandler$$ExternalSyntheticLambda0 = new BouncerSwipeTouchHandler$$ExternalSyntheticLambda0();
        bouncerSwipeTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowRootView$delegate = LazyKt__LazyJVMKt.lazy(bouncerSwipeTouchHandler$$ExternalSyntheticLambda0);
        this.onGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$onGestureListener$1
            /* JADX WARN: Removed duplicated region for block: B:60:0x013f  */
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean onScroll(android.view.MotionEvent r11, android.view.MotionEvent r12, float r13, float r14) {
                /*
                    Method dump skipped, instruction units count: 342
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$onGestureListener$1.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
            }
        };
        CoroutineTracingKt.launchTraced$default(lifecycleCoroutineScopeImpl, null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void getTouchInitiationRegion(Rect rect, Region region, Rect rect2) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f = iHeight;
        float f2 = 1;
        int iRound = Math.round((f2 - this.minBouncerZoneScreenPercentage) * f);
        Rect rect3 = new Rect(0, Math.round((f2 - this.bouncerZoneScreenPercentage) * f), iWidth, iHeight);
        region.op(rect, Region.Op.UNION);
        if (rect2 != null) {
            region.op(rect2, Region.Op.DIFFERENCE);
        }
        if (rect2 != null) {
            rect3.top = (int) Math.max(rect3.top, (int) Math.min(Math.max(0.0d, rect2.bottom), iRound));
        }
        region.union(rect3);
    }

    public final void onGlanceableTouchAvailable(boolean z) {
        this.touchAvailable = z;
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void onSessionStart(TouchMonitor.TouchSessionImpl touchSessionImpl) {
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        this.velocityTracker = velocityTrackerObtain;
        this.touchSession = touchSessionImpl;
        if (velocityTrackerObtain != null) {
            velocityTrackerObtain.clear();
        }
        ScrimManager scrimManager = this.scrimManager;
        Executor executor = scrimManager.mExecutor;
        ScrimManager$$ExternalSyntheticLambda0 scrimManager$$ExternalSyntheticLambda0 = new ScrimManager$$ExternalSyntheticLambda0(0);
        scrimManager$$ExternalSyntheticLambda0.f$0 = scrimManager;
        scrimManager$$ExternalSyntheticLambda0.f$1 = this.scrimManagerCallback;
        VarHandle.storeStoreFence();
        executor.execute(scrimManager$$ExternalSyntheticLambda0);
        this.isKeyguardScreenRotationAllowed = ((KeyguardStateControllerImpl) this.keyguardStateController).isKeyguardScreenRotationAllowed();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        touchSessionImpl.mCallbacks.add(anonymousClass2);
        touchSessionImpl.mGestureListeners.add(this.onGestureListener);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        touchSessionImpl.mEventListeners.add(anonymousClass3);
    }

    public final boolean shouldExpandBouncer(float f, float f2, float f3, float f4) {
        double dAbs = Math.abs((float) Math.hypot(f2, f));
        boolean z = false;
        if (dAbs >= this.flingAnimationUtils.mMinVelocityPxPerSecond ? f > 0.0f : f4 > f3) {
            z = true;
        }
        return !z;
    }
}
