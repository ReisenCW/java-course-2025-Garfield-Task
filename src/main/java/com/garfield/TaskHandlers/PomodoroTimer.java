package com.garfield.TaskHandlers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public class PomodoroTimer {
    private ScheduledExecutorService scheduler;
    private final List<ScheduledFuture<?>> scheduledFutures = new ArrayList<>();
    private volatile boolean running = false;

    /* workSeconds: 工作时段时长(s)
     * breakSeconds: 休息时段时长(s)
     * cycles: 循环次数(工作+休息)
     */
    public synchronized void startTimer(int workSeconds, int breakSeconds, int cycles, boolean countdown) {
        // check params
        if (workSeconds <= 0 || breakSeconds <= 0 || cycles <= 0) {
            System.out.println("[Timer] Invalid parameters.");
            return;
        }

        running = true;
        // Initialize scheduler
        scheduler = Executors.newScheduledThreadPool(2);

        long accumulatedDelay = 0L;

        for (int cycle = 1; cycle <= cycles; cycle++) {
            final int currentCycle = cycle;

            // Work period start
            scheduledFutures.add(scheduler.schedule(() ->
                    System.out.println("[Timer] Work period " + currentCycle + " started"),
                    accumulatedDelay, TimeUnit.SECONDS));

            final AtomicReference<ScheduledFuture<?>> wfRef = new AtomicReference<>();
            if (countdown) {
                // Work countdown (prints every second)
                CountdownRunnable workCountdown = new CountdownRunnable("Work", workSeconds, currentCycle);
                wfRef.set(scheduler.scheduleAtFixedRate(workCountdown, accumulatedDelay, 1, TimeUnit.SECONDS));
                scheduledFutures.add(wfRef.get());

                scheduledFutures.add(scheduler.schedule(() -> {
                    ScheduledFuture<?> wfInner = wfRef.get();
                    if (wfInner != null && !wfInner.isDone()) wfInner.cancel(false);
                    System.out.println("[Timer] Work period " + currentCycle + " ended");
                }, accumulatedDelay + workSeconds, TimeUnit.SECONDS));
            } else {
                // No per-second countdown; just schedule end message
                scheduledFutures.add(scheduler.schedule(() ->
                        System.out.println("[Timer] Work period " + currentCycle + " ended"),
                        accumulatedDelay + workSeconds, TimeUnit.SECONDS));
            }

            accumulatedDelay += workSeconds;

            // Break period start
            scheduledFutures.add(scheduler.schedule(() ->
                    System.out.println("[Timer] Break period " + currentCycle + " started"),
                    accumulatedDelay, TimeUnit.SECONDS));

            final AtomicReference<ScheduledFuture<?>> bfRef = new AtomicReference<>();
            if (countdown) {
                // Break countdown
                CountdownRunnable breakCountdown = new CountdownRunnable("Break", breakSeconds, currentCycle);
                bfRef.set(scheduler.scheduleAtFixedRate(breakCountdown, accumulatedDelay, 1, TimeUnit.SECONDS));
                scheduledFutures.add(bfRef.get());

                scheduledFutures.add(scheduler.schedule(() -> {
                    ScheduledFuture<?> bfInner = bfRef.get();
                    if (bfInner != null && !bfInner.isDone()) bfInner.cancel(false);
                    System.out.println("[Timer] Break period " + currentCycle + " ended");
                }, accumulatedDelay + breakSeconds, TimeUnit.SECONDS));
            } else {
                // No per-second countdown; just schedule end message
                scheduledFutures.add(scheduler.schedule(() ->
                        System.out.println("[Timer] Break period " + currentCycle + " ended"),
                        accumulatedDelay + breakSeconds, TimeUnit.SECONDS));
            }

            accumulatedDelay += breakSeconds;
        }

        scheduledFutures.add(scheduler.schedule(() -> {
            System.out.println("[Timer] All cycles completed");
            stopTimer();
        }, accumulatedDelay, TimeUnit.SECONDS));
    }

    // Stops timer
    public synchronized void stopTimer() {
        if (!running) return;
        // Cancel scheduled futures
        for (ScheduledFuture<?> f : scheduledFutures) {
            if (f != null && !f.isDone()) {
                f.cancel(false);
            }
        }
        scheduledFutures.clear();

        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdownNow();
        }
        running = false;
        System.out.println("[Timer] Pomodoro stopped");
    }

    // Countdown task
    private static class CountdownRunnable implements Runnable {
        private final String label; // "Work" or "Break"
        private int remaining;      // seconds remaining
        private final int cycle;    // current cycle number

        CountdownRunnable(String label, int seconds, int cycle) {
            this.label = label;
            this.remaining = seconds;
            this.cycle = cycle;
        }

        @Override
        public void run() {
            // print countdown messages
            if (remaining > 0) {
                System.out.println("[Timer] " + label + " (cycle " + cycle + "): " + remaining + "s remaining");
                remaining--;
            }
        }
    }
}
