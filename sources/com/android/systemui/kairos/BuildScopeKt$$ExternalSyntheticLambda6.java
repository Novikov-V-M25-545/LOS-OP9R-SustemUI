package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ CompletableDeferredImpl f$1;
    public /* synthetic */ SuspendLambda f$2;

    /* JADX WARN: Type inference failed for: r6v1, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag = this.f$0;
        CompletableDeferredImpl completableDeferredImpl = this.f$1;
        ?? r6 = this.f$2;
        EffectScope effectScope = (EffectScope) obj;
        String[] strArr = {"launch"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr)), ((FullNameTag) fullNameTag).operatorName);
        }
        effectScope.launch(EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, fullNameTag, new BuildScopeKt$asyncEffect$job$1$1(completableDeferredImpl, r6, null));
        return Unit.INSTANCE;
    }
}
