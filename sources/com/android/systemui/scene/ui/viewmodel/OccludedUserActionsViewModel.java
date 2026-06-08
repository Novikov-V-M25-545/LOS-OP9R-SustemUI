package com.android.systemui.scene.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shade.ui.viewmodel.ShadeUserActionsKt;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OccludedUserActionsViewModel extends UserActionsViewModel {
    public ShadeModeInteractorImpl shadeModeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            OccludedUserActionsViewModel.this.hydrateActions(null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Function1 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Pair[] pairArrDualShadeActions;
            ShadeMode shadeMode = (ShadeMode) obj;
            Function1 function1 = this.$setActions;
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            if (Intrinsics.areEqual(shadeMode, ShadeMode.Single.INSTANCE)) {
                pairArrDualShadeActions = ShadeUserActionsKt.singleShadeActions$default(1);
            } else if (Intrinsics.areEqual(shadeMode, ShadeMode.Split.INSTANCE)) {
                pairArrDualShadeActions = ShadeUserActionsKt.splitShadeActions();
            } else {
                if (!Intrinsics.areEqual(shadeMode, ShadeMode.Dual.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                pairArrDualShadeActions = ShadeUserActionsKt.dualShadeActions();
            }
            CollectionsKt__MutableCollectionsKt.addAll(listBuilderCreateListBuilder, pairArrDualShadeActions);
            ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listBuilderBuild, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            ListIterator listIterator = listBuilderBuild.listIterator(0);
            while (true) {
                ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                if (!itr.hasNext()) {
                    function1.invoke(linkedHashMap);
                    return Unit.INSTANCE;
                }
                Pair pair = (Pair) itr.next();
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object hydrateActions(com.android.systemui.scene.ui.viewmodel.UserActionsViewModel$$ExternalSyntheticLambda0 r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$1 r0 = (com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$1 r0 = new com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L54
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl r4 = r4.shadeModeInteractor
            kotlinx.coroutines.flow.ReadonlyStateFlow r4 = r4.shadeMode
            com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$2 r6 = new com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$2
            r6.<init>()
            r6.$setActions = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = 0
            r0.L$0 = r5
            r0.label = r3
            kotlinx.coroutines.flow.StateFlow r4 = r4.$$delegate_0
            java.lang.Object r4 = r4.collect(r6, r0)
            if (r4 != r1) goto L54
            return r1
        L54:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel.hydrateActions(com.android.systemui.scene.ui.viewmodel.UserActionsViewModel$$ExternalSyntheticLambda0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
