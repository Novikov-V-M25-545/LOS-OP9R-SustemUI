package com.android.systemui.dreams;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ServiceLifecycleDispatcher;
import androidx.lifecycle.ViewModelStore;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.PhoneWindow;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.ambient.touch.dagger.AmbientTouchComponent;
import com.android.systemui.ambient.touch.scrim.ScrimController;
import com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.shared.log.CommunalUiEvent;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.CommunalTransitionKeys;
import com.android.systemui.complication.ComplicationHostViewController;
import com.android.systemui.complication.ComplicationHostViewController$$ExternalSyntheticLambda7;
import com.android.systemui.complication.dagger.ComplicationComponent;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dreams.DreamOverlayCallbackController;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dreams.complication.dagger.DreamComplicationComponent;
import com.android.systemui.dreams.dagger.DreamModule$$ExternalSyntheticLambda0;
import com.android.systemui.dreams.dagger.DreamOverlayComponent;
import com.android.systemui.dreams.touch.DismissTouchHandler;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.navigationbar.gestural.domain.GestureInteractor;
import com.android.systemui.navigationbar.gestural.domain.TaskMatcher;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class DreamOverlayService extends android.service.dreams.DreamOverlayService implements LifecycleOwner {
    public static final boolean DEBUG = Log.isLoggable("DreamOverlayService", 3);
    public static final TaskMatcher.TopActivityType DREAM_TYPE_MATCHER;
    public final AmbientTouchComponent.Factory mAmbientTouchComponentFactory;
    public boolean mBiometricPromptShowing;
    public final DreamOverlayService$$ExternalSyntheticLambda0 mBiometricPromptShowingConsumer;
    public final ScrimController mBouncerScrimController;
    public boolean mBouncerShowing;
    public final DreamOverlayService$$ExternalSyntheticLambda0 mBouncerShowingConsumer;
    public boolean mCommunalAvailable;
    public final CommunalInteractor mCommunalInteractor;
    public final CommunalSettingsInteractor mCommunalSettingsInteractor;
    public boolean mCommunalVisible;
    public final AnonymousClass2 mCommunalVisibleConsumer;
    public final ComplicationComponent.Factory mComplicationComponentFactory;
    public final Context mContext;
    public final DreamOverlayService$$ExternalSyntheticLambda0 mCurrentOverlaysConsumer;
    public boolean mDestroyed;
    public final ServiceLifecycleDispatcher mDispatcher;
    public final DreamComplicationComponent.Factory mDreamComplicationComponentFactory;
    public final DreamOverlayCallbackController mDreamOverlayCallbackController;
    public final DreamOverlayComponent.Factory mDreamOverlayComponentFactory;
    public DreamOverlayContainerViewController mDreamOverlayContainerViewController;
    public boolean mEnded;
    public final DelayableExecutor mExecutor;
    public final ArrayList mFlows;
    public final GestureInteractor mGestureInteractor;
    public final ComponentName mHomeControlPanelDreamComponent;
    public final DreamOverlayService$$ExternalSyntheticLambda0 mIsCommunalAvailableCallback;
    public final KeyguardUpdateMonitorCallback mKeyguardCallback;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final DreamOverlayLifecycleOwner mLifecycleOwner;
    public final LifecycleRegistry mLifecycleRegistry;
    public final ComponentName mLowLightDreamComponent;
    public final AnonymousClass2 mPickupConsumer;
    public final PowerInteractor mPowerInteractor;
    public final ResetHandler mResetHandler;
    public boolean mShadeExpanded;
    public boolean mStarted;
    public final DreamOverlayStateController mStateController;
    public final SystemDialogsCloser mSystemDialogsCloser;
    public final TouchInsetManager mTouchInsetManager;
    public TouchMonitor mTouchMonitor;
    public final UiEventLogger mUiEventLogger;
    public Window mWindow;
    public final WindowManager mWindowManager;
    public final String mWindowTitle;

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayService$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ DreamOverlayService this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onShadeExpandedChanged(boolean z) {
            DreamOverlayService dreamOverlayService = this.this$0;
            DreamOverlayService$1$$ExternalSyntheticLambda0 dreamOverlayService$1$$ExternalSyntheticLambda0 = new DreamOverlayService$1$$ExternalSyntheticLambda0();
            dreamOverlayService$1$$ExternalSyntheticLambda0.f$0 = this;
            dreamOverlayService$1$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            boolean z2 = DreamOverlayService.DEBUG;
            dreamOverlayService.dreamScopedExecute(dreamOverlayService$1$$ExternalSyntheticLambda0, "shade expanded changed");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayService$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DreamOverlayService this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    DelayableExecutor delayableExecutor = this.this$0.mExecutor;
                    DreamOverlayService$$ExternalSyntheticLambda8 dreamOverlayService$$ExternalSyntheticLambda8 = new DreamOverlayService$$ExternalSyntheticLambda8(1);
                    dreamOverlayService$$ExternalSyntheticLambda8.f$0 = this;
                    dreamOverlayService$$ExternalSyntheticLambda8.f$1 = (Boolean) obj;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(dreamOverlayService$$ExternalSyntheticLambda8);
                    break;
                default:
                    DelayableExecutor delayableExecutor2 = this.this$0.mExecutor;
                    DreamOverlayService$$ExternalSyntheticLambda4 dreamOverlayService$$ExternalSyntheticLambda4 = new DreamOverlayService$$ExternalSyntheticLambda4(3);
                    dreamOverlayService$$ExternalSyntheticLambda4.f$0 = this;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor2).execute(dreamOverlayService$$ExternalSyntheticLambda4);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayService$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 {
        public /* synthetic */ DreamOverlayService this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum DreamOverlayEvent implements UiEventLogger.UiEventEnum {
        DREAM_OVERLAY_ENTER_START(989),
        DREAM_OVERLAY_COMPLETE_START(990);

        private final int mId;

        DreamOverlayEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResetHandler {
        public ArrayList mPendingCallbacks;
        public DreamOverlayStateController.Callback mStateCallback;
        public /* synthetic */ DreamOverlayService this$0;

        /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayService$ResetHandler$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements DreamOverlayStateController.Callback {
            public /* synthetic */ ResetHandler this$1;

            @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
            public final void onStateChanged() {
                this.this$1.process(true);
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public interface Callback {
            void onComplete();
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Info extends Record {
            public final Callback callback;
            public final String source;

            public Info(Callback callback, String str) {
                this.callback = callback;
                this.source = str;
            }

            @Override // java.lang.Record
            public final boolean equals(Object obj) {
                if (!(obj instanceof Info)) {
                    return false;
                }
                Info info = (Info) obj;
                return Objects.equals(this.callback, info.callback) && Objects.equals(this.source, info.source);
            }

            @Override // java.lang.Record
            public final int hashCode() {
                Callback callback = this.callback;
                String str = this.source;
                return Objects.hashCode(str) + (Objects.hashCode(callback) * 31);
            }

            @Override // java.lang.Record
            public final String toString() {
                Object[] objArr = {this.callback, this.source};
                String[] strArrSplit = "callback;source".length() == 0 ? new String[0] : "callback;source".split(";");
                StringBuilder sb = new StringBuilder();
                sb.append(Info.class.getSimpleName());
                sb.append("[");
                for (int i = 0; i < strArrSplit.length; i++) {
                    sb.append(strArrSplit[i]);
                    sb.append("=");
                    sb.append(objArr[i]);
                    if (i != strArrSplit.length - 1) {
                        sb.append(", ");
                    }
                }
                sb.append("]");
                return sb.toString();
            }
        }

        public final void process(boolean z) {
            Window window;
            View view;
            ViewGroup viewGroup;
            DreamOverlayService dreamOverlayService = this.this$0;
            while (!dreamOverlayService.mStateController.containsState(8) && !this.mPendingCallbacks.isEmpty()) {
                Info info = (Info) this.mPendingCallbacks.removeFirst();
                boolean z2 = DreamOverlayService.DEBUG;
                DreamOverlayContainerViewController dreamOverlayContainerViewController = dreamOverlayService.mDreamOverlayContainerViewController;
                if (dreamOverlayContainerViewController != null && (view = dreamOverlayContainerViewController.mView) != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
                    Log.w("DreamOverlayService", "Removing dream overlay container view parent!");
                    viewGroup.removeView(view);
                }
                if (dreamOverlayService.mStarted && (window = dreamOverlayService.mWindow) != null) {
                    try {
                        window.clearContentView();
                        dreamOverlayService.mWindowManager.removeView(dreamOverlayService.mWindow.getDecorView());
                    } catch (IllegalArgumentException e) {
                        Log.e("DreamOverlayService", "Error removing decor view when resetting overlay", e);
                    }
                }
                dreamOverlayService.mStateController.setOverlayActive(false);
                dreamOverlayService.mStateController.setLowLightActive(false);
                DreamOverlayStateController dreamOverlayStateController = dreamOverlayService.mStateController;
                dreamOverlayStateController.getClass();
                dreamOverlayStateController.modifyState(1, 4);
                DreamOverlayCallbackController dreamOverlayCallbackController = dreamOverlayService.mDreamOverlayCallbackController;
                if (dreamOverlayCallbackController.isDreaming) {
                    dreamOverlayCallbackController.isDreaming = false;
                    Iterator it = dreamOverlayCallbackController.callbacks.iterator();
                    while (it.hasNext()) {
                        ((DreamOverlayCallbackController.Callback) it.next()).onWakeUp();
                    }
                }
                DreamOverlayContainerViewController dreamOverlayContainerViewController2 = dreamOverlayService.mDreamOverlayContainerViewController;
                if (dreamOverlayContainerViewController2 != null) {
                    dreamOverlayContainerViewController2.mStateController.removeCallback(dreamOverlayContainerViewController2.mDreamOverlayStateCallback);
                    AmbientStatusBarViewController ambientStatusBarViewController = dreamOverlayContainerViewController2.mStatusBarViewController;
                    ambientStatusBarViewController.mPrivacyItemController.removeCallback(ambientStatusBarViewController.mPrivacyItemControllerCallback);
                    ambientStatusBarViewController.mStatusBarWindowStateController.listeners.remove(ambientStatusBarViewController.mStatusBarWindowStateListener);
                    ambientStatusBarViewController.mView.removeOnAttachStateChangeListener(ambientStatusBarViewController.mOnAttachStateListener);
                    ComplicationHostViewController complicationHostViewController = dreamOverlayContainerViewController2.mComplicationHostViewController;
                    complicationHostViewController.mLayoutEngine.mDestroyed = true;
                    Set set = (Set) complicationHostViewController.mComplications.keySet().stream().collect(Collectors.toSet());
                    ComplicationHostViewController$$ExternalSyntheticLambda7 complicationHostViewController$$ExternalSyntheticLambda7 = new ComplicationHostViewController$$ExternalSyntheticLambda7(3);
                    complicationHostViewController$$ExternalSyntheticLambda7.f$0 = complicationHostViewController;
                    VarHandle.storeStoreFence();
                    set.forEach(complicationHostViewController$$ExternalSyntheticLambda7);
                    complicationHostViewController.mView.removeOnAttachStateChangeListener(complicationHostViewController.mOnAttachStateListener);
                    RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = dreamOverlayContainerViewController2.mDreamOverlayAnimationsController.mLifecycleFlowHandle;
                    if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
                        repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
                    }
                    dreamOverlayContainerViewController2.mLowLightTransitionCoordinator.mLowLightEnterListener = null;
                    dreamOverlayContainerViewController2.mView.removeOnAttachStateChangeListener(dreamOverlayContainerViewController2.mOnAttachStateListener);
                    dreamOverlayService.mDreamOverlayContainerViewController = null;
                }
                TouchMonitor touchMonitor = dreamOverlayService.mTouchMonitor;
                if (touchMonitor != null) {
                    touchMonitor.destroy();
                    dreamOverlayService.mTouchMonitor = null;
                }
                dreamOverlayService.mWindow = null;
                GestureInteractor gestureInteractor = dreamOverlayService.mGestureInteractor;
                TaskMatcher.TopActivityType topActivityType = DreamOverlayService.DREAM_TYPE_MATCHER;
                GestureInteractor.Scope scope = GestureInteractor.Scope.Local;
                gestureInteractor.removeGestureBlockedMatcher(topActivityType);
                dreamOverlayService.mKeyguardUpdateMonitor.removeCallback(dreamOverlayService.mKeyguardCallback);
                dreamOverlayService.mStarted = false;
                info.callback.onComplete();
                if (z) {
                    Log.d("DreamOverlayService", "reset overlay (delayed) for ".concat(info.source));
                }
            }
            if (this.mPendingCallbacks.isEmpty()) {
                dreamOverlayService.mStateController.removeCallback(this.mStateCallback);
            }
        }

        public final boolean reset(Callback callback, String str) {
            if (this.mPendingCallbacks.isEmpty()) {
                this.this$0.mStateController.addCallback(this.mStateCallback);
            }
            Info info = new Info(callback, str);
            this.mPendingCallbacks.add(info);
            process(false);
            boolean zContains = this.mPendingCallbacks.contains(info);
            boolean z = !zContains;
            if (zContains) {
                Log.d("DreamOverlayService", "delayed resetting from: ".concat(str));
            }
            return z;
        }
    }

    static {
        TaskMatcher.TopActivityType topActivityType = new TaskMatcher.TopActivityType();
        VarHandle.storeStoreFence();
        DREAM_TYPE_MATCHER = topActivityType;
    }

    public DreamOverlayService(Context context, DreamOverlayLifecycleOwner dreamOverlayLifecycleOwner, DelayableExecutor delayableExecutor, WindowManager windowManager, ComplicationComponent.Factory factory, DreamComplicationComponent.Factory factory2, DreamOverlayComponent.Factory factory3, AmbientTouchComponent.Factory factory4, DreamOverlayStateController dreamOverlayStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, ScrimController scrimController, CommunalInteractor communalInteractor, PromptCredentialInteractor promptCredentialInteractor, CommunalSettingsInteractor communalSettingsInteractor, SceneInteractor sceneInteractor, SystemDialogsCloser systemDialogsCloser, UiEventLogger uiEventLogger, TouchInsetManager touchInsetManager, ComponentName componentName, ComponentName componentName2, DreamOverlayCallbackController dreamOverlayCallbackController, KeyguardInteractor keyguardInteractor, GestureInteractor gestureInteractor, WakeGestureMonitor wakeGestureMonitor, PowerInteractor powerInteractor, String str) {
        super(delayableExecutor);
        int i = 0;
        this.mStarted = false;
        this.mEnded = false;
        this.mDestroyed = false;
        this.mShadeExpanded = false;
        this.mCommunalVisible = false;
        this.mBouncerShowing = false;
        this.mBiometricPromptShowing = false;
        ArrayList arrayList = new ArrayList();
        this.mFlows = arrayList;
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = new ServiceLifecycleDispatcher(this);
        this.mDispatcher = serviceLifecycleDispatcher;
        DreamOverlayService$$ExternalSyntheticLambda0 dreamOverlayService$$ExternalSyntheticLambda0 = new DreamOverlayService$$ExternalSyntheticLambda0(i);
        dreamOverlayService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsCommunalAvailableCallback = dreamOverlayService$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCommunalVisibleConsumer = anonymousClass2;
        int i2 = 1;
        DreamOverlayService$$ExternalSyntheticLambda0 dreamOverlayService$$ExternalSyntheticLambda02 = new DreamOverlayService$$ExternalSyntheticLambda0(i2);
        dreamOverlayService$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBouncerShowingConsumer = dreamOverlayService$$ExternalSyntheticLambda02;
        DreamOverlayService$$ExternalSyntheticLambda0 dreamOverlayService$$ExternalSyntheticLambda03 = new DreamOverlayService$$ExternalSyntheticLambda0(2);
        dreamOverlayService$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCurrentOverlaysConsumer = dreamOverlayService$$ExternalSyntheticLambda03;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(i2);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPickupConsumer = anonymousClass22;
        DreamOverlayService$$ExternalSyntheticLambda0 dreamOverlayService$$ExternalSyntheticLambda04 = new DreamOverlayService$$ExternalSyntheticLambda0(3);
        dreamOverlayService$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBiometricPromptShowingConsumer = dreamOverlayService$$ExternalSyntheticLambda04;
        ResetHandler resetHandler = new ResetHandler();
        resetHandler.this$0 = this;
        resetHandler.mPendingCallbacks = new ArrayList();
        ResetHandler.AnonymousClass1 anonymousClass12 = new ResetHandler.AnonymousClass1();
        anonymousClass12.this$1 = resetHandler;
        VarHandle.storeStoreFence();
        resetHandler.mStateCallback = anonymousClass12;
        VarHandle.storeStoreFence();
        this.mResetHandler = resetHandler;
        this.mContext = context;
        this.mExecutor = delayableExecutor;
        this.mWindowManager = windowManager;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mBouncerScrimController = scrimController;
        this.mLowLightDreamComponent = componentName;
        this.mHomeControlPanelDreamComponent = componentName2;
        this.mStateController = dreamOverlayStateController;
        this.mUiEventLogger = uiEventLogger;
        this.mComplicationComponentFactory = factory;
        this.mDreamComplicationComponentFactory = factory2;
        this.mDreamOverlayCallbackController = dreamOverlayCallbackController;
        this.mWindowTitle = str;
        this.mCommunalInteractor = communalInteractor;
        this.mCommunalSettingsInteractor = communalSettingsInteractor;
        this.mSystemDialogsCloser = systemDialogsCloser;
        this.mGestureInteractor = gestureInteractor;
        this.mDreamOverlayComponentFactory = factory3;
        this.mAmbientTouchComponentFactory = factory4;
        this.mTouchInsetManager = touchInsetManager;
        this.mLifecycleOwner = dreamOverlayLifecycleOwner;
        this.mLifecycleRegistry = dreamOverlayLifecycleOwner.registry;
        this.mPowerInteractor = powerInteractor;
        DreamOverlayService$$ExternalSyntheticLambda4 dreamOverlayService$$ExternalSyntheticLambda4 = new DreamOverlayService$$ExternalSyntheticLambda4(i);
        dreamOverlayService$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(dreamOverlayService$$ExternalSyntheticLambda4);
        ReadonlySharedFlow readonlySharedFlow = communalInteractor.isCommunalAvailable;
        LifecycleRegistry lifecycleRegistry = serviceLifecycleDispatcher.registry;
        arrayList.add(JavaAdapterKt.collectFlow(lifecycleRegistry, readonlySharedFlow, dreamOverlayService$$ExternalSyntheticLambda0));
        arrayList.add(JavaAdapterKt.collectFlow(lifecycleRegistry, communalInteractor.isCommunalVisible, anonymousClass2));
        arrayList.add(JavaAdapterKt.collectFlow(lifecycleRegistry, BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{keyguardInteractor.primaryBouncerShowing, keyguardInteractor.alternateBouncerShowing})), dreamOverlayService$$ExternalSyntheticLambda02));
        arrayList.add(JavaAdapterKt.collectFlow(lifecycleRegistry, wakeGestureMonitor.wakeUpDetected, anonymousClass22));
        arrayList.add(JavaAdapterKt.collectFlow(lifecycleRegistry, promptCredentialInteractor.isShowing, dreamOverlayService$$ExternalSyntheticLambda04));
    }

    public final void dreamScopedExecute(Runnable runnable, String str) {
        DelayableExecutor delayableExecutor = this.mExecutor;
        DreamOverlayService$$ExternalSyntheticLambda11 dreamOverlayService$$ExternalSyntheticLambda11 = new DreamOverlayService$$ExternalSyntheticLambda11();
        dreamOverlayService$$ExternalSyntheticLambda11.f$0 = this;
        dreamOverlayService$$ExternalSyntheticLambda11.f$1 = str;
        dreamOverlayService$$ExternalSyntheticLambda11.f$2 = runnable;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(dreamOverlayService$$ExternalSyntheticLambda11);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.mDispatcher.registry;
    }

    public final void onComeToFront() {
        DreamOverlayContainerViewController dreamOverlayContainerViewController = this.mDreamOverlayContainerViewController;
        if (dreamOverlayContainerViewController != null && dreamOverlayContainerViewController.mAnyBouncerShowing) {
            this.mBouncerScrimController.expand(new ShadeExpansionChangeEvent(1.0f, false, true));
        }
        ((DreamModule$$ExternalSyntheticLambda0) this.mSystemDialogsCloser).f$0.closeSystemDialogs();
        CommunalInteractor communalInteractor = this.mCommunalInteractor;
        CommunalSceneInteractor.changeScene$default(communalInteractor.communalSceneInteractor, CommunalScenes.Blank, "dream come to front", null, null, 8);
    }

    public final void onCreate() {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.mDispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_CREATE);
        super.onCreate();
    }

    public final void onDestroy() {
        ArrayList arrayList = this.mFlows;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Job) obj).cancel(new CancellationException());
        }
        this.mFlows.clear();
        DelayableExecutor delayableExecutor = this.mExecutor;
        DreamOverlayService$$ExternalSyntheticLambda4 dreamOverlayService$$ExternalSyntheticLambda4 = new DreamOverlayService$$ExternalSyntheticLambda4(1);
        dreamOverlayService$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(dreamOverlayService$$ExternalSyntheticLambda4);
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.mDispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_STOP);
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }

    public final void onEndDream() {
        this.mEnded = true;
        this.mResetHandler.reset(new DreamOverlayService$$ExternalSyntheticLambda5(), "ending dream");
    }

    public final void onStart(Intent intent, int i) {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.mDispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_START);
        super.onStart(intent, i);
    }

    public final void onStartDream(WindowManager.LayoutParams layoutParams) {
        View view;
        ViewGroup viewGroup;
        DaggerReferenceGlobalRootComponent.ComplicationComponentImpl complicationComponentImpl = (DaggerReferenceGlobalRootComponent.ComplicationComponentImpl) this.mComplicationComponentFactory.create(this.mLifecycleOwner, new DreamOverlayService$$ExternalSyntheticLambda5(), new ViewModelStore(), this.mTouchInsetManager);
        DreamComplicationComponent dreamComplicationComponentCreate = this.mDreamComplicationComponentFactory.create(complicationComponentImpl.getVisibilityController(), this.mTouchInsetManager);
        DreamOverlayComponent dreamOverlayComponentCreate = this.mDreamOverlayComponentFactory.create(this.mLifecycleOwner, complicationComponentImpl.getComplicationHostViewController(), this.mTouchInsetManager);
        ArrayList arrayList = new ArrayList(List.of(((DaggerReferenceGlobalRootComponent.DreamComplicationComponentImpl) dreamComplicationComponentCreate).getHideComplicationTouchHandler()));
        if (!this.mCommunalSettingsInteractor.repository.getV2FlagEnabled()) {
            arrayList.add(((DaggerReferenceGlobalRootComponent.DreamOverlayComponentImpl) dreamOverlayComponentCreate).getCommunalTouchHandler());
        }
        if (isDreamInPreviewMode()) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            VarHandle.storeStoreFence();
            DismissTouchHandler dismissTouchHandler = new DismissTouchHandler();
            dismissTouchHandler.dismissCallback = anonymousClass4;
            VarHandle.storeStoreFence();
            arrayList.add(dismissTouchHandler);
        }
        AmbientTouchComponent ambientTouchComponentCreate = this.mAmbientTouchComponentFactory.create(this.mLifecycleOwner, new HashSet(arrayList), "DreamOverlayService", 0);
        this.mLifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
        this.mUiEventLogger.log(DreamOverlayEvent.DREAM_OVERLAY_ENTER_START);
        if (this.mDestroyed) {
            return;
        }
        if (this.mStarted) {
            ResetHandler resetHandler = this.mResetHandler;
            DreamOverlayService$$ExternalSyntheticLambda6 dreamOverlayService$$ExternalSyntheticLambda6 = new DreamOverlayService$$ExternalSyntheticLambda6();
            dreamOverlayService$$ExternalSyntheticLambda6.f$0 = this;
            dreamOverlayService$$ExternalSyntheticLambda6.f$1 = layoutParams;
            VarHandle.storeStoreFence();
            if (!resetHandler.reset(dreamOverlayService$$ExternalSyntheticLambda6, "starting with dream already started")) {
                return;
            }
        }
        this.mDreamOverlayContainerViewController = ((DaggerReferenceGlobalRootComponent.DreamOverlayComponentImpl) dreamOverlayComponentCreate).getDreamOverlayContainerViewController();
        TouchMonitor touchMonitor = ((DaggerReferenceGlobalRootComponent.AmbientTouchComponentImpl) ambientTouchComponentCreate).getTouchMonitor();
        this.mTouchMonitor = touchMonitor;
        touchMonitor.init();
        DreamOverlayStateController dreamOverlayStateController = this.mStateController;
        boolean zShouldShowComplications = shouldShowComplications();
        Executor executor = dreamOverlayStateController.executor;
        DreamOverlayStateController$shouldShowComplications$1 dreamOverlayStateController$shouldShowComplications$1 = new DreamOverlayStateController$shouldShowComplications$1();
        dreamOverlayStateController$shouldShowComplications$1.this$0 = dreamOverlayStateController;
        dreamOverlayStateController$shouldShowComplications$1.$shouldShowComplications = zShouldShowComplications;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStateController$shouldShowComplications$1);
        PhoneWindow phoneWindow = new PhoneWindow(this.mContext);
        this.mWindow = phoneWindow;
        phoneWindow.setTitle(this.mWindowTitle);
        this.mWindow.setAttributes(layoutParams);
        this.mWindow.setWindowManager(null, layoutParams.token, "DreamOverlay", true);
        this.mWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.mWindow.clearFlags(ConstraintSet.Layout.UNSET_GONE_MARGIN);
        this.mWindow.addFlags(8);
        this.mWindow.addPrivateFlags(16);
        this.mWindow.requestFeature(1);
        this.mWindow.getDecorView().getWindowInsetsController().hide(WindowInsets.Type.systemBars());
        this.mWindow.setDecorFitsSystemWindows(false);
        if (DEBUG) {
            Log.d("DreamOverlayService", "adding overlay window to dream");
        }
        this.mDreamOverlayContainerViewController.init();
        DreamOverlayContainerViewController dreamOverlayContainerViewController = this.mDreamOverlayContainerViewController;
        if (dreamOverlayContainerViewController != null && (view = dreamOverlayContainerViewController.mView) != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
            Log.w("DreamOverlayService", "Removing dream overlay container view parent!");
            viewGroup.removeView(view);
        }
        this.mWindow.setContentView(this.mDreamOverlayContainerViewController.mView);
        try {
            this.mWindowManager.addView(this.mWindow.getDecorView(), this.mWindow.getAttributes());
            updateLifecycleStateLocked();
            this.mStateController.setOverlayActive(true);
            ComponentName dreamComponent = getDreamComponent();
            this.mStateController.setLowLightActive(dreamComponent != null && dreamComponent.equals(this.mLowLightDreamComponent));
            DreamOverlayStateController dreamOverlayStateController2 = this.mStateController;
            boolean z = dreamComponent != null && dreamComponent.equals(this.mHomeControlPanelDreamComponent);
            dreamOverlayStateController2.getClass();
            dreamOverlayStateController2.modifyState(z ? 2 : 1, 64);
            this.mUiEventLogger.log(DreamOverlayEvent.DREAM_OVERLAY_COMPLETE_START);
            DreamOverlayCallbackController dreamOverlayCallbackController = this.mDreamOverlayCallbackController;
            dreamOverlayCallbackController.isDreaming = true;
            Iterator it = dreamOverlayCallbackController.callbacks.iterator();
            while (it.hasNext()) {
                ((DreamOverlayCallbackController.Callback) it.next()).onStartDream();
            }
            this.mStarted = true;
            this.mEnded = false;
            this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardCallback);
            if (this.mStarted && !this.mCommunalSettingsInteractor.repository.getV2FlagEnabled()) {
                redirectWake(this.mCommunalAvailable);
            }
            updateGestureBlockingLocked();
        } catch (WindowManager.BadTokenException e) {
            Log.e("DreamOverlayService", "Dream activity window invalid: " + layoutParams.packageName, e);
            this.mResetHandler.reset(new DreamOverlayService$$ExternalSyntheticLambda5(), "couldn't add window while starting");
        }
    }

    public final void onWakeRequested() {
        this.mUiEventLogger.log(CommunalUiEvent.DREAM_TO_COMMUNAL_HUB_DREAM_AWAKE_START);
        CommunalSceneInteractor.changeScene$default(this.mCommunalInteractor.communalSceneInteractor, CommunalScenes.Communal, "dream wake requested", this.mCommunalSettingsInteractor.repository.getV2FlagEnabled() ? CommunalTransitionKeys.SimpleFade : null, null, 8);
    }

    public final void onWakeUp() {
        if (this.mDreamOverlayContainerViewController != null) {
            DreamOverlayCallbackController dreamOverlayCallbackController = this.mDreamOverlayCallbackController;
            if (dreamOverlayCallbackController.isDreaming) {
                dreamOverlayCallbackController.isDreaming = false;
                Iterator it = dreamOverlayCallbackController.callbacks.iterator();
                while (it.hasNext()) {
                    ((DreamOverlayCallbackController.Callback) it.next()).onWakeUp();
                }
            }
            DreamOverlayContainerViewController dreamOverlayContainerViewController = this.mDreamOverlayContainerViewController;
            if (dreamOverlayContainerViewController.mWakingUpFromSwipe) {
                return;
            }
            dreamOverlayContainerViewController.mDreamOverlayAnimationsController.cancelAnimations();
        }
    }

    public final void updateGestureBlockingLocked() {
        if (!this.mShadeExpanded && !this.mBouncerShowing && !isDreamInPreviewMode() && !this.mBiometricPromptShowing) {
            this.mGestureInteractor.addGestureBlockedMatcher(DREAM_TYPE_MATCHER, GestureInteractor.Scope.Global);
            return;
        }
        GestureInteractor gestureInteractor = this.mGestureInteractor;
        TaskMatcher.TopActivityType topActivityType = DREAM_TYPE_MATCHER;
        GestureInteractor.Scope scope = GestureInteractor.Scope.Local;
        gestureInteractor.removeGestureBlockedMatcher(topActivityType);
    }

    public final void updateLifecycleStateLocked() {
        LifecycleRegistry lifecycleRegistry = this.mLifecycleRegistry;
        Lifecycle.State state = lifecycleRegistry.state;
        Lifecycle.State state2 = Lifecycle.State.RESUMED;
        if (state == state2 || state == Lifecycle.State.STARTED) {
            if (this.mShadeExpanded || this.mCommunalVisible || this.mBouncerShowing || this.mBiometricPromptShowing) {
                state2 = Lifecycle.State.STARTED;
            }
            lifecycleRegistry.setCurrentState(state2);
        }
    }
}
