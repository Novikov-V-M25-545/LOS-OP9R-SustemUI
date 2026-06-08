package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.domain.pipeline.MediaActionsKt;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.model.MediaActionModel;
import com.android.systemui.media.remedia.domain.model.MediaOutputDeviceModel;
import com.android.systemui.media.remedia.shared.model.MediaCardActionButtonLayout;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaViewModel$cards$2$1$1 {
    public /* synthetic */ boolean $isCurrentSessionAndScrubbing;
    public /* synthetic */ MediaInteractorImpl$toMediaSessionModel$1 $session;
    public /* synthetic */ int $sessionIndex;
    public MediaCardActionButtonLayout actionButtonLayout;
    public Icon icon;
    public Object key;
    public MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 onClick;
    public String onClickLabel;
    public MediaViewModel$$ExternalSyntheticLambda0 onLongClick;
    public MediaPlayPauseActionViewModel playPauseAction;
    public String subtitle;
    public /* synthetic */ MediaViewModel this$0;
    public String title;

    public final List getAdditionalActions() {
        List listFilterNotNull;
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = this.$session;
        MediaInteractorImpl mediaInteractorImpl = mediaInteractorImpl$toMediaSessionModel$1.this$0;
        MediaDataModel mediaDataModel = mediaInteractorImpl$toMediaSessionModel$1.$dataModel;
        MediaButton mediaButton = mediaDataModel.playbackStateActions;
        if (mediaButton != null) {
            MediaAction mediaAction = mediaButton.custom0;
            MediaActionModel mediaActionModelAccess$getMediaActionModel = mediaAction != null ? MediaInteractorImpl.access$getMediaActionModel(mediaInteractorImpl, mediaAction) : null;
            MediaActionModel.Action action = mediaActionModelAccess$getMediaActionModel instanceof MediaActionModel.Action ? (MediaActionModel.Action) mediaActionModelAccess$getMediaActionModel : null;
            MediaAction mediaAction2 = mediaButton.custom1;
            MediaActionModel mediaActionModelAccess$getMediaActionModel2 = mediaAction2 != null ? MediaInteractorImpl.access$getMediaActionModel(mediaInteractorImpl, mediaAction2) : null;
            listFilterNotNull = ArraysKt.filterNotNull(new MediaActionModel.Action[]{action, mediaActionModelAccess$getMediaActionModel2 instanceof MediaActionModel.Action ? (MediaActionModel.Action) mediaActionModelAccess$getMediaActionModel2 : null});
        } else {
            List notificationActions = MediaActionsKt.getNotificationActions(mediaDataModel.notificationActions, mediaInteractorImpl.activityStarter);
            ArrayList arrayList = new ArrayList();
            Iterator it = notificationActions.iterator();
            while (it.hasNext()) {
                MediaActionModel mediaActionModelAccess$getMediaActionModel3 = MediaInteractorImpl.access$getMediaActionModel(mediaInteractorImpl, (MediaAction) it.next());
                MediaActionModel.Action action2 = mediaActionModelAccess$getMediaActionModel3 instanceof MediaActionModel.Action ? (MediaActionModel.Action) mediaActionModelAccess$getMediaActionModel3 : null;
                if (action2 != null) {
                    arrayList.add(action2);
                }
            }
            listFilterNotNull = arrayList;
        }
        MediaViewModel mediaViewModel = this.this$0;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it2 = listFilterNotNull.iterator();
        while (it2.hasNext()) {
            arrayList2.add(MediaViewModel.access$toSecondaryActionViewModel(mediaViewModel, (MediaActionModel.Action) it2.next()));
        }
        return arrayList2;
    }

    public final MediaDeviceChipViewModel getDeviceSuggestionChip() {
        MediaOutputDeviceModel suggestedOutputDevice = this.$session.getSuggestedOutputDevice();
        if (suggestedOutputDevice == null) {
            return null;
        }
        MediaViewModel mediaViewModel = this.this$0;
        Icon icon = suggestedOutputDevice.icon;
        String string = mediaViewModel.context.getString(R.string.media_suggestion_disconnected_text, suggestedOutputDevice.name);
        boolean z = suggestedOutputDevice.isInProgress;
        MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7(3);
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7.f$0 = mediaViewModel;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7.f$1 = suggestedOutputDevice;
        VarHandle.storeStoreFence();
        return new MediaDeviceChipViewModel(icon, string, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7, z);
    }

    public final MediaCardGutsViewModel getGuts() {
        MediaGutsButtonViewModel mediaGutsButtonViewModel;
        MediaViewModel mediaViewModel = this.this$0;
        boolean zBooleanValue = ((Boolean) mediaViewModel.isGutsVisible$delegate.getValue()).booleanValue();
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = this.$session;
        MediaDataModel mediaDataModel = mediaInteractorImpl$toMediaSessionModel$1.$dataModel;
        MediaDataModel mediaDataModel2 = mediaInteractorImpl$toMediaSessionModel$1.$dataModel;
        String string = mediaDataModel.canBeDismissed ? mediaViewModel.context.getString(R.string.controls_media_close_session, mediaDataModel.appName) : mediaViewModel.context.getString(R.string.controls_media_active_session);
        string.getClass();
        if (mediaDataModel2.canBeDismissed) {
            String string2 = mediaViewModel.context.getString(R.string.controls_media_dismiss_button);
            MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0(0);
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0.f$0 = mediaViewModel;
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0.f$1 = mediaInteractorImpl$toMediaSessionModel$1;
            VarHandle.storeStoreFence();
            mediaGutsButtonViewModel = new MediaGutsButtonViewModel(string2, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0);
        } else {
            String string3 = mediaViewModel.context.getString(R.string.cancel);
            MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda0 = new MediaViewModel$$ExternalSyntheticLambda0(5);
            mediaViewModel$$ExternalSyntheticLambda0.f$0 = mediaViewModel;
            VarHandle.storeStoreFence();
            mediaGutsButtonViewModel = new MediaGutsButtonViewModel(string3, mediaViewModel$$ExternalSyntheticLambda0);
        }
        String string4 = mediaViewModel.context.getString(R.string.cancel);
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda02 = new MediaViewModel$$ExternalSyntheticLambda0(6);
        mediaViewModel$$ExternalSyntheticLambda02.f$0 = mediaViewModel;
        VarHandle.storeStoreFence();
        MediaGutsButtonViewModel mediaGutsButtonViewModel2 = new MediaGutsButtonViewModel(string4, mediaViewModel$$ExternalSyntheticLambda02);
        if (!mediaDataModel2.canBeDismissed) {
            mediaGutsButtonViewModel2 = null;
        }
        Icon.Resource resource = new Icon.Resource(R.drawable.ic_settings, new ContentDescription.Resource(R.string.controls_media_settings_button));
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda03 = new MediaViewModel$$ExternalSyntheticLambda0(7);
        mediaViewModel$$ExternalSyntheticLambda03.f$0 = mediaViewModel;
        VarHandle.storeStoreFence();
        MediaGutsSettingsButtonViewModel mediaGutsSettingsButtonViewModel = new MediaGutsSettingsButtonViewModel();
        mediaGutsSettingsButtonViewModel.icon = resource;
        mediaGutsSettingsButtonViewModel.onClick = mediaViewModel$$ExternalSyntheticLambda03;
        VarHandle.storeStoreFence();
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda04 = new MediaViewModel$$ExternalSyntheticLambda0(8);
        mediaViewModel$$ExternalSyntheticLambda04.f$0 = mediaViewModel;
        VarHandle.storeStoreFence();
        MediaCardGutsViewModel mediaCardGutsViewModel = new MediaCardGutsViewModel();
        mediaCardGutsViewModel.isVisible = zBooleanValue;
        mediaCardGutsViewModel.text = string;
        mediaCardGutsViewModel.primaryAction = mediaGutsButtonViewModel;
        mediaCardGutsViewModel.secondaryAction = mediaGutsButtonViewModel2;
        mediaCardGutsViewModel.settingsButton = mediaGutsSettingsButtonViewModel;
        mediaCardGutsViewModel.onLongClick = mediaViewModel$$ExternalSyntheticLambda04;
        VarHandle.storeStoreFence();
        return mediaCardGutsViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel getNavigation() {
        /*
            r13 = this;
            boolean r0 = r13.$isCurrentSessionAndScrubbing
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r1 = r13.this$0
            com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1 r2 = r13.$session
            com.android.systemui.media.remedia.data.model.MediaDataModel r3 = r2.$dataModel
            com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl r4 = r2.this$0
            com.android.systemui.media.remedia.data.model.MediaDataModel r5 = r2.$dataModel
            boolean r6 = r3.canBeScrubbed
            if (r6 == 0) goto Laf
            com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel$Showing r6 = new com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel$Showing
            if (r0 != 0) goto L1c
            long r7 = r3.positionMs
            float r7 = (float) r7
            long r8 = r3.durationMs
            float r3 = (float) r8
            float r7 = r7 / r3
            goto L22
        L1c:
            androidx.compose.runtime.ParcelableSnapshotMutableFloatState r3 = r1.seekProgress$delegate
            float r7 = r3.getFloatValue()
        L22:
            com.android.systemui.media.controls.shared.model.MediaButton r3 = r5.playbackStateActions
            com.android.systemui.media.remedia.domain.model.MediaActionModel$ReserveSpace r8 = com.android.systemui.media.remedia.domain.model.MediaActionModel.ReserveSpace.INSTANCE
            com.android.systemui.media.remedia.domain.model.MediaActionModel$None r9 = com.android.systemui.media.remedia.domain.model.MediaActionModel.None.INSTANCE
            if (r3 == 0) goto L39
            com.android.systemui.media.controls.shared.model.MediaAction r10 = r3.prevOrCustom
            if (r10 == 0) goto L33
            com.android.systemui.media.remedia.domain.model.MediaActionModel r3 = com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl.access$getMediaActionModel(r4, r10)
            goto L3a
        L33:
            boolean r3 = r3.reservePrev
            if (r3 == 0) goto L39
            r3 = r8
            goto L3a
        L39:
            r3 = r9
        L3a:
            com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel r3 = com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.access$toSecondaryActionViewModel(r1, r3)
            com.android.systemui.media.controls.shared.model.MediaButton r10 = r5.playbackStateActions
            if (r10 == 0) goto L50
            com.android.systemui.media.controls.shared.model.MediaAction r11 = r10.nextOrCustom
            if (r11 == 0) goto L4b
            com.android.systemui.media.remedia.domain.model.MediaActionModel r8 = com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl.access$getMediaActionModel(r4, r11)
            goto L51
        L4b:
            boolean r4 = r10.reserveNext
            if (r4 == 0) goto L50
            goto L51
        L50:
            r8 = r9
        L51:
            com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel r4 = com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.access$toSecondaryActionViewModel(r1, r8)
            com.android.systemui.media.remedia.shared.model.MediaSessionState r8 = r5.state
            com.android.systemui.media.remedia.shared.model.MediaSessionState$Paused r9 = com.android.systemui.media.remedia.shared.model.MediaSessionState.Paused.INSTANCE
            boolean r8 = r8.equals(r9)
            r9 = 0
            if (r8 != 0) goto L64
            if (r0 != 0) goto L64
            r8 = 1
            goto L65
        L64:
            r8 = r9
        L65:
            int r13 = r13.$sessionIndex
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda6 r10 = new com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda6
            r10.<init>()
            r10.f$0 = r1
            r10.f$1 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 r13 = new com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7
            r13.<init>(r9)
            r13.f$0 = r1
            r13.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            android.content.Context r2 = r1.context
            long r11 = r5.positionMs
            java.lang.String r9 = com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.access$formatTimeContentDescription(r1, r11)
            long r11 = r5.durationMs
            java.lang.String r1 = com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.access$formatTimeContentDescription(r1, r11)
            java.lang.Object[] r1 = new java.lang.Object[]{r9, r1}
            r5 = 2131952520(0x7f130388, float:1.9541485E38)
            java.lang.String r1 = r2.getString(r5, r1)
            r6.<init>()
            r6.progress = r7
            r6.left = r3
            r6.right = r4
            r6.isSquiggly = r8
            r6.isScrubbing = r0
            r6.onScrubChange = r10
            r6.onScrubFinished = r13
            r6.contentDescription = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            return r6
        Laf:
            com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel$Hidden r13 = com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel.Hidden.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1.getNavigation():com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel");
    }
}
