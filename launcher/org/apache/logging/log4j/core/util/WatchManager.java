// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.logging.log4j.core.util;

import org.apache.logging.log4j.status.StatusLogger;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.core.config.ConfigurationScheduler;
import java.util.concurrent.ScheduledFuture;
import java.io.File;
import java.util.concurrent.ConcurrentMap;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.AbstractLifeCycle;

public class WatchManager extends AbstractLifeCycle
{
    private static Logger logger;
    private final ConcurrentMap<File, FileMonitor> watchers;
    private int intervalSeconds;
    private ScheduledFuture<?> future;
    private final ConfigurationScheduler scheduler;
    
    public WatchManager(final ConfigurationScheduler scheduler) {
        this.watchers = new ConcurrentHashMap<File, FileMonitor>();
        this.intervalSeconds = 0;
        this.scheduler = scheduler;
    }
    
    public void reset() {
        WatchManager.logger.debug("Resetting {}", this);
        for (final File file : this.watchers.keySet()) {
            this.reset(file);
        }
    }
    
    public void reset(final File file) {
        if (file == null) {
            return;
        }
        final FileMonitor fileMonitor = this.watchers.get(file);
        if (fileMonitor != null) {
            final long lastModifiedMillis = file.lastModified();
            if (lastModifiedMillis != fileMonitor.lastModifiedMillis) {
                if (WatchManager.logger.isDebugEnabled()) {
                    WatchManager.logger.debug("Resetting file monitor for '{}' from {} ({}) to {} ({})", file, this.millisToString(fileMonitor.lastModifiedMillis), fileMonitor.lastModifiedMillis, this.millisToString(lastModifiedMillis), lastModifiedMillis);
                }
                fileMonitor.setLastModifiedMillis(lastModifiedMillis);
            }
        }
    }
    
    public void setIntervalSeconds(final int intervalSeconds) {
        if (!this.isStarted()) {
            if (this.intervalSeconds > 0 && intervalSeconds == 0) {
                this.scheduler.decrementScheduledItems();
            }
            else if (this.intervalSeconds == 0 && intervalSeconds > 0) {
                this.scheduler.incrementScheduledItems();
            }
            this.intervalSeconds = intervalSeconds;
        }
    }
    
    public int getIntervalSeconds() {
        return this.intervalSeconds;
    }
    
    @Override
    public void start() {
        super.start();
        if (this.intervalSeconds > 0) {
            this.future = this.scheduler.scheduleWithFixedDelay(new WatchRunnable(), this.intervalSeconds, this.intervalSeconds, TimeUnit.SECONDS);
        }
    }
    
    @Override
    public boolean stop(final long timeout, final TimeUnit timeUnit) {
        this.setStopping();
        final boolean stopped = this.stop(this.future);
        this.setStopped();
        return stopped;
    }
    
    public void unwatchFile(final File file) {
        WatchManager.logger.debug("Unwatching file '{}'", file);
        this.watchers.remove(file);
    }
    
    public void watchFile(final File file, final FileWatcher watcher) {
        final long lastModified = file.lastModified();
        if (WatchManager.logger.isDebugEnabled()) {
            WatchManager.logger.debug("Watching file '{}' for lastModified {} ({})", file, this.millisToString(lastModified), lastModified);
        }
        this.watchers.put(file, new FileMonitor(lastModified, watcher));
    }
    
    public Map<File, FileWatcher> getWatchers() {
        final Map<File, FileWatcher> map = new HashMap<File, FileWatcher>(this.watchers.size());
        for (final Map.Entry<File, FileMonitor> entry : this.watchers.entrySet()) {
            map.put(entry.getKey(), entry.getValue().fileWatcher);
        }
        return map;
    }
    
    private String millisToString(final long millis) {
        return new Date(millis).toString();
    }
    
    @Override
    public String toString() {
        return "WatchManager [intervalSeconds=" + this.intervalSeconds + ", watchers=" + this.watchers + ", scheduler=" + this.scheduler + ", future=" + this.future + "]";
    }
    
    static {
        WatchManager.logger = StatusLogger.getLogger();
    }
    
    private final class WatchRunnable implements Runnable
    {
        private final String SIMPLE_NAME;
        
        private WatchRunnable() {
            this.SIMPLE_NAME = WatchRunnable.class.getSimpleName();
        }
        
        @Override
        public void run() {
            WatchManager.logger.trace("{} run triggered.", this.SIMPLE_NAME);
            for (final Map.Entry<File, FileMonitor> entry : WatchManager.this.watchers.entrySet()) {
                final File file = entry.getKey();
                final FileMonitor fileMonitor = entry.getValue();
                final long lastModfied = file.lastModified();
                if (this.fileModified(fileMonitor, lastModfied)) {
                    if (WatchManager.logger.isInfoEnabled()) {
                        WatchManager.logger.info("File '{}' was modified on {} ({}), previous modification was on {} ({})", file, WatchManager.this.millisToString(lastModfied), lastModfied, WatchManager.this.millisToString(fileMonitor.lastModifiedMillis), fileMonitor.lastModifiedMillis);
                    }
                    fileMonitor.lastModifiedMillis = lastModfied;
                    fileMonitor.fileWatcher.fileModified(file);
                }
            }
            WatchManager.logger.trace("{} run ended.", this.SIMPLE_NAME);
        }
        
        private boolean fileModified(final FileMonitor fileMonitor, final long lastModifiedMillis) {
            return lastModifiedMillis != fileMonitor.lastModifiedMillis;
        }
    }
    
    private final class FileMonitor
    {
        private final FileWatcher fileWatcher;
        private volatile long lastModifiedMillis;
        
        public FileMonitor(final long lastModifiedMillis, final FileWatcher fileWatcher) {
            this.fileWatcher = fileWatcher;
            this.lastModifiedMillis = lastModifiedMillis;
        }
        
        private void setLastModifiedMillis(final long lastModifiedMillis) {
            this.lastModifiedMillis = lastModifiedMillis;
        }
        
        @Override
        public String toString() {
            return "FileMonitor [fileWatcher=" + this.fileWatcher + ", lastModifiedMillis=" + this.lastModifiedMillis + "]";
        }
    }
}
