package com.android.systemui.communal.domain.suppression;

import com.android.systemui.communal.data.model.SuppressionReason;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FlowExtKt {
    public static final FlowExtKt$mapToReasonIfNotAllowed$$inlined$map$1 mapToReasonIfNotAllowed(Flow flow, SuppressionReason suppressionReason) {
        FlowExtKt$mapToReasonIfNotAllowed$$inlined$map$1 flowExtKt$mapToReasonIfNotAllowed$$inlined$map$1 = new FlowExtKt$mapToReasonIfNotAllowed$$inlined$map$1();
        flowExtKt$mapToReasonIfNotAllowed$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        flowExtKt$mapToReasonIfNotAllowed$$inlined$map$1.$reason$inlined = suppressionReason;
        VarHandle.storeStoreFence();
        return flowExtKt$mapToReasonIfNotAllowed$$inlined$map$1;
    }
}
