package com.android.systemui.media.dialog;

import android.util.Log;
import com.android.settingslib.media.InfoMediaManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediaOutputAdapter f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaOutputAdapter mediaOutputAdapter = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        InfoMediaManager infoMediaManager = mediaOutputAdapter.mController.mLocalMediaManager.mInfoMediaManager;
        infoMediaManager.getClass();
        Log.d("InfoMediaManager", "adjustSessionVolume() adjust volume: " + iIntValue + ", with : " + infoMediaManager.mPackageName);
        infoMediaManager.setSessionVolume(infoMediaManager.getActiveRoutingSession(), iIntValue);
        return Unit.INSTANCE;
    }
}
