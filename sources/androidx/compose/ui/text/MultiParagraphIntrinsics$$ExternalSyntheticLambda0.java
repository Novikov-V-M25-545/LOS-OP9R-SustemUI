package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MultiParagraphIntrinsics$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MultiParagraphIntrinsics f$0;

    public /* synthetic */ MultiParagraphIntrinsics$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        Object obj2;
        int i = this.$r8$classId;
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.f$0;
        switch (i) {
            case 0:
                List list = multiParagraphIntrinsics.infoList;
                if (list.isEmpty()) {
                    obj = null;
                } else {
                    ArrayList arrayList = (ArrayList) list;
                    Object obj3 = arrayList.get(0);
                    float minIntrinsicWidth = ((ParagraphIntrinsicInfo) obj3).intrinsics.getMinIntrinsicWidth();
                    int i2 = 1;
                    int size = arrayList.size() - 1;
                    if (1 <= size) {
                        while (true) {
                            Object obj4 = arrayList.get(i2);
                            float minIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj4).intrinsics.getMinIntrinsicWidth();
                            if (Float.compare(minIntrinsicWidth, minIntrinsicWidth2) < 0) {
                                obj3 = obj4;
                                minIntrinsicWidth = minIntrinsicWidth2;
                            }
                            if (i2 != size) {
                                i2++;
                            }
                        }
                    }
                    obj = obj3;
                }
                ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) obj;
                return Float.valueOf(paragraphIntrinsicInfo != null ? paragraphIntrinsicInfo.intrinsics.getMinIntrinsicWidth() : 0.0f);
            default:
                List list2 = multiParagraphIntrinsics.infoList;
                if (list2.isEmpty()) {
                    obj2 = null;
                } else {
                    ArrayList arrayList2 = (ArrayList) list2;
                    Object obj5 = arrayList2.get(0);
                    float maxIntrinsicWidth = ((ParagraphIntrinsicInfo) obj5).intrinsics.layoutIntrinsics.getMaxIntrinsicWidth();
                    int i3 = 1;
                    int size2 = arrayList2.size() - 1;
                    if (1 <= size2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i3);
                            float maxIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj6).intrinsics.layoutIntrinsics.getMaxIntrinsicWidth();
                            if (Float.compare(maxIntrinsicWidth, maxIntrinsicWidth2) < 0) {
                                obj5 = obj6;
                                maxIntrinsicWidth = maxIntrinsicWidth2;
                            }
                            if (i3 != size2) {
                                i3++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = (ParagraphIntrinsicInfo) obj2;
                return Float.valueOf(paragraphIntrinsicInfo2 != null ? paragraphIntrinsicInfo2.intrinsics.layoutIntrinsics.getMaxIntrinsicWidth() : 0.0f);
        }
    }
}
