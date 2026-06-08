package com.android.systemui.qs.composefragment.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ProducerScope producerScope = this.f$0;
        Boolean bool = (Boolean) obj;
        bool.getClass();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(bool);
        return Unit.INSTANCE;
    }
}
