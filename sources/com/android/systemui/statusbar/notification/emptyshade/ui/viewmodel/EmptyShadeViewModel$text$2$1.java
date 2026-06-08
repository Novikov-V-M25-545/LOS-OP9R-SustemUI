package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import android.icu.text.MessageFormat;
import com.android.systemui.statusbar.policy.domain.model.ActiveZenModes;
import com.android.systemui.statusbar.policy.domain.model.ZenModeInfo;
import com.android.wm.shell.R;
import java.util.HashMap;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EmptyShadeViewModel$text$2$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ EmptyShadeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyShadeViewModel$text$2$1(EmptyShadeViewModel emptyShadeViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = emptyShadeViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EmptyShadeViewModel$text$2$1 emptyShadeViewModel$text$2$1 = new EmptyShadeViewModel$text$2$1(this.this$0, (Continuation) obj3);
        emptyShadeViewModel$text$2$1.L$0 = (ActiveZenModes) obj;
        emptyShadeViewModel$text$2$1.L$1 = (Locale) obj2;
        return emptyShadeViewModel$text$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActiveZenModes activeZenModes = (ActiveZenModes) this.L$0;
        Locale locale = (Locale) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        EmptyShadeViewModel emptyShadeViewModel = this.this$0;
        emptyShadeViewModel.getClass();
        MessageFormat messageFormat = new MessageFormat(emptyShadeViewModel.context.getString(R.string.modes_suppressing_shade_text), locale);
        HashMap map = new HashMap();
        map.put("count", Integer.valueOf(activeZenModes.count));
        ZenModeInfo zenModeInfo = activeZenModes.main;
        if (zenModeInfo != null) {
            map.put("mode", zenModeInfo.name);
        }
        return messageFormat.format(map);
    }
}
