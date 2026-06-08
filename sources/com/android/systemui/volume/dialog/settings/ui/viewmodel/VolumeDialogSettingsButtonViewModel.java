package com.android.systemui.volume.dialog.settings.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.airbnb.lottie.LottieDrawable;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.volume.dialog.settings.domain.VolumeDialogSettingsButtonInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor;
import com.android.systemui.volume.panel.shared.model.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSettingsButtonViewModel {
    public final Context context;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 drawables;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 icon;
    public final VolumeDialogSettingsButtonInteractor interactor;
    public final ReadonlyStateFlow isVisible;
    public final MediaDeviceSessionInteractor mediaDeviceSessionInteractor;
    public final UiEventLogger uiEventLogger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Drawables {
        public Drawable idle;
        public LottieDrawable playing;
        public LottieDrawable start;
        public LottieDrawable stop;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Drawables)) {
                return false;
            }
            Drawables drawables = (Drawables) obj;
            return Intrinsics.areEqual(this.start, drawables.start) && Intrinsics.areEqual(this.playing, drawables.playing) && Intrinsics.areEqual(this.stop, drawables.stop) && Intrinsics.areEqual(this.idle, drawables.idle);
        }

        public final int hashCode() {
            return this.idle.hashCode() + ((this.stop.hashCode() + ((this.playing.hashCode() + (this.start.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "Drawables(start=" + this.start + ", playing=" + this.playing + ", stop=" + this.stop + ", idle=" + this.idle + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PlaybackStates {
        public final boolean isCurrentActive;
        public final Boolean isPreviousActive;

        public PlaybackStates(Boolean bool, boolean z) {
            this.isPreviousActive = bool;
            this.isCurrentActive = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlaybackStates)) {
                return false;
            }
            PlaybackStates playbackStates = (PlaybackStates) obj;
            return Intrinsics.areEqual(this.isPreviousActive, playbackStates.isPreviousActive) && this.isCurrentActive == playbackStates.isCurrentActive;
        }

        public final int hashCode() {
            Boolean bool = this.isPreviousActive;
            return Boolean.hashCode(this.isCurrentActive) + ((bool == null ? 0 : bool.hashCode()) * 31);
        }

        public final String toString() {
            return "PlaybackStates(isPreviousActive=" + this.isPreviousActive + ", isCurrentActive=" + this.isCurrentActive + ")";
        }
    }

    public VolumeDialogSettingsButtonViewModel(Context context, CoroutineContext coroutineContext, CoroutineScope coroutineScope, MediaOutputInteractor mediaOutputInteractor, MediaDeviceSessionInteractor mediaDeviceSessionInteractor, VolumeDialogSettingsButtonInteractor volumeDialogSettingsButtonInteractor, UiEventLogger uiEventLogger) {
        this.context = context;
        this.mediaDeviceSessionInteractor = mediaDeviceSessionInteractor;
        this.interactor = volumeDialogSettingsButtonInteractor;
        this.uiEventLogger = uiEventLogger;
        this.drawables = FlowKt.filterNotNull(FlowKt.stateIn(FlowKt.flowOn(FlowKt.buffer$default(FlowKt.flow(new VolumeDialogSettingsButtonViewModel$drawables$1(this, null)), 0, 3), coroutineContext), coroutineScope, SharingStarted.Companion.Eagerly, null));
        this.isVisible = volumeDialogSettingsButtonInteractor.isVisible;
        this.icon = FlowKt.filterNotNull(FlowKt.runningFold(FlowKt.flow(new VolumeDialogSettingsButtonViewModel$special$$inlined$transform$1(FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(FlowKt.buffer(FlowKt.filterNotNull(FlowKt.runningFold(FlowKt.transformLatest(ResultKt.filterData(mediaOutputInteractor.defaultActiveMediaSession), new VolumeDialogSettingsButtonViewModel$special$$inlined$flatMapLatest$1(this, null)), null, new VolumeDialogSettingsButtonViewModel$icon$2(3, null))), 1, BufferOverflow.DROP_OLDEST), new VolumeDialogSettingsButtonViewModel$$ExternalSyntheticLambda0(), FlowKt__DistinctKt.defaultAreEquivalent), null, this)), null, new VolumeDialogSettingsButtonViewModel$icon$5(3, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$emitDrawables(com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel r10, kotlinx.coroutines.flow.FlowCollector r11, com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel.PlaybackStates r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel.access$emitDrawables(com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel, kotlinx.coroutines.flow.FlowCollector, com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel$PlaybackStates, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
