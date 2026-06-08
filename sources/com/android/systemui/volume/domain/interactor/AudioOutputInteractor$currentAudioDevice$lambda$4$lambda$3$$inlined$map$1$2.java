package com.android.systemui.volume.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ AudioOutputInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2$1 r0 = (com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2$1 r0 = new com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r9 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
            java.lang.Object r9 = r0.L$1
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2$1 r9 = (com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2.AnonymousClass1) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto La0
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.flow.FlowCollector r11 = r9.$this_unsafeFlow
            com.android.settingslib.bluetooth.CachedBluetoothDevice r10 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r10
            r2 = 0
            if (r10 == 0) goto L8b
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor r9 = r9.this$0
            r9.getClass()
            com.android.systemui.volume.domain.model.AudioOutputDevice$Bluetooth r4 = new com.android.systemui.volume.domain.model.AudioOutputDevice$Bluetooth
            java.lang.String r5 = r10.getName()
            com.android.systemui.volume.domain.interactor.DeviceIconInteractor r9 = r9.deviceIconInteractor
            r9.getClass()
            android.bluetooth.BluetoothDevice r6 = r10.mDevice
            com.android.systemui.keyboard.KeyboardUI$BluetoothErrorListener r7 = com.android.settingslib.bluetooth.BluetoothUtils.sErrorListener
            java.lang.String r7 = "settings_ui"
            java.lang.String r8 = "bt_advanced_header_enabled"
            boolean r7 = android.provider.DeviceConfig.getBoolean(r7, r8, r3)
            java.lang.String r8 = "BluetoothUtils"
            if (r7 != 0) goto L68
            java.lang.String r6 = "isAdvancedDetailsHeader: advancedEnabled is false"
            android.util.Log.d(r8, r6)
            goto L7d
        L68:
            boolean r6 = com.android.settingslib.bluetooth.BluetoothUtils.getBooleanMetaData(r6)
            if (r6 == 0) goto L7d
            java.lang.String r6 = "isAdvancedDetailsHeader: untetheredHeadset is true"
            android.util.Log.d(r8, r6)
            android.content.Context r9 = r9.context
            r6 = 2131232641(0x7f080781, float:1.8081397E38)
            android.graphics.drawable.Drawable r9 = r9.getDrawable(r6)
            goto L87
        L7d:
            android.content.Context r9 = r9.context
            android.util.Pair r9 = com.android.settingslib.bluetooth.BluetoothUtils.getBtClassDrawableWithDescription(r9, r10)
            java.lang.Object r9 = r9.first
            android.graphics.drawable.Drawable r9 = (android.graphics.drawable.Drawable) r9
        L87:
            r4.<init>(r5, r9, r10)
            goto L8c
        L8b:
            r4 = r2
        L8c:
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r9 = 0
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r9 = r11.emit(r4, r0)
            if (r9 != r1) goto La0
            return r1
        La0:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
