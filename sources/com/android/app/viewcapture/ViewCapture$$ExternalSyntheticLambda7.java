package com.android.app.viewcapture;

import com.android.app.viewcapture.ViewCapture;
import com.android.app.viewcapture.data.FrameData;
import com.android.app.viewcapture.data.ViewNode;
import com.android.app.viewcapture.data.WindowData;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewCapture$$ExternalSyntheticLambda7 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewCapture.ViewIdProvider f$0;
    public /* synthetic */ ArrayList f$1;

    public /* synthetic */ ViewCapture$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                ViewCapture.ViewIdProvider viewIdProvider = this.f$0;
                ArrayList arrayList = this.f$1;
                Stream stream = ((List) obj).stream();
                ViewCapture$$ExternalSyntheticLambda7 viewCapture$$ExternalSyntheticLambda7 = new ViewCapture$$ExternalSyntheticLambda7(i);
                viewCapture$$ExternalSyntheticLambda7.f$0 = viewIdProvider;
                viewCapture$$ExternalSyntheticLambda7.f$1 = arrayList;
                VarHandle.storeStoreFence();
                return (List) stream.map(viewCapture$$ExternalSyntheticLambda7).collect(Collectors.toList());
            default:
                ViewCapture.ViewIdProvider viewIdProvider2 = this.f$0;
                ArrayList arrayList2 = this.f$1;
                ViewCapture.WindowListener windowListener = (ViewCapture.WindowListener) obj;
                ViewCapture.ViewPropertyRef[] viewPropertyRefArr = (ViewCapture.ViewPropertyRef[]) windowListener.mNodesBg.get();
                long[] jArr = (long[]) windowListener.mFrameTimesNanosBg.get();
                WindowData.Builder builderNewBuilder = WindowData.newBuilder();
                String str = windowListener.name;
                builderNewBuilder.copyOnWrite();
                WindowData.access$700((WindowData) builderNewBuilder.instance, str);
                int i2 = windowListener.this$0.mMemorySize;
                if (viewPropertyRefArr[i2 - 1] == null) {
                    i2 = windowListener.mFrameIndexBg + 1;
                }
                for (int i3 = i2 - 1; i3 >= 0; i3--) {
                    int i4 = windowListener.this$0.mMemorySize;
                    int i5 = ((windowListener.mFrameIndexBg + i4) - i3) % i4;
                    ViewNode.Builder builderNewBuilder2 = ViewNode.newBuilder();
                    viewPropertyRefArr[i5].toProto(viewIdProvider2, arrayList2, builderNewBuilder2);
                    FrameData.Builder builderNewBuilder3 = FrameData.newBuilder();
                    builderNewBuilder3.copyOnWrite();
                    FrameData.access$300((FrameData) builderNewBuilder3.instance, (ViewNode) builderNewBuilder2.build());
                    long j = jArr[i5];
                    builderNewBuilder3.copyOnWrite();
                    FrameData.access$100((FrameData) builderNewBuilder3.instance, j);
                    builderNewBuilder.copyOnWrite();
                    WindowData.access$200((WindowData) builderNewBuilder.instance, (FrameData) builderNewBuilder3.build());
                }
                return (WindowData) builderNewBuilder.build();
        }
    }
}
