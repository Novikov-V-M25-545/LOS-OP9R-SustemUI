package com.android.systemui.bluetooth.ui.viewModel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingDialogViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ ReadonlySharedFlow $this_unsafeTransform$inlined;
    public /* synthetic */ AudioSharingDialogViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AudioSharingDialogViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
        
            if (r10.emit(r11, r2) == r3) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel r0 = r9.this$0
                com.android.settingslib.bluetooth.CachedBluetoothDevice r1 = r0.cachedBluetoothDevice
                boolean r2 = r11 instanceof com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L17
                r2 = r11
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1$2$1 r2 = (com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1$2$1 r2 = new com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1$2$1
                r2.<init>(r11)
            L1c:
                java.lang.Object r11 = r2.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r2.label
                r5 = 2
                r6 = 1
                r7 = 0
                if (r4 == 0) goto L5a
                if (r4 == r6) goto L40
                if (r4 != r5) goto L38
                java.lang.Object r9 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r2.L$1
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1$2$1 r9 = (com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lab
            L38:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L40:
                int r9 = r2.I$0
                java.lang.Object r10 = r2.L$6
                kotlin.Unit r10 = (kotlin.Unit) r10
                java.lang.Object r10 = r2.L$5
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                java.lang.Object r10 = r2.L$4
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r4 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r2.L$1
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1$2$1 r4 = (com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r11)
                goto L83
            L5a:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                kotlin.Unit r10 = (kotlin.Unit) r10
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor r10 = r0.audioSharingInteractor
                r2.L$0 = r7
                r2.L$1 = r7
                r2.L$2 = r7
                r2.L$3 = r7
                r2.L$4 = r9
                r2.L$5 = r7
                r2.L$6 = r7
                r11 = 0
                r2.I$0 = r11
                r2.I$1 = r11
                r2.label = r6
                java.lang.Object r10 = r10.isAvailableAudioSharingMediaBluetoothDevice(r1, r2)
                if (r10 != r3) goto L7f
                goto Laa
            L7f:
                r8 = r10
                r10 = r9
                r9 = r11
                r11 = r8
            L83:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto L90
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState$Show r11 = com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel.access$createShowState(r0, r1)
                goto L92
            L90:
                com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState$Hide r11 = com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState.Hide.INSTANCE
            L92:
                r2.L$0 = r7
                r2.L$1 = r7
                r2.L$2 = r7
                r2.L$3 = r7
                r2.L$4 = r7
                r2.L$5 = r7
                r2.L$6 = r7
                r2.I$0 = r9
                r2.label = r5
                java.lang.Object r9 = r10.emit(r11, r2)
                if (r9 != r3) goto Lab
            Laa:
                return r3
            Lab:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlySharedFlow readonlySharedFlow = this.$this_unsafeTransform$inlined;
        AudioSharingDialogViewModel audioSharingDialogViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = audioSharingDialogViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = readonlySharedFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
