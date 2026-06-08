package com.android.systemui.statusbar.featurepods.media.domain.interactor;

import androidx.compose.runtime.snapshots.StateListIterator;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.statusbar.featurepods.media.shared.model.MediaControlChipModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ListIterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlChipInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaControlChipInteractor f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object next;
        ListIterator listIterator = this.f$0.mediaRepository.currentMedia.listIterator();
        while (true) {
            StateListIterator stateListIterator = (StateListIterator) listIterator;
            if (!stateListIterator.hasNext()) {
                next = null;
                break;
            }
            next = stateListIterator.next();
            if (((MediaDataModel) next).isActive) {
                break;
            }
        }
        MediaDataModel mediaDataModel = (MediaDataModel) next;
        if (mediaDataModel == null) {
            return null;
        }
        Icon icon = mediaDataModel.appIcon;
        String str = mediaDataModel.appName;
        String str2 = mediaDataModel.title;
        MediaButton mediaButton = mediaDataModel.playbackStateActions;
        MediaAction actionById = mediaButton != null ? mediaButton.getActionById(R.id.actionPlayPause) : null;
        MediaControlChipModel.Compose compose = new MediaControlChipModel.Compose();
        compose.appIcon = icon;
        compose.appName = str;
        compose.songName = str2;
        compose.playOrPause = actionById;
        VarHandle.storeStoreFence();
        return compose;
    }
}
