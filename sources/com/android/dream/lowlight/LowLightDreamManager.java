package com.android.dream.lowlight;

import android.app.DreamManager;
import android.content.ComponentName;
import android.util.Log;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightDreamManager {
    public static final boolean DEBUG = Log.isLoggable("LowLightDreamManager", 3);
    public final ContextScope coroutineScope;
    public final DreamManager dreamManager;
    public final ComponentName lowLightDreamComponent;
    public final LowLightTransitionCoordinator lowLightTransitionCoordinator;
    public int mAmbientLightMode;
    public final long mLowLightTransitionTimeout;
    public StandaloneCoroutine mTransitionJob;

    /* JADX INFO: renamed from: com.android.dream.lowlight.LowLightDreamManager$setAmbientLightMode$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $shouldEnterLowLight;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$shouldEnterLowLight = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LowLightDreamManager.this.new AnonymousClass1(this.$shouldEnterLowLight, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LowLightDreamManager lowLightDreamManager = LowLightDreamManager.this;
                    LowLightTransitionCoordinator lowLightTransitionCoordinator = lowLightDreamManager.lowLightTransitionCoordinator;
                    long j = lowLightDreamManager.mLowLightTransitionTimeout;
                    boolean z = this.$shouldEnterLowLight;
                    this.label = 1;
                    lowLightTransitionCoordinator.getClass();
                    Object objM2670withTimeoutKLykuaI = TimeoutKt.m2670withTimeoutKLykuaI(j, new LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1(null, z, lowLightTransitionCoordinator), this);
                    if (objM2670withTimeoutKLykuaI != coroutineSingletons) {
                        objM2670withTimeoutKLykuaI = unit;
                    }
                    if (objM2670withTimeoutKLykuaI == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (TimeoutCancellationException e) {
                Log.e("LowLightDreamManager", "timed out while waiting for low light animation", e);
            } catch (CancellationException unused) {
                Log.w("LowLightDreamManager", "low light transition animation cancelled");
            }
            LowLightDreamManager lowLightDreamManager2 = LowLightDreamManager.this;
            lowLightDreamManager2.dreamManager.setSystemDreamComponent(this.$shouldEnterLowLight ? lowLightDreamManager2.lowLightDreamComponent : null);
            return unit;
        }
    }

    public LowLightDreamManager(ContextScope contextScope, DreamManager dreamManager, LowLightTransitionCoordinator lowLightTransitionCoordinator, ComponentName componentName, long j) {
        this.coroutineScope = contextScope;
        this.dreamManager = dreamManager;
        this.lowLightTransitionCoordinator = lowLightTransitionCoordinator;
        this.lowLightDreamComponent = componentName;
        this.mLowLightTransitionTimeout = DurationKt.toDuration(j, DurationUnit.MILLISECONDS);
    }

    public final void setAmbientLightMode(int i) {
        int i2 = this.mAmbientLightMode;
        if (i2 == i) {
            return;
        }
        if (DEBUG) {
            Log.d("LowLightDreamManager", "ambient light mode changed from " + i2 + " to " + i);
        }
        this.mAmbientLightMode = i;
        boolean z = i == 2;
        StandaloneCoroutine standaloneCoroutine = this.mTransitionJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.mTransitionJob = BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(z, null), 3);
    }
}
