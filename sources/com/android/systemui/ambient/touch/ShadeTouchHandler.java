package com.android.systemui.ambient.touch;

import android.app.DreamManager;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.GestureDetector;
import android.view.InputEvent;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShadeTouchHandler implements TouchHandler {
    public Boolean capture;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final CommunalViewModel communalViewModel;
    public final DreamManager dreamManager;
    public final int initiationHeight;
    public final ShadeViewController shadeViewController;
    public final Optional surfaces;
    public boolean touchAvailable;
    public final Optional windowRootViewProvider;

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.ShadeTouchHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.ambient.touch.ShadeTouchHandler$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00411 implements FlowCollector {
            public /* synthetic */ ShadeTouchHandler this$0;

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
            return ShadeTouchHandler.this.new AnonymousClass1(continuation);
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
                ShadeTouchHandler shadeTouchHandler = ShadeTouchHandler.this;
                Flow flow = shadeTouchHandler.communalViewModel.glanceableTouchAvailable;
                C00411 c00411 = new C00411();
                c00411.this$0 = shadeTouchHandler;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c00411, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.ShadeTouchHandler$onSessionStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C05761 implements TouchHandler$TouchSession$Callback {
        public /* synthetic */ ShadeTouchHandler this$0;

        @Override // com.android.systemui.ambient.touch.TouchHandler$TouchSession$Callback
        public final void onRemoved() {
            this.this$0.capture = null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.ShadeTouchHandler$onSessionStart$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements InputChannelCompat$InputEventListener {
        public /* synthetic */ TouchMonitor.TouchSessionImpl $session;
        public /* synthetic */ ShadeTouchHandler this$0;

        @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
        public final void onInputEvent(InputEvent inputEvent) {
            ShadeTouchHandler shadeTouchHandler = this.this$0;
            if (inputEvent instanceof MotionEvent) {
                Boolean bool = shadeTouchHandler.capture;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool, bool2)) {
                    ShadeTouchHandler.access$sendTouchEvent(shadeTouchHandler, (MotionEvent) inputEvent);
                }
                MotionEvent motionEvent = (MotionEvent) inputEvent;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (Intrinsics.areEqual(shadeTouchHandler.capture, bool2)) {
                        shadeTouchHandler.communalViewModel.onResetTouchState();
                    }
                    this.$session.pop();
                }
            }
        }
    }

    public ShadeTouchHandler(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, Optional optional, ShadeViewController shadeViewController, DreamManager dreamManager, CommunalViewModel communalViewModel, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor, SceneInteractor sceneInteractor, Optional optional2, int i) {
        this.surfaces = optional;
        this.shadeViewController = shadeViewController;
        this.dreamManager = dreamManager;
        this.communalViewModel = communalViewModel;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.windowRootViewProvider = optional2;
        this.initiationHeight = i;
        ShadeTouchHandler$$ExternalSyntheticLambda0 shadeTouchHandler$$ExternalSyntheticLambda0 = new ShadeTouchHandler$$ExternalSyntheticLambda0();
        shadeTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        LazyKt__LazyJVMKt.lazy(shadeTouchHandler$$ExternalSyntheticLambda0);
        CoroutineTracingKt.launchTraced$default(lifecycleCoroutineScopeImpl, null, null, null, new AnonymousClass1(null), 7);
    }

    public static final void access$sendTouchEvent(ShadeTouchHandler shadeTouchHandler, MotionEvent motionEvent) {
        if (!shadeTouchHandler.communalSettingsInteractor.isCommunalFlagEnabled() || shadeTouchHandler.dreamManager.isDreaming()) {
            shadeTouchHandler.shadeViewController.handleExternalTouch(motionEvent);
            return;
        }
        if (((Boolean) shadeTouchHandler.communalSceneInteractor.isIdleOnCommunal.$$delegate_0.getValue()).booleanValue()) {
            NotificationShadeWindowViewController notificationShadeWindowViewController = ((CentralSurfacesImpl) ((CentralSurfaces) shadeTouchHandler.surfaces.get())).getNotificationShadeWindowViewController();
            NotificationShadeWindowView notificationShadeWindowView = notificationShadeWindowViewController.mView;
            boolean z = true;
            try {
                notificationShadeWindowViewController.mHandlingExternalTouch = true;
                if (motionEvent.getActionMasked() == 0) {
                    notificationShadeWindowViewController.mExternalTouchIntercepted = false;
                }
                if (!notificationShadeWindowView.dispatchTouchEvent(motionEvent)) {
                    notificationShadeWindowViewController.mHandlingExternalTouch = false;
                    return;
                }
                if (!notificationShadeWindowViewController.mUseDragDownHelperForTouch || !notificationShadeWindowViewController.mDragDownHelper.isDraggingDown) {
                    z = false;
                }
                notificationShadeWindowViewController.mExternalTouchIntercepted = z;
                if (!z) {
                    notificationShadeWindowViewController.mExternalTouchIntercepted = notificationShadeWindowView.onInterceptTouchEvent(motionEvent);
                }
                if (notificationShadeWindowViewController.mExternalTouchIntercepted) {
                    notificationShadeWindowView.onTouchEvent(motionEvent);
                }
                notificationShadeWindowViewController.mHandlingExternalTouch = false;
            } catch (Throwable th) {
                notificationShadeWindowViewController.mHandlingExternalTouch = false;
                throw th;
            }
        }
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void getTouchInitiationRegion(Rect rect, Region region, Rect rect2) {
        Region.Op op = Region.Op.UNION;
        region.op(rect, op);
        if (rect2 != null) {
            region.op(rect2, Region.Op.DIFFERENCE);
        }
        Rect rect3 = new Rect(rect);
        rect3.inset(0, 0, 0, rect3.height() - this.initiationHeight);
        region.op(rect3, op);
    }

    public final void onGlanceableTouchAvailable(boolean z) {
        this.touchAvailable = z;
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void onSessionStart(TouchMonitor.TouchSessionImpl touchSessionImpl) {
        if (this.surfaces.isEmpty()) {
            touchSessionImpl.pop();
            return;
        }
        C05761 c05761 = new C05761();
        c05761.this$0 = this;
        VarHandle.storeStoreFence();
        touchSessionImpl.mCallbacks.add(c05761);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$session = touchSessionImpl;
        VarHandle.storeStoreFence();
        touchSessionImpl.mEventListeners.add(anonymousClass2);
        touchSessionImpl.mGestureListeners.add(new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.ambient.touch.ShadeTouchHandler.onSessionStart.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return Intrinsics.areEqual(ShadeTouchHandler.this.capture, Boolean.TRUE);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                ShadeTouchHandler shadeTouchHandler = ShadeTouchHandler.this;
                if (shadeTouchHandler.capture == null) {
                    shadeTouchHandler.capture = Boolean.valueOf(Math.abs((double) f2) > Math.abs((double) f) && f2 < 0.0f && ShadeTouchHandler.this.touchAvailable);
                    if (Intrinsics.areEqual(ShadeTouchHandler.this.capture, Boolean.TRUE)) {
                        if (motionEvent != null) {
                            ShadeTouchHandler.access$sendTouchEvent(ShadeTouchHandler.this, motionEvent);
                        }
                        ShadeTouchHandler.access$sendTouchEvent(ShadeTouchHandler.this, motionEvent2);
                    }
                }
                return Intrinsics.areEqual(ShadeTouchHandler.this.capture, Boolean.TRUE);
            }
        });
    }
}
