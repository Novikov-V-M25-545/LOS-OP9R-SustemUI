package com.android.systemui.broadcast;

import android.content.Intent;
import android.os.UserHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BroadcastSender$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BroadcastSender f$0;
    public /* synthetic */ Intent f$1;

    public /* synthetic */ BroadcastSender$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                BroadcastSender broadcastSender = this.f$0;
                broadcastSender.context.sendBroadcast(this.f$1, "com.android.systemui.permission.SELF");
                break;
            case 1:
                BroadcastSender broadcastSender2 = this.f$0;
                broadcastSender2.context.sendBroadcastAsUser(this.f$1, UserHandle.CURRENT);
                break;
            default:
                BroadcastSender broadcastSender3 = this.f$0;
                broadcastSender3.context.sendBroadcast(this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
