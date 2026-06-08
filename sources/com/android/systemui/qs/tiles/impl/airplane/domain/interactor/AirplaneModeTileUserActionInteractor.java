package com.android.systemui.qs.tiles.impl.airplane.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AirplaneModeTileUserActionInteractor implements QSTileUserActionInteractor {
    public AirplaneModeInteractor airplaneModeInteractor;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor$handleInput$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AirplaneModeTileUserActionInteractor.this.handleInput(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl r0 = r5.qsTileIntentUserActionHandler
            boolean r1 = r7 instanceof com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r7
            com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor$handleInput$1 r1 = (com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1c
        L15:
            com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor$handleInput$1 r1 = new com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor$handleInput$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r7 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r7
            r1.<init>(r7)
        L1c:
            java.lang.Object r7 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3c
            if (r3 != r4) goto L34
            java.lang.Object r5 = r1.L$1
            r6 = r5
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r6 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r6
            java.lang.Object r5 = r1.L$0
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r5 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5f
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r7 = r6.action
            boolean r3 = r7 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click
            if (r3 == 0) goto L80
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor r5 = r5.airplaneModeInteractor
            java.lang.Object r7 = r6.data
            com.android.systemui.qs.tiles.impl.airplane.domain.model.AirplaneModeTileModel r7 = (com.android.systemui.qs.tiles.impl.airplane.domain.model.AirplaneModeTileModel) r7
            boolean r7 = r7.isEnabled
            r7 = r7 ^ r4
            r3 = 0
            r1.L$0 = r3
            r1.L$1 = r6
            r3 = 0
            r1.I$0 = r3
            r1.label = r4
            java.lang.Object r7 = r5.setIsAirplaneMode(r7, r1)
            if (r7 != r2) goto L5f
            return r2
        L5f:
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$SetResult r7 = (com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.SetResult) r7
            int r5 = r7.ordinal()
            if (r5 == 0) goto L97
            if (r5 != r4) goto L7a
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r5 = r6.action
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction$Click r5 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click) r5
            com.android.systemui.animation.Expandable r5 = r5.expandable
            android.content.Intent r6 = new android.content.Intent
            java.lang.String r7 = "android.telephony.action.SHOW_NOTICE_ECM_BLOCK_OTHERS"
            r6.<init>(r7)
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl.handle$default(r0, r5, r6)
            goto L97
        L7a:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L80:
            boolean r5 = r7 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick
            if (r5 == 0) goto L93
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction$LongClick r7 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick) r7
            com.android.systemui.animation.Expandable r5 = r7.expandable
            android.content.Intent r6 = new android.content.Intent
            java.lang.String r7 = "android.settings.AIRPLANE_MODE_SETTINGS"
            r6.<init>(r7)
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl.handle$default(r0, r5, r6)
            goto L97
        L93:
            boolean r5 = r7 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.ToggleClick
            if (r5 == 0) goto L9a
        L97:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L9a:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor.handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
