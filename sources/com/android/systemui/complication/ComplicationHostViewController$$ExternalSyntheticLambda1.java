package com.android.systemui.complication;

import com.android.systemui.complication.DreamClockTimeComplication;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComplicationHostViewController$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComplicationHostViewController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (ComplicationId) ((Map.Entry) obj).getKey();
            case 1:
                return (ComplicationLayoutParams) ((DreamClockTimeComplication.DreamClockTimeViewHolder) ((Map.Entry) obj).getValue()).mLayoutParamsProvider.get();
            default:
                return ((ComplicationViewModel) obj).mId;
        }
    }
}
