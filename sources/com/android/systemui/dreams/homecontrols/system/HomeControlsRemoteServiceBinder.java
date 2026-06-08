package com.android.systemui.dreams.homecontrols.system;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.controls.settings.ControlsSettingsRepositoryImpl;
import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy;
import com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener;
import com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener$Stub$Proxy;
import com.android.systemui.dreams.homecontrols.system.domain.interactor.HomeControlsComponentInteractor;
import com.android.systemui.log.core.Logger;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HomeControlsRemoteServiceBinder extends Binder implements LifecycleOwner, IHomeControlsRemoteProxy {
    public static final /* synthetic */ int $r8$clinit = 0;
    public /* synthetic */ LifecycleOwner $$delegate_0;
    public CoroutineContext bgContext;
    public AtomicInteger callbackCount;
    public HomeControlsRemoteServiceBinder$callbacks$1 callbacks;
    public StandaloneCoroutine collectionJob;
    public ControlsSettingsRepository controlsSettingsRepository;
    public HomeControlsComponentInteractor homeControlsComponentInteractor;
    public DreamLogger logger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        HomeControlsRemoteServiceBinder create(LifecycleOwner lifecycleOwner);
    }

    /* JADX INFO: renamed from: com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder$registerListenerForCurrentUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder$registerListenerForCurrentUser$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01271 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ HomeControlsRemoteServiceBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01271(HomeControlsRemoteServiceBinder homeControlsRemoteServiceBinder, Continuation continuation) {
                super(3, continuation);
                this.this$0 = homeControlsRemoteServiceBinder;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                C01271 c01271 = new C01271(this.this$0, (Continuation) obj3);
                c01271.L$0 = (ComponentName) obj;
                c01271.Z$0 = zBooleanValue;
                Unit unit = Unit.INSTANCE;
                c01271.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ComponentName componentName = (ComponentName) this.L$0;
                boolean z = this.Z$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                HomeControlsRemoteServiceBinder$callbacks$1 homeControlsRemoteServiceBinder$callbacks$1 = this.this$0.callbacks;
                int iBeginBroadcast = homeControlsRemoteServiceBinder$callbacks$1.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        try {
                            ((IOnControlsSettingsChangeListener) homeControlsRemoteServiceBinder$callbacks$1.getBroadcastItem(i)).onControlsSettingsChanged(componentName, z);
                        } catch (RemoteException e) {
                            Log.e("HomeControlsRemoteServiceBinder", "Error notifying callback", e);
                        }
                    } catch (Throwable th) {
                        homeControlsRemoteServiceBinder$callbacks$1.finishBroadcast();
                        throw th;
                    }
                }
                homeControlsRemoteServiceBinder$callbacks$1.finishBroadcast();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = HomeControlsRemoteServiceBinder.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HomeControlsRemoteServiceBinder homeControlsRemoteServiceBinder = HomeControlsRemoteServiceBinder.this;
            FlowKt.launchIn(FlowKt.flowCombine(homeControlsRemoteServiceBinder.homeControlsComponentInteractor.panelComponent, ((ControlsSettingsRepositoryImpl) homeControlsRemoteServiceBinder.controlsSettingsRepository).allowActionOnTrivialControlsInLockscreen, new C01271(homeControlsRemoteServiceBinder, null)), coroutineScope);
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.$$delegate_0.getLifecycle();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy");
            return true;
        }
        IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener = null;
        IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener2 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOnControlsSettingsChangeListener)) {
                    IOnControlsSettingsChangeListener$Stub$Proxy iOnControlsSettingsChangeListener$Stub$Proxy = new IOnControlsSettingsChangeListener$Stub$Proxy();
                    iOnControlsSettingsChangeListener$Stub$Proxy.mRemote = strongBinder;
                    iOnControlsSettingsChangeListener = iOnControlsSettingsChangeListener$Stub$Proxy;
                } else {
                    iOnControlsSettingsChangeListener = (IOnControlsSettingsChangeListener) iInterfaceQueryLocalInterface;
                }
            }
            parcel.enforceNoDataAvail();
            registerListenerForCurrentUser(iOnControlsSettingsChangeListener);
            return true;
        }
        if (i != 2) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener");
            if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IOnControlsSettingsChangeListener)) {
                IOnControlsSettingsChangeListener$Stub$Proxy iOnControlsSettingsChangeListener$Stub$Proxy2 = new IOnControlsSettingsChangeListener$Stub$Proxy();
                iOnControlsSettingsChangeListener$Stub$Proxy2.mRemote = strongBinder2;
                iOnControlsSettingsChangeListener2 = iOnControlsSettingsChangeListener$Stub$Proxy2;
            } else {
                iOnControlsSettingsChangeListener2 = (IOnControlsSettingsChangeListener) iInterfaceQueryLocalInterface2;
            }
        }
        parcel.enforceNoDataAvail();
        unregisterListenerForCurrentUser(iOnControlsSettingsChangeListener2);
        return true;
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
    public final void registerListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
        if (iOnControlsSettingsChangeListener == null) {
            return;
        }
        Logger.d$default(this.logger, "Register listener", null, 2, null);
        boolean zRegister = register(iOnControlsSettingsChangeListener);
        if (zRegister && this.callbackCount.getAndIncrement() == 0) {
            Logger.d$default(this.logger, "Starting collection", null, 2, null);
            this.collectionJob = BuildersKt.launch$default(LifecycleKt.getCoroutineScope(this.$$delegate_0.getLifecycle()), this.bgContext, null, new AnonymousClass1(null), 2);
        } else if (zRegister) {
            try {
                iOnControlsSettingsChangeListener.onControlsSettingsChanged((ComponentName) this.homeControlsComponentInteractor.panelComponent.$$delegate_0.getValue(), ((Boolean) ((ControlsSettingsRepositoryImpl) this.controlsSettingsRepository).allowActionOnTrivialControlsInLockscreen.$$delegate_0.getValue()).booleanValue());
            } catch (RemoteException e) {
                Log.e("HomeControlsRemoteServiceBinder", "Error notifying callback", e);
            }
        }
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
    public final void unregisterListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
        if (iOnControlsSettingsChangeListener == null) {
            return;
        }
        Logger.d$default(this.logger, "Unregister listener", null, 2, null);
        if (unregister(iOnControlsSettingsChangeListener) && this.callbackCount.decrementAndGet() == 0) {
            Logger.d$default(this.logger, "Cancelling collection due to unregister", null, 2, null);
            StandaloneCoroutine standaloneCoroutine = this.collectionJob;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancel(null);
            }
            this.collectionJob = null;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
