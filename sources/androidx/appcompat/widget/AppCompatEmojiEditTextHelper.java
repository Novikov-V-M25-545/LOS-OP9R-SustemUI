package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.appcompat.R$styleable;
import androidx.collection.ArraySet;
import androidx.collection.ArraySet.ElementIterator;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.viewsintegration.EmojiEditTextHelper;
import androidx.emoji2.viewsintegration.EmojiEditableFactory;
import androidx.emoji2.viewsintegration.EmojiInputConnection;
import androidx.emoji2.viewsintegration.EmojiKeyListener;
import androidx.emoji2.viewsintegration.EmojiTextWatcher;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppCompatEmojiEditTextHelper {
    public final EmojiEditTextHelper mEmojiEditTextHelper;
    public final EditText mView;

    public AppCompatEmojiEditTextHelper(EditText editText) {
        this.mView = editText;
        EmojiEditTextHelper emojiEditTextHelper = new EmojiEditTextHelper();
        emojiEditTextHelper.mEditText = editText;
        EmojiTextWatcher emojiTextWatcher = new EmojiTextWatcher();
        emojiTextWatcher.mEditText = editText;
        emojiTextWatcher.mEnabled = true;
        VarHandle.storeStoreFence();
        emojiEditTextHelper.mTextWatcher = emojiTextWatcher;
        editText.addTextChangedListener(emojiTextWatcher);
        if (EmojiEditableFactory.sInstance == null) {
            synchronized (EmojiEditableFactory.INSTANCE_LOCK) {
                try {
                    if (EmojiEditableFactory.sInstance == null) {
                        EmojiEditableFactory emojiEditableFactory = new EmojiEditableFactory();
                        try {
                            EmojiEditableFactory.sWatcherClass = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, EmojiEditableFactory.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        EmojiEditableFactory.sInstance = emojiEditableFactory;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(EmojiEditableFactory.sInstance);
        VarHandle.storeStoreFence();
        this.mEmojiEditTextHelper = emojiEditTextHelper;
    }

    public final KeyListener getKeyListener(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        this.mEmojiEditTextHelper.getClass();
        if (keyListener instanceof EmojiKeyListener) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        EmojiKeyListener.EmojiCompatHandleKeyDownHelper emojiCompatHandleKeyDownHelper = new EmojiKeyListener.EmojiCompatHandleKeyDownHelper();
        EmojiKeyListener emojiKeyListener = new EmojiKeyListener();
        emojiKeyListener.mKeyListener = keyListener;
        emojiKeyListener.mEmojiCompatHandleKeyDownHelper = emojiCompatHandleKeyDownHelper;
        VarHandle.storeStoreFence();
        return emojiKeyListener;
    }

    public final void loadFromAttributes(AttributeSet attributeSet, int i) throws Throwable {
        int i2 = 0;
        TypedArray typedArrayObtainStyledAttributes = this.mView.getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            EmojiTextWatcher emojiTextWatcher = this.mEmojiEditTextHelper.mTextWatcher;
            if (emojiTextWatcher.mEnabled != z) {
                if (emojiTextWatcher.mInitCallback != null) {
                    EmojiCompat emojiCompat = EmojiCompat.get();
                    EmojiTextWatcher.InitCallbackImpl initCallbackImpl = emojiTextWatcher.mInitCallback;
                    emojiCompat.getClass();
                    ArraySet arraySet = emojiCompat.mInitCallbacks;
                    Preconditions.checkNotNull(initCallbackImpl, "initCallback cannot be null");
                    ((ReentrantReadWriteLock) emojiCompat.mInitLock).writeLock().lock();
                    try {
                        ArrayList arrayList = new ArrayList();
                        arraySet.getClass();
                        ArraySet.ElementIterator elementIterator = arraySet.new ElementIterator();
                        while (elementIterator.hasNext()) {
                            EmojiCompat.InitWithExecutor initWithExecutor = (EmojiCompat.InitWithExecutor) elementIterator.next();
                            if (initWithExecutor.mInitCallback == initCallbackImpl) {
                                arrayList.add(initWithExecutor);
                            }
                        }
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            arraySet.remove((EmojiCompat.InitWithExecutor) obj);
                        }
                        ((ReentrantReadWriteLock) emojiCompat.mInitLock).writeLock().unlock();
                    } catch (Throwable th) {
                        ((ReentrantReadWriteLock) emojiCompat.mInitLock).writeLock().unlock();
                        throw th;
                    }
                }
                emojiTextWatcher.mEnabled = z;
                if (z) {
                    EmojiTextWatcher.processTextOnEnablingEvent(emojiTextWatcher.mEditText, EmojiCompat.get().getLoadState());
                }
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final InputConnection onCreateInputConnection(InputConnection inputConnection, EditorInfo editorInfo) {
        EmojiEditTextHelper emojiEditTextHelper = this.mEmojiEditTextHelper;
        emojiEditTextHelper.getClass();
        if (inputConnection == null) {
            return null;
        }
        if (inputConnection instanceof EmojiInputConnection) {
            return inputConnection;
        }
        EditText editText = emojiEditTextHelper.mEditText;
        EmojiInputConnection.EmojiCompatDeleteHelper emojiCompatDeleteHelper = new EmojiInputConnection.EmojiCompatDeleteHelper();
        EmojiInputConnection emojiInputConnection = new EmojiInputConnection(inputConnection, false);
        emojiInputConnection.mTextView = editText;
        emojiInputConnection.mEmojiCompatDeleteHelper = emojiCompatDeleteHelper;
        if (!EmojiCompat.isConfigured()) {
            VarHandle.storeStoreFence();
            return emojiInputConnection;
        }
        EmojiCompat.get().updateEditorInfo(editorInfo);
        VarHandle.storeStoreFence();
        return emojiInputConnection;
    }
}
