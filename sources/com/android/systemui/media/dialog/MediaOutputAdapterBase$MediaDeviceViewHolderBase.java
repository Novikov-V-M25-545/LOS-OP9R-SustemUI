package com.android.systemui.media.dialog;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.PowerExemptionManager;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.settingslib.media.MediaDevice;
import com.android.settingslib.utils.ThreadUtils;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaOutputAdapterBase$MediaDeviceViewHolderBase extends RecyclerView.ViewHolder {
    public final Context mContext;
    public final /* synthetic */ MediaOutputAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaOutputAdapterBase$MediaDeviceViewHolderBase(MediaOutputAdapter mediaOutputAdapter, View view, Context context) {
        super(view);
        this.this$0 = mediaOutputAdapter;
        this.mContext = context;
    }

    public final void onItemClick(MediaDevice mediaDevice) {
        MediaDevice currentConnectedDevice = this.this$0.mController.mLocalMediaManager.getCurrentConnectedDevice();
        if (currentConnectedDevice == null || !MediaDevice.Api34Impl.isHostForOngoingSession(currentConnectedDevice.mRlpItem)) {
            transferOutput(mediaDevice);
        } else {
            showCustomEndSessionDialog(mediaDevice);
        }
    }

    public void showCustomEndSessionDialog(MediaDevice mediaDevice) {
        Context context = this.mContext;
        MediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda0 mediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda0 = new MediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda0();
        mediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda0.f$0 = this;
        mediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda0.f$1 = mediaDevice;
        VarHandle.storeStoreFence();
        MediaSwitchingController mediaSwitchingController = this.this$0.mController;
        int colorButtonBackground = mediaSwitchingController.mMediaOutputColorSchemeLegacy.getColorButtonBackground();
        int colorItemContent = mediaSwitchingController.mMediaOutputColorSchemeLegacy.getColorItemContent();
        MediaSessionReleaseDialog mediaSessionReleaseDialog = new MediaSessionReleaseDialog(R.style.Theme_SystemUI_Dialog_Media, context, true);
        mediaSessionReleaseDialog.mContext = mediaSessionReleaseDialog.getContext();
        MediaSessionReleaseDialog$$ExternalSyntheticLambda0 mediaSessionReleaseDialog$$ExternalSyntheticLambda0 = new MediaSessionReleaseDialog$$ExternalSyntheticLambda0();
        mediaSessionReleaseDialog$$ExternalSyntheticLambda0.f$0 = mediaSessionReleaseDialog;
        mediaSessionReleaseDialog$$ExternalSyntheticLambda0.f$1 = mediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        mediaSessionReleaseDialog.mPositiveButtonListener = mediaSessionReleaseDialog$$ExternalSyntheticLambda0;
        mediaSessionReleaseDialog.mButtonColorFilter = new PorterDuffColorFilter(colorButtonBackground, PorterDuff.Mode.SRC_IN);
        mediaSessionReleaseDialog.mIconColor = colorItemContent;
        VarHandle.storeStoreFence();
        mediaSessionReleaseDialog.show();
    }

    public final void transferOutput(MediaDevice mediaDevice) {
        String str;
        MediaOutputAdapter mediaOutputAdapter = this.this$0;
        MediaSwitchingController mediaSwitchingController = mediaOutputAdapter.mController;
        if (mediaSwitchingController.isAnyDeviceTransferring()) {
            return;
        }
        if (mediaOutputAdapter.isCurrentlyConnected(mediaDevice)) {
            Log.d("MediaOutputAdapterBase", "This device is already connected! : " + mediaDevice.getName());
            return;
        }
        PowerExemptionManager powerExemptionManager = mediaSwitchingController.mPowerExemptionManager;
        if (powerExemptionManager == null || (str = mediaSwitchingController.mPackageName) == null) {
            Log.w("MediaSwitchingController", "powerExemptionManager or package name is null");
        } else {
            powerExemptionManager.addToTemporaryAllowList(str, 325, "mediaoutput:remote_transfer", 20000L);
        }
        mediaOutputAdapter.mCurrentActivePosition = -1;
        mediaSwitchingController.mInfoMediaManager.getClass();
        if (mediaDevice.mState != 1) {
            mediaDevice.mState = 1;
        }
        MediaOutputMetricLogger mediaOutputMetricLogger = mediaSwitchingController.mMetricLogger;
        mediaOutputMetricLogger.mSourceDevice = mediaSwitchingController.mLocalMediaManager.getCurrentConnectedDevice();
        mediaOutputMetricLogger.mTargetDevice = mediaDevice;
        if (MediaOutputMetricLogger.DEBUG) {
            Log.d("MediaOutputMetricLogger", "updateOutputEndPoints - source:" + mediaOutputMetricLogger.mSourceDevice.toString() + " target:" + mediaOutputMetricLogger.mTargetDevice.toString());
        }
        MediaSwitchingController$$ExternalSyntheticLambda5 mediaSwitchingController$$ExternalSyntheticLambda5 = new MediaSwitchingController$$ExternalSyntheticLambda5();
        mediaSwitchingController$$ExternalSyntheticLambda5.f$0 = mediaSwitchingController;
        mediaSwitchingController$$ExternalSyntheticLambda5.f$1 = mediaDevice;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(mediaSwitchingController$$ExternalSyntheticLambda5);
        mediaOutputAdapter.notifyDataSetChanged();
    }
}
