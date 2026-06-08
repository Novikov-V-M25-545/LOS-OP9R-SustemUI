package com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouterChipInteractor$mediaRouterCastingState$1$2 implements Function1 {
    public static final MediaRouterChipInteractor$mediaRouterCastingState$1$2 INSTANCE = new MediaRouterChipInteractor$mediaRouterCastingState$1$2(0);
    public static final MediaRouterChipInteractor$mediaRouterCastingState$1$2 INSTANCE$1 = new MediaRouterChipInteractor$mediaRouterCastingState$1$2(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaRouterChipInteractor$mediaRouterCastingState$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("State: Casting(", ((LogMessage) obj).getStr1(), ")");
            default:
                return "State: DoingNothing";
        }
    }
}
