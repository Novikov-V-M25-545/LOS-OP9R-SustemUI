package com.android.systemui.unfold;

import android.content.Context;
import com.android.systemui.unfold.updates.FoldProvider;
import com.android.systemui.unfold.updates.RotationChangeProvider;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider$rotationListener$1;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import com.android.systemui.unfold.util.UnfoldOnlyProgressProvider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldTransitionModule$provideUnfoldOnlyProvider$1 implements Function {
    public /* synthetic */ Object $executor;
    public /* synthetic */ Object $foldProvider;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ UnfoldTransitionModule$provideUnfoldOnlyProvider$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                UnfoldTransitionProgressProvider unfoldTransitionProgressProvider = (UnfoldTransitionProgressProvider) obj;
                FoldProvider foldProvider = (FoldProvider) this.$foldProvider;
                Executor executor = (Executor) this.$executor;
                unfoldTransitionProgressProvider.getClass();
                ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider = new ScopedUnfoldTransitionProgressProvider(unfoldTransitionProgressProvider);
                UnfoldOnlyProgressProvider unfoldOnlyProgressProvider = new UnfoldOnlyProgressProvider();
                unfoldOnlyProgressProvider.scopedProvider = scopedUnfoldTransitionProgressProvider;
                UnfoldOnlyProgressProvider.FoldListener foldListener = new UnfoldOnlyProgressProvider.FoldListener();
                foldListener.this$0 = unfoldOnlyProgressProvider;
                VarHandle.storeStoreFence();
                foldProvider.registerCallback(foldListener, executor);
                UnfoldOnlyProgressProvider.SourceTransitionListener sourceTransitionListener = new UnfoldOnlyProgressProvider.SourceTransitionListener();
                sourceTransitionListener.this$0 = unfoldOnlyProgressProvider;
                VarHandle.storeStoreFence();
                unfoldTransitionProgressProvider.addCallback(sourceTransitionListener);
                VarHandle.storeStoreFence();
                return unfoldOnlyProgressProvider;
            default:
                UnfoldTransitionProgressProvider unfoldTransitionProgressProvider2 = (UnfoldTransitionProgressProvider) obj;
                Context context = (Context) this.$foldProvider;
                RotationChangeProvider rotationChangeProvider = (RotationChangeProvider) this.$executor;
                unfoldTransitionProgressProvider2.getClass();
                NaturalRotationUnfoldProgressProvider naturalRotationUnfoldProgressProvider = new NaturalRotationUnfoldProgressProvider();
                naturalRotationUnfoldProgressProvider.context = context;
                naturalRotationUnfoldProgressProvider.rotationChangeProvider = rotationChangeProvider;
                naturalRotationUnfoldProgressProvider.scopedUnfoldTransitionProgressProvider = new ScopedUnfoldTransitionProgressProvider(unfoldTransitionProgressProvider2);
                NaturalRotationUnfoldProgressProvider$rotationListener$1 naturalRotationUnfoldProgressProvider$rotationListener$1 = new NaturalRotationUnfoldProgressProvider$rotationListener$1();
                naturalRotationUnfoldProgressProvider$rotationListener$1.this$0 = naturalRotationUnfoldProgressProvider;
                VarHandle.storeStoreFence();
                naturalRotationUnfoldProgressProvider.rotationListener = naturalRotationUnfoldProgressProvider$rotationListener$1;
                VarHandle.storeStoreFence();
                return naturalRotationUnfoldProgressProvider;
        }
    }
}
