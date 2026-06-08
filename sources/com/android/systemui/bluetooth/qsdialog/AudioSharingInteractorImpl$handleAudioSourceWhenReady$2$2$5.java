package com.android.systemui.bluetooth.qsdialog;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$2$5 implements FlowCollector {
    public /* synthetic */ AudioSharingInteractorImpl this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Object objAddSource = this.this$0.audioSharingRepository.addSource(continuation);
        return objAddSource == CoroutineSingletons.COROUTINE_SUSPENDED ? objAddSource : Unit.INSTANCE;
    }
}
