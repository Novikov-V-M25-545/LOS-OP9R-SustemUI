package com.android.systemui.controls.ui;

import android.widget.ArrayAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OverflowMenuAdapter extends ArrayAdapter {
    public List ids;
    public ControlsUiControllerImpl$$ExternalSyntheticLambda0 isEnabledInternal;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MenuItem {
        public final long id;
        public final CharSequence text;

        public MenuItem(CharSequence charSequence, long j) {
            this.text = charSequence;
            this.id = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MenuItem)) {
                return false;
            }
            MenuItem menuItem = (MenuItem) obj;
            return Intrinsics.areEqual(this.text, menuItem.text) && this.id == menuItem.id;
        }

        public final int hashCode() {
            return Long.hashCode(this.id) + (this.text.hashCode() * 31);
        }

        public final String toString() {
            return "MenuItem(text=" + ((Object) this.text) + ", id=" + this.id + ")";
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final long getItemId(int i) {
        return ((Number) ((ArrayList) this.ids).get(i)).longValue();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return ((Boolean) this.isEnabledInternal.invoke(this, Integer.valueOf(i))).booleanValue();
    }
}
