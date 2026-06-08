package com.android.systemui.bluetooth.ui.viewModel;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor;
import com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingButtonViewModel extends ExclusiveActivatable {
    public ReadonlyStateFlow audioSharingButtonStateUpdate;
    public AudioSharingInteractor audioSharingInteractor;
    public BluetoothStateInteractor bluetoothStateInteractor;
    public DeviceItemInteractor deviceItemInteractor;
    public LocalBluetoothManager localBluetoothManager;
    public StateFlowImpl mutableButtonState;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            AudioSharingButtonViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            AnonymousClass2 anonymousClass2 = AudioSharingButtonViewModel.this.new AnonymousClass2((Continuation) obj4);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.L$0 = (List) obj2;
            anonymousClass2.Z$1 = zBooleanValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                boolean r0 = r4.Z$0
                java.lang.Object r1 = r4.L$0
                java.util.List r1 = (java.util.List) r1
                boolean r2 = r4.Z$1
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r4.label
                if (r3 != 0) goto L80
                kotlin.ResultKt.throwOnFailure(r5)
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel r4 = com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel.this
                r4.getClass()
                if (r0 != 0) goto L19
                goto L7d
            L19:
                if (r2 == 0) goto L25
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonState$Visible r4 = new com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonState$Visible
                r5 = 2131954054(0x7f130986, float:1.9544596E38)
                r0 = 1
                r4.<init>(r5, r0)
                return r4
            L25:
                if (r1 == 0) goto L2e
                boolean r5 = r1.isEmpty()
                if (r5 == 0) goto L2e
                goto L49
            L2e:
                java.util.Iterator r5 = r1.iterator()
            L32:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L49
                java.lang.Object r0 = r5.next()
                com.android.systemui.bluetooth.qsdialog.DeviceItem r0 = (com.android.systemui.bluetooth.qsdialog.DeviceItem) r0
                com.android.settingslib.bluetooth.CachedBluetoothDevice r0 = r0.cachedBluetoothDevice
                com.android.settingslib.bluetooth.LocalBluetoothManager r2 = r4.localBluetoothManager
                boolean r0 = com.android.settingslib.bluetooth.BluetoothUtils.hasConnectedBroadcastSource(r0, r2)
                if (r0 == 0) goto L32
                goto L7d
            L49:
                if (r1 == 0) goto L52
                boolean r4 = r1.isEmpty()
                if (r4 == 0) goto L52
                goto L7d
            L52:
                java.util.Iterator r4 = r1.iterator()
            L56:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L7d
                java.lang.Object r5 = r4.next()
                com.android.systemui.bluetooth.qsdialog.DeviceItem r5 = (com.android.systemui.bluetooth.qsdialog.DeviceItem) r5
                com.android.settingslib.bluetooth.CachedBluetoothDevice r5 = r5.cachedBluetoothDevice
                com.android.settingslib.bluetooth.LocalBluetoothProfileManager r0 = r5.mProfileManager
                com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant r0 = r0.mLeAudioBroadcastAssistant
                if (r0 == 0) goto L56
                android.bluetooth.BluetoothDevice r5 = r5.mDevice
                int r5 = r0.getConnectionStatus(r5)
                r0 = 2
                if (r5 != r0) goto L56
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonState$Visible r4 = new com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonState$Visible
                r5 = 2131954052(0x7f130984, float:1.9544592E38)
                r0 = 0
                r4.<init>(r5, r0)
                return r4
            L7d:
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonState$Gone r4 = com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonState.Gone.INSTANCE
                return r4
            L80:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ AudioSharingButtonViewModel this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.this$0.mutableButtonState.setValue((AudioSharingButtonState) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$1 r0 = (com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$1 r0 = new com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r9 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r9
            r0.<init>(r9)
        L1a:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L30:
            kotlin.KotlinNothingValueException r8 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r9)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6c
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor r9 = r8.bluetoothStateInteractor
            kotlinx.coroutines.flow.ReadonlyStateFlow r9 = r9.bluetoothStateUpdate
            com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor r2 = r8.deviceItemInteractor
            kotlinx.coroutines.flow.SharedFlowImpl r2 = r2.mutableDeviceItemUpdate
            kotlinx.coroutines.flow.ReadonlySharedFlow r5 = new kotlinx.coroutines.flow.ReadonlySharedFlow
            r5.<init>(r2)
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor r2 = r8.audioSharingInteractor
            kotlinx.coroutines.flow.Flow r2 = r2.isAudioSharingOn()
            com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$2 r6 = new com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$2
            r7 = 0
            r6.<init>(r7)
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r9 = kotlinx.coroutines.flow.FlowKt.combine(r9, r5, r2, r6)
            com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$3 r2 = new com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel$onActivated$3
            r2.<init>()
            r2.this$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r8 = r9.collect(r2, r0)
            if (r8 != r1) goto L6c
            return r1
        L6c:
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
