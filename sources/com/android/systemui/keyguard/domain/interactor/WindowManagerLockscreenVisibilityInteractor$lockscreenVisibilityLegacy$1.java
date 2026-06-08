package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.util.kotlin.Quad;
import com.android.systemui.util.kotlin.Utils;
import com.android.systemui.util.kotlin.WithPrev;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityLegacy$1 extends AdaptedFunctionReference implements Function5 {
    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Boolean bool = (Boolean) obj3;
        bool.booleanValue();
        Boolean bool2 = (Boolean) obj4;
        bool2.booleanValue();
        ((Utils.Companion) this.receiver).getClass();
        return new Quad((KeyguardState) obj, (WithPrev) obj2, bool, bool2);
    }
}
