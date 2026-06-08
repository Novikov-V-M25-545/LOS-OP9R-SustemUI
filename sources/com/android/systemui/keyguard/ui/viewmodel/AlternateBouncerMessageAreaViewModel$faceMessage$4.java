package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.deviceentry.shared.model.FaceMessage;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class AlternateBouncerMessageAreaViewModel$faceMessage$4 extends AdaptedFunctionReference implements Function3 {
    public static final AlternateBouncerMessageAreaViewModel$faceMessage$4 INSTANCE = new AlternateBouncerMessageAreaViewModel$faceMessage$4();

    public AlternateBouncerMessageAreaViewModel$faceMessage$4() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new Pair((FaceMessage) obj, (Pair) obj2);
    }
}
