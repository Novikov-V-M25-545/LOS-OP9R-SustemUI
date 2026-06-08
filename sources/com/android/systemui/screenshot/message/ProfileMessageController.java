package com.android.systemui.screenshot.message;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfileMessageController {
    public ProfileFirstRunFileResourcesImpl fileResources;
    public ProfileFirstRunSettingsImpl firstRunSettings;
    public PackageLabelIconProviderImpl packageLabelIconProvider;
    public ProfileTypeRepositoryImpl profileTypes;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FirstRunProfile {
        public static final /* synthetic */ FirstRunProfile[] $VALUES;
        public static final FirstRunProfile PRIVATE;
        public static final FirstRunProfile WORK;

        static {
            FirstRunProfile firstRunProfile = new FirstRunProfile("WORK", 0);
            WORK = firstRunProfile;
            FirstRunProfile firstRunProfile2 = new FirstRunProfile("PRIVATE", 1);
            PRIVATE = firstRunProfile2;
            FirstRunProfile[] firstRunProfileArr = {firstRunProfile, firstRunProfile2};
            $VALUES = firstRunProfileArr;
            EnumEntriesKt.enumEntries(firstRunProfileArr);
        }

        public static FirstRunProfile valueOf(String str) {
            return (FirstRunProfile) Enum.valueOf(FirstRunProfile.class, str);
        }

        public static FirstRunProfile[] values() {
            return (FirstRunProfile[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProfileFirstRunData {
        public LabeledIcon labeledIcon;
        public FirstRunProfile profileType;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProfileFirstRunData)) {
                return false;
            }
            ProfileFirstRunData profileFirstRunData = (ProfileFirstRunData) obj;
            return Intrinsics.areEqual(this.labeledIcon, profileFirstRunData.labeledIcon) && this.profileType == profileFirstRunData.profileType;
        }

        public final int hashCode() {
            return this.profileType.hashCode() + (this.labeledIcon.hashCode() * 31);
        }

        public final String toString() {
            return "ProfileFirstRunData(labeledIcon=" + this.labeledIcon + ", profileType=" + this.profileType + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.message.ProfileMessageController$onScreenshotTaken$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ProfileMessageController.this.onScreenshotTaken(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onScreenshotTaken(android.os.UserHandle r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.message.ProfileMessageController.onScreenshotTaken(android.os.UserHandle, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
