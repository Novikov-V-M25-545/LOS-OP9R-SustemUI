package com.android.wm.shell.bubbles;

import android.content.LocusId;
import android.content.pm.LauncherApps;
import android.util.SparseArray;
import com.android.wm.shell.bubbles.storage.BubbleEntity;
import com.android.wm.shell.bubbles.storage.BubblePersistentRepository;
import com.android.wm.shell.bubbles.storage.BubbleVolatileRepository;
import com.android.wm.shell.common.ShellExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleDataRepository {
    public ShellExecutor bgExecutor;
    public BubbleController$$ExternalSyntheticLambda3 bubbleMetadataFlagListener;
    public ContextScope coroutineScope;
    public StandaloneCoroutine job;
    public LauncherApps launcherApps;
    public ShellExecutor mainExecutor;
    public BubblePersistentRepository persistentRepository;
    public BubbleVolatileRepository volatileRepository;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleDataRepository$persistToDisk$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SparseArray $entitiesByUser;
        final /* synthetic */ Job $prev;
        int label;
        final /* synthetic */ BubbleDataRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Job job, BubbleDataRepository bubbleDataRepository, SparseArray sparseArray, Continuation continuation) {
            super(2, continuation);
            this.$prev = job;
            this.this$0 = bubbleDataRepository;
            this.$entitiesByUser = sparseArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$prev, this.this$0, this.$entitiesByUser, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            if (kotlinx.coroutines.YieldKt.yield(r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.throwOnFailure(r5)
                goto L35
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2c
            L1c:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlinx.coroutines.Job r5 = r4.$prev
                if (r5 == 0) goto L2c
                r4.label = r3
                java.lang.Object r5 = kotlinx.coroutines.JobKt.cancelAndJoin(r5, r4)
                if (r5 != r0) goto L2c
                goto L34
            L2c:
                r4.label = r2
                java.lang.Object r5 = kotlinx.coroutines.YieldKt.yield(r4)
                if (r5 != r0) goto L35
            L34:
                return r0
            L35:
                com.android.wm.shell.bubbles.BubbleDataRepository r5 = r4.this$0
                com.android.wm.shell.bubbles.storage.BubblePersistentRepository r5 = r5.persistentRepository
                android.util.SparseArray r4 = r4.$entitiesByUser
                android.util.AtomicFile r0 = r5.bubbleFile
                monitor-enter(r0)
                android.util.AtomicFile r1 = r5.bubbleFile     // Catch: java.lang.Throwable -> L51 java.io.IOException -> L62
                java.io.FileOutputStream r1 = r1.startWrite()     // Catch: java.lang.Throwable -> L51 java.io.IOException -> L62
                r1.getClass()     // Catch: java.lang.Throwable -> L51 java.io.IOException -> L62
                com.android.wm.shell.bubbles.storage.BubbleXmlHelperKt.writeXml(r1, r4)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
                android.util.AtomicFile r4 = r5.bubbleFile     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
                r4.finishWrite(r1)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
                monitor-exit(r0)
                goto L6b
            L51:
                r4 = move-exception
                goto L6e
            L53:
                r4 = move-exception
                java.lang.String r2 = "BubblePersistentRepository"
                java.lang.String r3 = "Failed to save bubble file, restoring backup"
                android.util.Log.e(r2, r3, r4)     // Catch: java.lang.Throwable -> L51
                android.util.AtomicFile r4 = r5.bubbleFile     // Catch: java.lang.Throwable -> L51
                r4.failWrite(r1)     // Catch: java.lang.Throwable -> L51
                monitor-exit(r0)
                goto L6b
            L62:
                r4 = move-exception
                java.lang.String r5 = "BubblePersistentRepository"
                java.lang.String r1 = "Failed to save bubble file"
                android.util.Log.e(r5, r1, r4)     // Catch: java.lang.Throwable -> L51
                monitor-exit(r0)
            L6b:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L6e:
                monitor-exit(r0)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleDataRepository.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static void persistToDisk$default(BubbleDataRepository bubbleDataRepository) {
        SparseArray sparseArray;
        BubbleVolatileRepository bubbleVolatileRepository = bubbleDataRepository.volatileRepository;
        synchronized (bubbleVolatileRepository) {
            sparseArray = new SparseArray();
            int size = bubbleVolatileRepository.entitiesByUser.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = bubbleVolatileRepository.entitiesByUser.keyAt(i);
                List list = (List) bubbleVolatileRepository.entitiesByUser.valueAt(i);
                list.getClass();
                sparseArray.put(iKeyAt, CollectionsKt.toList(list));
            }
        }
        bubbleDataRepository.persistToDisk(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List transform(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Bubble bubble = (Bubble) it.next();
            int identifier = bubble.mUser.getIdentifier();
            String str = bubble.mPackageName;
            String str2 = bubble.mMetadataShortcutId;
            if (str2 != null) {
                String str3 = bubble.mKey;
                int i = bubble.mDesiredHeight;
                int i2 = bubble.mDesiredHeightResId;
                String str4 = bubble.mTitle;
                int taskId = bubble.getTaskId();
                LocusId locusId = bubble.mLocusId;
                bubbleEntity = new BubbleEntity(identifier, str, str2, str3, i, i2, str4, taskId, locusId != null ? locusId.getId() : null, bubble.mIsDismissable);
            }
            if (bubbleEntity != null) {
                arrayList.add(bubbleEntity);
            }
        }
        return arrayList;
    }

    public final SparseArray filterForActiveUsersAndPersist(List list, SparseArray sparseArray) {
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            if (list.contains(Integer.valueOf(iKeyAt))) {
                ArrayList arrayList = new ArrayList();
                for (BubbleEntity bubbleEntity : (List) sparseArray.get(iKeyAt)) {
                    if (list.contains(Integer.valueOf(bubbleEntity.userId))) {
                        arrayList.add(bubbleEntity);
                    } else {
                        z = true;
                    }
                }
                if (!arrayList.isEmpty()) {
                    sparseArray2.put(iKeyAt, arrayList);
                }
            } else {
                z = true;
            }
        }
        if (!z) {
            return sparseArray;
        }
        persistToDisk(sparseArray2);
        return sparseArray2;
    }

    public final void persistToDisk(SparseArray sparseArray) {
        this.job = BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(this.job, this, sparseArray, null), 3);
    }
}
