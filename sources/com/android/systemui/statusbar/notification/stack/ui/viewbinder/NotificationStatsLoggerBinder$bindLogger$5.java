package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.util.kotlin.Utils;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class NotificationStatsLoggerBinder$bindLogger$5 extends AdaptedFunctionReference implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        Pair pair = (Pair) obj2;
        ((Utils.Companion) this.receiver).getClass();
        return new Triple(bool, pair.getFirst(), pair.getSecond());
    }
}
