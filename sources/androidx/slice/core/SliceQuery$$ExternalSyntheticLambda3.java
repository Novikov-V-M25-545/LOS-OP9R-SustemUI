package androidx.slice.core;

import androidx.slice.SliceItem;
import androidx.slice.core.SliceQuery;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliceQuery$$ExternalSyntheticLambda3 implements SliceQuery.Filter {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;

    @Override // androidx.slice.core.SliceQuery.Filter
    public final boolean filter(SliceItem sliceItem) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.f$0;
                String str2 = this.f$1;
                if (!SliceQuery.checkFormat(sliceItem, str) || !str2.equals(sliceItem.mSubType)) {
                }
                break;
            default:
                String str3 = this.f$0;
                String str4 = this.f$1;
                if (!SliceQuery.checkFormat(sliceItem, str3) || !str4.equals(sliceItem.mSubType)) {
                }
                break;
        }
        return false;
    }
}
