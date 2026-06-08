package com.android.systemui.ambient.touch;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.GestureDetector;
import android.view.IWindowManager;
import android.view.InputEvent;
import android.view.MotionEvent;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.core.Logger;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TouchMonitor {
    public static int sNextInstanceId;
    public HashSet mActiveTouchSessions;
    public Executor mBackgroundExecutor;
    public Job mBoundsFlow;
    public ConfigurationInteractor mConfigurationInteractor;
    public InputSession mCurrentInputSession;
    public int mDisplayId;
    public Rect mExclusionRect;
    public AnonymousClass2 mGestureExclusionListener;
    public Collection mHandlers;
    public boolean mInitialized;
    public AnonymousClass3 mInputEventListener;
    public DaggerReferenceGlobalRootComponent.InputSessionComponentFactory mInputSessionFactory;
    public Lifecycle mLifecycle;
    public AnonymousClass1 mLifecycleObserver;
    public Logger mLogger;
    public String mLoggingName;
    public Executor mMainExecutor;
    public Rect mMaxBounds;
    public TouchMonitor$$ExternalSyntheticLambda0 mMaxBoundsConsumer;
    public AnonymousClass4 mOnGestureListener;
    public boolean mStopMonitoringPending;
    public IWindowManager mWindowManagerService;

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.TouchMonitor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DefaultLifecycleObserver {
        public /* synthetic */ TouchMonitor this$0;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onDestroy$1() {
            this.this$0.destroy();
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onPause$1() {
            this.this$0.stopMonitoring(false);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onResume$1() {
            this.this$0.startMonitoring();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.TouchMonitor$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements InputChannelCompat$InputEventListener {
        public /* synthetic */ TouchMonitor this$0;

        @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
        public final void onInputEvent(InputEvent inputEvent) {
            TouchMonitor touchMonitor = this.this$0;
            if (touchMonitor.mActiveTouchSessions.isEmpty()) {
                HashMap map = new HashMap();
                for (TouchHandler touchHandler : touchMonitor.mHandlers) {
                    if (touchHandler.isEnabled().booleanValue()) {
                        Rect rect = touchMonitor.mMaxBounds;
                        Region regionObtain = Region.obtain();
                        touchHandler.getTouchInitiationRegion(rect, regionObtain, touchMonitor.mExclusionRect);
                        if (!regionObtain.isEmpty()) {
                            if (inputEvent instanceof MotionEvent) {
                                MotionEvent motionEvent = (MotionEvent) inputEvent;
                                if (!regionObtain.contains(Math.round(motionEvent.getX()), Math.round(motionEvent.getY()))) {
                                }
                            }
                        }
                        TouchSessionImpl touchSessionImpl = new TouchSessionImpl();
                        touchSessionImpl.mEventListeners = new HashSet();
                        touchSessionImpl.mGestureListeners = new HashSet();
                        touchSessionImpl.mCallbacks = new HashSet();
                        touchSessionImpl.mTouchMonitor = touchMonitor;
                        touchSessionImpl.mBounds = rect;
                        VarHandle.storeStoreFence();
                        touchMonitor.mActiveTouchSessions.add(touchSessionImpl);
                        map.put(touchHandler, touchSessionImpl);
                    }
                }
                TouchMonitor$3$$ExternalSyntheticLambda0 touchMonitor$3$$ExternalSyntheticLambda0 = new TouchMonitor$3$$ExternalSyntheticLambda0();
                touchMonitor$3$$ExternalSyntheticLambda0.f$0 = this;
                touchMonitor$3$$ExternalSyntheticLambda0.f$1 = inputEvent;
                VarHandle.storeStoreFence();
                map.forEach(touchMonitor$3$$ExternalSyntheticLambda0);
            }
            Stream streamFlatMap = touchMonitor.mActiveTouchSessions.stream().map(new TouchMonitor$$ExternalSyntheticLambda7(2)).flatMap(new TouchMonitor$$ExternalSyntheticLambda7(3));
            TouchMonitor$$ExternalSyntheticLambda0 touchMonitor$$ExternalSyntheticLambda0 = new TouchMonitor$$ExternalSyntheticLambda0(1);
            touchMonitor$$ExternalSyntheticLambda0.f$0 = inputEvent;
            VarHandle.storeStoreFence();
            streamFlatMap.forEach(touchMonitor$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.TouchMonitor$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements GestureDetector.OnGestureListener {
        public /* synthetic */ TouchMonitor this$0;

        public final boolean evaluate(Evaluator evaluator) {
            HashSet hashSet = new HashSet();
            Stream stream = this.this$0.mActiveTouchSessions.stream();
            TouchMonitor$4$$ExternalSyntheticLambda6 touchMonitor$4$$ExternalSyntheticLambda6 = new TouchMonitor$4$$ExternalSyntheticLambda6();
            touchMonitor$4$$ExternalSyntheticLambda6.f$0 = evaluator;
            touchMonitor$4$$ExternalSyntheticLambda6.f$1 = hashSet;
            VarHandle.storeStoreFence();
            boolean zAnyMatch = stream.map(touchMonitor$4$$ExternalSyntheticLambda6).anyMatch(new TouchMonitor$4$$ExternalSyntheticLambda7(0));
            if (zAnyMatch) {
                TouchMonitor touchMonitor = this.this$0;
                Stream stream2 = touchMonitor.mActiveTouchSessions.stream();
                TouchMonitor$$ExternalSyntheticLambda9 touchMonitor$$ExternalSyntheticLambda9 = new TouchMonitor$$ExternalSyntheticLambda9();
                touchMonitor$$ExternalSyntheticLambda9.f$0 = hashSet;
                VarHandle.storeStoreFence();
                Collection<?> collection = (Collection) stream2.filter(touchMonitor$$ExternalSyntheticLambda9).collect(Collectors.toCollection(new TouchMonitor$$ExternalSyntheticLambda10()));
                collection.forEach(new TouchMonitor$$ExternalSyntheticLambda6(1));
                touchMonitor.mActiveTouchSessions.removeAll(collection);
            }
            return zAnyMatch;
        }

        public final void observe(Consumer consumer) {
            Stream streamFlatMap = this.this$0.mActiveTouchSessions.stream().map(new TouchMonitor$$ExternalSyntheticLambda7(4)).flatMap(new TouchMonitor$$ExternalSyntheticLambda7(3));
            TouchMonitor$$ExternalSyntheticLambda0 touchMonitor$$ExternalSyntheticLambda0 = new TouchMonitor$$ExternalSyntheticLambda0(2);
            touchMonitor$$ExternalSyntheticLambda0.f$0 = consumer;
            VarHandle.storeStoreFence();
            streamFlatMap.forEach(touchMonitor$$ExternalSyntheticLambda0);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            TouchMonitor$4$$ExternalSyntheticLambda2 touchMonitor$4$$ExternalSyntheticLambda2 = new TouchMonitor$4$$ExternalSyntheticLambda2(1);
            touchMonitor$4$$ExternalSyntheticLambda2.f$0 = motionEvent;
            VarHandle.storeStoreFence();
            return evaluate(touchMonitor$4$$ExternalSyntheticLambda2);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            TouchMonitor$4$$ExternalSyntheticLambda4 touchMonitor$4$$ExternalSyntheticLambda4 = new TouchMonitor$4$$ExternalSyntheticLambda4(1);
            touchMonitor$4$$ExternalSyntheticLambda4.f$0 = motionEvent;
            touchMonitor$4$$ExternalSyntheticLambda4.f$1 = motionEvent2;
            touchMonitor$4$$ExternalSyntheticLambda4.f$2 = f;
            touchMonitor$4$$ExternalSyntheticLambda4.f$3 = f2;
            VarHandle.storeStoreFence();
            return evaluate(touchMonitor$4$$ExternalSyntheticLambda4);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            TouchMonitor$4$$ExternalSyntheticLambda0 touchMonitor$4$$ExternalSyntheticLambda0 = new TouchMonitor$4$$ExternalSyntheticLambda0(0);
            touchMonitor$4$$ExternalSyntheticLambda0.f$0 = motionEvent;
            VarHandle.storeStoreFence();
            observe(touchMonitor$4$$ExternalSyntheticLambda0);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            TouchMonitor$4$$ExternalSyntheticLambda4 touchMonitor$4$$ExternalSyntheticLambda4 = new TouchMonitor$4$$ExternalSyntheticLambda4(0);
            touchMonitor$4$$ExternalSyntheticLambda4.f$0 = motionEvent;
            touchMonitor$4$$ExternalSyntheticLambda4.f$1 = motionEvent2;
            touchMonitor$4$$ExternalSyntheticLambda4.f$2 = f;
            touchMonitor$4$$ExternalSyntheticLambda4.f$3 = f2;
            VarHandle.storeStoreFence();
            return evaluate(touchMonitor$4$$ExternalSyntheticLambda4);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            TouchMonitor$4$$ExternalSyntheticLambda0 touchMonitor$4$$ExternalSyntheticLambda0 = new TouchMonitor$4$$ExternalSyntheticLambda0(1);
            touchMonitor$4$$ExternalSyntheticLambda0.f$0 = motionEvent;
            VarHandle.storeStoreFence();
            observe(touchMonitor$4$$ExternalSyntheticLambda0);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            TouchMonitor$4$$ExternalSyntheticLambda2 touchMonitor$4$$ExternalSyntheticLambda2 = new TouchMonitor$4$$ExternalSyntheticLambda2(0);
            touchMonitor$4$$ExternalSyntheticLambda2.f$0 = motionEvent;
            VarHandle.storeStoreFence();
            return evaluate(touchMonitor$4$$ExternalSyntheticLambda2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Evaluator {
        boolean evaluate(GestureDetector.OnGestureListener onGestureListener);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TouchSessionImpl {
        public Rect mBounds;
        public HashSet mCallbacks;
        public HashSet mEventListeners;
        public HashSet mGestureListeners;
        public TouchMonitor mTouchMonitor;

        /* JADX INFO: renamed from: -$$Nest$monRemoved, reason: not valid java name */
        public static void m933$$Nest$monRemoved(TouchSessionImpl touchSessionImpl) {
            touchSessionImpl.mEventListeners.clear();
            touchSessionImpl.mGestureListeners.clear();
            Iterator it = touchSessionImpl.mCallbacks.iterator();
            while (it.hasNext()) {
                ((TouchHandler$TouchSession$Callback) it.next()).onRemoved();
                it.remove();
            }
        }

        public final void pop() {
            TouchMonitor touchMonitor = this.mTouchMonitor;
            touchMonitor.getClass();
            TouchMonitor$$ExternalSyntheticLambda12 touchMonitor$$ExternalSyntheticLambda12 = new TouchMonitor$$ExternalSyntheticLambda12();
            touchMonitor$$ExternalSyntheticLambda12.f$0 = touchMonitor;
            touchMonitor$$ExternalSyntheticLambda12.f$1 = this;
            VarHandle.storeStoreFence();
            CallbackToFutureAdapter.getFuture(touchMonitor$$ExternalSyntheticLambda12);
        }
    }

    public final void destroy() {
        if (this.mInitialized) {
            stopMonitoring(true);
            this.mLifecycle.removeObserver(this.mLifecycleObserver);
            this.mBoundsFlow.cancel(new CancellationException());
            Iterator it = this.mHandlers.iterator();
            while (it.hasNext()) {
                ((TouchHandler) it.next()).onDestroy();
            }
            this.mInitialized = false;
        }
    }

    public final void init() {
        Lifecycle lifecycle = this.mLifecycle;
        if (this.mInitialized) {
            throw new IllegalStateException("TouchMonitor already initialized");
        }
        lifecycle.addObserver(this.mLifecycleObserver);
        this.mBoundsFlow = JavaAdapterKt.collectFlow(lifecycle, ((ConfigurationInteractorImpl) this.mConfigurationInteractor).maxBounds, this.mMaxBoundsConsumer);
        this.mInitialized = true;
    }

    public final void startMonitoring() {
        Logger logger = this.mLogger;
        if (!this.mInitialized) {
            logger.w("attempting to startMonitoring when not initialized");
            return;
        }
        logger.i("startMonitoring(): monitoring started");
        stopMonitoring(true);
        Executor executor = this.mBackgroundExecutor;
        TouchMonitor$$ExternalSyntheticLambda1 touchMonitor$$ExternalSyntheticLambda1 = new TouchMonitor$$ExternalSyntheticLambda1(2);
        touchMonitor$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(touchMonitor$$ExternalSyntheticLambda1);
        this.mCurrentInputSession = ((DaggerReferenceGlobalRootComponent.InputSessionComponentImpl) this.mInputSessionFactory.create(this.mLoggingName, this.mInputEventListener, this.mOnGestureListener, true)).getInputSession();
    }

    public final void stopMonitoring(boolean z) {
        Logger logger = this.mLogger;
        this.mExclusionRect = new Rect();
        Executor executor = this.mBackgroundExecutor;
        int i = 0;
        TouchMonitor$$ExternalSyntheticLambda1 touchMonitor$$ExternalSyntheticLambda1 = new TouchMonitor$$ExternalSyntheticLambda1(i);
        touchMonitor$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(touchMonitor$$ExternalSyntheticLambda1);
        if (this.mCurrentInputSession == null) {
            return;
        }
        int i2 = 1;
        if (!this.mActiveTouchSessions.isEmpty() && !z) {
            TouchMonitor$$ExternalSyntheticLambda2 touchMonitor$$ExternalSyntheticLambda2 = new TouchMonitor$$ExternalSyntheticLambda2(i);
            TouchMonitor$$ExternalSyntheticLambda3 touchMonitor$$ExternalSyntheticLambda3 = new TouchMonitor$$ExternalSyntheticLambda3(i);
            touchMonitor$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            logger.i(touchMonitor$$ExternalSyntheticLambda2, touchMonitor$$ExternalSyntheticLambda3);
            this.mStopMonitoringPending = true;
            return;
        }
        Executor executor2 = this.mMainExecutor;
        TouchMonitor$$ExternalSyntheticLambda1 touchMonitor$$ExternalSyntheticLambda12 = new TouchMonitor$$ExternalSyntheticLambda1(i2);
        touchMonitor$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        executor2.execute(touchMonitor$$ExternalSyntheticLambda12);
        InputSession inputSession = this.mCurrentInputSession;
        InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = inputSession.mInputEventReceiver;
        if (inputChannelCompat$InputEventReceiver != null) {
            inputChannelCompat$InputEventReceiver.dispose();
        }
        inputSession.mInputMonitor.dispose();
        this.mCurrentInputSession = null;
        this.mStopMonitoringPending = false;
        logger.i("stopMonitoring(): monitoring finished");
    }
}
