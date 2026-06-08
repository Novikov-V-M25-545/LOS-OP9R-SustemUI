package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.NoValue;
import com.android.systemui.kairos.internal.store.Single;
import com.android.systemui.kairos.internal.store.StoreEntry;
import com.android.systemui.kairos.util.Maybe;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxPromptKt$switchPromptImplSingle$2 implements Function3 {
    public static final MuxPromptKt$switchPromptImplSingle$2 INSTANCE = new MuxPromptKt$switchPromptImplSingle$2(0);
    public static final MuxPromptKt$switchPromptImplSingle$2 INSTANCE$1 = new MuxPromptKt$switchPromptImplSingle$2(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MuxPromptKt$switchPromptImplSingle$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ((Number) obj3).intValue();
                return ((PullNode) MapsKt.getValue((Single) ((MapK) obj2), Unit.INSTANCE)).getPushEvent((EvalScope) obj);
            default:
                ((Number) obj3).intValue();
                Maybe.Present presentM2299boximpl = Maybe.Present.m2299boximpl((EventsImpl) obj2);
                return presentM2299boximpl == NoValue.INSTANCE ? EmptySet.INSTANCE : Collections.singleton(new StoreEntry(Unit.INSTANCE, presentM2299boximpl));
        }
    }
}
