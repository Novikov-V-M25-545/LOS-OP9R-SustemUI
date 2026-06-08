package com.android.systemui.shared.condition;

import com.android.systemui.shared.condition.Monitor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Monitor$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ Monitor f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Monitor monitor = this.f$0;
        ((Monitor.SubscriptionState) monitor.mSubscriptions.get((Monitor.Subscription.Token) obj)).update(monitor);
    }
}
