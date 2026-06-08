package com.android.systemui.util.kotlin;

import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class Utils$Companion$sample$11 extends AdaptedFunctionReference implements Function5 {
    public static final Utils$Companion$sample$11 INSTANCE = new Utils$Companion$sample$11();

    public Utils$Companion$sample$11() {
        super(5, Quad.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return new Quad(obj, obj2, obj3, obj4);
    }
}
