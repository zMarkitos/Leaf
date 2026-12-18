package org.dreeam.leaf.util;

import net.minecraft.server.level.ServerLevel;
import org.dreeam.leaf.config.modules.opt.PerformanceLimiter;

/**
 * Per-world, per-tick budget for expensive item merge scans.
 * <p>
 * Thread-local so parallel world ticking stays race-free; the state object is
 * mutable and reused, avoiding any per-item allocation or boxing on the hot path.
 */
public final class ItemMergeBudget {

    private static final ThreadLocal<Budget> BUDGET = ThreadLocal.withInitial(Budget::new);

    private ItemMergeBudget() {
    }

    public static boolean tryAcquire(final ServerLevel level) {
        final int limit = PerformanceLimiter.maxItemMergeAttemptsPerTick;
        if (limit <= 0) {
            return true;
        }
        final long gameTime = level.getGameTime();
        final Budget budget = BUDGET.get();
        if (budget.level != level || budget.gameTime != gameTime) {
            budget.level = level;
            budget.gameTime = gameTime;
            budget.remaining = limit;
        }
        if (budget.remaining <= 0) {
            return false;
        }
        budget.remaining--;
        return true;
    }

    private static final class Budget {
        private ServerLevel level;
        private long gameTime = Long.MIN_VALUE;
        private int remaining;
    }
}
