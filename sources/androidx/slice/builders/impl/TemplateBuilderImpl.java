package androidx.slice.builders.impl;

import androidx.slice.Slice;
import androidx.slice.SliceSpec;
import androidx.slice.SystemClock;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TemplateBuilderImpl {
    public final SystemClock mClock;
    public final Slice.Builder mSliceBuilder;
    public final SliceSpec mSpec;

    public TemplateBuilderImpl(Slice.Builder builder, SliceSpec sliceSpec, SystemClock systemClock) {
        this.mSliceBuilder = builder;
        this.mSpec = sliceSpec;
        this.mClock = systemClock;
    }

    public abstract void apply(Slice.Builder builder);

    public Slice build() {
        SliceSpec sliceSpec = this.mSpec;
        Slice.Builder builder = this.mSliceBuilder;
        builder.mSpec = sliceSpec;
        apply(builder);
        return this.mSliceBuilder.build();
    }
}
