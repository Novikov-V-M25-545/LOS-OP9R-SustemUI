package com.android.systemui.media.remedia.ui.compose;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda48 implements Function0 {
    public /* synthetic */ DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ MediaUiBehavior f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.create(this.f$1, this.f$2.carouselVisibility);
    }
}
