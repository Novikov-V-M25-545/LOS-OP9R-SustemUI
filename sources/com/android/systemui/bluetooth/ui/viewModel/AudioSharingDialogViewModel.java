package com.android.systemui.bluetooth.ui.viewModel;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor;
import com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingDialogViewModel {
    public final AudioSharingInteractor audioSharingInteractor;
    public final CachedBluetoothDevice cachedBluetoothDevice;
    public final Context context;
    public final CoroutineScope coroutineScope;
    public final Flow dialogState;
    public final LocalBluetoothManager localBluetoothManager;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$shareAudioClicked$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingDialogViewModel.this.new AnonymousClass1(continuation);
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
                AudioSharingInteractor audioSharingInteractor = AudioSharingDialogViewModel.this.audioSharingInteractor;
                this.label = 1;
                if (audioSharingInteractor.startAudioSharing(this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$switchActiveClicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06041 extends SuspendLambda implements Function2 {
        int label;

        public C06041(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingDialogViewModel.this.new C06041(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06041) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioSharingDialogViewModel audioSharingDialogViewModel = AudioSharingDialogViewModel.this;
                AudioSharingInteractor audioSharingInteractor = audioSharingDialogViewModel.audioSharingInteractor;
                CachedBluetoothDevice cachedBluetoothDevice = audioSharingDialogViewModel.cachedBluetoothDevice;
                this.label = 1;
                if (audioSharingInteractor.switchActive(cachedBluetoothDevice, this) == coroutineSingletons) {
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

    public AudioSharingDialogViewModel(DeviceItemInteractor deviceItemInteractor, AudioSharingInteractor audioSharingInteractor, Context context, LocalBluetoothManager localBluetoothManager, CachedBluetoothDevice cachedBluetoothDevice, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.audioSharingInteractor = audioSharingInteractor;
        this.context = context;
        this.localBluetoothManager = localBluetoothManager;
        this.cachedBluetoothDevice = cachedBluetoothDevice;
        this.coroutineScope = coroutineScope;
        ReadonlySharedFlow readonlySharedFlow = deviceItemInteractor.deviceItemUpdateRequest;
        AudioSharingDialogViewModel$special$$inlined$map$1 audioSharingDialogViewModel$special$$inlined$map$1 = new AudioSharingDialogViewModel$special$$inlined$map$1();
        audioSharingDialogViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlySharedFlow;
        audioSharingDialogViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.dialogState = FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowKt.onStart(audioSharingDialogViewModel$special$$inlined$map$1, new AudioSharingDialogViewModel$dialogState$2(this, null)), coroutineDispatcher));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState.Show access$createShowState(com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel r4, com.android.settingslib.bluetooth.CachedBluetoothDevice r5) {
        /*
            com.android.settingslib.bluetooth.LocalBluetoothManager r0 = r4.localBluetoothManager
            if (r0 == 0) goto L2d
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r1 = r0.mProfileManager
            if (r1 == 0) goto L2d
            com.android.settingslib.bluetooth.LeAudioProfile r1 = r1.mLeAudioProfile
            if (r1 == 0) goto L2d
            java.util.List r1 = r1.getActiveDevices()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            android.bluetooth.BluetoothDevice r1 = (android.bluetooth.BluetoothDevice) r1
            if (r1 == 0) goto L2d
            com.android.settingslib.bluetooth.CachedBluetoothDeviceManager r0 = r0.mCachedDeviceManager
            if (r0 == 0) goto L29
            com.android.settingslib.bluetooth.CachedBluetoothDevice r0 = r0.findDevice(r1)
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.getName()
            goto L2a
        L29:
            r0 = 0
        L2a:
            if (r0 == 0) goto L2d
            goto L2f
        L2d:
            java.lang.String r0 = ""
        L2f:
            java.lang.String r5 = r5.getName()
            com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState$Show r1 = new com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState$Show
            android.content.Context r2 = r4.context
            r3 = 2131954056(0x7f130988, float:1.95446E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r5, r0}
            java.lang.String r0 = r2.getString(r3, r0)
            android.content.Context r4 = r4.context
            r2 = 2131954057(0x7f130989, float:1.9544602E38)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r4 = r4.getString(r2, r5)
            r1.<init>()
            r1.subtitle = r0
            r1.switchButtonText = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel.access$createShowState(com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel, com.android.settingslib.bluetooth.CachedBluetoothDevice):com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState$Show");
    }

    public final void shareAudioClicked() {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final void switchActiveClicked() {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new C06041(null), 7);
    }
}
