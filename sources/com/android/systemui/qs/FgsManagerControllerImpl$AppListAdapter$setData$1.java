package com.android.systemui.qs;

import androidx.recyclerview.widget.DiffUtil;
import com.android.systemui.qs.FgsManagerControllerImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl$AppListAdapter$setData$1 extends DiffUtil.Callback {
    public /* synthetic */ List $newData;
    public /* synthetic */ Ref$ObjectRef $oldData;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return ((FgsManagerControllerImpl.RunningApp) ((List) this.$oldData.element).get(i)).stopped == ((FgsManagerControllerImpl.RunningApp) this.$newData.get(i2)).stopped;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(((List) this.$oldData.element).get(i), this.$newData.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.$newData.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return ((List) this.$oldData.element).size();
    }
}
