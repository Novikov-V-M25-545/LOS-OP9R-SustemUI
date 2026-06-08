package com.android.systemui.media.dialog;

import com.android.settingslib.media.DynamicRouteAttributes;
import com.android.settingslib.media.MediaDevice;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda7 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DynamicRouteAttributes dynamicRouteAttributes = ((MediaDevice) obj).mDynamicRouteAttributes;
        return Boolean.valueOf(dynamicRouteAttributes == null ? false : dynamicRouteAttributes.selectable);
    }
}
