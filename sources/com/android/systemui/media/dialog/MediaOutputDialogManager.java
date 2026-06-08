package com.android.systemui.media.dialog;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.media.dialog.MediaOutputBaseDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputDialogManager {
    public BroadcastSender broadcastSender;
    public Context context;
    public DialogTransitionAnimator dialogTransitionAnimator;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass13 mediaSwitchingControllerFactory;
    public UiEventLogger uiEventLogger;

    public static void createAndShowWithController$default(MediaOutputDialogManager mediaOutputDialogManager, String str, boolean z, DialogTransitionAnimator.Controller controller, UserHandle userHandle, MediaSession.Token token, int i) {
        if ((i & 8) != 0) {
            userHandle = null;
        }
        mediaOutputDialogManager.createAndShow(str, z, controller, true, userHandle, (i & 16) != 0 ? null : token);
    }

    public final void createAndShow(String str, boolean z, DialogTransitionAnimator.Controller controller, boolean z2, UserHandle userHandle, MediaSession.Token token) {
        MediaSwitchingController mediaSwitchingControllerCreate = this.mediaSwitchingControllerFactory.create(str, userHandle, token);
        Context context = this.context;
        BroadcastSender broadcastSender = this.broadcastSender;
        DialogTransitionAnimator dialogTransitionAnimator = this.dialogTransitionAnimator;
        UiEventLogger uiEventLogger = this.uiEventLogger;
        MediaOutputDialog mediaOutputDialog = new MediaOutputDialog(R.style.Theme_SystemUI_Dialog_Media, context, true);
        mediaOutputDialog.mMainThreadHandler = new Handler(Looper.getMainLooper());
        ((MediaOutputBaseDialog) mediaOutputDialog).mContext = mediaOutputDialog.getContext();
        mediaOutputDialog.mBroadcastSender = broadcastSender;
        mediaOutputDialog.mMediaSwitchingController = mediaSwitchingControllerCreate;
        mediaOutputDialog.mLayoutManager = new MediaOutputBaseDialog.LayoutManagerWrapper(mediaOutputDialog);
        mediaOutputDialog.mIncludePlaybackAndAppMetadata = z2;
        mediaOutputDialog.mDialogTransitionAnimator = dialogTransitionAnimator;
        mediaOutputDialog.mUiEventLogger = uiEventLogger;
        MediaOutputAdapter mediaOutputAdapter = new MediaOutputAdapter();
        mediaOutputAdapter.mMediaItemList = new CopyOnWriteArrayList();
        mediaOutputAdapter.mController = mediaSwitchingControllerCreate;
        mediaOutputAdapter.mCurrentActivePosition = -1;
        mediaOutputAdapter.mIsDragging = false;
        mediaOutputAdapter.setHasStableIds(true);
        VarHandle.storeStoreFence();
        mediaOutputDialog.mAdapter = mediaOutputAdapter;
        if (!z) {
            mediaOutputDialog.getWindow().setType(2038);
        }
        VarHandle.storeStoreFence();
        if (controller == null) {
            mediaOutputDialog.show();
        } else {
            TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
            dialogTransitionAnimator.show(mediaOutputDialog, controller, false);
        }
    }
}
