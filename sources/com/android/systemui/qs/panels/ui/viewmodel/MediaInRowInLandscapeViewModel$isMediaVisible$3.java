package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.ui.view.MediaHostState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaInRowInLandscapeViewModel$isMediaVisible$3 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MediaInRowInLandscapeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaInRowInLandscapeViewModel$isMediaVisible$3(MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaInRowInLandscapeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaInRowInLandscapeViewModel$isMediaVisible$3 mediaInRowInLandscapeViewModel$isMediaVisible$3 = new MediaInRowInLandscapeViewModel$isMediaVisible$3(this.this$0, continuation);
        mediaInRowInLandscapeViewModel$isMediaVisible$3.L$0 = obj;
        return mediaInRowInLandscapeViewModel$isMediaVisible$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaInRowInLandscapeViewModel$isMediaVisible$3) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0;
            MediaHostState mediaHostState = (MediaHostState) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(mediaInRowInLandscapeViewModel.inLocation, mediaInRowInLandscapeViewModel.mediaHostStatesManager.mediaHostStates);
            Boolean boolValueOf = Boolean.valueOf(mediaHostState != null ? mediaHostState.getVisible() : false);
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(boolValueOf, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
