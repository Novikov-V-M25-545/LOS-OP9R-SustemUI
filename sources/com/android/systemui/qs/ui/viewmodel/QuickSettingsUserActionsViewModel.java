package com.android.systemui.qs.ui.viewmodel;

import com.android.compose.animation.scene.Back;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickSettingsUserActionsViewModel extends UserActionsViewModel {
    public QuickSettingsUserActionsViewModel$special$$inlined$map$1 backScene;
    public EditModeViewModel editModeViewModel;

    /* JADX INFO: renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsUserActionsViewModel$hydrateActions$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.L$0 = (SceneKey) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            SceneKey sceneKey = (SceneKey) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MapBuilder mapBuilder = new MapBuilder();
            if (!z) {
                mapBuilder.put(Back.INSTANCE, UserActionResult.Companion.invoke$default(sceneKey, null, 6));
                mapBuilder.put(Swipe.Up, UserActionResult.Companion.invoke$default(sceneKey, null, 6));
            }
            Swipe.Companion companion = Swipe.Companion;
            mapBuilder.put(Swipe.Companion.m840UploWS4t8$default(Edge.Bottom), UserActionResult.Companion.invoke$default(SceneFamilies.Home, null, 6));
            return mapBuilder.build();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsUserActionsViewModel$hydrateActions$3, reason: invalid class name */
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
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(this.editModeViewModel.isEditing, this.backScene, new AnonymousClass2(3, null));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$setActions = userActionsViewModel$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass3, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
