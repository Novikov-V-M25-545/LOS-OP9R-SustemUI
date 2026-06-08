package com.android.traceur;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.traceur.PresetTraceConfigs;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TraceConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public final boolean apps;
    public final boolean attachToBugreport;
    public final int bufferSizeKb;
    public final boolean longTrace;
    public final int maxLongTraceDurationMinutes;
    public final int maxLongTraceSizeMb;
    public final Set tags;
    public final boolean winscope;

    /* JADX INFO: renamed from: com.android.traceur.TraceConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new TraceConfig(parcel.readInt(), parcel.readBoolean(), parcel.readBoolean(), parcel.readBoolean(), parcel.readBoolean(), parcel.readInt(), parcel.readInt(), Set.of((Object[]) parcel.readStringArray()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new TraceConfig[i];
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public boolean apps;
        public boolean attachToBugreport;
        public int bufferSizeKb;
        public boolean longTrace;
        public int maxLongTraceDurationMinutes;
        public int maxLongTraceSizeMb;
        public Set tags;
        public boolean winscope;
    }

    public TraceConfig(int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, int i3, Set set) {
        this.bufferSizeKb = i;
        this.winscope = z;
        this.apps = z2;
        this.longTrace = z3;
        this.attachToBugreport = z4;
        this.maxLongTraceSizeMb = i2;
        this.maxLongTraceDurationMinutes = i3;
        this.tags = set;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.bufferSizeKb);
        parcel.writeBoolean(this.winscope);
        parcel.writeBoolean(this.apps);
        parcel.writeBoolean(this.longTrace);
        parcel.writeBoolean(this.attachToBugreport);
        parcel.writeInt(this.maxLongTraceSizeMb);
        parcel.writeInt(this.maxLongTraceDurationMinutes);
        parcel.writeStringArray((String[]) this.tags.toArray(new TraceConfig$$ExternalSyntheticLambda0()));
    }

    public TraceConfig(PresetTraceConfigs.TraceOptions traceOptions, Set set) {
        this(traceOptions.bufferSizeKb, traceOptions.winscope, traceOptions.apps, traceOptions.longTrace, traceOptions.attachToBugreport, traceOptions.maxLongTraceSizeMb, traceOptions.maxLongTraceDurationMinutes, set);
    }
}
