package com.android.systemui.communal.posturing.domain.interactor;

import com.android.systemui.communal.posturing.domain.model.AggregatedConfidenceState;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class PosturingInteractor$posturedSmoothed$3 extends AdaptedFunctionReference implements Function3 {
    public static final PosturingInteractor$posturedSmoothed$3 INSTANCE = new PosturingInteractor$posturedSmoothed$3();

    public PosturingInteractor$posturedSmoothed$3() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = PosturingInteractor.$r8$clinit;
        return new Pair((AggregatedConfidenceState) obj, (AggregatedConfidenceState) obj2);
    }
}
