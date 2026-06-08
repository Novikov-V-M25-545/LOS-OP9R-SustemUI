package com.android.systemui.screenshot;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenshotSoundControllerImpl$playScreenshotSound$2 extends SuspendLambda implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ ScreenshotSoundControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotSoundControllerImpl$playScreenshotSound$2(ScreenshotSoundControllerImpl screenshotSoundControllerImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenshotSoundControllerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenshotSoundControllerImpl$playScreenshotSound$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotSoundControllerImpl$playScreenshotSound$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e A[Catch: IllegalStateException -> 0x0026, TryCatch #0 {IllegalStateException -> 0x0026, blocks: (B:11:0x0022, B:31:0x0060, B:33:0x0064, B:14:0x0028, B:24:0x004a, B:26:0x004e, B:17:0x002f, B:19:0x0039, B:21:0x003d, B:28:0x0053), top: B:43:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064 A[Catch: IllegalStateException -> 0x0026, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x0026, blocks: (B:11:0x0022, B:31:0x0060, B:33:0x0064, B:14:0x0028, B:24:0x004a, B:26:0x004e, B:17:0x002f, B:19:0x0039, B:21:0x003d, B:28:0x0053), top: B:43:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 0
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r6 = 1
            if (r1 == 0) goto L2c
            if (r1 == r6) goto L28
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r7 = r7.L$0
            java.lang.IllegalStateException r7 = (java.lang.IllegalStateException) r7
            kotlin.ResultKt.throwOnFailure(r8)
            return r5
        L1a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L22:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.IllegalStateException -> L26
            goto L60
        L26:
            r8 = move-exception
            goto L69
        L28:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.IllegalStateException -> L26
            goto L4a
        L2c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl r8 = r7.this$0     // Catch: java.lang.IllegalStateException -> L26
            com.android.systemui.screenshot.ScreenshotSoundPolicy r8 = r8.soundPolicy     // Catch: java.lang.IllegalStateException -> L26
            boolean r1 = android.media.MediaActionSound.mustPlayShutterSound()     // Catch: java.lang.IllegalStateException -> L26
            if (r1 == 0) goto L53
            boolean r8 = r8.cameraOpen     // Catch: java.lang.IllegalStateException -> L26
            if (r8 == 0) goto L53
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl r8 = r7.this$0     // Catch: java.lang.IllegalStateException -> L26
            kotlinx.coroutines.DeferredCoroutine r8 = r8.forcedShutterSound     // Catch: java.lang.IllegalStateException -> L26
            r7.label = r6     // Catch: java.lang.IllegalStateException -> L26
            java.lang.Object r8 = r8.awaitInternal(r7)     // Catch: java.lang.IllegalStateException -> L26
            if (r8 != r0) goto L4a
            goto L89
        L4a:
            android.media.MediaActionSound r8 = (android.media.MediaActionSound) r8     // Catch: java.lang.IllegalStateException -> L26
            if (r8 == 0) goto L68
            r1 = 0
            r8.play(r1)     // Catch: java.lang.IllegalStateException -> L26
            return r5
        L53:
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl r8 = r7.this$0     // Catch: java.lang.IllegalStateException -> L26
            kotlinx.coroutines.DeferredCoroutine r8 = r8.player     // Catch: java.lang.IllegalStateException -> L26
            r7.label = r3     // Catch: java.lang.IllegalStateException -> L26
            java.lang.Object r8 = r8.awaitInternal(r7)     // Catch: java.lang.IllegalStateException -> L26
            if (r8 != r0) goto L60
            goto L89
        L60:
            android.media.MediaPlayer r8 = (android.media.MediaPlayer) r8     // Catch: java.lang.IllegalStateException -> L26
            if (r8 == 0) goto L68
            r8.start()     // Catch: java.lang.IllegalStateException -> L26
            return r5
        L68:
            return r4
        L69:
            java.lang.String r1 = "ScreenshotSoundControllerImpl"
            java.lang.String r3 = "Screenshot sound failed to play"
            android.util.Log.w(r1, r3, r8)
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl r8 = r7.this$0
            r7.L$0 = r4
            r7.label = r2
            kotlinx.coroutines.CoroutineDispatcher r1 = r8.bgDispatcher
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2 r2 = new com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2
            r2.<init>(r8, r4)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r2, r7)
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r7 != r8) goto L86
            goto L87
        L86:
            r7 = r5
        L87:
            if (r7 != r0) goto L8a
        L89:
            return r0
        L8a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$playScreenshotSound$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
