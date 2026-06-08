package com.android.systemui.media.dialog;

import com.android.settingslib.media.MediaDevice;
import com.android.settingslib.utils.ThreadUtils;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MediaOutputAdapter f$0;
    public /* synthetic */ MediaDevice f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaOutputAdapter mediaOutputAdapter = this.f$0;
        MediaDevice mediaDevice = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        MediaSwitchingController mediaSwitchingController = mediaOutputAdapter.mController;
        mediaSwitchingController.getClass();
        MediaSwitchingController$$ExternalSyntheticLambda6 mediaSwitchingController$$ExternalSyntheticLambda6 = new MediaSwitchingController$$ExternalSyntheticLambda6();
        mediaSwitchingController$$ExternalSyntheticLambda6.f$0 = mediaSwitchingController;
        mediaSwitchingController$$ExternalSyntheticLambda6.f$1 = mediaDevice;
        mediaSwitchingController$$ExternalSyntheticLambda6.f$2 = iIntValue;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(mediaSwitchingController$$ExternalSyntheticLambda6);
        return Unit.INSTANCE;
    }
}
