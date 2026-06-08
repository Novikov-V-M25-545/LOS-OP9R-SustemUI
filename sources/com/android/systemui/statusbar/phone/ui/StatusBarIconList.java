package com.android.systemui.statusbar.phone.ui;

import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarIconList {
    public ArrayList mSlots;
    public List mViewOnlySlots;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Slot {
        public StatusBarIconHolder mHolder = null;
        public final String mName;
        public ArrayList mSubSlots;

        public Slot(String str) {
            this.mName = str;
        }

        public void clear() {
            this.mHolder = null;
            if (this.mSubSlots != null) {
                this.mSubSlots = null;
            }
        }

        public final StatusBarIconHolder getHolderForTag(int i) {
            if (i == 0) {
                return this.mHolder;
            }
            ArrayList arrayList = this.mSubSlots;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                StatusBarIconHolder statusBarIconHolder = (StatusBarIconHolder) obj;
                if (statusBarIconHolder.tag == i) {
                    return statusBarIconHolder;
                }
            }
            return null;
        }

        public final List getHolderListInViewOrder() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.mSubSlots;
            if (arrayList2 != null) {
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    arrayList.add((StatusBarIconHolder) this.mSubSlots.get(size));
                }
            }
            StatusBarIconHolder statusBarIconHolder = this.mHolder;
            if (statusBarIconHolder != null) {
                arrayList.add(statusBarIconHolder);
            }
            return arrayList;
        }

        public final int getIndexForTag(int i) {
            for (int i2 = 0; i2 < this.mSubSlots.size(); i2++) {
                if (((StatusBarIconHolder) this.mSubSlots.get(i2)).tag == i) {
                    return i2;
                }
            }
            return -1;
        }

        public final String toString() {
            String str;
            StatusBarIconHolder statusBarIconHolder = this.mHolder;
            if (this.mSubSlots == null) {
                str = "";
            } else {
                str = "| " + this.mSubSlots.size() + " subSlots: " + ((String) this.mSubSlots.stream().map(new StatusBarIconList$Slot$$ExternalSyntheticLambda0()).collect(Collectors.joining("|")));
            }
            return String.format("(%s) holder=%s %s", this.mName, statusBarIconHolder, str);
        }
    }

    public final int findOrInsertSlot(String str) {
        int size = this.mSlots.size();
        for (int i = 0; i < size; i++) {
            if (((Slot) this.mSlots.get(i)).mName.equals(str)) {
                return i;
            }
        }
        this.mSlots.add(0, new Slot(str));
        return 0;
    }

    public final StatusBarIconHolder getIconHolder(int i, String str) {
        return ((Slot) this.mSlots.get(findOrInsertSlot(str))).getHolderForTag(i);
    }

    public final int getViewIndex(int i, String str) {
        ArrayList arrayList;
        int iFindOrInsertSlot = findOrInsertSlot(str);
        int size = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= iFindOrInsertSlot) {
                break;
            }
            Slot slot = (Slot) this.mSlots.get(i2);
            if (slot.mHolder != null || ((arrayList = slot.mSubSlots) != null && arrayList.size() > 0)) {
                int size2 = slot.mHolder == null ? 0 : 1;
                ArrayList arrayList2 = slot.mSubSlots;
                if (arrayList2 != null) {
                    size2 += arrayList2.size();
                }
                i3 += size2;
            }
            i2++;
        }
        Slot slot2 = (Slot) this.mSlots.get(iFindOrInsertSlot);
        ArrayList arrayList3 = slot2.mSubSlots;
        if (arrayList3 != null) {
            size = arrayList3.size();
            if (i != 0) {
                size = (size - slot2.getIndexForTag(i)) - 1;
            }
        }
        return i3 + size;
    }
}
