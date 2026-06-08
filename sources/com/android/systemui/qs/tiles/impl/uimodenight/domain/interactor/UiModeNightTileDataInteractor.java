package com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor;

import android.app.UiModeManager;
import android.content.Context;
import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.model.UiModeNightTileModel;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.systemui.util.time.DateFormatUtil;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.time.LocalTime;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UiModeNightTileDataInteractor implements QSTileDataInteractor {
    public BatteryController batteryController;
    public ConfigurationController configurationController;
    public Context context;
    public DateFormatUtil dateFormatUtil;
    public LocationController locationController;
    public UiModeManager uiModeManager;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.UiModeNightTileDataInteractor$tileData$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = UiModeNightTileDataInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
                producerCoroutine.mo2676trySendJP2dKIU(UiModeNightTileDataInteractor.access$createModel(UiModeNightTileDataInteractor.this));
                UiModeNightTileDataInteractor uiModeNightTileDataInteractor = UiModeNightTileDataInteractor.this;
                UiModeNightTileDataInteractor$tileData$1$configurationCallback$1 uiModeNightTileDataInteractor$tileData$1$configurationCallback$1 = new UiModeNightTileDataInteractor$tileData$1$configurationCallback$1();
                uiModeNightTileDataInteractor$tileData$1$configurationCallback$1.$$this$conflatedCallbackFlow = producerCoroutine;
                uiModeNightTileDataInteractor$tileData$1$configurationCallback$1.this$0 = uiModeNightTileDataInteractor;
                VarHandle.storeStoreFence();
                uiModeNightTileDataInteractor.configurationController.addCallback(uiModeNightTileDataInteractor$tileData$1$configurationCallback$1);
                UiModeNightTileDataInteractor uiModeNightTileDataInteractor2 = UiModeNightTileDataInteractor.this;
                UiModeNightTileDataInteractor$tileData$1$batteryCallback$1 uiModeNightTileDataInteractor$tileData$1$batteryCallback$1 = new UiModeNightTileDataInteractor$tileData$1$batteryCallback$1();
                uiModeNightTileDataInteractor$tileData$1$batteryCallback$1.$$this$conflatedCallbackFlow = producerCoroutine;
                uiModeNightTileDataInteractor$tileData$1$batteryCallback$1.this$0 = uiModeNightTileDataInteractor2;
                VarHandle.storeStoreFence();
                ((BatteryControllerImpl) uiModeNightTileDataInteractor2.batteryController).addCallback(uiModeNightTileDataInteractor$tileData$1$batteryCallback$1);
                UiModeNightTileDataInteractor uiModeNightTileDataInteractor3 = UiModeNightTileDataInteractor.this;
                UiModeNightTileDataInteractor$tileData$1$locationCallback$1 uiModeNightTileDataInteractor$tileData$1$locationCallback$1 = new UiModeNightTileDataInteractor$tileData$1$locationCallback$1();
                uiModeNightTileDataInteractor$tileData$1$locationCallback$1.$$this$conflatedCallbackFlow = producerCoroutine;
                uiModeNightTileDataInteractor$tileData$1$locationCallback$1.this$0 = uiModeNightTileDataInteractor3;
                VarHandle.storeStoreFence();
                ((LocationControllerImpl) uiModeNightTileDataInteractor3.locationController).addCallback(uiModeNightTileDataInteractor$tileData$1$locationCallback$1);
                UiModeNightTileDataInteractor uiModeNightTileDataInteractor4 = UiModeNightTileDataInteractor.this;
                UiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 = new UiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0();
                uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$0 = uiModeNightTileDataInteractor4;
                uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$1 = uiModeNightTileDataInteractor$tileData$1$configurationCallback$1;
                uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$2 = uiModeNightTileDataInteractor$tileData$1$batteryCallback$1;
                uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$3 = uiModeNightTileDataInteractor$tileData$1$locationCallback$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerCoroutine, uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public static final UiModeNightTileModel access$createModel(UiModeNightTileDataInteractor uiModeNightTileDataInteractor) {
        int nightMode = uiModeNightTileDataInteractor.uiModeManager.getNightMode();
        boolean z = (uiModeNightTileDataInteractor.context.getResources().getConfiguration().uiMode & 48) == 32;
        boolean z2 = ((BatteryControllerImpl) uiModeNightTileDataInteractor.batteryController).mPowerSave;
        boolean zIsLocationEnabled = ((LocationControllerImpl) uiModeNightTileDataInteractor.locationController).isLocationEnabled();
        int nightModeCustomType = uiModeNightTileDataInteractor.uiModeManager.getNightModeCustomType();
        boolean zIs24HourFormat = uiModeNightTileDataInteractor.dateFormatUtil.is24HourFormat();
        LocalTime customNightModeEnd = uiModeNightTileDataInteractor.uiModeManager.getCustomNightModeEnd();
        LocalTime customNightModeStart = uiModeNightTileDataInteractor.uiModeManager.getCustomNightModeStart();
        UiModeNightTileModel uiModeNightTileModel = new UiModeNightTileModel();
        uiModeNightTileModel.uiMode = nightMode;
        uiModeNightTileModel.isNightMode = z;
        uiModeNightTileModel.isPowerSave = z2;
        uiModeNightTileModel.isLocationEnabled = zIsLocationEnabled;
        uiModeNightTileModel.nightModeCustomType = nightModeCustomType;
        uiModeNightTileModel.is24HourFormat = zIs24HourFormat;
        uiModeNightTileModel.customNightModeEnd = customNightModeEnd;
        uiModeNightTileModel.customNightModeStart = customNightModeStart;
        VarHandle.storeStoreFence();
        return uiModeNightTileModel;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null));
    }
}
