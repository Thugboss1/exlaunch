// 
// Decompiled by Procyon v0.6.0
// 

package com.google.common.util.concurrent;

import java.util.concurrent.locks.LockSupport;
import com.google.j2objc.annotations.ReflectionSupport;
import com.google.common.annotations.GwtCompatible;
import java.util.concurrent.atomic.AtomicReference;

@GwtCompatible(emulated = true)
@ReflectionSupport(ReflectionSupport.Level.FULL)
abstract class InterruptibleTask<T> extends AtomicReference<Runnable> implements Runnable
{
    private static final Runnable DONE;
    private static final Runnable INTERRUPTING;
    private static final Runnable PARKED;
    private static final int MAX_BUSY_WAIT_SPINS = 1000;
    
    @Override
    public final void run() {
        final Thread currentThread = Thread.currentThread();
        if (!this.compareAndSet(null, currentThread)) {
            return;
        }
        final boolean run = !this.isDone();
        T result = null;
        Throwable error = null;
        try {
            if (run) {
                result = this.runInterruptibly();
            }
        }
        catch (final Throwable t) {
            error = t;
        }
        finally {
            if (!this.compareAndSet(currentThread, InterruptibleTask.DONE)) {
                boolean restoreInterruptedBit = false;
                int spinCount = 0;
                for (Runnable state = this.get(); state == InterruptibleTask.INTERRUPTING || state == InterruptibleTask.PARKED; state = this.get()) {
                    if (++spinCount > 1000) {
                        if (state == InterruptibleTask.PARKED || this.compareAndSet(InterruptibleTask.INTERRUPTING, InterruptibleTask.PARKED)) {
                            restoreInterruptedBit = (Thread.interrupted() || restoreInterruptedBit);
                            LockSupport.park(this);
                        }
                    }
                    else {
                        Thread.yield();
                    }
                }
                if (restoreInterruptedBit) {
                    currentThread.interrupt();
                }
            }
            if (run) {
                this.afterRanInterruptibly(result, error);
            }
        }
    }
    
    abstract boolean isDone();
    
    abstract T runInterruptibly() throws Exception;
    
    abstract void afterRanInterruptibly(final T p0, final Throwable p1);
    
    final void interruptTask() {
        final Runnable currentRunner = this.get();
        if (currentRunner instanceof Thread && this.compareAndSet(currentRunner, InterruptibleTask.INTERRUPTING)) {
            try {
                ((Thread)currentRunner).interrupt();
            }
            finally {
                final Runnable prev = this.getAndSet(InterruptibleTask.DONE);
                if (prev == InterruptibleTask.PARKED) {
                    LockSupport.unpark((Thread)currentRunner);
                }
            }
        }
    }
    
    @Override
    public final String toString() {
        final Runnable state = this.get();
        String result;
        if (state == InterruptibleTask.DONE) {
            result = "running=[DONE]";
        }
        else if (state == InterruptibleTask.INTERRUPTING) {
            result = "running=[INTERRUPTED]";
        }
        else if (state instanceof Thread) {
            result = "running=[RUNNING ON " + ((Thread)state).getName() + "]";
        }
        else {
            result = "running=[NOT STARTED YET]";
        }
        return result + ", " + this.toPendingString();
    }
    
    abstract String toPendingString();
    
    static {
        DONE = new DoNothingRunnable();
        INTERRUPTING = new DoNothingRunnable();
        PARKED = new DoNothingRunnable();
    }
    
    private static final class DoNothingRunnable implements Runnable
    {
        @Override
        public void run() {
        }
    }
}
