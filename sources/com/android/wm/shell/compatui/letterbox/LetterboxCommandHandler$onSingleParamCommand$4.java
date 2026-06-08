package com.android.wm.shell.compatui.letterbox;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class LetterboxCommandHandler$onSingleParamCommand$4 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        LetterboxCommandHandler letterboxCommandHandler = (LetterboxCommandHandler) this.receiver;
        letterboxCommandHandler.getClass();
        try {
            return Integer.valueOf(letterboxCommandHandler.context.getResources().getIdentifier(str, "color", "com.android.internal"));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
