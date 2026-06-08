package com.android.systemui.ambient.touch;

import android.graphics.Rect;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.log.core.LogMessage;
import java.util.stream.Collectors;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ TouchMonitor$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((LogMessage) obj).setStr1((String) ((TouchMonitor) obj2).mActiveTouchSessions.stream().map(new TouchMonitor$$ExternalSyntheticLambda7(0)).map(new TouchMonitor$$ExternalSyntheticLambda7(1)).collect(Collectors.joining(",")));
                break;
            case 1:
                ((LogMessage) obj).setInt1(((TouchMonitor.TouchSessionImpl) obj2).hashCode());
                break;
            default:
                ((LogMessage) obj).setStr1(((Rect) obj2).toString());
                break;
        }
        return Unit.INSTANCE;
    }
}
