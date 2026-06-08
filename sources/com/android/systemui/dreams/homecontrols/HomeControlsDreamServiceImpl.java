package com.android.systemui.dreams.homecontrols;

import android.os.PowerManager;
import android.service.dreams.DreamService;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dreams.homecontrols.service.TaskFragmentComponent;
import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.util.wakelock.WakeLock;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HomeControlsDreamServiceImpl implements LifecycleOwner {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long ACTIVITY_RESTART_DELAY;
    public /* synthetic */ LifecycleOwner $$delegate_0;
    public HomeControlsDataSource dataSource;
    public DreamLogger logger;
    public PowerManager powerManager;
    public DreamService service;
    public SystemClock systemClock;
    public TaskFragmentComponent taskFragmentComponent;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass162 taskFragmentFactory;
    public Lazy wakeLock$delegate;
    public WakeLock.Builder wakeLockBuilder;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        HomeControlsDreamServiceImpl create(DreamService dreamService, LifecycleOwner lifecycleOwner);
    }

    /* JADX INFO: renamed from: com.android.systemui.dreams.homecontrols.HomeControlsDreamServiceImpl$endDream$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HomeControlsDreamServiceImpl.this.new AnonymousClass1(continuation);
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
                long j = HomeControlsDreamServiceImpl.ACTIVITY_RESTART_DELAY;
                this.label = 1;
                if (DelayKt.m2668delayVtjQ1oo(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HomeControlsDreamServiceImpl homeControlsDreamServiceImpl = HomeControlsDreamServiceImpl.this;
            int i2 = HomeControlsDreamServiceImpl.$r8$clinit;
            BuildersKt.launch$default(LifecycleKt.getCoroutineScope(homeControlsDreamServiceImpl.$$delegate_0.getLifecycle()), null, null, new HomeControlsDreamServiceImpl$launchActivity$1(homeControlsDreamServiceImpl, null), 3);
            return Unit.INSTANCE;
        }
    }

    static {
        int i = Duration.$r8$clinit;
        ACTIVITY_RESTART_DELAY = DurationKt.toDuration(334, DurationUnit.MILLISECONDS);
    }

    public final void endDream(boolean z) {
        PowerManager powerManager = this.powerManager;
        ((SystemClockImpl) this.systemClock).getClass();
        powerManager.userActivity(android.os.SystemClock.uptimeMillis(), 0, 1);
        if (!z || !this.service.getRedirectWake()) {
            this.service.finish();
        } else {
            this.service.wakeUp();
            BuildersKt.launch$default(LifecycleKt.getCoroutineScope(this.$$delegate_0.getLifecycle()), null, null, new AnonymousClass1(null), 3);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.$$delegate_0.getLifecycle();
    }
}
