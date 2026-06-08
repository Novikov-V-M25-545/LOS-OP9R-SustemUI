package com.android.systemui.communal.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSceneInteractor$special$$inlined$map$5$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$special$$inlined$map$5$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return CommunalSceneInteractor$special$$inlined$map$5$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$special$$inlined$map$5$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$special$$inlined$map$5$2$1 r0 = (com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$special$$inlined$map$5$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$special$$inlined$map$5$2$1 r0 = new com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$special$$inlined$map$5$2$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.Object r5 = r0.L$1
            com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$special$$inlined$map$5$2$1 r5 = (com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$special$$inlined$map$5$2.AnonymousClass1) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7b
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
            com.android.compose.animation.scene.ObservableTransitionState r6 = (com.android.compose.animation.scene.ObservableTransitionState) r6
            boolean r7 = r6 instanceof com.android.compose.animation.scene.ObservableTransitionState.Idle
            r2 = 0
            if (r7 == 0) goto L50
            r7 = r6
            com.android.compose.animation.scene.ObservableTransitionState$Idle r7 = (com.android.compose.animation.scene.ObservableTransitionState.Idle) r7
            com.android.compose.animation.scene.SceneKey r7 = r7.currentScene
            com.android.compose.animation.scene.SceneKey r4 = com.android.systemui.communal.shared.model.CommunalScenes.Communal
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r7 != 0) goto L60
        L50:
            boolean r7 = r6 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
            if (r7 == 0) goto L62
            com.android.compose.animation.scene.ObservableTransitionState$Transition r6 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r6
            com.android.compose.animation.scene.ContentKey r6 = r6.toContent
            com.android.compose.animation.scene.SceneKey r7 = com.android.systemui.communal.shared.model.CommunalScenes.Communal
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L62
        L60:
            r6 = r3
            goto L63
        L62:
            r6 = r2
        L63:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.L$2 = r7
            r0.L$3 = r7
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r5 = r5.emit(r6, r0)
            if (r5 != r1) goto L7b
            return r1
        L7b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$special$$inlined$map$5$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
