package com.android.systemui.qs.panels.data.repository;

import android.content.pm.UserInfo;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class QSPreferencesRepository$editTooltipShown$3 extends AdaptedFunctionReference implements Function3 {
    public static final QSPreferencesRepository$editTooltipShown$3 INSTANCE = new QSPreferencesRepository$editTooltipShown$3();

    public QSPreferencesRepository$editTooltipShown$3() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new Pair((Unit) obj, (UserInfo) obj2);
    }
}
