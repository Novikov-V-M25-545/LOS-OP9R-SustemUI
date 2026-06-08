package com.android.systemui.qs.tiles.impl.modes.domain.interactor;

import android.content.Context;
import android.os.UserHandle;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesTileDataInteractor implements QSTileDataInteractor {
    public final CoroutineDispatcher bgDispatcher;
    public final CoroutineScope bgScope;
    public final Context context;
    public final KeyguardRepositoryImpl keyguardRepository;
    public final StateFlowImpl recentlyDeactivatedModeIds = StateFlowKt.MutableStateFlow(EmptyList.INSTANCE);
    public final ShadeInteractor shadeInteractor;
    public StandaloneCoroutine waitingToRemoveQuickModeOverride;
    public final ZenModeInteractor zenModeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$buildTileData$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ModesTileDataInteractor.this.buildTileData(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$getCurrentTileModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07421 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C07421(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ModesTileDataInteractor.this.getCurrentTileModel(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$tileData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07431 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C07431(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C07431 c07431 = ModesTileDataInteractor.this.new C07431((Continuation) obj3);
            c07431.L$0 = (List) obj;
            c07431.L$1 = (List) obj2;
            return c07431.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            List list2 = (List) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ModesTileDataInteractor modesTileDataInteractor = ModesTileDataInteractor.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            Object objBuildTileData = modesTileDataInteractor.buildTileData(list, list2, this);
            return objBuildTileData == coroutineSingletons ? coroutineSingletons : objBuildTileData;
        }
    }

    public ModesTileDataInteractor(Context context, ZenModeInteractor zenModeInteractor, ShadeInteractor shadeInteractor, KeyguardRepositoryImpl keyguardRepositoryImpl, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.context = context;
        this.zenModeInteractor = zenModeInteractor;
        this.shadeInteractor = shadeInteractor;
        this.keyguardRepository = keyguardRepositoryImpl;
        this.bgDispatcher = coroutineDispatcher;
        this.bgScope = coroutineScope;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ec A[LOOP:0: B:83:0x01e6->B:85:0x01ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object buildTileData(java.util.List r18, java.util.List r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor.buildTileData(java.util.List, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getCurrentTileModel(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor.C07421
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$getCurrentTileModel$1 r0 = (com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor.C07421) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$getCurrentTileModel$1 r0 = new com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$getCurrentTileModel$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L91
            if (r2 == r3) goto L8d
            r6 = 2
            if (r2 != r6) goto L85
            java.lang.Object r6 = r0.L$0
            com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor r6 = (com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor) r6
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.statusbar.policy.domain.model.ActiveZenModes r7 = (com.android.systemui.statusbar.policy.domain.model.ActiveZenModes) r7
            r6.getClass()
            java.util.List r0 = r7.names
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r3
            java.util.List r1 = r7.names
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L4a:
            boolean r3 = r1.hasNext()
            r4 = 0
            if (r3 == 0) goto L60
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel$ActiveMode r5 = new com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel$ActiveMode
            r5.<init>(r4, r3)
            r2.add(r5)
            goto L4a
        L60:
            com.android.systemui.statusbar.policy.domain.model.ZenModeInfo r7 = r7.main
            if (r7 == 0) goto L67
            com.android.systemui.common.shared.model.Icon$Loaded r6 = r7.icon
            goto L7f
        L67:
            com.android.systemui.common.shared.model.Icon$Loaded r7 = new com.android.systemui.common.shared.model.Icon$Loaded
            android.content.Context r6 = r6.context
            r1 = 17303116(0x108064c, float:2.4983773E-38)
            android.graphics.drawable.Drawable r6 = r6.getDrawable(r1)
            r6.getClass()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3 = 8
            r7.<init>(r6, r4, r1, r3)
            r6 = r7
        L7f:
            com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel r7 = new com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel
            r7.<init>(r0, r2, r6, r4)
            return r7
        L85:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L8d:
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L91:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor r7 = r6.zenModeInteractor
            kotlinx.coroutines.flow.ReadonlyStateFlow r7 = r7.modes
            kotlinx.coroutines.flow.StateFlow r7 = r7.$$delegate_0
            java.lang.Object r7 = r7.getValue()
            java.util.List r7 = (java.util.List) r7
            kotlinx.coroutines.flow.StateFlowImpl r2 = r6.recentlyDeactivatedModeIds
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            r0.label = r3
            java.lang.Object r6 = r6.buildTileData(r7, r2, r0)
            if (r6 != r1) goto Lb1
            return r1
        Lb1:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor.getCurrentTileModel(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        return tileData();
    }

    public final Flow tileData() {
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowExtKt.traceAs(FlowKt.flowCombine(this.zenModeInteractor.modes, this.recentlyDeactivatedModeIds, new C07431(null)), "tileData"), this.bgDispatcher));
    }
}
