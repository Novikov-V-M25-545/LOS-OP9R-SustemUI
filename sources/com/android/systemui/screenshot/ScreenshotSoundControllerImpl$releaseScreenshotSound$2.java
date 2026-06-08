package com.android.systemui.screenshot;

import android.media.MediaActionSound;
import android.media.MediaPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DeferredCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenshotSoundControllerImpl$releaseScreenshotSound$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ScreenshotSoundControllerImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ ScreenshotSoundControllerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ScreenshotSoundControllerImpl screenshotSoundControllerImpl, Continuation continuation) {
            super(2, continuation);
            this.this$0 = screenshotSoundControllerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeferredCoroutine deferredCoroutine = this.this$0.player;
                this.label = 1;
                obj = deferredCoroutine.awaitInternal(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MediaPlayer mediaPlayer = (MediaPlayer) obj;
            if (mediaPlayer == null) {
                return null;
            }
            mediaPlayer.release();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ ScreenshotSoundControllerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ScreenshotSoundControllerImpl screenshotSoundControllerImpl, Continuation continuation) {
            super(2, continuation);
            this.this$0 = screenshotSoundControllerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeferredCoroutine deferredCoroutine = this.this$0.forcedShutterSound;
                this.label = 1;
                obj = deferredCoroutine.awaitInternal(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MediaActionSound mediaActionSound = (MediaActionSound) obj;
            if (mediaActionSound == null) {
                return null;
            }
            mediaActionSound.release();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotSoundControllerImpl$releaseScreenshotSound$2(ScreenshotSoundControllerImpl screenshotSoundControllerImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenshotSoundControllerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenshotSoundControllerImpl$releaseScreenshotSound$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotSoundControllerImpl$releaseScreenshotSound$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.m2670withTimeoutKLykuaI(r6, r9, r8) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r9 == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            java.lang.String r2 = "ScreenshotSoundControllerImpl"
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L23
            if (r1 == r5) goto L1d
            if (r1 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L13
            goto L74
        L13:
            r9 = move-exception
            goto L62
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
            goto L4a
        L21:
            r9 = move-exception
            goto L3e
        L23:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = kotlin.time.Duration.$r8$clinit     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
            kotlin.time.DurationUnit r9 = kotlin.time.DurationUnit.SECONDS     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
            long r6 = kotlin.time.DurationKt.toDuration(r5, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$1 r9 = new com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$1     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl r1 = r8.this$0     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
            r9.<init>(r1, r4)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
            r8.label = r5     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
            java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.m2670withTimeoutKLykuaI(r6, r9, r8)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
            if (r9 != r0) goto L4a
            goto L61
        L3e:
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl r1 = r8.this$0
            kotlinx.coroutines.DeferredCoroutine r1 = r1.player
            r1.cancel(r4)
            java.lang.String r1 = "Error releasing screenshot sound"
            android.util.Log.w(r2, r1, r9)
        L4a:
            int r9 = kotlin.time.Duration.$r8$clinit     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L13
            kotlin.time.DurationUnit r9 = kotlin.time.DurationUnit.SECONDS     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L13
            long r5 = kotlin.time.DurationKt.toDuration(r5, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L13
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$2 r9 = new com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L13
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl r1 = r8.this$0     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L13
            r9.<init>(r1, r4)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L13
            r8.label = r3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L13
            java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.m2670withTimeoutKLykuaI(r5, r9, r8)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L13
            if (r9 != r0) goto L74
        L61:
            return r0
        L62:
            com.android.systemui.screenshot.ScreenshotSoundControllerImpl r8 = r8.this$0
            kotlinx.coroutines.DeferredCoroutine r8 = r8.forcedShutterSound
            r8.cancel(r4)
            java.lang.String r8 = "Error releasing shutter sound"
            int r8 = android.util.Log.w(r2, r8, r9)
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r8)
        L74:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
