package com.android.systemui.media.controls.domain.pipeline;

import android.media.RoutingChangeInfo;
import com.android.settingslib.media.SuggestedDeviceState;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaDeviceManager$Entry$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaDeviceManager.Entry f$0;
    public /* synthetic */ SuggestedDeviceState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaDeviceManager.Entry entry = this.f$0;
        entry.suggestedDeviceManager.connectSuggestedDevice(this.f$1, new RoutingChangeInfo(2, true));
        return Unit.INSTANCE;
    }
}
