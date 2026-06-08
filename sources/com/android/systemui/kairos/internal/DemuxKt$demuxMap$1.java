package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MapHolder;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DemuxKt$demuxMap$1 implements Function3 {
    public static final DemuxKt$demuxMap$1 INSTANCE = new DemuxKt$demuxMap$1();

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        MapHolder mapHolder = new MapHolder();
        mapHolder.unwrapped = (Map) obj2;
        VarHandle.storeStoreFence();
        return mapHolder;
    }
}
