package com.android.systemui.screencapture.record.largescreen.domain.interactor;

import android.os.Handler;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.util.ScreenshotHelper;
import com.android.internal.util.ScreenshotRequest;
import com.android.systemui.screenshot.ImageCaptureImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotInteractor {
    public CoroutineContext backgroundContext;
    public Handler backgroundHandler;
    public ImageCaptureImpl imageCapture;
    public ScreenshotHelper screenshotHelper;
    public UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ScreenshotInteractor.this.requestPartialScreenshot(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$takeScreenshot$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ScreenshotRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ScreenshotRequest screenshotRequest, Continuation continuation) {
            super(2, continuation);
            this.$request = screenshotRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenshotInteractor.this.new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ScreenshotInteractor screenshotInteractor = ScreenshotInteractor.this;
            screenshotInteractor.screenshotHelper.takeScreenshot(this.$request, screenshotInteractor.backgroundHandler, (Consumer) null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0096, code lost:
    
        if (takeScreenshot(r8, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object requestPartialScreenshot(android.graphics.Rect r8, int r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$1 r0 = (com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$1 r0 = new com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r7 = r0.L$2
            com.android.internal.util.ScreenshotRequest r7 = (com.android.internal.util.ScreenshotRequest) r7
            java.lang.Object r7 = r0.L$1
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            java.lang.Object r7 = r0.L$0
            android.graphics.Rect r7 = (android.graphics.Rect) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L99
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            int r9 = r0.I$0
            java.lang.Object r8 = r0.L$0
            android.graphics.Rect r8 = (android.graphics.Rect) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L60
        L49:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.coroutines.CoroutineContext r10 = r7.backgroundContext
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$bitmap$1 r2 = new com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$bitmap$1
            r2.<init>(r7, r9, r8, r5)
            r0.L$0 = r8
            r0.I$0 = r9
            r0.label = r4
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0)
            if (r10 != r1) goto L60
            goto L98
        L60:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            com.android.internal.util.ScreenshotRequest$Builder r2 = new com.android.internal.util.ScreenshotRequest$Builder
            r4 = 3
            r6 = 7
            r2.<init>(r4, r6)
            com.android.internal.util.ScreenshotRequest$Builder r10 = r2.setBitmap(r10)
            com.android.internal.util.ScreenshotRequest$Builder r8 = r10.setBoundsOnScreen(r8)
            com.android.internal.util.ScreenshotRequest$Builder r8 = r8.setDisplayId(r9)
            com.android.systemui.user.data.repository.UserRepositoryImpl r10 = r7.userRepository
            android.content.pm.UserInfo r10 = r10.getSelectedUserInfo()
            int r10 = r10.id
            com.android.internal.util.ScreenshotRequest$Builder r8 = r8.setUserId(r10)
            com.android.internal.util.ScreenshotRequest r8 = r8.build()
            r8.getClass()
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r7 = r7.takeScreenshot(r8, r0)
            if (r7 != r1) goto L99
        L98:
            return r1
        L99:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.requestPartialScreenshot(android.graphics.Rect, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object takeScreenshot(ScreenshotRequest screenshotRequest, ContinuationImpl continuationImpl) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(screenshotRequest, null), continuationImpl);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
