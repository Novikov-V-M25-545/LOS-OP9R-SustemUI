package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PagerWrapperFlingBehavior implements FlingBehavior {
    public SnapFlingBehavior originalFlingBehavior;
    public PagerState pagerState;

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.PagerWrapperFlingBehavior$performFling$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return PagerWrapperFlingBehavior.this.performFling(null, 0.0f, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.foundation.gestures.FlingBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object performFling(androidx.compose.foundation.gestures.ScrollScope r6, float r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r5 = this;
            androidx.compose.foundation.pager.PagerState r0 = r5.pagerState
            boolean r1 = r8 instanceof androidx.compose.foundation.pager.PagerWrapperFlingBehavior.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r8
            androidx.compose.foundation.pager.PagerWrapperFlingBehavior$performFling$1 r1 = (androidx.compose.foundation.pager.PagerWrapperFlingBehavior.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            androidx.compose.foundation.pager.PagerWrapperFlingBehavior$performFling$1 r1 = new androidx.compose.foundation.pager.PagerWrapperFlingBehavior$performFling$1
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L31
            if (r3 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r8 = r5.originalFlingBehavior
            androidx.compose.foundation.pager.PagerWrapperFlingBehavior$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.pager.PagerWrapperFlingBehavior$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r5
            r3.f$1 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.label = r4
            java.lang.Object r8 = r8.performFling(r6, r7, r3, r1)
            if (r8 != r2) goto L4b
            return r2
        L4b:
            java.lang.Number r8 = (java.lang.Number) r8
            float r5 = r8.floatValue()
            float r6 = r0.getCurrentPageOffsetFraction()
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L5b
            goto L92
        L5b:
            float r6 = r0.getCurrentPageOffsetFraction()
            float r6 = java.lang.Math.abs(r6)
            double r1 = (double) r6
            r3 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 >= 0) goto L92
            int r6 = r0.getCurrentPage()
            androidx.compose.foundation.gestures.DefaultScrollableState r8 = r0.scrollableState
            boolean r8 = r8.isScrollInProgress()
            if (r8 == 0) goto L8d
            androidx.compose.runtime.ParcelableSnapshotMutableState r8 = r0.pagerLayoutInfoState
            java.lang.Object r8 = r8.getValue()
            androidx.compose.foundation.pager.PagerMeasureResult r8 = (androidx.compose.foundation.pager.PagerMeasureResult) r8
            kotlinx.coroutines.CoroutineScope r8 = r8.coroutineScope
            androidx.compose.foundation.pager.PagerState$requestScrollToPage$1 r1 = new androidx.compose.foundation.pager.PagerState$requestScrollToPage$1
            r2 = 0
            r1.<init>(r0, r2)
            r3 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r8, r2, r2, r1, r3)
        L8d:
            r8 = 0
            r0.snapToItem$foundation(r7, r8, r6)
            goto L9b
        L92:
            float r6 = r0.getCurrentPageOffsetFraction()
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r6)
        L9b:
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerWrapperFlingBehavior.performFling(androidx.compose.foundation.gestures.ScrollScope, float, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
