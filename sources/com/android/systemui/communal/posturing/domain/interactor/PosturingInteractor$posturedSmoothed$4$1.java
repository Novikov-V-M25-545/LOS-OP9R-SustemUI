package com.android.systemui.communal.posturing.domain.interactor;

import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PosturingInteractor$posturedSmoothed$4$1 implements Function1 {
    public static final PosturingInteractor$posturedSmoothed$4$1 INSTANCE = new PosturingInteractor$posturedSmoothed$4$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        return "stationary (" + logMessage.getBool1() + "): " + logMessage.getStr1() + " | orientation (" + logMessage.getBool2() + "): " + logMessage.getStr2();
    }
}
