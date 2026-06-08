package com.android.wm.shell.common;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.RemoteException;
import android.util.EventLog;
import android.util.Slog;
import android.util.SparseArray;
import android.view.IWindowManager;
import android.view.InsetsSource;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.ImeTracker;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayImeController implements DisplayController.OnDisplaysChangedListener {
    public static final Interpolator INTERPOLATOR = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    public DisplayController mDisplayController;
    public DisplayInsetsController mDisplayInsetsController;
    public SparseArray mImePerDisplay;
    public ArrayList mPositionProcessors;
    public TransactionPool mTransactionPool;
    public IWindowManager mWmService;

    public final void addPositionProcessor(ImePositionProcessor imePositionProcessor) {
        synchronized (this.mPositionProcessors) {
            try {
                if (this.mPositionProcessors.contains(imePositionProcessor)) {
                    return;
                }
                this.mPositionProcessors.add(imePositionProcessor);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        int i2 = this.mDisplayController.getDisplayLayout(i).mRotation;
        PerDisplay perDisplay = new PerDisplay();
        perDisplay.this$0 = this;
        perDisplay.mInsetsState = new InsetsState();
        perDisplay.mImeRequestedVisible = (WindowInsets.Type.defaultVisible() & WindowInsets.Type.ime()) != 0;
        perDisplay.mImeSourceControl = null;
        perDisplay.mAnimationDirection = 0;
        perDisplay.mAnimation = null;
        perDisplay.mRotation = 0;
        perDisplay.mImeShowing = false;
        perDisplay.mImeFrame = new Rect();
        perDisplay.mAnimateAlpha = true;
        perDisplay.mDisplayId = i;
        perDisplay.mRotation = i2;
        VarHandle.storeStoreFence();
        this.mDisplayInsetsController.addInsetsChangedListener(i, perDisplay);
        this.mImePerDisplay.put(i, perDisplay);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
        PerDisplay perDisplay;
        InsetsSource insetsSourcePeekSource;
        PerDisplay perDisplay2 = (PerDisplay) this.mImePerDisplay.get(i);
        if (perDisplay2 == null || this.mDisplayController.getDisplayLayout(i).mRotation == perDisplay2.mRotation || (perDisplay = (PerDisplay) this.mImePerDisplay.get(i)) == null || (insetsSourcePeekSource = perDisplay.mInsetsState.peekSource(InsetsSource.ID_IME)) == null || perDisplay.mImeSourceControl == null || !insetsSourcePeekSource.isVisible()) {
            return;
        }
        perDisplay2.startAnimation(47, true, false);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayRemoved(int i) {
        PerDisplay perDisplay = (PerDisplay) this.mImePerDisplay.get(i);
        if (perDisplay == null) {
            return;
        }
        perDisplay.this$0.mDisplayInsetsController.removeInsetsChangedListener(perDisplay.mDisplayId, perDisplay);
        this.mImePerDisplay.remove(i);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PerDisplay implements DisplayInsetsController.OnInsetsChangedListener {
        public boolean mAnimateAlpha;
        public ValueAnimator mAnimation;
        public int mAnimationDirection;
        public int mDisplayId;
        public Rect mImeFrame;
        public boolean mImeRequestedVisible;
        public boolean mImeShowing;
        public InsetsSourceControl mImeSourceControl;
        public InsetsState mInsetsState;
        public int mRotation;
        public /* synthetic */ DisplayImeController this$0;

        public InsetsSourceControl getImeSourceControl() {
            return this.mImeSourceControl;
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void hideInsets(int i, ImeTracker.Token token) {
            if ((i & WindowInsets.Type.ime()) == 0) {
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, 5757341477325586039L, 0, String.valueOf(token));
            }
            startAnimation(false, false, token);
        }

        public final int imeTop(float f, float f2) {
            return this.mImeFrame.top + ((int) (f - f2));
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void insetsChanged(InsetsState insetsState) {
            if (this.mInsetsState.equals(insetsState)) {
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, 878148114213320015L, 0, String.valueOf(insetsState));
            }
            int i = InsetsSource.ID_IME;
            InsetsSource insetsSourcePeekSource = insetsState.peekSource(i);
            Rect frame = insetsSourcePeekSource != null ? insetsSourcePeekSource.getFrame() : null;
            boolean z = insetsSourcePeekSource != null && insetsSourcePeekSource.isVisible();
            InsetsSource insetsSourcePeekSource2 = this.mInsetsState.peekSource(i);
            Rect frame2 = insetsSourcePeekSource2 != null ? insetsSourcePeekSource2.getFrame() : null;
            this.mInsetsState.set(insetsState, true);
            if (this.mImeShowing && !Objects.equals(frame2, frame) && z) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, 3223343917100055317L, 0, null);
                }
                startAnimation(48, this.mImeShowing, true);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void insetsControlChanged(android.view.InsetsState r11, android.view.InsetsSourceControl[] r12) {
            /*
                Method dump skipped, instruction units count: 355
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.DisplayImeController.PerDisplay.insetsControlChanged(android.view.InsetsState, android.view.InsetsSourceControl[]):void");
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void setImeInputTargetRequestedVisibility(boolean z, ImeTracker.Token token) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -8413051489790380764L, 3, Boolean.valueOf(z), String.valueOf(token));
            }
            ImeTracker.forLogging().onProgress(token, 68);
            this.mImeRequestedVisible = z;
            DisplayImeController displayImeController = this.this$0;
            int i = this.mDisplayId;
            synchronized (displayImeController.mPositionProcessors) {
                try {
                    ArrayList arrayList = displayImeController.mPositionProcessors;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ImePositionProcessor) obj).onImeRequested(i, z);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z || this.mImeShowing) {
                startAnimation(this.mImeRequestedVisible, false, token);
            }
            setVisibleDirectly(this.mImeRequestedVisible, token);
        }

        public final void setVisibleDirectly(boolean z, ImeTracker.Token token) {
            this.mInsetsState.setSourceVisible(InsetsSource.ID_IME, z);
            try {
                this.this$0.mWmService.updateDisplayWindowRequestedVisibleTypes(this.mDisplayId, z ? WindowInsets.Type.ime() : 0, WindowInsets.Type.ime(), token);
            } catch (RemoteException unused) {
            }
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void showInsets(int i, ImeTracker.Token token) {
            if ((i & WindowInsets.Type.ime()) == 0) {
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -1699661870381516017L, 0, String.valueOf(token));
            }
            startAnimation(true, false, token);
        }

        public final void startAnimation(int i, boolean z, boolean z2) {
            InsetsSourceControl insetsSourceControl;
            ImeTracker.Token tokenOnStart;
            if (this.mInsetsState.peekSource(InsetsSource.ID_IME) == null || (insetsSourceControl = this.mImeSourceControl) == null) {
                return;
            }
            if (insetsSourceControl.getImeStatsToken() != null) {
                tokenOnStart = this.mImeSourceControl.getImeStatsToken();
            } else {
                tokenOnStart = ImeTracker.forLogging().onStart(z ? 1 : 2, 8, i, false);
            }
            startAnimation(z, z2, tokenOnStart);
        }

        public final void updateImeVisibility(boolean z) {
            if (this.mImeShowing != z) {
                this.mImeShowing = z;
                DisplayImeController displayImeController = this.this$0;
                int i = this.mDisplayId;
                synchronized (displayImeController.mPositionProcessors) {
                    try {
                        ArrayList arrayList = displayImeController.mPositionProcessors;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ((ImePositionProcessor) obj).onImeVisibilityChanged(i, z);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final void startAnimation(boolean z, boolean z2, ImeTracker.Token token) {
            String str;
            float fFloatValue;
            float f;
            ValueAnimator valueAnimatorOfFloat;
            int i = this.mDisplayId;
            DisplayController displayController = this.this$0.mDisplayController;
            InsetsSourceControl insetsSourceControl = this.mImeSourceControl;
            boolean z3 = false;
            if (insetsSourceControl != null && insetsSourceControl.getLeash() != null) {
                if (!this.mImeRequestedVisible && z) {
                    Slog.e("DisplayImeController", "IME was not requested visible, not starting the show animation.");
                    return;
                }
                InsetsSource insetsSourcePeekSource = this.mInsetsState.peekSource(InsetsSource.ID_IME);
                if (insetsSourcePeekSource == null) {
                    ImeTracker.forLogging().onFailed(token, 26);
                    return;
                }
                Rect frame = insetsSourcePeekSource.getFrame();
                Rect frame2 = insetsSourcePeekSource.getFrame();
                boolean z4 = (frame2.height() == 0 || frame2.height() <= displayController.getDisplayLayout(i).mNavBarFrameHeight) && z;
                if (z4) {
                    this.mImeFrame.set(frame);
                    this.mImeFrame.bottom -= (int) ((displayController.getDisplayLayout(i).mDensityDpi * 0.00625f) * (-80.0f));
                } else if (frame.height() != 0) {
                    this.mImeFrame.set(frame);
                }
                int i2 = this.mAnimationDirection;
                if (i2 == 1) {
                    str = "SHOW";
                } else if (i2 == 2) {
                    str = "HIDE";
                } else {
                    str = "NONE";
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -6149940445186345667L, 3, Boolean.valueOf(z), str);
                }
                if ((!z2 && this.mAnimationDirection == 1 && z) || (this.mAnimationDirection == 2 && !z)) {
                    ImeTracker.forLogging().onCancelled(token, 26);
                    return;
                }
                ValueAnimator valueAnimator = this.mAnimation;
                if (valueAnimator != null) {
                    if (valueAnimator.isRunning()) {
                        if (this.mAnimationDirection == 1 && !z) {
                            fFloatValue = 1.0f - ((Float) this.mAnimation.getAnimatedValue()).floatValue();
                        } else {
                            fFloatValue = ((Float) this.mAnimation.getAnimatedValue()).floatValue();
                        }
                        z3 = true;
                    } else {
                        fFloatValue = 0.0f;
                    }
                    this.mAnimation.cancel();
                } else {
                    fFloatValue = 0.0f;
                }
                InsetsSourceControl insetsSourceControl2 = new InsetsSourceControl(this.mImeSourceControl);
                SurfaceControl leash = insetsSourceControl2.getLeash();
                float f2 = insetsSourceControl2.getSurfacePosition().y;
                float f3 = insetsSourceControl2.getSurfacePosition().x;
                float fHeight = this.mImeFrame.height() + f2;
                boolean z5 = z3;
                float f4 = z ? fHeight : f2;
                float f5 = z ? f2 : fHeight;
                if (this.mAnimationDirection == 0 && this.mImeShowing && z) {
                    z5 = true;
                    f = 1.0f;
                } else {
                    f = fFloatValue;
                }
                this.mAnimationDirection = z ? 1 : 2;
                updateImeVisibility(z);
                if (z) {
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                } else {
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                }
                this.mAnimation = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(z ? 275L : 340L);
                if (z5) {
                    this.mAnimation.setCurrentFraction(f);
                } else {
                    this.mAnimation.setCurrentFraction(0.0f);
                }
                ValueAnimator valueAnimator2 = this.mAnimation;
                DisplayImeController$PerDisplay$$ExternalSyntheticLambda1 displayImeController$PerDisplay$$ExternalSyntheticLambda1 = new DisplayImeController$PerDisplay$$ExternalSyntheticLambda1();
                displayImeController$PerDisplay$$ExternalSyntheticLambda1.f$0 = this;
                displayImeController$PerDisplay$$ExternalSyntheticLambda1.f$1 = leash;
                displayImeController$PerDisplay$$ExternalSyntheticLambda1.f$2 = z4;
                VarHandle.storeStoreFence();
                valueAnimator2.addUpdateListener(displayImeController$PerDisplay$$ExternalSyntheticLambda1);
                this.mAnimation.setInterpolator(DisplayImeController.INTERPOLATOR);
                ImeTracker.forLogging().onProgress(token, 26);
                this.mAnimation.addListener(new AnimatorListenerAdapter(token, leash, f3, f4, fHeight, f2, f2, z4, f5, insetsSourceControl2, z) { // from class: com.android.wm.shell.common.DisplayImeController.PerDisplay.1
                    public boolean mCancelled = false;
                    public final ImeTracker.Token mStatsToken;
                    public final /* synthetic */ InsetsSourceControl val$animatingControl;
                    public final /* synthetic */ SurfaceControl val$animatingLeash;
                    public final /* synthetic */ float val$defaultY;
                    public final /* synthetic */ float val$endY;
                    public final /* synthetic */ float val$hiddenY;
                    public final /* synthetic */ float val$initialX;
                    public final /* synthetic */ boolean val$isFloating;
                    public final /* synthetic */ boolean val$show;
                    public final /* synthetic */ float val$shownY;
                    public final /* synthetic */ float val$startY;
                    public final /* synthetic */ ImeTracker.Token val$statsToken;

                    {
                        this.val$statsToken = token;
                        this.val$animatingLeash = leash;
                        this.val$initialX = f3;
                        this.val$startY = f4;
                        this.val$hiddenY = fHeight;
                        this.val$defaultY = f2;
                        this.val$shownY = f2;
                        this.val$isFloating = z4;
                        this.val$endY = f5;
                        this.val$animatingControl = insetsSourceControl2;
                        this.val$show = z;
                        this.mStatsToken = token;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        this.mCancelled = true;
                        if (ImeTracker.DEBUG_IME_VISIBILITY) {
                            ImeTracker.Token token2 = this.mStatsToken;
                            EventLog.writeEvent(32011, token2 != null ? token2.getTag() : "TOKEN_NONE", Integer.valueOf(PerDisplay.this.mDisplayId), Objects.toString(this.val$animatingControl.getInsetsHint()));
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -8871637275878543141L, 3, Boolean.valueOf(this.mCancelled));
                        }
                        SurfaceControl.Transaction transactionAcquire = PerDisplay.this.this$0.mTransactionPool.acquire();
                        if (!this.mCancelled) {
                            transactionAcquire.setPosition(this.val$animatingLeash, PerDisplay.this.mImeSourceControl.getSurfacePosition().x, PerDisplay.this.mImeSourceControl.getSurfacePosition().y + (this.val$show ? 0 : PerDisplay.this.mImeFrame.height()));
                            transactionAcquire.setAlpha(this.val$animatingLeash, 1.0f);
                        }
                        PerDisplay perDisplay = PerDisplay.this;
                        try {
                            perDisplay.this$0.mWmService.updateDisplayWindowAnimatingTypes(perDisplay.mDisplayId, 0, perDisplay.mAnimationDirection == 2 ? this.val$statsToken : null);
                        } catch (RemoteException unused) {
                        }
                        int i3 = PerDisplay.this.mAnimationDirection;
                        if (i3 == 2 && !this.mCancelled) {
                            ImeTracker.forLogging().onProgress(this.mStatsToken, 27);
                            transactionAcquire.hide(this.val$animatingLeash);
                            PerDisplay.this.setVisibleDirectly(false, null);
                        } else if (i3 == 1 && !this.mCancelled) {
                            ImeTracker.forLogging().onShown(this.mStatsToken);
                        } else if (this.mCancelled) {
                            ImeTracker.forLogging().onCancelled(this.mStatsToken, 27);
                        }
                        PerDisplay perDisplay2 = PerDisplay.this;
                        DisplayImeController displayImeController = perDisplay2.this$0;
                        int i4 = perDisplay2.mDisplayId;
                        boolean z6 = this.mCancelled;
                        synchronized (displayImeController.mPositionProcessors) {
                            try {
                                ArrayList arrayList = displayImeController.mPositionProcessors;
                                int size = arrayList.size();
                                int i5 = 0;
                                while (i5 < size) {
                                    Object obj = arrayList.get(i5);
                                    i5++;
                                    ((ImePositionProcessor) obj).onImeEndPositioning(i4, z6);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (ImeTracker.DEBUG_IME_VISIBILITY) {
                            ImeTracker.Token token2 = this.mStatsToken;
                            EventLog.writeEvent(32010, token2 != null ? token2.getTag() : "TOKEN_NONE", Integer.valueOf(PerDisplay.this.mDisplayId), Integer.valueOf(PerDisplay.this.mAnimationDirection), Float.valueOf(this.val$endY), Objects.toString(this.val$animatingLeash), Objects.toString(this.val$animatingControl.getInsetsHint()), Objects.toString(this.val$animatingControl.getSurfacePosition()), Objects.toString(PerDisplay.this.mImeFrame));
                        }
                        transactionAcquire.apply();
                        PerDisplay.this.this$0.mTransactionPool.release(transactionAcquire);
                        PerDisplay perDisplay3 = PerDisplay.this;
                        perDisplay3.mAnimationDirection = 0;
                        perDisplay3.mAnimation = null;
                        this.val$animatingControl.release(new DisplayImeController$PerDisplay$$ExternalSyntheticLambda0());
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        int iOnImeStartPositioning;
                        Float f6 = (Float) ((ValueAnimator) animator).getAnimatedValue();
                        float fFloatValue2 = f6.floatValue();
                        SurfaceControl.Transaction transactionAcquire = PerDisplay.this.this$0.mTransactionPool.acquire();
                        transactionAcquire.setPosition(this.val$animatingLeash, this.val$initialX, this.val$startY);
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                            PerDisplay perDisplay = PerDisplay.this;
                            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, 4345350589903811190L, 213, Long.valueOf(perDisplay.mDisplayId), Long.valueOf(perDisplay.imeTop(this.val$hiddenY, this.val$defaultY)), Long.valueOf(PerDisplay.this.imeTop(this.val$shownY, this.val$defaultY)), Boolean.valueOf(PerDisplay.this.mAnimationDirection == 1));
                        }
                        PerDisplay perDisplay2 = PerDisplay.this;
                        try {
                            perDisplay2.this$0.mWmService.updateDisplayWindowAnimatingTypes(perDisplay2.mDisplayId, WindowInsets.Type.ime(), (ImeTracker.Token) null);
                        } catch (RemoteException unused) {
                        }
                        PerDisplay perDisplay3 = PerDisplay.this;
                        DisplayImeController displayImeController = perDisplay3.this$0;
                        int i3 = perDisplay3.mDisplayId;
                        int iImeTop = perDisplay3.imeTop(this.val$hiddenY, this.val$defaultY);
                        int iImeTop2 = PerDisplay.this.imeTop(this.val$shownY, this.val$defaultY);
                        boolean z6 = PerDisplay.this.mAnimationDirection == 1;
                        boolean z7 = this.val$isFloating;
                        synchronized (displayImeController.mPositionProcessors) {
                            try {
                                ArrayList arrayList = displayImeController.mPositionProcessors;
                                int size = arrayList.size();
                                iOnImeStartPositioning = 0;
                                int i4 = 0;
                                while (i4 < size) {
                                    Object obj = arrayList.get(i4);
                                    i4++;
                                    boolean z8 = z7;
                                    iOnImeStartPositioning |= ((ImePositionProcessor) obj).onImeStartPositioning(i3, iImeTop, iImeTop2, z6, z8);
                                    z7 = z8;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        PerDisplay perDisplay4 = PerDisplay.this;
                        boolean z9 = (iOnImeStartPositioning & 1) == 0;
                        perDisplay4.mAnimateAlpha = z9;
                        if (!z9 && !this.val$isFloating) {
                            fFloatValue2 = 1.0f;
                        }
                        transactionAcquire.setAlpha(this.val$animatingLeash, fFloatValue2);
                        if (PerDisplay.this.mAnimationDirection == 1) {
                            ImeTracker.forLogging().onProgress(this.mStatsToken, 27);
                            transactionAcquire.show(this.val$animatingLeash);
                        }
                        if (ImeTracker.DEBUG_IME_VISIBILITY) {
                            ImeTracker.Token token2 = this.mStatsToken;
                            EventLog.writeEvent(32009, token2 != null ? token2.getTag() : "TOKEN_NONE", Integer.valueOf(PerDisplay.this.mDisplayId), Integer.valueOf(PerDisplay.this.mAnimationDirection), Float.valueOf(fFloatValue2), f6, Float.valueOf(this.val$endY), Objects.toString(this.val$animatingLeash), Objects.toString(this.val$animatingControl.getInsetsHint()), Objects.toString(this.val$animatingControl.getSurfacePosition()), Objects.toString(PerDisplay.this.mImeFrame));
                        }
                        transactionAcquire.apply();
                        PerDisplay.this.this$0.mTransactionPool.release(transactionAcquire);
                    }
                });
                this.mAnimation.start();
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -4371721565661021157L, 0, null);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ImePositionProcessor {
        default int onImeStartPositioning(int i, int i2, int i3, boolean z, boolean z2) {
            return 0;
        }

        default void onImeControlTargetChanged(int i, boolean z) {
        }

        default void onImeEndPositioning(int i, boolean z) {
        }

        default void onImePositionChanged(int i, int i2) {
        }

        default void onImeRequested(int i, boolean z) {
        }

        default void onImeVisibilityChanged(int i, boolean z) {
        }
    }
}
