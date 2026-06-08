package com.android.systemui.notifications.ui.viewmodel;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel$$ExternalSyntheticLambda0;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationsShadeOverlayActionsViewModel extends UserActionsViewModel {
    public ShadeModeInteractorImpl shadeModeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$3, reason: invalid class name */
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
        OverlayKey overlayKey = Overlays.NotificationsShade;
        UserActionResult.HideOverlay hideOverlay = new UserActionResult.HideOverlay(overlayKey);
        OverlayKey overlayKey2 = Overlays.QuickSettingsShade;
        Set set = ArraysKt.toSet(new OverlayKey[]{overlayKey});
        UserActionResult.ShowOverlay.HideCurrentOverlays.Some some = new UserActionResult.ShowOverlay.HideCurrentOverlays.Some();
        some.overlays = set;
        UserActionResult.ShowOverlay showOverlay = new UserActionResult.ShowOverlay(overlayKey2, some, 6);
        ReadonlyStateFlow readonlyStateFlow = this.shadeModeInteractor.isFullWidthShade;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$setActions = userActionsViewModel$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2 notificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2 = new NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2();
        notificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2.$this_unsafeFlow = anonymousClass3;
        notificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2.$hideNotificationsShade$inlined = hideOverlay;
        notificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2.$openQuickSettingsShade$inlined = showOverlay;
        VarHandle.storeStoreFence();
        Object objCollect = readonlyStateFlow.$$delegate_0.collect(notificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2, continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? objCollect : unit;
    }
}
