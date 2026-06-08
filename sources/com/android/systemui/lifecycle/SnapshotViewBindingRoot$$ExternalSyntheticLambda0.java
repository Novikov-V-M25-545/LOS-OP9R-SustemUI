package com.android.systemui.lifecycle;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapshotViewBindingRoot$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SnapshotViewBindingRoot f$0;

    public /* synthetic */ SnapshotViewBindingRoot$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        SnapshotViewBindingRoot snapshotViewBindingRoot = this.f$0;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) obj;
                if (Looper.myLooper() != snapshotViewBindingRoot.handler.getLooper()) {
                    Handler handler = snapshotViewBindingRoot.handler;
                    SnapshotViewBindingKt$sam$java_lang_Runnable$0 snapshotViewBindingKt$sam$java_lang_Runnable$0 = new SnapshotViewBindingKt$sam$java_lang_Runnable$0();
                    snapshotViewBindingKt$sam$java_lang_Runnable$0.function = function0;
                    VarHandle.storeStoreFence();
                    handler.post(snapshotViewBindingKt$sam$java_lang_Runnable$0);
                } else {
                    function0.invoke();
                }
                break;
            default:
                snapshotViewBindingRoot.invalidatedBindings.plusAssign((SnapshotViewBinding) obj);
                if (!snapshotViewBindingRoot.isFrameScheduled) {
                    snapshotViewBindingRoot.choreographer.postFrameCallback(snapshotViewBindingRoot.frameCallback);
                    snapshotViewBindingRoot.isFrameScheduled = true;
                }
                break;
        }
        return unit;
    }
}
