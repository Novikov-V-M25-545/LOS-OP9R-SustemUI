package com.android.systemui.media.controls.domain.pipeline;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DeferredCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaDataLoader$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediaDataLoader f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ DeferredCoroutine f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaDataLoader mediaDataLoader = this.f$0;
        mediaDataLoader.mediaProcessingJobs.remove(this.f$1, this.f$2);
        return Unit.INSTANCE;
    }
}
