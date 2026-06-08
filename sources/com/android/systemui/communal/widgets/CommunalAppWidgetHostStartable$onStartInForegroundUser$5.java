package com.android.systemui.communal.widgets;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class CommunalAppWidgetHostStartable$onStartInForegroundUser$5 extends AdaptedFunctionReference implements Function3 {
    public static final CommunalAppWidgetHostStartable$onStartInForegroundUser$5 INSTANCE = new CommunalAppWidgetHostStartable$onStartInForegroundUser$5();

    public CommunalAppWidgetHostStartable$onStartInForegroundUser$5() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return new Pair(bool, (List) obj2);
    }
}
