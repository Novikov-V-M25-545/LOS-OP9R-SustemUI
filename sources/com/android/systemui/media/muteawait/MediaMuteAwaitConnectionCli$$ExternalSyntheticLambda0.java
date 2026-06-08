package com.android.systemui.media.muteawait;

import com.android.systemui.media.muteawait.MediaMuteAwaitConnectionCli;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaMuteAwaitConnectionCli f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaMuteAwaitConnectionCli mediaMuteAwaitConnectionCli = this.f$0;
        MediaMuteAwaitConnectionCli.MuteAwaitCommand muteAwaitCommand = new MediaMuteAwaitConnectionCli.MuteAwaitCommand();
        muteAwaitCommand.this$0 = mediaMuteAwaitConnectionCli;
        VarHandle.storeStoreFence();
        return muteAwaitCommand;
    }
}
