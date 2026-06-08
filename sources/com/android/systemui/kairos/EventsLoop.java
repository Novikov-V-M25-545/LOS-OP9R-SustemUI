package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.CompletableLazy;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EventsLoop extends Events {
    public final CompletableLazy deferred = new CompletableLazy(3);
    public final Init init;

    public EventsLoop() {
        EventsLoop$$ExternalSyntheticLambda0 eventsLoop$$ExternalSyntheticLambda0 = new EventsLoop$$ExternalSyntheticLambda0();
        eventsLoop$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.init = new Init(NameTaggingDisabled.INSTANCE, eventsLoop$$ExternalSyntheticLambda0);
    }

    public final void setLoopback(Events events) {
        if (events != null) {
            CompletableLazy completableLazy = this.deferred;
            if (completableLazy.isInitialized()) {
                throw new IllegalStateException("EventsLoop.loopback has already been set.");
            }
            completableLazy.setValue(events);
        }
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(EventsLoop.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + NameTaggingDisabled.INSTANCE + "]";
    }
}
