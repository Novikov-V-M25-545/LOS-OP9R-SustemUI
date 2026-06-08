package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import android.content.Intent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.dialog.InternetDialogManager;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiTileUserActionInteractor implements QSTileUserActionInteractor {
    public AccessPointControllerImpl accessPointController;
    public InternetDialogManager internetDialogManager;
    public Intent longClickIntent;
    public CoroutineContext mainContext;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;
    public WifiRepository wifiRepository;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileUserActionInteractor$handleClick$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WifiTileUserActionInteractor.this.new AnonymousClass2(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WifiTileUserActionInteractor wifiTileUserActionInteractor = WifiTileUserActionInteractor.this;
            wifiTileUserActionInteractor.internetDialogManager.create(false, wifiTileUserActionInteractor.accessPointController.canConfigWifi(), this.$expandable);
            return Unit.INSTANCE;
        }
    }

    public final Object handleClick(Expandable expandable, SuspendLambda suspendLambda) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.mainContext, new AnonymousClass2(expandable, null), suspendLambda);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) throws Throwable {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        boolean z = qSTileUserAction instanceof QSTileUserAction.Click;
        Unit unit = Unit.INSTANCE;
        if (z) {
            Object objHandleClick = handleClick(((QSTileUserAction.Click) qSTileUserAction).expandable, (SuspendLambda) continuation);
            if (objHandleClick == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objHandleClick;
            }
        } else {
            if (!(qSTileUserAction instanceof QSTileUserAction.LongClick)) {
                if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
                    throw new NoWhenBranchMatchedException();
                }
                WifiRepository wifiRepository = this.wifiRepository;
                if (((Boolean) wifiRepository.isWifiEnabled().getValue()).booleanValue()) {
                    wifiRepository.disableWifi();
                    return unit;
                }
                wifiRepository.enableWifi();
                return unit;
            }
            Object objWithContext = BuildersKt.withContext(this.mainContext, new WifiTileUserActionInteractor$handleLongClick$2(this, ((QSTileUserAction.LongClick) qSTileUserAction).expandable, null), continuation);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objWithContext != coroutineSingletons) {
                objWithContext = unit;
            }
            if (objWithContext == coroutineSingletons) {
                return objWithContext;
            }
        }
        return unit;
    }
}
