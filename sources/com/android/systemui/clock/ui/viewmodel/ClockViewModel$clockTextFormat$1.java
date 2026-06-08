package com.android.systemui.clock.ui.viewmodel;

import com.android.systemui.util.time.DateFormatUtil;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ClockViewModel$clockTextFormat$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockViewModel$clockTextFormat$1(ClockViewModel clockViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = clockViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ClockViewModel$clockTextFormat$1 clockViewModel$clockTextFormat$1 = new ClockViewModel$clockTextFormat$1(this.this$0, (Continuation) obj3);
        clockViewModel$clockTextFormat$1.Z$0 = zBooleanValue;
        return clockViewModel$clockTextFormat$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ClockViewModel clockViewModel = this.this$0;
        DateFormatUtil dateFormatUtil = clockViewModel.dateFormatUtil;
        String strConcat = dateFormatUtil.is24HourFormat() ? "H:mm" : "h:mm";
        if (z) {
            strConcat = strConcat.concat(":ss");
        }
        if (clockViewModel.amPmStyle == AmPmStyle.Shown && !dateFormatUtil.is24HourFormat()) {
            strConcat = strConcat.concat(" a");
        }
        return new SimpleDateFormat(strConcat, Locale.getDefault());
    }
}
