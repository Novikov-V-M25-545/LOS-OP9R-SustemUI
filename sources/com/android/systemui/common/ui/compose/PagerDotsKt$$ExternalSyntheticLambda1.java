package com.android.systemui.common.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerDotsKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ PagerState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        boolean z2;
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default(this.f$0, null, null, new PagerDotsKt$PagerDots$3$1$1$1(this.f$1, null), 3);
                break;
            case 1:
                BuildersKt.launch$default(this.f$0, null, null, new PagerDotsKt$PagerDots$3$4$1$1(this.f$1, null), 3);
                break;
            case 2:
                PagerState pagerState = this.f$1;
                CoroutineScope coroutineScope = this.f$0;
                if (pagerState.getCanScrollBackward()) {
                    BuildersKt.launch$default(coroutineScope, null, null, new PagerDotsKt$pagerDotsSemantics$1$1$1(pagerState, null), 3);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                PagerState pagerState2 = this.f$1;
                CoroutineScope coroutineScope2 = this.f$0;
                if (pagerState2.getCanScrollForward()) {
                    BuildersKt.launch$default(coroutineScope2, null, null, new PagerDotsKt$pagerDotsSemantics$1$2$1(pagerState2, null), 3);
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
        }
        return Unit.INSTANCE;
    }
}
