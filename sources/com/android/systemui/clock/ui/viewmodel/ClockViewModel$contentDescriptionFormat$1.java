package com.android.systemui.clock.ui.viewmodel;

import android.icu.text.DateTimePatternGenerator;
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
final class ClockViewModel$contentDescriptionFormat$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockViewModel$contentDescriptionFormat$1(ClockViewModel clockViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = clockViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ClockViewModel$contentDescriptionFormat$1 clockViewModel$contentDescriptionFormat$1 = new ClockViewModel$contentDescriptionFormat$1(this.this$0, (Continuation) obj3);
        clockViewModel$contentDescriptionFormat$1.Z$0 = zBooleanValue;
        return clockViewModel$contentDescriptionFormat$1.invokeSuspend(Unit.INSTANCE);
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
        clockViewModel.getClass();
        clockViewModel.dateTimePatternGenerator = DateTimePatternGenerator.getInstance(Locale.getDefault());
        String strConcat = clockViewModel.dateFormatUtil.is24HourFormat() ? "Hm" : "hm";
        if (z) {
            strConcat = strConcat.concat("s");
        }
        DateTimePatternGenerator dateTimePatternGenerator = clockViewModel.dateTimePatternGenerator;
        if (dateTimePatternGenerator == null) {
            dateTimePatternGenerator = null;
        }
        return new SimpleDateFormat(dateTimePatternGenerator.getBestPattern(strConcat), Locale.getDefault());
    }
}
