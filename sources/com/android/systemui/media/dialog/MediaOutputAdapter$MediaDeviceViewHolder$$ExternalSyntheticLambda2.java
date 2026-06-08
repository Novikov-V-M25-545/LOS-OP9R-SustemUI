package com.android.systemui.media.dialog;

import android.util.Log;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.shared.system.SysUiStatsLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ MediaOutputAdapter f$0;
    public /* synthetic */ MediaDevice f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaOutputAdapter mediaOutputAdapter = this.f$0;
        MediaDevice mediaDevice = this.f$1;
        MediaOutputMetricLogger mediaOutputMetricLogger = mediaOutputAdapter.mController.mMetricLogger;
        if (MediaOutputMetricLogger.DEBUG) {
            mediaOutputMetricLogger.getClass();
            Log.d("MediaOutputMetricLogger", "logInteraction - AdjustVolume");
        }
        mediaOutputMetricLogger.getClass();
        SysUiStatsLog.write(1, MediaOutputMetricLogger.getInteractionDeviceType(mediaDevice), mediaOutputMetricLogger.getLoggingPackageName(), mediaDevice.isSuggestedDevice(), mediaDevice.getSuggestionProvider());
        return Unit.INSTANCE;
    }
}
