package com.android.systemui.bouncer.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlin.Triple;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class AlternateBouncerInteractor$canShowAlternateBouncer$1$3 extends AdaptedFunctionReference implements Function4 {
    public static final AlternateBouncerInteractor$canShowAlternateBouncer$1$3 INSTANCE = new AlternateBouncerInteractor$canShowAlternateBouncer$1$3();

    public AlternateBouncerInteractor$canShowAlternateBouncer$1$3() {
        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj3;
        bool.booleanValue();
        return new Triple((KeyguardState) obj, (SceneKey) obj2, bool);
    }
}
