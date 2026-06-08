package com.android.systemui.media.taptotransfer;

import com.android.systemui.media.taptotransfer.MediaTttCommandLineHelper;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaTttCommandLineHelper$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaTttCommandLineHelper f$0;

    public /* synthetic */ MediaTttCommandLineHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        MediaTttCommandLineHelper mediaTttCommandLineHelper = this.f$0;
        switch (i) {
            case 0:
                MediaTttCommandLineHelper.SenderCommand senderCommand = new MediaTttCommandLineHelper.SenderCommand(0);
                senderCommand.this$0 = mediaTttCommandLineHelper;
                VarHandle.storeStoreFence();
                return senderCommand;
            default:
                MediaTttCommandLineHelper.SenderCommand senderCommand2 = new MediaTttCommandLineHelper.SenderCommand(1);
                senderCommand2.this$0 = mediaTttCommandLineHelper;
                VarHandle.storeStoreFence();
                return senderCommand2;
        }
    }
}
