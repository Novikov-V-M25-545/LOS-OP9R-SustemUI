package com.android.systemui.media.remedia.domain.interactor;

import android.graphics.drawable.Drawable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.IconKt;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestedMediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.domain.model.MediaOutputDeviceModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaInteractorImpl$toMediaSessionModel$1 {
    public /* synthetic */ MediaDataModel $dataModel;
    public /* synthetic */ MediaInteractorImpl this$0;

    public final MediaOutputDeviceModel getOutputDevice() {
        Drawable drawable;
        MediaDataModel mediaDataModel = this.$dataModel;
        MediaDeviceData mediaDeviceData = mediaDataModel.outputDevice;
        MediaInteractorImpl mediaInteractorImpl = this.this$0;
        String strValueOf = String.valueOf(mediaDeviceData != null ? mediaDeviceData.name : null);
        Icon resource = (mediaDeviceData == null || (drawable = mediaDeviceData.icon) == null) ? new Icon.Resource(R.drawable.ic_media_home_devices, null) : new Icon.Loaded(drawable, (ContentDescription) null, (Integer) null, 12);
        MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 = new MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0(0);
        mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0.f$0 = mediaInteractorImpl;
        mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0.f$1 = mediaDataModel;
        VarHandle.storeStoreFence();
        return new MediaOutputDeviceModel(resource, strValueOf, mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0, false);
    }

    public final MediaOutputDeviceModel getSuggestedOutputDevice() {
        SuggestedMediaDeviceData suggestedMediaDeviceData;
        SuggestionData suggestionData = this.$dataModel.suggestionData;
        if (suggestionData == null || (suggestedMediaDeviceData = suggestionData.suggestedMediaDeviceData) == null) {
            return null;
        }
        String str = suggestedMediaDeviceData.name;
        Icon.Loaded loadedAsIcon$default = IconKt.asIcon$default(suggestedMediaDeviceData.icon, null, null, 7);
        boolean z = suggestedMediaDeviceData.connectionState == 1;
        MediaInteractorImpl$$ExternalSyntheticLambda0 mediaInteractorImpl$$ExternalSyntheticLambda0 = new MediaInteractorImpl$$ExternalSyntheticLambda0();
        mediaInteractorImpl$$ExternalSyntheticLambda0.f$0 = suggestionData;
        VarHandle.storeStoreFence();
        return new MediaOutputDeviceModel(loadedAsIcon$default, str, mediaInteractorImpl$$ExternalSyntheticLambda0, z);
    }
}
