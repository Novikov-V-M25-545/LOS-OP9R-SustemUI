package androidx.slice.builders;

import android.app.PendingIntent;
import androidx.slice.Slice;
import androidx.slice.core.SliceActionImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceAction implements androidx.slice.core.SliceAction {
    public SliceActionImpl mSliceAction;

    @Override // androidx.slice.core.SliceAction
    public final int getPriority() {
        return this.mSliceAction.mPriority;
    }

    @Override // androidx.slice.core.SliceAction
    public final boolean isToggle() {
        return this.mSliceAction.isToggle();
    }

    public final void setPrimaryAction(Slice.Builder builder) {
        SliceActionImpl sliceActionImpl = this.mSliceAction;
        PendingIntent action = sliceActionImpl.mAction;
        if (action == null) {
            action = sliceActionImpl.mActionItem.getAction();
        }
        Slice.Builder builderBuildSliceContent = sliceActionImpl.buildSliceContent(builder);
        builderBuildSliceContent.addHints("shortcut", "title");
        builder.addAction(action, builderBuildSliceContent.build(), sliceActionImpl.getSubtype());
    }
}
