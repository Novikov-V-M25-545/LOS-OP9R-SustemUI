package com.android.systemui.statusbar.pipeline.battery.ui.viewmodel;

import android.content.Context;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryAttributionModel;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BatteryViewModel$contentDescription$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ Context $context;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BatteryAttributionModel.values().length];
            try {
                BatteryAttributionModel batteryAttributionModel = BatteryAttributionModel.Defend;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel2 = BatteryAttributionModel.Defend;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel3 = BatteryAttributionModel.Defend;
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel4 = BatteryAttributionModel.Defend;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryViewModel$contentDescription$2(Context context, Continuation continuation) {
        super(3, continuation);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BatteryViewModel$contentDescription$2 batteryViewModel$contentDescription$2 = new BatteryViewModel$contentDescription$2(this.$context, (Continuation) obj3);
        batteryViewModel$contentDescription$2.L$0 = (BatteryAttributionModel) obj;
        batteryViewModel$contentDescription$2.L$1 = (Integer) obj2;
        return batteryViewModel$contentDescription$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BatteryAttributionModel batteryAttributionModel = (BatteryAttributionModel) this.L$0;
        Integer num = (Integer) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i = batteryAttributionModel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[batteryAttributionModel.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? new ContentDescription.Loaded(this.$context.getString(R.string.accessibility_battery_level, num)) : new ContentDescription.Loaded(this.$context.getString(R.string.accessibility_battery_unknown)) : new ContentDescription.Loaded(this.$context.getString(R.string.accessibility_battery_level_battery_saver_with_percent, num)) : new ContentDescription.Loaded(this.$context.getString(R.string.accessibility_battery_level_charging, num)) : new ContentDescription.Loaded(this.$context.getString(R.string.accessibility_battery_level_charging_paused, num));
    }
}
