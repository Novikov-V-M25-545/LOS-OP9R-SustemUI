package com.android.systemui.volume.dialog.domain.interactor;

import android.os.Handler;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogCallbacksInteractor {
    public final Handler bgHandler;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 event;
    public final VolumeDialogController volumeDialogController;

    public VolumeDialogCallbacksInteractor(VolumeDialogController volumeDialogController, CoroutineScope coroutineScope, Handler handler) {
        this.volumeDialogController = volumeDialogController;
        this.bgHandler = handler;
        this.event = FlowKt.onStart(FlowKt.shareIn(FlowKt.buffer(FlowKt.callbackFlow(new VolumeDialogCallbacksInteractor$event$1(this, null)), 16, BufferOverflow.DROP_OLDEST), coroutineScope, SharingStarted.Companion.Eagerly, 0), new VolumeDialogCallbacksInteractor$event$2(2, null));
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VolumeDialogEventModelProducer implements VolumeDialogController.Callbacks {
        public ProducerScope scope;
        public /* synthetic */ VolumeDialogCallbacksInteractor this$0;

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onAccessibilityModeChanged(Boolean bool) {
            ProducerScope producerScope = this.scope;
            boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
            VolumeDialogEventModel.AccessibilityModeChanged accessibilityModeChanged = new VolumeDialogEventModel.AccessibilityModeChanged();
            accessibilityModeChanged.showA11yStream = zAreEqual;
            VarHandle.storeStoreFence();
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(accessibilityModeChanged);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final /* bridge */ /* synthetic */ void onCaptionComponentStateChanged(Boolean bool, Boolean bool2) {
            bool.booleanValue();
            bool2.booleanValue();
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final /* bridge */ /* synthetic */ void onCaptionEnabledStateChanged(Boolean bool, Boolean bool2) {
            bool.booleanValue();
            bool2.booleanValue();
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onDismissRequested(int i) {
            ((ProducerCoroutine) this.scope).mo2676trySendJP2dKIU(new VolumeDialogEventModel.DismissRequested(i));
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onLayoutDirectionChanged(int i) {
            ProducerScope producerScope = this.scope;
            VolumeDialogEventModel.LayoutDirectionChanged layoutDirectionChanged = new VolumeDialogEventModel.LayoutDirectionChanged();
            layoutDirectionChanged.layoutDirection = i;
            VarHandle.storeStoreFence();
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(layoutDirectionChanged);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onScreenOff() {
            ((ProducerCoroutine) this.scope).mo2676trySendJP2dKIU(VolumeDialogEventModel.ScreenOff.INSTANCE);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowCsdWarning(int i, int i2) {
            ProducerScope producerScope = this.scope;
            VolumeDialogEventModel.ShowCsdWarning showCsdWarning = new VolumeDialogEventModel.ShowCsdWarning();
            showCsdWarning.csdWarning = i;
            showCsdWarning.durationMs = i2;
            VarHandle.storeStoreFence();
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(showCsdWarning);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowRequested(int i, boolean z, int i2) {
            ProducerScope producerScope = this.scope;
            VolumeDialogEventModel.ShowRequested showRequested = new VolumeDialogEventModel.ShowRequested();
            showRequested.reason = i;
            showRequested.keyguardLocked = z;
            showRequested.lockTaskModeState = i2;
            VarHandle.storeStoreFence();
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(showRequested);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSafetyWarning(int i) {
            ProducerScope producerScope = this.scope;
            VolumeDialogEventModel.ShowSafetyWarning showSafetyWarning = new VolumeDialogEventModel.ShowSafetyWarning();
            showSafetyWarning.flags = i;
            VarHandle.storeStoreFence();
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(showSafetyWarning);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSilentHint() {
            this.this$0.volumeDialogController.setRingerMode(2, false);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowVibrateHint() {
            this.this$0.volumeDialogController.setRingerMode(0, false);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onStateChanged(VolumeDialogController.State state) {
            if (state != null) {
                ProducerScope producerScope = this.scope;
                VolumeDialogEventModel.StateChanged stateChanged = new VolumeDialogEventModel.StateChanged();
                stateChanged.state = state;
                VarHandle.storeStoreFence();
                ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(stateChanged);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onVolumeChangedFromKey() {
            ((ProducerCoroutine) this.scope).mo2676trySendJP2dKIU(VolumeDialogEventModel.VolumeChangedFromKey.INSTANCE);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onConfigurationChanged() {
        }
    }
}
