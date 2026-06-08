package com.android.systemui.util.composable.kairos;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HydratedComposeStateOfKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ ParcelableSnapshotMutableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        String str = this.f$1;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.f$2;
        PartialNameTag partialNameTagNameTag = TaggingKt.nameTag(str);
        HydratedComposeStateOfKt$$ExternalSyntheticLambda1 hydratedComposeStateOfKt$$ExternalSyntheticLambda1 = new HydratedComposeStateOfKt$$ExternalSyntheticLambda1();
        hydratedComposeStateOfKt$$ExternalSyntheticLambda1.f$0 = parcelableSnapshotMutableState;
        VarHandle.storeStoreFence();
        ((BuildScopeImpl) ((BuildScope) obj)).observe(state, EmptyCoroutineContext.INSTANCE, partialNameTagNameTag, hydratedComposeStateOfKt$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }
}
