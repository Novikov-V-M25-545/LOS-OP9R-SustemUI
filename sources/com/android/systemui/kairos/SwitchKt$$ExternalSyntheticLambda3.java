package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.IncrementalImpl;
import com.android.systemui.kairos.internal.NetworkScope;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SwitchKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ NameData f$1;
    public /* synthetic */ EventsInit f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        NameData nameData = this.f$1;
        EventsInit eventsInit = this.f$2;
        NetworkScope networkScope = (NetworkScope) obj;
        StateImpl stateImpl = (StateImpl) state.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect(networkScope);
        return new IncrementalImpl(nameData, stateImpl.changes, (EventsImpl) EventsKt.getInit(eventsInit).connect(networkScope), stateImpl.store);
    }
}
