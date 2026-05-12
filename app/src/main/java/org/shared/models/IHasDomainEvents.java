package org.shared.models;

import java.util.List;

/**
 * Contract for objects that can raise and accumulate domain events.
 * <p>
 * Typically implemented by {@link Entity} so that domain events can be
 * collected during a business operation and dispatched after the unit of
 * work is committed.
 */
public interface IHasDomainEvents {

    /**
     * Returns the domain events that have been raised but not yet dispatched.
     *
     * @return an unmodifiable list of pending domain events
     */
    List<IDomainEvent> getDomainEvents();

    /**
     * Removes all pending domain events.
     * Should be called after events have been dispatched.
     */
    void clearDomainEvents();
}
