package com.android.systemui.screenshot.resources;

import android.content.Context;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Messages {
    public final Context context;
    public final Lazy savingScreenshotAnnouncement$delegate;
    public final Lazy savingToPrivateProfileAnnouncement$delegate;
    public final Lazy savingToWorkProfileAnnouncement$delegate;

    public Messages(Context context) {
        this.context = context;
        Messages$$ExternalSyntheticLambda0 messages$$ExternalSyntheticLambda0 = new Messages$$ExternalSyntheticLambda0(0);
        messages$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.savingScreenshotAnnouncement$delegate = LazyKt__LazyJVMKt.lazy(messages$$ExternalSyntheticLambda0);
        Messages$$ExternalSyntheticLambda0 messages$$ExternalSyntheticLambda02 = new Messages$$ExternalSyntheticLambda0(1);
        messages$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.savingToWorkProfileAnnouncement$delegate = LazyKt__LazyJVMKt.lazy(messages$$ExternalSyntheticLambda02);
        Messages$$ExternalSyntheticLambda0 messages$$ExternalSyntheticLambda03 = new Messages$$ExternalSyntheticLambda0(2);
        messages$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.savingToPrivateProfileAnnouncement$delegate = LazyKt__LazyJVMKt.lazy(messages$$ExternalSyntheticLambda03);
    }
}
