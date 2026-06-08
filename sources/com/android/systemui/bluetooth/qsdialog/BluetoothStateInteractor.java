package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.LocalBluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothStateInteractor {
    public final CoroutineDispatcher backgroundDispatcher;
    public final ReadonlyStateFlow bluetoothStateUpdate;
    public final LocalBluetoothManager localBluetoothManager;
    public final BluetoothTileDialogLogger logger;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor$isBluetoothEnabled$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BluetoothStateInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LocalBluetoothAdapter localBluetoothAdapter;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LocalBluetoothManager localBluetoothManager = BluetoothStateInteractor.this.localBluetoothManager;
            boolean z = false;
            if (localBluetoothManager != null && (localBluetoothAdapter = localBluetoothManager.mLocalAdapter) != null && localBluetoothAdapter.mAdapter.isEnabled()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor$setBluetoothEnabled$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06022 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06022(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$value = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BluetoothStateInteractor.this.new C06022(this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06022) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothStateInteractor bluetoothStateInteractor;
            LocalBluetoothManager localBluetoothManager;
            LocalBluetoothAdapter localBluetoothAdapter;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothStateInteractor bluetoothStateInteractor2 = BluetoothStateInteractor.this;
                this.label = 1;
                obj = bluetoothStateInteractor2.isBluetoothEnabled(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean z = this.$value;
            if (zBooleanValue != z && (localBluetoothManager = (bluetoothStateInteractor = BluetoothStateInteractor.this).localBluetoothManager) != null && (localBluetoothAdapter = localBluetoothManager.mLocalAdapter) != null) {
                if (z) {
                    localBluetoothAdapter.mAdapter.enable();
                } else {
                    localBluetoothAdapter.mAdapter.disable();
                }
                bluetoothStateInteractor.logger.logBluetoothState(BluetoothStateStage.BLUETOOTH_STATE_VALUE_SET, String.valueOf(z));
            }
            return Unit.INSTANCE;
        }
    }

    public BluetoothStateInteractor(LocalBluetoothManager localBluetoothManager, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.localBluetoothManager = localBluetoothManager;
        this.logger = bluetoothTileDialogLogger;
        this.backgroundDispatcher = coroutineDispatcher;
        this.bluetoothStateUpdate = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new BluetoothStateInteractor$bluetoothStateUpdate$1(this, null)), new BluetoothStateInteractor$bluetoothStateUpdate$2(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
    }

    public final Object isBluetoothEnabled(ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuationImpl);
    }

    public final Object setBluetoothEnabled(boolean z, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C06022(z, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
