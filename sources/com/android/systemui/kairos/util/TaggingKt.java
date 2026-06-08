package com.android.systemui.kairos.util;

import android.os.Build;
import android.os.SystemProperties;
import java.lang.invoke.VarHandle;
import kotlin.InitializedLazyImpl;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TaggingKt {
    public static final boolean TaggingEnabled;

    static {
        boolean z = false;
        if ((Build.IS_ENG || Build.IS_USERDEBUG) && SystemProperties.getBoolean("persist.debug.kairos_name_tagging", false)) {
            z = true;
        }
        TaggingEnabled = z;
    }

    public static final void forceInit(NameData nameData) {
        if (TaggingEnabled) {
            if (nameData instanceof FullNameTag) {
                ((FullNameTag) nameData).name.getValue();
            } else if (!Intrinsics.areEqual(nameData, NameTaggingDisabled.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final PartialNameTag nameTag(String str) {
        TaggingKt$$ExternalSyntheticLambda0 taggingKt$$ExternalSyntheticLambda0 = new TaggingKt$$ExternalSyntheticLambda0(1);
        taggingKt$$ExternalSyntheticLambda0.f$0 = str;
        VarHandle.storeStoreFence();
        return PartialNameTag.m2300boximpl(taggingKt$$ExternalSyntheticLambda0);
    }

    public static final NameData toNameData(NameTag nameTag, String str) {
        if (!TaggingEnabled) {
            return NameTaggingDisabled.INSTANCE;
        }
        if (nameTag == null) {
            return new FullNameTag(new InitializedLazyImpl(str), str);
        }
        if (nameTag instanceof FullNameTag) {
            return (NameData) nameTag;
        }
        if (!(nameTag instanceof PartialNameTag)) {
            if (nameTag instanceof NameTaggingDisabled) {
                return (NameData) nameTag;
            }
            throw new NoWhenBranchMatchedException();
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        TaggingKt$$ExternalSyntheticLambda0 taggingKt$$ExternalSyntheticLambda0 = new TaggingKt$$ExternalSyntheticLambda0(0);
        taggingKt$$ExternalSyntheticLambda0.f$0 = nameTag;
        VarHandle.storeStoreFence();
        return new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, taggingKt$$ExternalSyntheticLambda0), str);
    }
}
