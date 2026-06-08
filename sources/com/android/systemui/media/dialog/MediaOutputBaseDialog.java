package com.android.systemui.media.dialog;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.media.INearbyMediaDevicesProvider;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.settingslib.RestrictedLockUtilsInternal;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.InfoMediaManager;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.keyboard.KeyboardUI;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.android.systemui.media.nearby.NearbyMediaDevicesManager;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaOutputBaseDialog extends SystemUIDialog implements MediaSwitchingController.Callback, Window.Callback {
    public MediaOutputAdapter mAdapter;
    public ImageView mAppResourceIcon;
    public MaterialButton mAudioSharingButton;
    public BroadcastSender mBroadcastSender;
    public Flow mButtonsFlow;
    public MaterialButton mConnectDeviceButton;
    public Context mContext;
    public ViewGroup mDeviceListLayout;
    public RecyclerView mDevicesRecyclerView;
    public ViewGroup mDialogFooter;
    View mDialogView;
    public boolean mDismissing;
    public Button mDoneButton;
    public ImageView mHeaderIcon;
    public TextView mHeaderSubtitle;
    public TextView mHeaderTitle;
    public boolean mIncludePlaybackAndAppMetadata;
    public LayoutManagerWrapper mLayoutManager;
    public Handler mMainThreadHandler;
    public LinearLayout mMediaMetadataSectionLayout;
    public MediaSwitchingController mMediaSwitchingController;
    public ViewGroup mQuickAccessShelf;
    public Button mStopButton;

    /* JADX INFO: renamed from: com.android.systemui.media.dialog.MediaOutputBaseDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends RecyclerView.OnScrollListener {
        public /* synthetic */ MediaOutputBaseDialog this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            this.this$0.changeFooterColorForScroll();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LayoutManagerWrapper extends LinearLayoutManager {
        public final /* synthetic */ MediaOutputDialog this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutManagerWrapper(MediaOutputDialog mediaOutputDialog) {
            super(1);
            this.this$0 = mediaOutputDialog;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            MediaSwitchingController mediaSwitchingController = this.this$0.mMediaSwitchingController;
            mediaSwitchingController.mIsRefreshing = false;
            if (mediaSwitchingController.mNeedRefresh) {
                mediaSwitchingController.buildMediaItems(mediaSwitchingController.mCachedMediaDevices);
                MediaOutputBaseDialog mediaOutputBaseDialog = (MediaOutputBaseDialog) mediaSwitchingController.mCallback;
                Handler handler = mediaOutputBaseDialog.mMainThreadHandler;
                MediaOutputBaseDialog$$ExternalSyntheticLambda0 mediaOutputBaseDialog$$ExternalSyntheticLambda0 = new MediaOutputBaseDialog$$ExternalSyntheticLambda0(0);
                mediaOutputBaseDialog$$ExternalSyntheticLambda0.f$0 = mediaOutputBaseDialog;
                VarHandle.storeStoreFence();
                handler.post(mediaOutputBaseDialog$$ExternalSyntheticLambda0);
                mediaSwitchingController.mNeedRefresh = false;
            }
        }
    }

    public static ColorStateList getButtonColorStateList(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_activated}, new int[0]}, new int[]{i2, i});
    }

    public final void changeFooterColorForScroll() {
        int itemCount = this.mLayoutManager.getItemCount();
        LayoutManagerWrapper layoutManagerWrapper = this.mLayoutManager;
        View viewFindOneVisibleChild = layoutManagerWrapper.findOneVisibleChild(layoutManagerWrapper.getChildCount() - 1, -1, true, false);
        this.mDialogFooter.getBackground().setTint(itemCount > 0 && (viewFindOneVisibleChild != null ? RecyclerView.LayoutManager.getPosition(viewFindOneVisibleChild) : -1) != itemCount - 1 ? this.mMediaSwitchingController.mMediaOutputColorScheme.getSurfaceContainerHigh() : this.mMediaSwitchingController.mMediaOutputColorScheme.getSurfaceContainer());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        this.mDismissing = true;
        super.dismiss();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mDialogView = LayoutInflater.from(this.mContext).inflate(com.android.wm.shell.R.layout.media_output_dialog, (ViewGroup) null);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        attributes.setFitInsetsTypes(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
        attributes.setFitInsetsSides(WindowInsets.Side.all());
        attributes.setFitInsetsIgnoringVisibility(true);
        window.setAttributes(attributes);
        window.setContentView(this.mDialogView);
        window.setTitle(this.mContext.getString(com.android.wm.shell.R.string.media_output_dialog_accessibility_title));
        window.setType(2017);
        this.mHeaderTitle = (TextView) this.mDialogView.requireViewById(com.android.wm.shell.R.id.header_title);
        this.mHeaderSubtitle = (TextView) this.mDialogView.requireViewById(com.android.wm.shell.R.id.header_subtitle);
        this.mHeaderIcon = (ImageView) this.mDialogView.requireViewById(com.android.wm.shell.R.id.header_icon);
        this.mQuickAccessShelf = (ViewGroup) this.mDialogView.requireViewById(com.android.wm.shell.R.id.quick_access_shelf);
        this.mConnectDeviceButton = (MaterialButton) this.mDialogView.requireViewById(com.android.wm.shell.R.id.connect_device);
        this.mAudioSharingButton = (MaterialButton) this.mDialogView.requireViewById(com.android.wm.shell.R.id.audio_sharing);
        this.mDevicesRecyclerView = (RecyclerView) this.mDialogView.requireViewById(com.android.wm.shell.R.id.list_result);
        this.mDialogFooter = (ViewGroup) this.mDialogView.requireViewById(com.android.wm.shell.R.id.dialog_footer);
        this.mButtonsFlow = (Flow) this.mDialogView.requireViewById(com.android.wm.shell.R.id.flow_buttons);
        this.mMediaMetadataSectionLayout = (LinearLayout) this.mDialogView.requireViewById(com.android.wm.shell.R.id.media_metadata_section);
        this.mDeviceListLayout = (ViewGroup) this.mDialogView.requireViewById(com.android.wm.shell.R.id.device_list);
        this.mDoneButton = (Button) this.mDialogView.requireViewById(com.android.wm.shell.R.id.done);
        this.mStopButton = (Button) this.mDialogView.requireViewById(com.android.wm.shell.R.id.stop);
        int i = 0;
        boolean z = this.mContext.getResources().getConfiguration().screenHeightDp <= 400;
        ImageView imageView = (ImageView) this.mDialogView.requireViewById(z ? com.android.wm.shell.R.id.app_source_icon_small_screen_height : com.android.wm.shell.R.id.app_source_icon);
        this.mAppResourceIcon = imageView;
        imageView.setVisibility(0);
        this.mMediaMetadataSectionLayout.setVisibility(z ? 8 : 0);
        LayoutManagerWrapper layoutManagerWrapper = this.mLayoutManager;
        layoutManagerWrapper.mAutoMeasure = true;
        this.mDevicesRecyclerView.setLayoutManager(layoutManagerWrapper);
        this.mDevicesRecyclerView.setAdapter(this.mAdapter);
        this.mDevicesRecyclerView.getClass();
        Button button = this.mDoneButton;
        MediaOutputBaseDialog$$ExternalSyntheticLambda1 mediaOutputBaseDialog$$ExternalSyntheticLambda1 = new MediaOutputBaseDialog$$ExternalSyntheticLambda1(1);
        mediaOutputBaseDialog$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        button.setOnClickListener(mediaOutputBaseDialog$$ExternalSyntheticLambda1);
        Button button2 = this.mStopButton;
        MediaOutputBaseDialog$$ExternalSyntheticLambda1 mediaOutputBaseDialog$$ExternalSyntheticLambda12 = new MediaOutputBaseDialog$$ExternalSyntheticLambda1(2);
        mediaOutputBaseDialog$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(mediaOutputBaseDialog$$ExternalSyntheticLambda12);
        MediaSwitchingController mediaSwitchingController = this.mMediaSwitchingController;
        if ((TextUtils.isEmpty(mediaSwitchingController.mPackageName) ? null : mediaSwitchingController.mContext.getPackageManager().getLaunchIntentForPackage(mediaSwitchingController.mPackageName)) != null) {
            LinearLayout linearLayout = this.mMediaMetadataSectionLayout;
            MediaSwitchingController mediaSwitchingController2 = this.mMediaSwitchingController;
            Objects.requireNonNull(mediaSwitchingController2);
            MediaOutputBaseDialog$$ExternalSyntheticLambda5 mediaOutputBaseDialog$$ExternalSyntheticLambda5 = new MediaOutputBaseDialog$$ExternalSyntheticLambda5(i);
            mediaOutputBaseDialog$$ExternalSyntheticLambda5.f$0 = mediaSwitchingController2;
            VarHandle.storeStoreFence();
            linearLayout.setOnClickListener(mediaOutputBaseDialog$$ExternalSyntheticLambda5);
        }
        this.mDismissing = false;
        this.mDialogView.setBackground(AppCompatResources.getDrawable(com.android.wm.shell.R.drawable.media_output_dialog_background_reduced_radius, this.mContext));
        this.mDialogFooter.setBackground(AppCompatResources.getDrawable(com.android.wm.shell.R.drawable.media_output_dialog_footer_background, this.mContext));
        Typeface typefaceCreate = Typeface.create("variable-label-large", 0);
        this.mDoneButton.setTypeface(typefaceCreate);
        this.mStopButton.setTypeface(typefaceCreate);
        this.mHeaderTitle.setTypeface(Typeface.create("variable-title-medium-emphasized", 0));
        this.mHeaderSubtitle.setTypeface(Typeface.create("variable-title-small", 0));
        if (!z) {
            float dimension = this.mContext.getResources().getDimension(com.android.wm.shell.R.dimen.media_output_dialog_app_icon_size);
            float dimension2 = this.mContext.getResources().getDimension(com.android.wm.shell.R.dimen.media_output_dialog_app_icon_bottom_margin);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mAppResourceIcon.getLayoutParams();
            marginLayoutParams.bottomMargin = (int) dimension2;
            int i2 = (int) dimension;
            marginLayoutParams.width = i2;
            marginLayoutParams.height = i2;
            this.mAppResourceIcon.setLayoutParams(marginLayoutParams);
        }
        RecyclerView recyclerView = this.mDevicesRecyclerView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        recyclerView.addOnScrollListener(anonymousClass1);
        RecyclerView recyclerView2 = this.mDevicesRecyclerView;
        MediaOutputBaseDialog$$ExternalSyntheticLambda6 mediaOutputBaseDialog$$ExternalSyntheticLambda6 = new MediaOutputBaseDialog$$ExternalSyntheticLambda6();
        mediaOutputBaseDialog$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        recyclerView2.addOnLayoutChangeListener(mediaOutputBaseDialog$$ExternalSyntheticLambda6);
    }

    public abstract void onStopButtonClick();

    public void refresh() {
        refresh(false);
    }

    public final void refreshQuickAccessShelf() {
        AudioSharingButtonState audioSharingButtonState;
        int i;
        MediaSwitchingController mediaSwitchingController = this.mMediaSwitchingController;
        MediaItem mediaItem = null;
        int i2 = 1;
        if (mediaSwitchingController.mInAudioSharing) {
            audioSharingButtonState = new AudioSharingButtonState(com.android.wm.shell.R.string.media_output_dialog_button_sharing_audio, true);
        } else {
            LocalBluetoothManager localBluetoothManager = mediaSwitchingController.mLocalBluetoothManager;
            KeyboardUI.BluetoothErrorListener bluetoothErrorListener = BluetoothUtils.sErrorListener;
            LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = localBluetoothManager.mProfileManager.mLeAudioBroadcastAssistant;
            audioSharingButtonState = localBluetoothLeBroadcastAssistant == null ? false : localBluetoothLeBroadcastAssistant.getAllConnectedDevices().isEmpty() ^ true ? new AudioSharingButtonState(com.android.wm.shell.R.string.media_output_dialog_button_share_audio, false) : null;
        }
        if (audioSharingButtonState == null) {
            this.mAudioSharingButton.setVisibility(8);
            i = 0;
        } else {
            this.mAudioSharingButton.setVisibility(0);
            this.mAudioSharingButton.setText(audioSharingButtonState.resId);
            this.mAudioSharingButton.setActivated(audioSharingButtonState.isActive);
            MaterialButton materialButton = this.mAudioSharingButton;
            MediaSwitchingController mediaSwitchingController2 = this.mMediaSwitchingController;
            Objects.requireNonNull(mediaSwitchingController2);
            MediaOutputBaseDialog$$ExternalSyntheticLambda5 mediaOutputBaseDialog$$ExternalSyntheticLambda5 = new MediaOutputBaseDialog$$ExternalSyntheticLambda5(i2);
            mediaOutputBaseDialog$$ExternalSyntheticLambda5.f$0 = mediaSwitchingController2;
            VarHandle.storeStoreFence();
            materialButton.setOnClickListener(mediaOutputBaseDialog$$ExternalSyntheticLambda5);
            i = 1;
        }
        MediaSwitchingController mediaSwitchingController3 = this.mMediaSwitchingController;
        int i3 = 2;
        if (!mediaSwitchingController3.isCurrentConnectedDeviceRemote() && !mediaSwitchingController3.hasGroupPlayback()) {
            mediaItem = new MediaItem(null, null, 2, false);
        }
        if (mediaItem != null) {
            this.mConnectDeviceButton.setVisibility(0);
            MaterialButton materialButton2 = this.mConnectDeviceButton;
            MediaSwitchingController mediaSwitchingController4 = this.mMediaSwitchingController;
            Objects.requireNonNull(mediaSwitchingController4);
            MediaOutputBaseDialog$$ExternalSyntheticLambda5 mediaOutputBaseDialog$$ExternalSyntheticLambda52 = new MediaOutputBaseDialog$$ExternalSyntheticLambda5(i3);
            mediaOutputBaseDialog$$ExternalSyntheticLambda52.f$0 = mediaSwitchingController4;
            VarHandle.storeStoreFence();
            materialButton2.setOnClickListener(mediaOutputBaseDialog$$ExternalSyntheticLambda52);
        } else {
            this.mConnectDeviceButton.setVisibility(8);
            i2 = i;
        }
        this.mQuickAccessShelf.setVisibility(i2 == 0 ? 8 : 0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog
    public final void start() {
        MediaController mediaController;
        MediaSwitchingController mediaSwitchingController = this.mMediaSwitchingController;
        ((SystemClockImpl) mediaSwitchingController.mClock).getClass();
        mediaSwitchingController.mStartTime = SystemClock.elapsedRealtime();
        synchronized (mediaSwitchingController.mMediaDevicesLock) {
            mediaSwitchingController.mCachedMediaDevices.clear();
            mediaSwitchingController.mOutputMediaItemListProxy.clear();
        }
        mediaSwitchingController.mNearbyDeviceInfoMap.clear();
        NearbyMediaDevicesManager nearbyMediaDevicesManager = mediaSwitchingController.mNearbyMediaDevicesManager;
        if (nearbyMediaDevicesManager != null) {
            Iterator it = nearbyMediaDevicesManager.providers.iterator();
            while (it.hasNext()) {
                ((INearbyMediaDevicesProvider) it.next()).registerNearbyDevicesCallback(mediaSwitchingController);
            }
            nearbyMediaDevicesManager.activeCallbacks.add(mediaSwitchingController);
        }
        if (!TextUtils.isEmpty(mediaSwitchingController.mPackageName)) {
            if (mediaSwitchingController.mToken != null) {
                mediaController = new MediaController(mediaSwitchingController.mContext, mediaSwitchingController.mToken);
            } else {
                Iterator it2 = ((NotifPipeline) mediaSwitchingController.mNotifCollection).getAllNotifs().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        NotificationEntry notificationEntry = (NotificationEntry) it2.next();
                        Notification notification = notificationEntry.mSbn.getNotification();
                        if (notification.isMediaNotification() && TextUtils.equals(notificationEntry.mSbn.getPackageName(), mediaSwitchingController.mPackageName)) {
                            mediaController = new MediaController(mediaSwitchingController.mContext, (MediaSession.Token) notification.extras.getParcelable("android.mediaSession", MediaSession.Token.class));
                            break;
                        }
                    } else {
                        for (MediaController mediaController2 : mediaSwitchingController.mMediaSessionManager.getActiveSessionsForUser(null, ((UserTrackerImpl) mediaSwitchingController.mUserTracker).getUserHandle())) {
                            if (TextUtils.equals(mediaController2.getPackageName(), mediaSwitchingController.mPackageName)) {
                            }
                        }
                        mediaController = null;
                    }
                }
                mediaController = mediaController2;
            }
            mediaSwitchingController.mMediaController = mediaController;
            if (mediaController != null) {
                mediaController.unregisterCallback(mediaSwitchingController.mCb);
                if (mediaSwitchingController.mMediaController.getPlaybackState() != null) {
                    mediaSwitchingController.mCurrentState = mediaSwitchingController.mMediaController.getPlaybackState().getState();
                }
                mediaSwitchingController.mMediaController.registerCallback(mediaSwitchingController.mCb);
            }
        }
        if (mediaSwitchingController.mMediaController == null && MediaSwitchingController.DEBUG) {
            Log.d("MediaSwitchingController", "No media controller for " + mediaSwitchingController.mPackageName);
        }
        mediaSwitchingController.mCallback = this;
        mediaSwitchingController.mLocalMediaManager.registerCallback(mediaSwitchingController);
        InfoMediaManager infoMediaManager = mediaSwitchingController.mLocalMediaManager.mInfoMediaManager;
        infoMediaManager.getClass();
        Log.i("InfoMediaManager", "startScan()");
        infoMediaManager.startScanOnRouter();
        mediaSwitchingController.mHasAdjustVolumeUserRestriction = RestrictedLockUtilsInternal.checkIfRestrictionEnforced(mediaSwitchingController.mContext, "no_adjust_volume", UserHandle.myUserId()) != null ? true : ((UserManager) mediaSwitchingController.mContext.getSystemService(UserManager.class)).hasBaseUserRestriction("no_adjust_volume", UserHandle.of(UserHandle.myUserId()));
        JavaAdapter javaAdapter = mediaSwitchingController.mJavaAdapter;
        StateFlow inAudioSharing = mediaSwitchingController.mAudioSharingRepository.getInAudioSharing();
        MediaSwitchingController$$ExternalSyntheticLambda0 mediaSwitchingController$$ExternalSyntheticLambda0 = new MediaSwitchingController$$ExternalSyntheticLambda0();
        mediaSwitchingController$$ExternalSyntheticLambda0.f$0 = mediaSwitchingController;
        VarHandle.storeStoreFence();
        mediaSwitchingController.mAudioShareJob = JavaAdapter.alwaysCollectFlow(javaAdapter.applicationScope, inAudioSharing, mediaSwitchingController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog
    public final void stop() {
        MediaSwitchingController mediaSwitchingController = this.mMediaSwitchingController;
        MediaController mediaController = mediaSwitchingController.mMediaController;
        if (mediaController != null) {
            mediaController.unregisterCallback(mediaSwitchingController.mCb);
        }
        mediaSwitchingController.mLocalMediaManager.unregisterCallback(mediaSwitchingController);
        mediaSwitchingController.mLocalMediaManager.stopScan();
        synchronized (mediaSwitchingController.mMediaDevicesLock) {
            mediaSwitchingController.mCachedMediaDevices.clear();
            mediaSwitchingController.mOutputMediaItemListProxy.clear();
        }
        NearbyMediaDevicesManager nearbyMediaDevicesManager = mediaSwitchingController.mNearbyMediaDevicesManager;
        if (nearbyMediaDevicesManager != null) {
            nearbyMediaDevicesManager.activeCallbacks.remove(mediaSwitchingController);
            Iterator it = nearbyMediaDevicesManager.providers.iterator();
            while (it.hasNext()) {
                ((INearbyMediaDevicesProvider) it.next()).unregisterNearbyDevicesCallback(mediaSwitchingController);
            }
        }
        mediaSwitchingController.mNearbyDeviceInfoMap.clear();
        Job job = mediaSwitchingController.mAudioShareJob;
        if (job != null) {
            job.cancel(new CancellationException("MediaSwitchingController stopped"));
        }
    }

    public final void updateButtonBackgroundColorFilter() {
        this.mDoneButton.getBackground().setTint(this.mMediaSwitchingController.mMediaOutputColorScheme.getPrimary());
        this.mDoneButton.setTextColor(this.mMediaSwitchingController.mMediaOutputColorScheme.getOnPrimary());
        this.mStopButton.getBackground().setTint(this.mMediaSwitchingController.mMediaOutputColorScheme.getOutlineVariant());
        this.mStopButton.setTextColor(this.mMediaSwitchingController.mMediaOutputColorScheme.getPrimary());
        this.mConnectDeviceButton.setTextColor(this.mMediaSwitchingController.mMediaOutputColorScheme.getOnSurfaceVariant());
        this.mConnectDeviceButton.setStrokeColor(ColorStateList.valueOf(this.mMediaSwitchingController.mMediaOutputColorScheme.getOutlineVariant()));
        MaterialButton materialButton = this.mConnectDeviceButton;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.mMediaSwitchingController.mMediaOutputColorScheme.getPrimary());
        if (materialButton.iconTint != colorStateListValueOf) {
            materialButton.iconTint = colorStateListValueOf;
            materialButton.updateIcon(false);
        }
        MediaOutputColorScheme mediaOutputColorScheme = this.mMediaSwitchingController.mMediaOutputColorScheme;
        this.mAudioSharingButton.setTextColor(getButtonColorStateList(mediaOutputColorScheme.getOnSurfaceVariant(), mediaOutputColorScheme.getOnPrimary()));
        this.mAudioSharingButton.setStrokeColor(getButtonColorStateList(mediaOutputColorScheme.getOutlineVariant(), mediaOutputColorScheme.getPrimary()));
        this.mAudioSharingButton.setSupportBackgroundTintList(getButtonColorStateList(mediaOutputColorScheme.getSurfaceContainer(), mediaOutputColorScheme.getPrimary()));
        MaterialButton materialButton2 = this.mAudioSharingButton;
        ColorStateList buttonColorStateList = getButtonColorStateList(mediaOutputColorScheme.getPrimary(), mediaOutputColorScheme.getOnPrimary());
        if (materialButton2.iconTint != buttonColorStateList) {
            materialButton2.iconTint = buttonColorStateList;
            materialButton2.updateIcon(false);
        }
    }

    public final void updateDialogBackgroundColor() {
        int surfaceContainer = this.mMediaSwitchingController.mMediaOutputColorScheme.getSurfaceContainer();
        this.mDialogView.getBackground().setTint(surfaceContainer);
        this.mDeviceListLayout.setBackgroundColor(surfaceContainer);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee A[EDGE_INSN: B:178:0x00ee->B:40:0x00ee BREAK  A[LOOP:1: B:30:0x00bc->B:180:0x00bc]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void refresh(boolean r44) {
        /*
            Method dump skipped, instruction units count: 1763
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.dialog.MediaOutputBaseDialog.refresh(boolean):void");
    }
}
