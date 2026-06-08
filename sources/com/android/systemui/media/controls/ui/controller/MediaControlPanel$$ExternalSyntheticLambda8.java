package com.android.systemui.media.controls.ui.controller;

import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.util.Log;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaControlPanel mediaControlPanel = this.f$0;
                MediaController mediaController = (MediaController) this.f$1;
                SeekBarViewModel seekBarViewModel = mediaControlPanel.mSeekBarViewModel;
                seekBarViewModel.setController(mediaController);
                MediaController mediaController2 = seekBarViewModel.controller;
                seekBarViewModel.playbackState = mediaController2 != null ? mediaController2.getPlaybackState() : null;
                MediaController mediaController3 = seekBarViewModel.controller;
                Pair enabledStateAndDuration = seekBarViewModel.getEnabledStateAndDuration(mediaController3 != null ? mediaController3.getMetadata() : null);
                boolean zBooleanValue = ((Boolean) enabledStateAndDuration.component1()).booleanValue();
                int iIntValue = ((Number) enabledStateAndDuration.component2()).intValue();
                PlaybackState playbackState = seekBarViewModel.playbackState;
                boolean z = ((playbackState != null ? playbackState.getActions() : 0L) & 256) != 0;
                PlaybackState playbackState2 = seekBarViewModel.playbackState;
                Integer numValueOf = playbackState2 != null ? Integer.valueOf((int) playbackState2.getPosition()) : null;
                PlaybackState playbackState3 = seekBarViewModel.playbackState;
                seekBarViewModel.set_data(new SeekBarViewModel.Progress(zBooleanValue, z, NotificationMediaManager.isPlayingState(playbackState3 != null ? playbackState3.getState() : 0), seekBarViewModel.scrubbing, numValueOf, iIntValue, seekBarViewModel.listening));
                seekBarViewModel.checkIfPollingNeeded(false);
                break;
            default:
                MediaControlPanel mediaControlPanel2 = this.f$0;
                MediaData mediaData = (MediaData) this.f$1;
                if (mediaControlPanel2.mKey == null) {
                    Log.w("MediaControlPanel", "Dismiss media with null notification. Token uid=" + mediaData.token.getUid());
                } else {
                    mediaControlPanel2.closeGuts(false);
                    if (!((MediaDataManager) mediaControlPanel2.mMediaDataManagerLazy.get()).dismissMediaData(mediaControlPanel2.mKey, 334L, true)) {
                        Log.w("MediaControlPanel", "Manager failed to dismiss media " + mediaControlPanel2.mKey);
                        mediaControlPanel2.mMediaCarouselController.removePlayer(false, mediaControlPanel2.mKey, true);
                    }
                }
                break;
        }
    }
}
