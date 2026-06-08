package com.android.systemui.bluetooth.qsdialog;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class JobStatus {
    public static final /* synthetic */ JobStatus[] $VALUES;
    public static final JobStatus CANCELLED;
    public static final JobStatus FINISHED;

    static {
        JobStatus jobStatus = new JobStatus("FINISHED", 0);
        FINISHED = jobStatus;
        JobStatus jobStatus2 = new JobStatus("CANCELLED", 1);
        CANCELLED = jobStatus2;
        JobStatus[] jobStatusArr = {jobStatus, jobStatus2};
        $VALUES = jobStatusArr;
        EnumEntriesKt.enumEntries(jobStatusArr);
    }

    public static JobStatus valueOf(String str) {
        return (JobStatus) Enum.valueOf(JobStatus.class, str);
    }

    public static JobStatus[] values() {
        return (JobStatus[]) $VALUES.clone();
    }
}
