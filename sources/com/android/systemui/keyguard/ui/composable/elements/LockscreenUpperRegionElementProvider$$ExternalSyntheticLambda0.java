package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider f$0;

    public /* synthetic */ LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LockscreenUpperRegionElementProvider lockscreenUpperRegionElementProvider = this.f$0;
        switch (i) {
            case 0:
                LockscreenUpperRegionElementProvider.UpperRegionElement upperRegionElement = new LockscreenUpperRegionElementProvider.UpperRegionElement();
                upperRegionElement.this$0 = lockscreenUpperRegionElementProvider;
                upperRegionElement.key = LockscreenElementKeys.Region.INSTANCE.getUpper();
                upperRegionElement.context = lockscreenUpperRegionElementProvider.context;
                VarHandle.storeStoreFence();
                return Collections.singletonList(upperRegionElement);
            default:
                return lockscreenUpperRegionElementProvider.viewModelFactory.create();
        }
    }
}
