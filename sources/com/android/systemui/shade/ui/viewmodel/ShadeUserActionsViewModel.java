package com.android.systemui.shade.ui.viewmodel;

import com.android.compose.animation.scene.Back;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor$special$$inlined$map$1;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel$$ExternalSyntheticLambda0;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.shade.shared.model.ShadeMode;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeUserActionsViewModel extends UserActionsViewModel {
    public EditModeViewModel editModeViewModel;
    public SceneBackInteractor sceneBackInteractor;
    public ShadeModeInteractorImpl shadeModeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeUserActionsViewModel$hydrateActions$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(4, (Continuation) obj4);
            anonymousClass4.L$0 = (ShadeMode) obj;
            anonymousClass4.Z$0 = zBooleanValue;
            anonymousClass4.L$1 = (SceneKey) obj3;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ShadeMode shadeMode = (ShadeMode) this.L$0;
            boolean z = this.Z$0;
            SceneKey sceneKey = (SceneKey) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MapBuilder mapBuilder = new MapBuilder();
            if (!z) {
                TransitionKey transitionKey = TransitionKeys.ToSplitShade;
                if (!(shadeMode instanceof ShadeMode.Split)) {
                    transitionKey = null;
                }
                mapBuilder.put(Swipe.Up, UserActionResult.Companion.invoke$default(sceneKey, transitionKey, 4));
                mapBuilder.put(Back.INSTANCE, UserActionResult.Companion.invoke$default(sceneKey, transitionKey, 4));
            }
            if (shadeMode instanceof ShadeMode.Single) {
                mapBuilder.put(Swipe.Down, UserActionResult.Companion.invoke$default(Scenes.QuickSettings, null, 6));
            }
            return mapBuilder.build();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeUserActionsViewModel$hydrateActions$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements FlowCollector {
        public /* synthetic */ UserActionsViewModel$$ExternalSyntheticLambda0 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$setActions.invoke((Map) obj);
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public final Object hydrateActions(UserActionsViewModel$$ExternalSyntheticLambda0 userActionsViewModel$$ExternalSyntheticLambda0, Continuation continuation) {
        ReadonlyStateFlow readonlyStateFlow = this.shadeModeInteractor.shadeMode;
        ReadonlyStateFlow readonlyStateFlow2 = this.editModeViewModel.isEditing;
        SceneBackInteractor$special$$inlined$map$1 sceneBackInteractor$special$$inlined$map$1 = this.sceneBackInteractor.backScene;
        ShadeUserActionsViewModel$hydrateActions$$inlined$map$1 shadeUserActionsViewModel$hydrateActions$$inlined$map$1 = new ShadeUserActionsViewModel$hydrateActions$$inlined$map$1(1);
        shadeUserActionsViewModel$hydrateActions$$inlined$map$1.$this_unsafeTransform$inlined = sceneBackInteractor$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        ShadeUserActionsViewModel$hydrateActions$$inlined$map$1 shadeUserActionsViewModel$hydrateActions$$inlined$map$12 = new ShadeUserActionsViewModel$hydrateActions$$inlined$map$1(0);
        shadeUserActionsViewModel$hydrateActions$$inlined$map$12.$this_unsafeTransform$inlined = shadeUserActionsViewModel$hydrateActions$$inlined$map$1;
        VarHandle.storeStoreFence();
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(readonlyStateFlow, readonlyStateFlow2, shadeUserActionsViewModel$hydrateActions$$inlined$map$12, new AnonymousClass4(4, null));
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.$setActions = userActionsViewModel$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine.collect(anonymousClass5, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
