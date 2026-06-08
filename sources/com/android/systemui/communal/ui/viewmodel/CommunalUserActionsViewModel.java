package com.android.systemui.communal.ui.viewmodel;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel$$ExternalSyntheticLambda0;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shade.ui.viewmodel.ShadeUserActionsKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalUserActionsViewModel extends UserActionsViewModel {
    public DeviceUnlockedInteractor deviceUnlockedInteractor;
    public ShadeInteractor shadeInteractor;
    public ShadeModeInteractorImpl shadeModeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.CommunalUserActionsViewModel$hydrateActions$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.CommunalUserActionsViewModel$hydrateActions$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01072 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C01072 c01072 = new C01072(3, (Continuation) obj3);
                c01072.Z$0 = zBooleanValue;
                c01072.L$0 = (ShadeMode) obj2;
                return c01072.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair[] pairArrDualShadeActions;
                boolean z = this.Z$0;
                ShadeMode shadeMode = (ShadeMode) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                if (z) {
                    listBuilderCreateListBuilder.add(Swipe.Up.to(Scenes.Gone));
                } else {
                    Swipe swipe = Swipe.Up;
                    OverlayKey overlayKey = Overlays.Bouncer;
                    swipe.getClass();
                    listBuilderCreateListBuilder.add(new Pair(swipe, new UserActionResult.ShowOverlay(overlayKey, null, 14)));
                }
                listBuilderCreateListBuilder.add(Swipe.End.to(Scenes.Lockscreen));
                if (Intrinsics.areEqual(shadeMode, ShadeMode.Single.INSTANCE)) {
                    pairArrDualShadeActions = ShadeUserActionsKt.singleShadeActions$default(3);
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
                        return linkedHashMap;
                    }
                    Pair pair = (Pair) itr.next();
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = CommunalUserActionsViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                return FlowKt.flowOf(MapsKt.emptyMap());
            }
            CommunalUserActionsViewModel communalUserActionsViewModel = CommunalUserActionsViewModel.this;
            ReadonlyStateFlow readonlyStateFlow = communalUserActionsViewModel.deviceUnlockedInteractor.deviceUnlockStatus;
            CommunalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1 communalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1 = new CommunalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1();
            communalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
            VarHandle.storeStoreFence();
            return FlowKt.flowCombine(communalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1, communalUserActionsViewModel.shadeModeInteractor.shadeMode, new C01072(3, null));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.CommunalUserActionsViewModel$hydrateActions$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ UserActionsViewModel$$ExternalSyntheticLambda0 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$setActions.invoke((Map) obj);
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public final Object hydrateActions(UserActionsViewModel$$ExternalSyntheticLambda0 userActionsViewModel$$ExternalSyntheticLambda0, Continuation continuation) {
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(((ShadeInteractorImpl) this.shadeInteractor).isShadeTouchable, new AnonymousClass2(null));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$setActions = userActionsViewModel$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Object objCollect = flowFlatMapLatestConflated.collect(anonymousClass3, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
