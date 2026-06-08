package com.android.systemui.keyguard.domain.interactor;

import android.os.Bundle;
import android.os.IRemoteCallback;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.KeyguardServiceShowLockscreenRepository;
import com.android.systemui.keyguard.data.repository.ShowLockscreenCallback;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardServiceShowLockscreenInteractor implements CoreStartable {
    public final CoroutineScope backgroundScope;
    public final KeyguardEnabledInteractor keyguardEnabledInteractor;
    public final KeyguardServiceShowLockscreenRepository repository;
    public final SelectedUserInteractor selectedUserInteractor;
    public final SharedFlowImpl showNowEvents = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
    public final UserTracker userTracker;
    public final Lazy wmLockscreenVisibilityInteractor;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01501 implements FlowCollector {
            public /* synthetic */ KeyguardServiceShowLockscreenInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ArrayList arrayList;
                if (((Boolean) ((Pair) obj).component1()).booleanValue()) {
                    KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor = this.this$0;
                    synchronized (keyguardServiceShowLockscreenInteractor.repository.showLockscreenCallbacks) {
                        arrayList = new ArrayList(keyguardServiceShowLockscreenInteractor.repository.showLockscreenCallbacks);
                        keyguardServiceShowLockscreenInteractor.repository.showLockscreenCallbacks.clear();
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj2 = arrayList.get(i);
                        i++;
                        ShowLockscreenCallback showLockscreenCallback = (ShowLockscreenCallback) obj2;
                        showLockscreenCallback.getClass();
                        if (keyguardServiceShowLockscreenInteractor.selectedUserInteractor.getSelectedUserId() != 0) {
                            Log.i("ShowLockscreenInteractor", "Not notifying lockNowCallback due to user mismatch");
                            break;
                        }
                        Log.i("ShowLockscreenInteractor", "Notifying lockNowCallback");
                        try {
                            showLockscreenCallback.getClass();
                            IRemoteCallback iRemoteCallback = null;
                            iRemoteCallback.sendResult((Bundle) null);
                        } catch (RemoteException e) {
                            Log.e("ShowLockscreenInteractor", "Could not issue LockNowCallback sendResult", e);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardServiceShowLockscreenInteractor.this.new AnonymousClass1(continuation);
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
                DistinctFlowImpl distinctFlowImpl = ((WindowManagerLockscreenVisibilityInteractor) KeyguardServiceShowLockscreenInteractor.this.wmLockscreenVisibilityInteractor.get()).lockscreenVisibility;
                KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor = KeyguardServiceShowLockscreenInteractor.this;
                C01501 c01501 = new C01501();
                c01501.this$0 = keyguardServiceShowLockscreenInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (distinctFlowImpl.collect(c01501, this) == coroutineSingletons) {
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

    public KeyguardServiceShowLockscreenInteractor(CoroutineScope coroutineScope, SelectedUserInteractor selectedUserInteractor, KeyguardServiceShowLockscreenRepository keyguardServiceShowLockscreenRepository, UserTracker userTracker, Lazy lazy, KeyguardEnabledInteractor keyguardEnabledInteractor) {
        this.backgroundScope = coroutineScope;
        this.selectedUserInteractor = selectedUserInteractor;
        this.repository = keyguardServiceShowLockscreenRepository;
        this.userTracker = userTracker;
        this.wmLockscreenVisibilityInteractor = lazy;
        this.keyguardEnabledInteractor = keyguardEnabledInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(null), 3);
    }
}
