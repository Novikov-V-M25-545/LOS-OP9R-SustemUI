package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$$ExternalSyntheticLambda1;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.model.MediaActionModel;
import com.android.systemui.media.remedia.shared.model.MediaCardActionButtonLayout;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaViewModel f$0;

    public /* synthetic */ MediaViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaAction mediaAction;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 1;
        MediaViewModel mediaViewModel = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(mediaViewModel.interactor.repository.currentCarouselIndex$delegate.getIntValue());
            case 1:
                Boolean bool = (Boolean) mediaViewModel.interactor.repository.shouldScrollToFirst$delegate.getValue();
                bool.getClass();
                return bool;
            case 2:
                List sessions = mediaViewModel.interactor.getSessions();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sessions, 10));
                int i3 = 0;
                for (Object obj : sessions) {
                    int i4 = i3 + 1;
                    MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel = null;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                        throw null;
                    }
                    MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) obj;
                    boolean z = ((Boolean) mediaViewModel.isScrubbing$delegate.getValue()).booleanValue() && i3 == mediaViewModel.selectedCardIndex$delegate.getIntValue();
                    MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = new MediaViewModel$cards$2$1$1();
                    mediaViewModel$cards$2$1$1.$session = mediaInteractorImpl$toMediaSessionModel$1;
                    mediaViewModel$cards$2$1$1.this$0 = mediaViewModel;
                    mediaViewModel$cards$2$1$1.$isCurrentSessionAndScrubbing = z;
                    mediaViewModel$cards$2$1$1.$sessionIndex = i3;
                    MediaDataModel mediaDataModel = mediaInteractorImpl$toMediaSessionModel$1.$dataModel;
                    mediaViewModel$cards$2$1$1.key = mediaDataModel.instanceId;
                    mediaViewModel$cards$2$1$1.icon = mediaDataModel.appIcon;
                    mediaViewModel$cards$2$1$1.title = mediaDataModel.title;
                    mediaViewModel$cards$2$1$1.subtitle = mediaDataModel.subtitle;
                    MediaButton mediaButton = mediaDataModel.playbackStateActions;
                    mediaViewModel$cards$2$1$1.actionButtonLayout = mediaButton != null ? MediaCardActionButtonLayout.WithPlayPause : MediaCardActionButtonLayout.SecondaryActionsOnly;
                    MediaActionModel mediaActionModelAccess$getMediaActionModel = (mediaButton == null || (mediaAction = mediaButton.playOrPause) == null) ? MediaActionModel.None.INSTANCE : MediaInteractorImpl.access$getMediaActionModel(mediaInteractorImpl$toMediaSessionModel$1.this$0, mediaAction);
                    MediaSessionState mediaSessionState = mediaInteractorImpl$toMediaSessionModel$1.$dataModel.state;
                    if (mediaActionModelAccess$getMediaActionModel instanceof MediaActionModel.Action) {
                        MediaActionModel.Action action = (MediaActionModel.Action) mediaActionModelAccess$getMediaActionModel;
                        Icon.Loaded loaded = action.icon;
                        MediaInteractorImpl$$ExternalSyntheticLambda1 mediaInteractorImpl$$ExternalSyntheticLambda1 = action.onClick;
                        MediaViewModel$$ExternalSyntheticLambda4 mediaViewModel$$ExternalSyntheticLambda4 = new MediaViewModel$$ExternalSyntheticLambda4(1);
                        mediaViewModel$$ExternalSyntheticLambda4.f$0 = mediaViewModel;
                        mediaViewModel$$ExternalSyntheticLambda4.f$1 = mediaInteractorImpl$$ExternalSyntheticLambda1;
                        VarHandle.storeStoreFence();
                        MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel2 = new MediaPlayPauseActionViewModel();
                        mediaPlayPauseActionViewModel2.state = mediaSessionState;
                        mediaPlayPauseActionViewModel2.icon = loaded;
                        mediaPlayPauseActionViewModel2.onClick = mediaViewModel$$ExternalSyntheticLambda4;
                        VarHandle.storeStoreFence();
                        mediaPlayPauseActionViewModel = mediaPlayPauseActionViewModel2;
                    } else if (!(mediaActionModelAccess$getMediaActionModel instanceof MediaActionModel.None) && !(mediaActionModelAccess$getMediaActionModel instanceof MediaActionModel.ReserveSpace)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    mediaViewModel$cards$2$1$1.playPauseAction = mediaPlayPauseActionViewModel;
                    MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7(i2);
                    mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7.f$0 = mediaViewModel;
                    mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7.f$1 = mediaInteractorImpl$toMediaSessionModel$1;
                    VarHandle.storeStoreFence();
                    mediaViewModel$cards$2$1$1.onClick = mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7;
                    mediaViewModel$cards$2$1$1.onClickLabel = mediaViewModel.context.getString(R.string.controls_media_playing_item_description);
                    MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda0 = new MediaViewModel$$ExternalSyntheticLambda0(4);
                    mediaViewModel$$ExternalSyntheticLambda0.f$0 = mediaViewModel;
                    VarHandle.storeStoreFence();
                    mediaViewModel$cards$2$1$1.onLongClick = mediaViewModel$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    arrayList.add(mediaViewModel$cards$2$1$1);
                    i3 = i4;
                }
                return arrayList;
            case 3:
                if (!mediaViewModel.falsingSystem.falsingManager.isFalseTap(1)) {
                    mediaViewModel.interactor.openMediaSettings();
                }
                return unit;
            case 4:
                mediaViewModel.isGutsVisible$delegate.setValue(Boolean.valueOf(true));
                return unit;
            case 5:
                if (!mediaViewModel.falsingSystem.falsingManager.isFalseTap(1)) {
                    mediaViewModel.isGutsVisible$delegate.setValue(Boolean.valueOf(false));
                }
                return unit;
            case 6:
                if (!mediaViewModel.falsingSystem.falsingManager.isFalseTap(1)) {
                    mediaViewModel.isGutsVisible$delegate.setValue(Boolean.valueOf(false));
                }
                return unit;
            case 7:
                if (!mediaViewModel.falsingSystem.falsingManager.isFalseTap(1)) {
                    mediaViewModel.interactor.openMediaSettings();
                }
                return unit;
            case 8:
                mediaViewModel.isGutsVisible$delegate.setValue(Boolean.valueOf(false));
                return unit;
            default:
                mediaViewModel.falsingSystem.falsingManager.isFalseTap(2);
                return unit;
        }
    }
}
