package com.android.systemui.volume.panel.ui.layout;

import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import java.util.Comparator;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultComponentsLayoutManager this$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ComparisonsKt___ComparisonsJvmKt.compareValues(Integer.valueOf(CollectionsKt.indexOf(this.this$0.headerComponents, ((ComponentState) obj).key)), Integer.valueOf(CollectionsKt.indexOf(this.this$0.headerComponents, ((ComponentState) obj2).key)));
            default:
                return ComparisonsKt___ComparisonsJvmKt.compareValues(Integer.valueOf(CollectionsKt.indexOf(this.this$0.footerComponents, ((ComponentState) obj).key)), Integer.valueOf(CollectionsKt.indexOf(this.this$0.footerComponents, ((ComponentState) obj2).key)));
        }
    }
}
