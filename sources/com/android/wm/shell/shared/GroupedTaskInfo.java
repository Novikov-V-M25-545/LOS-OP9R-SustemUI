package com.android.wm.shell.shared;

import android.app.TaskInfo;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.wm.shell.shared.split.SplitBounds;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GroupedTaskInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public int mDeskDisplayId;
    public int mDeskId;
    public List mGroupedTasks = null;
    public int[] mMinimizedTaskIds;
    public SplitBounds mSplitBounds;
    public List mTasks;
    public int mType;

    /* JADX INFO: renamed from: com.android.wm.shell.shared.GroupedTaskInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            GroupedTaskInfo groupedTaskInfo = new GroupedTaskInfo();
            groupedTaskInfo.mDeskId = parcel.readInt();
            groupedTaskInfo.mDeskDisplayId = parcel.readInt();
            groupedTaskInfo.mTasks = new ArrayList();
            int i = parcel.readInt();
            for (int i2 = 0; i2 < i; i2++) {
                groupedTaskInfo.mTasks.add(new TaskInfo(parcel));
            }
            groupedTaskInfo.mGroupedTasks = parcel.createTypedArrayList(GroupedTaskInfo.CREATOR);
            groupedTaskInfo.mSplitBounds = (SplitBounds) parcel.readTypedObject(SplitBounds.CREATOR);
            groupedTaskInfo.mType = parcel.readInt();
            groupedTaskInfo.mMinimizedTaskIds = parcel.createIntArray();
            VarHandle.storeStoreFence();
            return groupedTaskInfo;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new GroupedTaskInfo[i];
        }
    }

    public GroupedTaskInfo(int i, int i2, List list, SplitBounds splitBounds, int i3, int[] iArr) {
        this.mDeskId = i;
        this.mDeskDisplayId = i2;
        this.mTasks = list;
        this.mSplitBounds = splitBounds;
        this.mType = i3;
        this.mMinimizedTaskIds = iArr;
        if (iArr == null) {
            return;
        }
        IntStream intStreamStream = Arrays.stream(iArr);
        GroupedTaskInfo$$ExternalSyntheticLambda2 groupedTaskInfo$$ExternalSyntheticLambda2 = new GroupedTaskInfo$$ExternalSyntheticLambda2();
        groupedTaskInfo$$ExternalSyntheticLambda2.f$0 = list;
        VarHandle.storeStoreFence();
        if (!intStreamStream.allMatch(groupedTaskInfo$$ExternalSyntheticLambda2)) {
            throw new IllegalArgumentException("Minimized task IDs contain non-existent Task ID.");
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof GroupedTaskInfo)) {
            return false;
        }
        GroupedTaskInfo groupedTaskInfo = (GroupedTaskInfo) obj;
        return this.mDeskId == groupedTaskInfo.mDeskId && this.mDeskDisplayId == groupedTaskInfo.mDeskDisplayId && this.mType == groupedTaskInfo.mType && Objects.equals(this.mTasks, groupedTaskInfo.mTasks) && Objects.equals(this.mGroupedTasks, groupedTaskInfo.mGroupedTasks) && Objects.equals(this.mSplitBounds, groupedTaskInfo.mSplitBounds) && Arrays.equals(this.mMinimizedTaskIds, groupedTaskInfo.mMinimizedTaskIds);
    }

    public final TaskInfo getTaskInfo1() {
        if (this.mType != 4) {
            return (TaskInfo) CollectionsKt.firstOrNull(this.mTasks);
        }
        throw new IllegalStateException("No indexed tasks for a mixed task");
    }

    public final TaskInfo getTaskInfo2() {
        if (this.mType == 4) {
            throw new IllegalStateException("No indexed tasks for a mixed task");
        }
        if (this.mTasks.size() > 1) {
            return (TaskInfo) this.mTasks.get(1);
        }
        return null;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.mDeskId), Integer.valueOf(this.mDeskDisplayId), Integer.valueOf(this.mType), this.mTasks, this.mGroupedTasks, this.mSplitBounds, Integer.valueOf(Arrays.hashCode(this.mMinimizedTaskIds)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.mType == 4) {
            sb.append("GroupedTasks=" + ((String) this.mGroupedTasks.stream().map(new GroupedTaskInfo$$ExternalSyntheticLambda0()).collect(Collectors.joining(",\n\t", "[\n\t", "\n]"))));
        } else {
            sb.append("Desk ID= ");
            sb.append(this.mDeskId);
            sb.append(", Desk Display ID=");
            sb.append(this.mDeskDisplayId);
            sb.append(", ");
            StringBuilder sb2 = new StringBuilder("Tasks=");
            Stream stream = this.mTasks.stream();
            GroupedTaskInfo$$ExternalSyntheticLambda1 groupedTaskInfo$$ExternalSyntheticLambda1 = new GroupedTaskInfo$$ExternalSyntheticLambda1();
            groupedTaskInfo$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            sb2.append((String) stream.map(groupedTaskInfo$$ExternalSyntheticLambda1).collect(Collectors.joining(", ", "[", "]")));
            sb.append(sb2.toString());
            if (this.mSplitBounds != null) {
                sb.append(", SplitBounds=");
                sb.append(this.mSplitBounds);
            }
            int i = this.mType;
            sb.append(", Type=".concat(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "UNKNOWN" : "MIXED" : "DESK" : "SPLIT" : "FULLSCREEN"));
            sb.append(", Minimized Task IDs=" + Arrays.toString(this.mMinimizedTaskIds));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mDeskId);
        parcel.writeInt(this.mDeskDisplayId);
        List list = this.mTasks;
        int size = list != null ? list.size() : 0;
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            ((TaskInfo) this.mTasks.get(i2)).writeTaskToParcel(parcel, i);
        }
        parcel.writeTypedList(this.mGroupedTasks);
        parcel.writeTypedObject(this.mSplitBounds, i);
        parcel.writeInt(this.mType);
        parcel.writeIntArray(this.mMinimizedTaskIds);
    }
}
