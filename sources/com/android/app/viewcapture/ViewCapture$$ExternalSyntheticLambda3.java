package com.android.app.viewcapture;

import com.android.app.viewcapture.data.MotionWindowData;
import com.android.app.viewcapture.data.WindowData;
import com.google.protobuf.Internal;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewCapture$$ExternalSyntheticLambda3 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ArrayList f$0;

    public /* synthetic */ ViewCapture$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        ArrayList arrayList = this.f$0;
        switch (i) {
            case 0:
                Optional optionalFindFirst = ((List) obj).stream().findFirst();
                ViewCapture$$ExternalSyntheticLambda3 viewCapture$$ExternalSyntheticLambda3 = new ViewCapture$$ExternalSyntheticLambda3(1);
                viewCapture$$ExternalSyntheticLambda3.f$0 = arrayList;
                VarHandle.storeStoreFence();
                return optionalFindFirst.map(viewCapture$$ExternalSyntheticLambda3);
            default:
                MotionWindowData.Builder builderNewBuilder = MotionWindowData.newBuilder();
                Internal.ProtobufList frameDataList = ((WindowData) obj).getFrameDataList();
                builderNewBuilder.copyOnWrite();
                MotionWindowData.access$400((MotionWindowData) builderNewBuilder.instance, frameDataList);
                List list = (List) arrayList.stream().map(new ViewCapture$$ExternalSyntheticLambda5()).collect(Collectors.toList());
                builderNewBuilder.copyOnWrite();
                MotionWindowData.access$900((MotionWindowData) builderNewBuilder.instance, list);
                return (MotionWindowData) builderNewBuilder.build();
        }
    }
}
