package com.android.systemui.mediaprojection.appselector;

import android.content.ComponentName;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1 implements Comparator {
    public /* synthetic */ MediaProjectionAppSelectorController this$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ComponentName componentName = ((RecentTask) obj).topActivityComponent;
        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(componentName != null ? componentName.getPackageName() : null, this.this$0.callerPackageName));
        ComponentName componentName2 = ((RecentTask) obj2).topActivityComponent;
        return ComparisonsKt___ComparisonsJvmKt.compareValues(boolValueOf, Boolean.valueOf(Intrinsics.areEqual(componentName2 != null ? componentName2.getPackageName() : null, this.this$0.callerPackageName)));
    }
}
