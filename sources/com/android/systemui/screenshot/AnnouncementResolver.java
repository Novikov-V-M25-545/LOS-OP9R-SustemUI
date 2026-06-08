package com.android.systemui.screenshot;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl;
import com.android.systemui.screenshot.resources.Messages;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnnouncementResolver {
    public CoroutineScope mainScope;
    public Messages messages;
    public ProfileTypeRepositoryImpl profileTypes;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AnnouncementResolver.this.getScreenshotAnnouncement(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer $announceCallback;
        final /* synthetic */ int $userId;
        Object L$0;
        int label;
        final /* synthetic */ AnnouncementResolver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Consumer consumer, AnnouncementResolver announcementResolver, int i, Continuation continuation) {
            super(2, continuation);
            this.$announceCallback = consumer;
            this.this$0 = announcementResolver;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$announceCallback, this.this$0, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Consumer consumer;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Consumer consumer2 = this.$announceCallback;
                AnnouncementResolver announcementResolver = this.this$0;
                int i2 = this.$userId;
                this.L$0 = consumer2;
                this.label = 1;
                Object screenshotAnnouncement = announcementResolver.getScreenshotAnnouncement(i2, this);
                if (screenshotAnnouncement == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = screenshotAnnouncement;
                consumer = consumer2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                consumer = (Consumer) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            consumer.accept(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getScreenshotAnnouncement(int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            com.android.systemui.screenshot.resources.Messages r0 = r5.messages
            boolean r1 = r7 instanceof com.android.systemui.screenshot.AnnouncementResolver.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r7
            com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$1 r1 = (com.android.systemui.screenshot.AnnouncementResolver.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$1 r1 = new com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$1
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L31
            if (r3 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L41
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl r5 = r5.profileTypes
            r1.I$0 = r6
            r1.label = r4
            java.lang.Object r7 = r5.getProfileType(r6, r1)
            if (r7 != r2) goto L41
            return r2
        L41:
            com.android.systemui.screenshot.data.model.ProfileType r7 = (com.android.systemui.screenshot.data.model.ProfileType) r7
            int r5 = r7.ordinal()
            if (r5 == r4) goto L5e
            r6 = 2
            if (r5 == r6) goto L55
            kotlin.Lazy r5 = r0.savingScreenshotAnnouncement$delegate
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            return r5
        L55:
            kotlin.Lazy r5 = r0.savingToWorkProfileAnnouncement$delegate
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            return r5
        L5e:
            kotlin.Lazy r5 = r0.savingToPrivateProfileAnnouncement$delegate
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.AnnouncementResolver.getScreenshotAnnouncement(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
